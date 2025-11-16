import { Button } from "@mui/material";
import { useState } from "react";
import './ChartHeadingContainer.css';


function ChartHeadingContainer({ buttonTypeOnclick, buttonColorOnclick, buttonRarityOnclick }:
    {
        buttonTypeOnclick: () => void,
        buttonColorOnclick: () => void,
        buttonRarityOnclick: () => void
    }) {

    const [activeButton, setActivateButton] = useState("x"); // x, y, or z

    return (
        <div className='chart-heading-container'>
            <h3>Distribution</h3>
            <p>Breakdown of cards</p>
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