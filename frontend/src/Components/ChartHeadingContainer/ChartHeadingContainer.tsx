import { Button } from "@mui/material";
import { useState } from "react";
import './ChartHeadingContainer.css';

interface ChartHeadingContainerProps {
    buttonTypeOnclick: () => void;
    buttonColorOnclick: () => void;
    buttonRarityOnclick: () => void;
    title: string;
    subtitle: string;
}

function ChartHeadingContainer({ buttonTypeOnclick, buttonColorOnclick, buttonRarityOnclick, title, subtitle }: ChartHeadingContainerProps) {

    const [activeButton, setActivateButton] = useState("x"); // x, y, or z

    return (
        <div className='chart-heading-container'>
            <h3>{title}</h3>
            <p>{subtitle}</p>
            <div className='buttons-container'>
                <Button
                    variant={activeButton === "type" ? "contained" : "outlined"}
                    onClick={() => {
                        setActivateButton("type");
                        buttonTypeOnclick();
                    }}
                >
                    Type
                </Button>

                <Button
                    variant={activeButton === "color" ? "contained" : "outlined"}
                    onClick={() => {
                        setActivateButton("color");
                        buttonColorOnclick();
                    }}
                >
                    Color
                </Button>

                <Button
                    variant={activeButton === "rarity" ? "contained" : "outlined"}
                    onClick={() => {
                        setActivateButton("rarity");
                        buttonRarityOnclick();
                    }}
                >
                    Rarity
                </Button>

            </div>
        </div>
    )
}

export default ChartHeadingContainer;