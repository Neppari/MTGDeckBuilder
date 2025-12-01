import { Button, Snackbar, Alert, Box } from '@mui/material';
import AddIcon from '@mui/icons-material/Add';
import LayersOutlinedIcon from '@mui/icons-material/LayersOutlined';

import { useState, useEffect, useCallback } from 'react';
import { getCurrentUserDecks } from "../api/users";
import { fetchRandomDeck } from "../api/decks";
import { fetchCard } from "../api/cards";
import { DeckDto } from '../dto/DeckDto';
import { useNavigate } from 'react-router-dom';
import { useAuth0 } from '@auth0/auth0-react';
import { Front } from '../Components/Front';

export function Frontpage() {

  const [selectedDeck, setSelectedDeck] = useState<DeckDto | null>(null);
  const [decks, setDecks] = useState<DeckDto[]>([]);
  const [errorMsg, setErrorMsg] = useState<string | null>(null);
  const [showError, setShowError] = useState(false);
  const navigate = useNavigate();

  const { user, isAuthenticated, getAccessTokenSilently, logout } = useAuth0();

  // Load decks for the currently logged-in user using the users API.
  const loadDecks = useCallback(async () => {
    try {
      const token = await getAccessTokenSilently();
      const res = await getCurrentUserDecks(token);

      if (res && res.isSuccess && Array.isArray(res.data)) {
        setDecks(res.data);
      } else {
        setErrorMsg('Unexpected decks response shape');
        setShowError(true);
        setDecks([]);
      }
    } catch (err) {
      setErrorMsg('Failed to load decks');
      setShowError(true);
      setDecks([]);
    }
  }, [getAccessTokenSilently]);

  useEffect(() => {
    // Fetch decks once when the component mounts.
    loadDecks();
  }, [loadDecks]);

  // Fetch a randomized 20-card deck from the server and show it
  const fetchRandomDeckFromApi = async () => {
    try {
      const res = await fetchRandomDeck();
      if (res && res.isSuccess) {
        const deck = res.data as DeckDto;
        setSelectedDeck(deck);
        navigate('/deck', { state: { deck } });
        loadDecks();
      } else {
        setErrorMsg('Failed to fetch random deck');
        setShowError(true);
      }
    } catch (err) {
      setErrorMsg('Error fetching random deck');
      setShowError(true);
    }
  };

  function ShowDeckView(deck?: DeckDto) {
    setSelectedDeck(deck || null);
    navigate('/deck', { state: { deck } });
  }

  return (
    <div className="page" style={{
      display: 'flex',
      flexDirection: 'column',
      justifyContent: 'center',
      alignItems: 'center'
    }}>
      <Snackbar open={showError} autoHideDuration={6000} onClose={() => setShowError(false)}>
        <Alert severity="error" onClose={() => setShowError(false)}>{errorMsg}</Alert>
      </Snackbar>
      <>
        <Front />
        <h2>Welcome to the Deck manager, {user?.name}</h2>
        <Button variant='contained' onClick={() => logout()}>Logout</Button>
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

      <Box sx={{
        marginTop: 4,
        width: '100%',
        maxWidth: 800,
        borderRadius: 2,
        border: '1.5px solid #E0E0E0',
        bgcolor: '#FFFFFF',
        display: 'flex',
        flexDirection: 'column',
        padding: 3,
      }}>
        <h3>Your Decks</h3>
        {decks.length === 0 ? (
          <p className='num-cards'>No decks found.</p>
        ) : (
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(3, 1fr)', gap: '1rem' }}>
            {decks.map(deck => (
              <div key={deck.id} style={{ border: '1px solid #ccc', borderRadius: '8px', padding: '1rem', background: '#fff', cursor: 'pointer' }} onClick={() => ShowDeckView(deck)}>
                <h3>{deck.name}</h3>
                <p>{deck.cards.length} cards</p>
                <p>
                  Price: {
                    deck.cards && deck.cards.length > 0
                      ? deck.cards.reduce((sum, card) => sum + (card.prices?.usd ? parseFloat(card.prices.usd) : 0), 0).toFixed(2)
                      : '0.00'
                  } $
                </p>
              </div>
            ))}
          </div>
        )}
      </Box>

    </div>
  );
}