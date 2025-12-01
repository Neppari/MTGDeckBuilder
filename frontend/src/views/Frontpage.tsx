import { Button } from '@mui/material';
import AddIcon from '@mui/icons-material/Add';
import LayersOutlinedIcon from '@mui/icons-material/LayersOutlined';

import { useState, useEffect, useCallback } from 'react';
import { getUserDecks } from "../api/users";
import { fetchRandomDeck } from "../api/decks";
import { fetchCard } from "../api/cards";
import { DeckDto } from '../dto/DeckDto';
import { useNavigate } from 'react-router-dom';
import { useAuth0 } from '@auth0/auth0-react';

export function Frontpage() {

  const [selectedDeck, setSelectedDeck] = useState<DeckDto | null>(null);
  const [decks, setDecks] = useState<DeckDto[]>([]);
  const navigate = useNavigate();

  const { user, isAuthenticated } = useAuth0();

  useEffect(() => {
    async function fetchDecks() {
      if (user?.sub) {
        try {
          const result = await getUserDecks(user.sub);
          setDecks(result.data ?? []);
          if (Array.isArray(result.data) == false) {
            setDecks([]);
          }
        } catch (error) {
          setDecks([]);
        }
      }
    }
    fetchDecks();
  }, [user?.sub]);

  // Load decks for a specific user id using the users API.
  const loadDecks = useCallback(async (userId?: string) => {
    if (!userId) {
      setDecks([]);
      return;
    }
    try {
      const res = await getUserDecks(userId);
      if (res && res.isSuccess) {
        setDecks(res.data as DeckDto[]);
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
    // if (isAuthenticated && user?.sub) {
    loadDecks();
    //}
  }, [loadDecks]); // [isAuthenticated, user?.sub, loadDecks]);

  // Fetch a randomized 20-card deck from the server and show it
  const fetchRandomDeckFromApi = async () => {
    try {
      const res = await fetchRandomDeck();
      if (res && res.isSuccess) {
        const deck = res.data as DeckDto;
        setSelectedDeck(deck);
        // Pass the deck object via navigation state
        navigate('/deck', { state: { deck } });
        // Optionally refresh the list of decks
        loadDecks();
      } else {
        console.error('fetchRandomDeck failed', res);
      }
    } catch (err) {
      console.error('Error fetching random deck', err);
    }
  };

  function ShowDeckView(deck?: DeckDto) {
    setSelectedDeck(deck || null);
    navigate('/deck');
  }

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
        const testDeck: DeckDto = {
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

  function LogoutUser() {

  }

  return (
    <div className="page" style={{
      display: 'flex',
      flexDirection: 'column',
      justifyContent: 'center',
      alignItems: 'center'
    }}>
      <>
        <h2>Welcome to the Deck manager, {user?.name}</h2>
        <Button variant='contained' onClick={() => LogoutUser()}>Logout</Button>
      </>

      <p>Get a random deck to edit or start from scratch with a new deck</p>

      <div className='button-group'>
        <Button variant="contained" startIcon={<LayersOutlinedIcon />} onClick={fetchRandomDeckFromApi}>
          Get random deck
        </Button>
        <Button variant="contained" startIcon={<AddIcon />} onClick={() => ShowDeckView()}>
          Create new deck
        </Button>
      </div>

      <div style={{ marginTop: 32, width: '100%', maxWidth: 800 }}>
        <h3>Your Decks</h3>
        {decks.length === 0 ? (
          <p className='num-cards'>No decks found.</p>
        ) : (
          <ul style={{ listStyle: 'none', padding: 0 }}>
            {decks.map(deck => (
              <li key={deck.id} style={{ marginBottom: 12 }}>
                <Button variant="outlined" onClick={() => ShowDeckView(deck)}>
                  {deck.name} ({deck.cards.length} cards)
                </Button>
              </li>
            ))}
          </ul>
        )}
      </div>

      <div className='decks'>
        {/* Responsive grid for decks */}
        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(220px, 1fr))', gap: '1rem' }}>
          {decks.map((deck) => (
            <div key={deck.id!}
              style={{ border: '1px solid #ccc', borderRadius: '8px', padding: '1rem', background: '#fff', cursor: 'pointer' }}
              onClick={() => ShowDeckView(deck)}>
              {/* Render deck content here. Replace with your Deck component if needed. */}
              <h3>{deck.name}</h3>
              <p>{deck.cards.length} cards</p>
            </div>
          ))}
        </div>
      </div>

    </div>
  );
}