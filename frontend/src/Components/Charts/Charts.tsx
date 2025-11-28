import './Charts.css';
import Box from '@mui/material/Box';
import { LineChart } from '@mui/x-charts/LineChart';
import SorceryData from '../../ScryfallTestData/Types/5SorceryObjects.json';
import InstantData from '../../ScryfallTestData/Types/5InstantObjects.json';
import PlaneswalkerData from '../../ScryfallTestData/Types/5PlaneswalkerObjects.json';
import { PieChart } from '@mui/x-charts';
import { useEffect, useState } from 'react';
import ChartHeadingContainer from '../ChartHeadingContainer/ChartHeadingContainer';
import { CardDto } from '../../dto/CardDto';
import { DeckDto } from '../../dto/DeckDto';
import { Button } from '@mui/material';
import { MtgjsonPriceSummary } from '../../dto/MtgjsonPriceSummary';



function Chart() {
    // Variables to check that buttons and charts are showing same data. Default is type.
    const [activeButtonPieChart, setActiveButtonPieChart] = useState("type");
    const [activeButtonLineChart, setActiveButtonLineChart] = useState("type");

    const [deck, setDeck] = useState<DeckDto>();

    // Componentille tuleva käyttäjän dekki
    async function GetDeck() {
        const resp = await fetch("http://localhost:8081/api/decks/random")
        if (!resp.ok) {
            setDeck(undefined);
        }
        else {
            const data = await resp.json();
            setDeck(data);
        }
    }

    const RARITY_COLORS: Record<string, string> = {
        common: "#9E9E9E",
        uncommon: "#4CAF50",
        rare: "#2196F3",
        special: "#ce93d8",
        mythic: "#FF5722",
    };


    const PRIMARY_TYPES = [
        "Artifact",
        "Battle",
        "Conspiracy",
        "Creature",
        "Dungeon",
        "Enchantment",
        "Instant",
        "Kindred",
        "Land",
        "Phenomenon",
        "Plane",
        "Planeswalker",
        "Scheme",
        "Sorcery",
        "Vanguard",
    ];

    // This function is run everytime when deck object changes
    useEffect(() => {
        if (!deck) return;
        console.log("Deck changed:", deck);


        // Laske kortit niiden primary typejen mukaan
        const typeCounts = deck.cards.reduce<Record<string, number>>((acc, card) => {
            // Ota type_linen ensimmäinen osa ennen "—" tai ennen subtypejä
            const rawType = card.type_line.split("—")[0].trim();

            // Erota sanat (esim. "Legendary Creature" -> ["Legendary","Creature"])
            const typeParts = rawType.split(/\s+/);

            // Etsi ensimmäinen sana, joka on primary type
            const primaryType = typeParts.find(t => PRIMARY_TYPES.includes(t));

            if (primaryType) {
                acc[primaryType] = (acc[primaryType] || 0) + 1;
            } else {
                // fallback: tuntematon tyyppi
                acc["Other"] = (acc["Other"] || 0) + 1;
            }

            return acc;
        }, {});

        // Calculate same rarity cards
        const rarityCounts = deck.cards.reduce<Record<string, number>>((acc, card) => {
            acc[card.rarity] = (acc[card.rarity] || 0) + 1;
            return acc;
        }, {});


        // Initialize new line chart values for type
        const newLabelsType: (string)[] = []
        const newAvgScryfallPrice: (number)[] = [];
        const newAvgCardboarderPrice: (number)[] = [];
        const newAvgpaperCardkingdomPrice: (number)[] = [];
        const newAvgPaperCardMarketPrice: (number)[] = [];
        const newAvgTcgplayerPrice: (number)[] = [];

        type Rarity = "common" | "uncommon" | "rare" | "special" | "mythic" | "bonus";

        const rarityStats: Record<Rarity, { count: number; prices: number[] }> = {
            common: { count: 0, prices: [] },
            uncommon: { count: 0, prices: [] },
            rare: { count: 0, prices: [] },
            special: { count: 0, prices: [] },
            mythic: { count: 0, prices: [] },
            bonus: { count: 0, prices: [] }
        };


        interface TypeData {
            label: string;
            sums: { [key: string]: number };   // esim. { eur: 12.5, usd: 14.3 }
            counts: { [key: string]: number }; // montako korttia kullakin valuutalla
        }

        const resellerKeys: (keyof MtgjsonPriceSummary | 'scryfall')[] = [
            "paperTcgplayer",
            "paperCardmarket",
            "paperCardkingdom",
            "mtgoCardhoarder",
            "scryfall" // Lisätty Scryfall
        ];

        const typeData: TypeData[] = [];

        deck.cards.forEach(card => {
            const primary = PRIMARY_TYPES.find(t => card.type_line.includes(t));

            if (primary) {
                let existing = typeData.find(t => t.label === primary);

                if (!existing) {
                    // Luodaan uusi objekti kaikille myyjille
                    const sums: { [key: string]: number } = {};
                    const counts: { [key: string]: number } = {};

                    resellerKeys.forEach(key => {
                        if (key === 'scryfall') {
                            sums[key] = Number(card.prices?.eur) || 0;
                            counts[key] = card.prices?.eur ? 1 : 0;
                        } else {
                            sums[key] = Number(card.mtgjson_prices?.[key]) || 0;  // PÄIVITETÄÄN LINE CHART TYPE HINNOILLA
                            counts[key] = card.mtgjson_prices?.[key] ? 1 : 0;
                        }
                    });

                    typeData.push({ label: primary, sums, counts });
                } else {
                    // Päivitetään olemassaoleva
                    resellerKeys.forEach(key => {
                        if (key === 'scryfall') {
                            if (card.prices?.eur) {
                                existing!.sums[key] += Number(card.prices.eur);
                                existing!.counts[key] += 1;
                            }
                        } else {
                            if (card.mtgjson_prices?.[key]) {
                                existing!.sums[key] += Number(card.mtgjson_prices[key]);
                                existing!.counts[key] += 1;
                            }
                        }
                    });
                }
            }






            newAvgScryfallPrice.push(parseFloat(card.prices.eur ?? "0"));
            newAvgCardboarderPrice.push(Number(card.mtgjson_prices?.mtgoCardhoarder ?? 0));
            newAvgpaperCardkingdomPrice.push(Number(card.mtgjson_prices?.paperCardkingdom ?? 0));
            newAvgPaperCardMarketPrice.push(Number(card.mtgjson_prices?.paperCardmarket ?? 0));
            newAvgTcgplayerPrice.push(Number(card.mtgjson_prices?.paperTcgplayer ?? 0));

            // Update rarityStats object
            if (card.rarity in rarityStats) {
                const r = card.rarity as Rarity;
                rarityStats[r].count++;
                rarityStats[r].prices.push(parseFloat(card.prices.eur ?? "0"));
            }

        });

        const avgpaperTcgplayer = typeData.map(t => t.counts.paperTcgplayer ? t.sums.paperTcgplayer / t.counts.paperTcgplayer : 0);
        const newLineChartTypeDataScryfall = typeData.map(t => t.counts.scryfall ? t.sums.scryfall / t.counts.scryfall : 0);

        console.log(avgpaperTcgplayer);

        // chartin käyttöön
        const newLineChartTypeLabels = typeData.map(t => t.label);



        function average(nums: number[]): number {
            return nums.length ? nums.reduce((a, b) => a + b, 0) / nums.length : 0;
        }

        // Calculate average prices by card rarity
        const commonAverage = average(rarityStats.common.prices);
        const uncommonAverage = average(rarityStats.uncommon.prices);
        const rareAverage = average(rarityStats.rare.prices);
        const specialAverage = average(rarityStats.special.prices)
        const mythicAverage = average(rarityStats.mythic.prices)
        const bonusAverage = average(rarityStats.mythic.prices)

        // Update line chart rarity labels to match cards rarities 
        const newLabelsRarity = Object.keys(rarityStats) as Rarity[];

        // Update line chart rarity values
        const newRarityAverages = [commonAverage, uncommonAverage, rareAverage, specialAverage, mythicAverage, bonusAverage]

        // Set Pie chart by rarity
        const newPieDataRarity = Object.entries(rarityCounts).map(([key, value], index) => ({
            id: index + 1,
            label: key,
            value: value,
            color: RARITY_COLORS[key] || "#CCCCCC",
        }));

        // Set Pie chart by type
        const newPieDataType = Object.entries(typeCounts).map(([key, value], index) => ({
            id: index + 1,
            label: key,
            value: value,
            color: "#" + Math.floor(Math.random() * 16777215).toString(16),
        }));

        // Update Pie chart values
        setPieChartDataType(newPieDataType);
        setPieChartDataRarity(newPieDataRarity)

        // Update Line chart values
        setLabelsType(newLineChartTypeLabels)
        setAvgPriceByTypeScryfall(newLineChartTypeDataScryfall)
        setLabelsRarity(newLabelsRarity)
        setAvgPriceByRarityScryfall(newRarityAverages)

        // Checks that Pie chart is updated in real time when deck is modified
        if (activeButtonPieChart === "rarity") {
            setPieChartData(newPieDataRarity);
        } else if (activeButtonPieChart === "type") {
            setPieChartData(newPieDataType);
        } else if (activeButtonPieChart === "color") {
            setPieChartData(pieChartDataColor);
        }

        // Checks that Line chart is updated in real time when deck is modified
        if (activeButtonLineChart === "rarity") {
            setScryfallData(newRarityAverages)
            setLabelsRarity(newLabelsRarity)
        } else if (activeButtonLineChart === "type") {
            setScryfallData(newLineChartTypeDataScryfall)
            setxLabels(newLineChartTypeLabels)
        }
    }, [deck]);


    // To be removed
    interface Card {
        prices: {
            eur: string | null;
        };
    }
    interface DataType {
        data: Card[];
    }

    let AveragePrice = 0;
    let sum = 0;
    let nullCount = 0;

    // Function to calculate average price from Scryfall. Skips null prices. Maybe implement same kind of function to the server/backend?
    function CalculateScryfallAveragePrice(Data: DataType) {
        nullCount = 0;
        Data.data.forEach(card => {
            if (card.prices.eur != null) {
                sum += parseFloat(card.prices.eur);
            }
            else {
                nullCount++;
            }
        });
        AveragePrice = sum / (Data.data.length - nullCount);
        return AveragePrice;
    }

    // To be deleted
    const [avgPriceByTypeScryfall, setAvgPriceByTypeScryfall] = useState([1, 2, 3, 4, 5])
    const [avgPriceByColorScryfall, setAvgPriceByColorScryfall] = useState([1, 2, 3, 4, 5]);
    const [avgPriceByRarityScryfall, setAvgPriceByRarityScryfall] = useState([1, 3, 3, 5, 8, 5]);

    // To be deleted
    const [avgPriceByTypeMTG, setAvgPriceByTypeMTG] = useState([3, 5, 4, 5, 7, 9]);
    const [avgPriceByColorMTG, setAvgPriceByColorMTG] = useState([2, 2, 3, 4, 6, 8]);
    const [avgPriceByRarityMTG, setAvgPriceByRarityMTG] = useState([3, 4, 9, 5, 11, 6]);

    // To be deleted
    const [LabelsType, setLabelsType] = useState(['Planeswalker', 'Sorcery', 'Instant']);
    const [LabelsColor, setLabelsColor] = useState(['Red', 'Black', 'White', 'Green', 'Blue']);
    const [LabelsRarity, setLabelsRarity] = useState(['Common', 'Uncommon', 'Rare', 'Special', 'Mythic', 'Bonus']);


    // Pie chart data
    const [pieChartDataColor, setPieChartDataColor] = useState([
        { id: 0, value: 10, label: 'White', color: '#f4f4f4' },
        { id: 1, value: 15, label: 'Blue', color: '#3b54e2' },
        { id: 2, value: 20, label: 'Black', color: 'black' },
        { id: 3, value: 25, label: 'Red', color: '#d32626' },
        { id: 4, value: 30, label: 'Green', color: '#00e000' },
    ]);

    const [pieChartDataType, setPieChartDataType] = useState([
        { id: 0, value: 10, label: 'Instant', color: '#f4f4f4' },
        { id: 1, value: 10, label: 'Sorcery', color: '#3b54e2' },
        { id: 2, value: 25, label: 'Planeswalker', color: 'black' },
        { id: 3, value: 15, label: 'Type 4', color: '#d32626' },
        { id: 4, value: 5, label: 'Type 5', color: '#00e000' },
    ]);

    const [pieChartDataRarity, setPieChartDataRarity] = useState([
        { id: 0, value: 10, label: 'Common', color: '#f4f4f4' },
        { id: 1, value: 15, label: 'Uncommon', color: '#3b54e2' },
        { id: 2, value: 20, label: 'Rare', color: 'black' },
        { id: 3, value: 25, label: 'Special', color: '#d32626' },
        { id: 4, value: 30, label: 'Mythic', color: '#00e000' },
        { id: 5, value: 30, label: 'Bonus', color: 'violet' },
    ]);

    // State for active data and labels for line chart
    const [ScryfallData, setScryfallData] = useState(avgPriceByTypeScryfall);
    const [MTGData, setMTGData] = useState(avgPriceByTypeMTG);
    const [xLabels, setxLabels] = useState(LabelsType);

    //State for active data for pie chart
    const [pieChartData, setPieChartData] = useState(pieChartDataType);

    return (
        <div className='charts'>
            <Button onClick={() => { GetDeck() }}>
                Hae random deck
            </Button>
            <Box sx={{
                width: '43%',
                height: 300,
                borderRadius: 2,
                border: '1.5px solid #E0E0E0',
                bgcolor: '#ffffffff',
                justifyContent: 'center',
                alignItems: 'center',
                display: 'flex',
                flexDirection: 'column',
                padding: 3,
            }}>
                <ChartHeadingContainer
                    activeButton={activeButtonPieChart}
                    setActiveButton={setActiveButtonPieChart}
                    buttonTypeOnclick={() => setPieChartData(pieChartDataType)}
                    buttonColorOnclick={() => setPieChartData(pieChartDataColor)}
                    buttonRarityOnclick={() => setPieChartData(pieChartDataRarity)}
                />

                <PieChart
                    series={[
                        {
                            data: pieChartData,
                        },
                    ]}
                    width={200}
                    height={200}
                    hideLegend={true}
                /></Box>
            <Box sx={{
                width: '43%',
                height: 300,
                borderRadius: 2,
                border: '1.5px solid #E0E0E0',
                bgcolor: '#FFFFFF',
                justifyContent: 'center',
                alignItems: 'center',
                display: 'flex',
                flexDirection: 'column',
                padding: 3,
            }}>
                <ChartHeadingContainer
                    activeButton={activeButtonLineChart}
                    setActiveButton={setActiveButtonLineChart}
                    buttonColorOnclick={() => [setScryfallData(avgPriceByColorScryfall), setMTGData(avgPriceByColorMTG), setxLabels(LabelsColor)]}
                    buttonRarityOnclick={() => [setScryfallData(avgPriceByRarityScryfall), setMTGData(avgPriceByRarityMTG), setxLabels(LabelsRarity)]}
                    buttonTypeOnclick={() => [setScryfallData(avgPriceByTypeScryfall), setMTGData(avgPriceByTypeMTG), setxLabels(LabelsType)]}
                />
                <LineChart
                    series={[
                        { data: MTGData, label: 'MTGstand', },
                        { data: ScryfallData, label: 'Scryfall', },
                    ]}
                    xAxis={[{ scaleType: 'point', data: xLabels }]}
                    yAxis={[{ width: 50, label: '€', }]}
                    grid={{ vertical: true, horizontal: true }}
                    slotProps={{ legend: { position: { vertical: 'bottom' } } }}
                />
            </Box>
        </div>
    );
}

export default Chart;