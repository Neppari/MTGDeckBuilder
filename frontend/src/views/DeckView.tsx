import React from 'react';
import Chart from "../Components/Charts/Charts"
import KeyboardBackspaceOutlinedIcon from '@mui/icons-material/KeyboardBackspaceOutlined';

import { Box, Button, MenuItem, Select } from '@mui/material';
import { DeckDto } from '../dto/DeckDto';

import './DeckView.tsx.css';

interface DeckViewProps {
  onBack: () => void;
  deck: DeckDto | null;
}

function DeckView({ onBack, deck }: DeckViewProps) {

    function deleteDeck() {
        // Implement delete deck functionality here
        console.log("Delete deck function called");
    }

    function AddCard() {
        // Implement add card functionality here
        console.log("Add card function called");
    }

    enum SortMethod {
        PRICE,
        COLOR,
        TYPE,
        RARITY
    }

    const [currentSortMethod, setCurrentSortMethod] = React.useState<SortMethod>(SortMethod.PRICE);

    function gridSortMethodChanged(event: React.ChangeEvent<{ name?: string; value: unknown }>) {
        const value = event.target.value as SortMethod;
        setCurrentSortMethod(value);
        console.log("Grid sort method changed to: ", value);
    }

    return (
        <>
            <div className='header'>
                <Button onClick={onBack}><KeyboardBackspaceOutlinedIcon/> Back</Button>

                <p>{deck?.name}</p>
                <p>Deck stats</p>

                <Button onClick={() => deleteDeck()}>Delete Deck</Button>
            </div>

            <Chart />

            <div className='cards'>
            <Box sx={{
                borderRadius: 2,
                border: '1.5px solid #E0E0E0',
                bgcolor: '#FFFFFF',
                justifyContent: 'center',
                alignItems: 'center',
                display: 'flex',
                flexDirection: 'column',
                padding: 3,
                margin: 2.5,
            }}>

                <div className='header'>
                    <p>All cards</p>
                    <p>{deck?.cards.length} cards in this deck</p>
                    <Button variant="contained" onClick={() => AddCard()}>Add Card</Button>
                    <Select
                      value={currentSortMethod}
                      //onChange={gridSortMethodChanged}
                    >
                      <MenuItem value={SortMethod.PRICE}>Price</MenuItem>
                      <MenuItem value={SortMethod.COLOR}>Color</MenuItem>
                      <MenuItem value={SortMethod.TYPE}>Type</MenuItem>
                      <MenuItem value={SortMethod.RARITY}>Rarity</MenuItem>
                    </Select>
                </div>

                {!deck || deck.cards.length === 0 ? (
                    <>
                        <p>Your deck is empty.</p>
                        <p>Start adding cards to build your deck.</p>
                    </>
                ) : (
                    <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(220px, 1fr))', gap: '1rem' }}>
                        {deck.cards.map((card, idx) => (
                            <div key={card.id ?? idx}
                                style={{ border: '1px solid #ccc', borderRadius: '8px', padding: '1rem', background: '#fff', cursor: 'pointer' }}>
                                <h3>{card.name ?? 'Card'}</h3>
                            </div>
                        ))}
                    </div>
                )}
            </Box>
        </div>
        </>
    );
}

export default DeckView;