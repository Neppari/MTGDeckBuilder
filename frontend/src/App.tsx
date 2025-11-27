import './App.css';
import { useAuth } from "./hooks/useAuth";

import { useAuth0, User } from "@auth0/auth0-react";

//import { BarChart } from '@mui/x-charts/BarChart';
import { Button } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SendIcon from '@mui/icons-material/Send';
import AddCircleOutlineIcon from '@mui/icons-material/AddCircleOutline';
import CasinoIcon from '@mui/icons-material/Casino';
import { useState } from 'react';
import DeckPage from './DeckPage';
import { Routes, Route, useNavigate } from 'react-router-dom';
import { useEffect, useCallback } from 'react';
import { createDeck, getDeckById, Deck } from './api/decks';
import { fetchDecks as fetchDecksApi } from './api/decks';
import { fetchCard } from './api/cards';
function App() {
  const { user, isAuthenticated, LoginUser, LogoutUser, isLoading } = useAuth();
  const [decks, setDecks] = useState<Deck[]>([]);
  const [selectedDeck, setSelectedDeck] = useState<Deck | null>(null);
  const navigate = useNavigate();

  // Load decks on mount or after deck changes. Uses the real API client `fetchDecks`.
  const loadDecks = useCallback(async () => {
    try {
      const res = await fetchDecksApi();
      if (res && res.isSuccess) {
        setDecks(res.data as Deck[]);
      } else {
        setDecks([]);
      }
    } catch (err) {
      console.error('Failed to load decks', err);
      setDecks([]);
    }
  }, []);

  useEffect(() => {
    // Fetch decks once the user is authenticated and we have their id.
    // This ensures decks are loaded immediately after login.
    if (isAuthenticated && user?.sub) {
      loadDecks();
    }
  }, [isAuthenticated, user?.sub, loadDecks]);

  // Handle deck selection
  const handleSelectDeck = async (deckId: string) => {
    const res = await getDeckById(deckId);
    if (res && res.isSuccess) {
      setSelectedDeck(res.data);
      navigate('/deck');
    }
  };

  // Create random deck and show it
  const handleGetRandomDeck = async () => {
    // TODO: Testing Scryfall API integration. Replace with real deck creation logic later.
    // For now, fetch a single card from Scryfall by card ID for testing.
    try {
      // Example card ID: "5899a1e8-99b3-4adc-9f4d-b2fedfc87d0b" is Black Lotus
      // You can replace this with any valid Scryfall card ID
      const cardId = "bd8fa327-dd41-4737-8f19-2cf5eb1f7cdd";
      const res = await fetchCard(cardId);
      if (res && res.isSuccess) {
        const card = res.data as any;
        // Create a test deck with just this card
        const testDeck: Deck = {
          id: `test-${Date.now()}`,
          name: `Test Deck - ${card.name || 'Card'}`,
          cards: [card],
          createdAt: new Date().toISOString(),
        };
        setSelectedDeck(testDeck);
        navigate('/deck');
      } else {
        console.error('Failed to fetch card', res);
      }
    } catch (err) {
      console.error('Failed to fetch random card', err);
    }
    
    /* COMMENTED OUT: Original deck creation logic
    if (!user?.sub) return;
    try {
      const res = await createDeck({ name: `Random Deck`, cards: [] });
      if (res && res.isSuccess) {
        setSelectedDeck(res.data);
        loadDecks();
        navigate('/deck');
      }
    } catch (err) {
      console.error('Failed to create deck', err);
    }
    */
  };

  const handleBack = () => {
    navigate('/');
  };

    // After deck deletion, refresh deck list and go home
  const handleDeckDeleted = () => {
    setSelectedDeck(null);
    loadDecks();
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
      <h2>Welcome to the Deck manager, {user?.name}</h2>
      <Button variant='contained' onClick={() => LogoutUser()}>Logout</Button>
      <p>Get a random deck to edit or start from scratch with a new deck</p>
      <div className='button-group'>
        <Button variant="contained" startIcon={<CasinoIcon />} onClick={handleGetRandomDeck}>
          Get random deck
        </Button>
        <Button variant="contained" startIcon={<AddCircleOutlineIcon />}>
          Create new deck
        </Button>
      </div>
      <div style={{ marginTop: 32, width: '100%', maxWidth: 800 }}>
        <h3>Your Decks</h3>
        {decks.length === 0 ? (
          <p>No decks found.</p>
        ) : (
          <ul style={{ listStyle: 'none', padding: 0 }}>
            {decks.map(deck => (
              <li key={deck.id} style={{ marginBottom: 12 }}>
                <Button variant="outlined" onClick={() => handleSelectDeck(deck.id)}>
                  {deck.name} ({deck.cards.length} cards)
                </Button>
              </li>
            ))}
          </ul>
        )}
      </div>
    </div>
  );

  return (
    <Routes>
      <Route path="/" element={homeElement} />
      <Route path="/deck" element={selectedDeck ? (
        <DeckPage deck={selectedDeck} onDeckDeleted={handleDeckDeleted} onBack={handleBack} />
      ) : null} />
    </Routes>
  );
}

export default App;