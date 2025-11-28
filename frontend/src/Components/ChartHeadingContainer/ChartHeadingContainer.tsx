import { Button } from "@mui/material";
import { useState } from "react";
import './ChartHeadingContainer.css';


function ChartHeadingContainer({ buttonTypeOnclick, buttonColorOnclick, buttonRarityOnclick, activeButton,setActiveButton }:
    {
        buttonTypeOnclick: () => void,
        buttonColorOnclick: () => void,
        buttonRarityOnclick: () => void,
        activeButton: string
        setActiveButton: (value: string) => void
    }) {
    return (
        <div className='chart-heading-container'>
            <h3>Distribution</h3>
            <p>Breakdown of cards</p>
            <div className='buttons-container'>
                <Button
                    variant={activeButton === "type" ? "contained" : "outlined"}
                    onClick={() => {
                        setActiveButton("type");
                        buttonTypeOnclick();
                    }}
                >
                    Type
                </Button>

                <Button
                    variant={activeButton === "color" ? "contained" : "outlined"}
                    onClick={() => {
                        setActiveButton("color");
                        buttonColorOnclick();
                    }}
                >
                    Color
                </Button>

                <Button
                    variant={activeButton === "rarity" ? "contained" : "outlined"}
                    onClick={() => {
                        setActiveButton("rarity");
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