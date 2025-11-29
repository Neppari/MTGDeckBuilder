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
import { calculateRaritySums } from '../../Services/CalculateLineChart';
import { convertRaritySumsToArrays } from '../../Services/CalculateLineChart';
import { updateLineChartDataTypes } from '../../Services/CalculateLineChart';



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
            sums: { [key: string]: number };
            counts: { [key: string]: number };
        }

        const resellerKeys: (keyof MtgjsonPriceSummary | 'scryfall')[] = [
            "paperTcgplayer",
            "paperCardmarket",
            "paperCardkingdom",
            "mtgoCardhoarder",
            "scryfall"
        ];



        // Saadaan jokaisen resellerin korttien summat rarityn perusteella
        const raritySums = calculateRaritySums(deck.cards);

        // Lasketaan keskiarvot ja luodaan jokaiselle resellerille oma array oikeassa rarity järjestyksessä
        const arrays = convertRaritySumsToArrays(raritySums);

        // Luodaan uudet arvot kaikille resellereille rarityn perusteella
        const newScryfallRarityAverages = arrays["scryfall"];
        const newTcgplayerRarityAverages = arrays["paperTcgplayer"];
        const newCardmarketRarityAverages = arrays["paperCardmarket"];
        const newCardkingdomRarityAverages = arrays["paperCardkingdom"];
        const newMtgoCardhoarderAverages = arrays["mtgoCardhoarder"]


        const typeData = updateLineChartDataTypes(deck.cards, newAvgScryfallPrice, newAvgCardboarderPrice, newAvgpaperCardkingdomPrice, newAvgPaperCardMarketPrice, newAvgTcgplayerPrice);

        deck.cards.forEach(card => {

            newAvgScryfallPrice.push(parseFloat(card.prices.eur ?? "0"));
            newAvgCardboarderPrice.push(Number(card.mtgjsonPrices?.mtgoCardhoarder ?? 0));
            newAvgpaperCardkingdomPrice.push(Number(card.mtgjsonPrices?.paperCardkingdom ?? 0));
            newAvgPaperCardMarketPrice.push(Number(card.mtgjsonPrices?.paperCardmarket ?? 0));
            newAvgTcgplayerPrice.push(Number(card.mtgjsonPrices?.paperTcgplayer ?? 0));

            // Update rarityStats object
            if (card.rarity in rarityStats) {
                const r = card.rarity as Rarity;
                rarityStats[r].count++;
                rarityStats[r].prices.push(parseFloat(card.prices.eur ?? "0"));
            }
        });


        const newLineChartTypeDataScryfall = typeData.map(t => t.counts.scryfall ? t.sums.scryfall / t.counts.scryfall : 0);
        const newLineChartTypeDataPaperTcgPlayer = typeData.map(t => t.counts.paperTcgplayer ? t.sums.paperTcgplayer / t.counts.paperTcgplayer : 0);
        const newLineChartTypeDataPaperCardMarket = typeData.map(t => t.counts.paperCardmarket ? t.sums.paperCardmarket / t.counts.paperCardmarket : 0);
        const newLineChartTypeDataPaperCardKingdom = typeData.map(t => t.counts.paperCardkingdom ? t.sums.paperCardkingdom / t.counts.paperCardkingdom : 0);
        const newLineChartTypeDataMtgCardHoarder = typeData.map(t => t.counts.mtgoCardhoarder ? t.sums.mtgoCardhoarder / t.counts.mtgoCardhoarder : 0);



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

        //Type
        setLabelsType(newLineChartTypeLabels)
        setAvgPriceByTypeScryfall(newLineChartTypeDataScryfall)
        setAvgPriceByTypeMtgCardHoarder(newLineChartTypeDataMtgCardHoarder)
        setAvgPriceByTypePaperCardKingdom(newLineChartTypeDataPaperCardKingdom)
        setAvgPriceByTypePaperCardMarket(newLineChartTypeDataPaperCardMarket)
        setAvgPriceByTypePaperTcgPlayer(newLineChartTypeDataPaperTcgPlayer)



        // Rarity
        setLabelsRarity(newLabelsRarity)
        setAvgPriceByRarityScryfall(newScryfallRarityAverages)



        setAvgPriceByRarityMtgCardHoarder(newMtgoCardhoarderAverages)
        setAvgPriceByRarityPaperCardKingdom(newCardkingdomRarityAverages)
        setAvgPriceByRarityPaperCardMarket(newCardmarketRarityAverages)
        setAvgPriceByRarityPaperTcgPlayer(newTcgplayerRarityAverages)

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
            setPaperTcgplayerData(newTcgplayerRarityAverages)
            setPaperCardmarketData(newCardmarketRarityAverages)
            setPaperCardKingdomData(newCardkingdomRarityAverages)
            setMtgCardHoarderData(newMtgoCardhoarderAverages)


            setLabelsRarity(newLabelsRarity)
        } else if (activeButtonLineChart === "type") {
            setScryfallData(newLineChartTypeDataScryfall)
            setPaperTcgplayerData(newLineChartTypeDataPaperTcgPlayer)
            setPaperCardmarketData(newLineChartTypeDataPaperCardMarket)
            setPaperCardKingdomData(newLineChartTypeDataPaperCardKingdom)
            setMtgCardHoarderData(newLineChartTypeDataMtgCardHoarder)
            setxLabels(newLineChartTypeLabels)
        }
    }, [deck]);

    // To be deleted
    const [avgPriceByTypeScryfall, setAvgPriceByTypeScryfall] = useState([1, 2, 3, 4, 5])
    const [avgPriceByColorScryfall, setAvgPriceByColorScryfall] = useState([1, 2, 3, 4, 5]);
    const [avgPriceByTypePaperTcgPlayer, setAvgPriceByTypePaperTcgPlayer] = useState([1, 2, 3, 4, 5]);
    const [avgPriceByTypePaperCardMarket, setAvgPriceByTypePaperCardMarket] = useState([1, 2, 3, 4, 5]);
    const [avgPriceByTypePaperCardKingdom, setAvgPriceByTypePaperCardKingdom] = useState([1, 2, 3, 4, 5]);
    const [avgPriceByTypeMtgCardHoarder, setAvgPriceByTypeMtgCardHoarder] = useState([1, 2, 3, 4, 5]);



    const [avgPriceByRarityScryfall, setAvgPriceByRarityScryfall] = useState<number[]>([]);
    const [avgPriceByRarityPaperTcgPlayer, setAvgPriceByRarityPaperTcgPlayer] = useState<number[]>([]);
    const [avgPriceByRarityPaperCardMarket, setAvgPriceByRarityPaperCardMarket] = useState<number[]>([]);
    const [avgPriceByRarityPaperCardKingdom, setAvgPriceByRarityPaperCardKingdom] = useState<number[]>([]);
    const [avgPriceByRarityMtgCardHoarder, setAvgPriceByRarityMtgCardHoarder] = useState<number[]>([]);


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
    const [PaperTcgplayerData, setPaperTcgplayerData] = useState([1, 2, 2]);
    const [PaperCardmarketData, setPaperCardmarketData] = useState([1, 1, 1]);
    const [PaperCardKingdomData, setPaperCardKingdomData] = useState([2, 2, 2]);
    const [MtgCardHoarderData, setMtgCardHoarderData] = useState([3, 3, 3]);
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
                    hideLegend={false}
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
                    buttonColorOnclick={() => [
                        setScryfallData(avgPriceByColorScryfall),
                        setxLabels(LabelsColor)]}
                    buttonRarityOnclick={() => [
                        setScryfallData(avgPriceByRarityScryfall),
                        setPaperTcgplayerData(avgPriceByRarityPaperTcgPlayer),
                        setPaperCardmarketData(avgPriceByRarityPaperCardMarket),
                        setPaperCardKingdomData(avgPriceByRarityPaperCardKingdom),
                        setMtgCardHoarderData(avgPriceByRarityMtgCardHoarder),
                        setxLabels(LabelsRarity)
                    ]}
                    buttonTypeOnclick={() => [
                        setScryfallData(avgPriceByTypeScryfall),
                        setPaperTcgplayerData(avgPriceByTypePaperTcgPlayer),
                        setPaperCardmarketData(avgPriceByTypePaperCardMarket),
                        setPaperCardKingdomData(avgPriceByTypePaperCardKingdom),
                        setMtgCardHoarderData(avgPriceByTypeMtgCardHoarder),


                        setxLabels(LabelsType)
                    ]}
                />
                <LineChart
                    series={[
                        //{ data: MTGData, label: 'MTGstand', },
                        { data: ScryfallData, label: 'Scryfall', },
                        { data: PaperTcgplayerData, label: 'Paper Tcgplayer' },
                        { data: PaperCardmarketData, label: 'Paper Card market' },
                        { data: PaperCardKingdomData, label: 'Paper Card Kingdom' },
                        { data: MtgCardHoarderData, label: 'Mtg Card Hoarder' }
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