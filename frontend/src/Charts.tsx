import './Charts.css';
import { Button, } from '@mui/material';
import Box from '@mui/material/Box';
import { LineChart } from '@mui/x-charts/LineChart';
import SorceryData from './ScryfallTestData/Types/5SorceryObjects.json';
import InstantData from './ScryfallTestData/Types/5InstantObjects.json';
import PlaneswalkerData from './ScryfallTestData/Types/5PlaneswalkerObjects.json';
import { PieChart } from '@mui/x-charts';
import { useState } from 'react';

function Chart() {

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

    //Price data for Scryfall
    const avgPriceByTypeScryfall = [
        CalculateScryfallAveragePrice(PlaneswalkerData),
        CalculateScryfallAveragePrice(SorceryData),
        CalculateScryfallAveragePrice(InstantData)
    ];
    const avgPriceByColorScryfall = [1, 2, 3, 4, 5,];
    const avgPriceByRarityScryfall = [1, 3, 3, 5, 8, 5];

    //Pricedata for MTGstand
    const avgPriceByTypeMTG = [3, 5, 4, 5, 7, 9];
    const avgPriceByColorMTG = [2, 2, 3, 4, 6, 8];
    const avgPriceByRarityMTG = [3, 4, 9, 5, 11, 6];

    // Labels for different categories
    const LabelsType = [
        'Planeswalker',
        'Sorcery',
        'Instant'
    ];
    const LabelsColor = [
        'Red',
        'Black',
        'White',
        'Green',
        'Blue'
    ];
    const LabelsRarity = [
        'Common',
        'Uncommon',
        'Rare',
        'Special',
        'Mythic',
        'Bonus'
    ];

    // Pie chart data
    const pieChartDataColor = [
        { id: 0, value: 10, label: 'White', color: '#f4f4f4' },
        { id: 1, value: 15, label: 'Blue', color: '#3b54e2' },
        { id: 2, value: 20, label: 'Black', color: 'black' },
        { id: 3, value: 25, label: 'Red', color: '#d32626' },
        { id: 4, value: 30, label: 'Green', color: '#00e000' },
    ];

    const pieChartDataType = [
        { id: 0, value: 10, label: 'Instant', color: '#f4f4f4' },
        { id: 1, value: 10, label: 'Sorcery', color: '#3b54e2' },
        { id: 2, value: 25, label: 'Planeswalker', color: 'black' },
        { id: 3, value: 15, label: 'Type 4', color: '#d32626' },
        { id: 4, value: 5, label: 'Type 5', color: '#00e000' },
    ];

    const pieChartDataRarity = [
        { id: 0, value: 10, label: 'Common', color: '#f4f4f4' },
        { id: 1, value: 15, label: 'Uncommon', color: '#3b54e2' },
        { id: 2, value: 20, label: 'Rare', color: 'black' },
        { id: 3, value: 25, label: 'Special', color: '#d32626' },
        { id: 4, value: 30, label: 'Mythic', color: '#00e000' },
        { id: 5, value: 30, label: 'Bonus', color: 'violet' },
    ];

    // State for active buttons
    const [activeBtnPieChart, setActiveBtnPieChart] = useState("x"); // x, y, or z
    const [activeBtnLineChart, setActiveBtnLineChart] = useState("x"); // x, y, or z

    // State for active data and labels for line chart
    const [ScryfallData, setScryfallData] = useState(avgPriceByTypeScryfall);
    const [MTGData, setMTGData] = useState(avgPriceByTypeMTG);
    const [xLabels, setxLabels] = useState(LabelsType);

    //State for active data for pie chart
    const [pieChartData, setPieChartData] = useState(pieChartDataType);

    //Request to fetch Instant-type cards from Scryfall API:
    //https://api.scryfall.com/cards/search?q=t:instant

    return (
        <div className='charts'>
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
                <div className='chart-heading-container'>
                    <h3>Distribution</h3>
                    <p>Breakdown of cards</p>
                    <div className='buttons-container'>
                        <Button variant={activeBtnPieChart === "x" ? "contained" : "outlined"} onClick={() => {
                            setActiveBtnPieChart("x");
                            setPieChartData(pieChartDataType);
                        }}
                        >Type
                        </Button>
                        <Button variant={activeBtnPieChart === "y" ? "contained" : "outlined"} onClick={() => {
                            setActiveBtnPieChart("y");
                            setPieChartData(pieChartDataColor);
                        }}
                        >Color
                        </Button>
                        <Button variant={activeBtnPieChart === "z" ? "contained" : "outlined"} onClick={() => {
                            setActiveBtnPieChart("z");
                            setPieChartData(pieChartDataRarity);
                        }}>Rarity</Button>
                    </div>
                </div>
                <PieChart
                    series={[
                        {
                            data: pieChartData,
                        },
                    ]}
                    width={200}
                    height={200}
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
                <div className='chart-heading-container'>
                    <h3>Price comparision</h3>
                    <p>Average prices by source</p>
                </div>
                <div className='buttons-container'>
                    <Button variant={activeBtnLineChart === "x" ? "contained" : "outlined"} onClick={() => {
                        setActiveBtnLineChart("x");
                        setScryfallData(avgPriceByTypeScryfall);
                        setMTGData(avgPriceByTypeMTG);
                        setxLabels(LabelsType)
                    }}
                    >Type
                    </Button>
                    <Button variant={activeBtnLineChart === "y" ? "contained" : "outlined"} onClick={() => {
                        setActiveBtnLineChart("y");
                        setScryfallData(avgPriceByColorScryfall);
                        setMTGData(avgPriceByColorMTG);
                        setxLabels(LabelsColor);
                    }}
                    >Color
                    </Button>
                    <Button variant={activeBtnLineChart === "z" ? "contained" : "outlined"} onClick={() => {
                        setActiveBtnLineChart("z");
                        setScryfallData(avgPriceByRarityScryfall);
                        setMTGData(avgPriceByRarityMTG);
                        setxLabels(LabelsRarity);
                    }}>Rarity</Button>
                </div>
                <LineChart
                    series={[
                        { data: MTGData, label: 'MTGstand', },
                        { data: ScryfallData, label: 'Scryfall', },
                    ]}
                    xAxis={[{ scaleType: 'point', data: xLabels }]}
                    yAxis={[{ width: 50 }]}
                    grid={{ vertical: true, horizontal: true }}
                    slotProps={{ legend: { position: { vertical: 'bottom' } } }}
                />
            </Box>
        </div>
    );
}

export default Chart;