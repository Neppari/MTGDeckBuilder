import './App.css';
import { useAuth } from "./hooks/useAuth";

import { useAuth0, User } from "@auth0/auth0-react";
import { useEffect } from 'react';

//import { BarChart } from '@mui/x-charts/BarChart';
import { Button } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SendIcon from '@mui/icons-material/Send';
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline';
import CasinoIcon from '@mui/icons-material/Casino';
import { useState } from 'react';
import DeckPage from './DeckPage';
import { DEFAULT_CARDS } from './data/cards';
import type { Card } from './data/cards';
import { Routes, Route, useNavigate } from 'react-router-dom';
import SorceryData from './ScryfallTestData/Types/5SorceryObjects.json';
import InstantData from './ScryfallTestData/Types/5InstantObjects.json';
import PlaneswalkerData from './ScryfallTestData/Types/5PlaneswalkerObjects.json';
import { mapScryfallList } from './data/scryfallAdapter';

function App() {
  const { user, isAuthenticated, LoginUser, LogoutUser, isLoading } = useAuth();
  const [cards, setCards] = useState<Card[]>([]);
  const navigate = useNavigate();

  const handleGetRandomDeck = () => {
    // Build a pool from Scryfall test data (Planeswalker, Sorcery, Instant)
    const raw = [
      ...(PlaneswalkerData?.data ?? []),
      ...(SorceryData?.data ?? []),
      ...(InstantData?.data ?? []),
    ];

    const scryCards = mapScryfallList(raw);

    // Optionally include your default cards as well (comment/uncomment as needed)
    const pool: Card[] = [...scryCards /*, ...DEFAULT_CARDS */];

    // Shuffle and pick 3-5 cards
    const shuffled = [...pool].sort(() => Math.random() - 0.5);
    const randomCount = Math.floor(Math.random() * 3) + 3; // Get 3-5 random cards
    setCards(shuffled.slice(0, randomCount));
    navigate('/deck');
  };

  const handleBack = () => {
    navigate('/');
  };

  const handleDeleteDeck = () => {
    // For now behave the same as back (clear cards and go home)
    setCards([]);
    navigate('/');
  };

  if (isLoading) return <p>Loading...</p>;

  const homeElement = !isAuthenticated ? (
    <div style={{ padding: 20 }}>
      <p>You are not logged in. Please log in to continue.</p>
      <Button variant="contained" onClick={() => LoginUser()}>Login</Button>
    </div>
  ) : (
    <div className="page">
      <>
        <h2>Welcome to the Deck manager, {user?.name}</h2>
        <Button variant='contained' onClick={() => LogoutUser()}>Logout</Button>
      </>

      <>
        <p>Get a random deck to edit or start from scratch with a new deck</p>
      </>

      <div className='button-group'>

        <Button variant="contained" startIcon={<CasinoIcon />} onClick={handleGetRandomDeck}>
          Get random deck
        </Button>
        <Button variant="contained" startIcon={<AddCircleOutlineIcon />}>
          Create new deck
        </Button>

      </div>
    </div>
  );

  return (
    <Routes>
      <Route path="/" element={homeElement} />
      <Route path="/deck" element={<DeckPage cards={cards} onBack={handleBack} onDelete={handleDeleteDeck} />} />
    </Routes>
  );
}

export default App;