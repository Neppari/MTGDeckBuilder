import './App.css';
import { useAuth } from "./hooks/useAuth";
import { useState } from 'react';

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
import { createDeck, getDeckById, fetchRandomDeck, Deck } from './api/decks';
import { fetchDecks as fetchDecksApi } from './api/decks';
import { fetchCard } from './api/cards';
import { getDecksForUser } from './api/users';
function App() {
  const { user, isAuthenticated, LoginUser, LogoutUser, isLoading } = useAuth();
  const [decks, setDecks] = useState<Deck[]>([]);
  const [selectedDeck, setSelectedDeck] = useState<Deck | null>(null);
  const navigate = useNavigate();

  // Load decks for a specific user id using the users API.
  const loadDecks = useCallback(async (userId?: string) => {
    if (!userId) {
      setDecks([]);
      return;
    }
    try {
      const res = await getDecksForUser(userId);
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

  // Fetch a randomized 20-card deck from the server and show it
  const fetchRandomDeckFromApi = async () => {
    try {
      const res = await fetchRandomDeck();
      if (res && res.isSuccess) {
        // The API returns a Deck object (RestClientResult<Deck>)
        setSelectedDeck(res.data as Deck);
        // Refresh the list of decks in case the server persists this deck
        loadDecks();
        navigate('/deck');
      } else {
        console.error('fetchRandomDeck failed', res);
      }
    } catch (err) {
      console.error('Error fetching random deck', err);
    }
  };

  // Create random deck and show it (connected to UI)
  // Keep previous single-card Scryfall test behavior here.
  const handleGetRandomDeck = async () => {
    // TODO: This is the temporary test path that fetches one Scryfall card
    // and displays it as a test deck locally. Replace with production
    // behavior when ready.
    try {
      const cardId = "bd8fa327-dd41-4737-8f19-2cf5eb1f7cdd"; // example Scryfall id
      const res = await fetchCard(cardId);
      if (res && res.isSuccess) {
        const card = res.data as any;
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

    // After a deck is saved, refresh list and select the saved deck
    const handleDeckSaved = (deck?: Deck) => {
      loadDecks();
      if (deck) {
        setSelectedDeck(deck);
        navigate('/deck');
      } else {
        navigate('/');
      }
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
        <Button variant="contained" startIcon={<CasinoIcon />} onClick={fetchRandomDeckFromApi}>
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
        <DeckPage deck={selectedDeck} onDeckDeleted={handleDeckDeleted} onBack={handleBack} onDeckSaved={handleDeckSaved} />
      ) : null} />
    </Routes>
  );
}

export default App;