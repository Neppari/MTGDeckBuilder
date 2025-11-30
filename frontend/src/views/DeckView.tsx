import React, { useCallback, useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';

import Chart from "../Components/Charts/Charts"

import KeyboardBackspaceOutlinedIcon from '@mui/icons-material/KeyboardBackspaceOutlined';
import { Box, MenuItem, Select } from '@mui/material';
import { Button } from '@mui/material';

import { DeckDto } from '../dto/DeckDto';

import './DeckView.tsx.css';
import { getUserDecks } from '../api/users';
import { getDeckById } from '../api/decks';

function DeckView() {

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

  const [deck, setDeck] = useState<DeckDto | null>(null);
  const navigate = useNavigate();


  function loadDecks() {
    // Implement deck loading functionality here
    console.log("Load decks function called");
  }

  useEffect(() => {
    // Fetch decks once the user is authenticated and we have their id.
    // This ensures decks are loaded immediately after login.
    // if (isAuthenticated && user?.sub) {
      loadDecks();
    //}
  }, [loadDecks]); // [isAuthenticated, user?.sub, loadDecks]);

    function gridSortMethodChanged(event: React.ChangeEvent<{ name?: string; value: unknown }>) {
        const value = event.target.value as SortMethod;
        setCurrentSortMethod(value);
        console.log("Grid sort method changed to: ", value);
    }

    // Handle deck selection
  const handleSelectDeck = async (deckId: string) => {
    const res = await getDeckById(deckId);
    if (res && res.isSuccess) {
      setDeck(res.data);
    }
  };

    // After deck deletion, refresh deck list and go home
    const handleDeckDeleted = () => {
      setDeck(null);
      loadDecks();
    };
  
    // After a deck is saved, refresh list and select the saved deck
    const handleDeckSaved = (deck?: DeckDto) => {
      loadDecks();
      if (deck) {
        setDeck(deck);
      } 
    };

    return (
        <>
            <div className='header'>
                <Button onClick={() => navigate('/')}><KeyboardBackspaceOutlinedIcon/> Back</Button>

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