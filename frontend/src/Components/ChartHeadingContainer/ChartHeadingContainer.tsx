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
                <Button variant={activeButton === "x" ? "contained" : "outlined"} onClick={() => {
                    setActivateButton("x");
                    buttonTypeOnclick()
                }}
                >Type
                </Button>
                <Button variant={activeButton === "y" ? "contained" : "outlined"} onClick={() => {
                    setActivateButton("y");
                    buttonColorOnclick()
                }}
                >Color
                </Button>
                <Button variant={activeButton === "z" ? "contained" : "outlined"} onClick={() => {
                    setActivateButton("z");
                    buttonRarityOnclick()
                }}>Rarity</Button>
            </div>
        </div>
    )
}

export default ChartHeadingContainer;