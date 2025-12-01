import React, { useState, useEffect } from 'react';

import { Box, Button, MenuItem, Select, Snackbar, Alert, Input, FormControl, FormHelperText, SelectChangeEvent } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SaveIcon from '@mui/icons-material/Save';
import CasinoIcon from '@mui/icons-material/Casino';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';

import Chart from '../Components/Charts/Charts';
import DeckCard from '../Components/Card';
import AddNewCardModal from '../Components/AddNewCardModal/AddNewCardModal';

import type { DeckDto } from '../dto/DeckDto';
import { fetchCard } from '../api/cards';
import { deleteDeck, createDeck, updateDeck, getDeckById } from '../api/decks';

import { useAuth0 } from '@auth0/auth0-react';
import { useNavigate, useSearchParams, useLocation } from 'react-router-dom';

import './DeckPage.css';

enum SortMethod {
    PRICE,
    COLOR,
    TYPE,
    RARITY
}

const DeckPage: React.FC = () => {
  const [currentSortMethod, setCurrentSortMethod] = React.useState<string>(SortMethod.PRICE.toString());
  const [deck, setDeck] = useState<DeckDto>();
  const [nameError, setNameError] = useState(false);
  const [errorMsg, setErrorMsg] = useState<string | null>(null);
  const [showError, setShowError] = useState(false);
  const [showAddCardModal, setShowAddCardModal] = useState(false);

  const navigate = useNavigate();
  const { user, isAuthenticated, getAccessTokenSilently } = useAuth0();
  const [searchParams] = useSearchParams();
  const location = useLocation();

  useEffect(() => {
    // If deck is passed via navigation state, use it
    const deckFromState = location.state?.deck;
    if (deckFromState) {
      setDeck({ ...deckFromState }); // Ensure a new object reference for React state
      return;
    }
    // Otherwise, check for deck-id param
    const deckId = searchParams.get('deck-id');
    if (deckId) {
      fetchDeckById(deckId).then(setDeck);
    } else {
      setDeck({
        name: '',
        cards: [],
        createdAt: new Date().toISOString(),
      });
    }
  }, [location.key, searchParams]);

    // Fetch a deck by id from the backend
  async function fetchDeckById(deckId: string): Promise<DeckDto | undefined> {
    try {
      const token = await getAccessTokenSilently();
      const res = await getDeckById(deckId, token);
      if (res && res.isSuccess && res.data) {
        return res.data as DeckDto;
      } else {
        setErrorMsg('Failed to fetch deck');
        setShowError(true);
        return undefined;
      }
    } catch (err) {
      setErrorMsg('Error fetching deck');
      setShowError(true);
      return undefined;
    }
  }

  function gridSortMethodChanged(event: SelectChangeEvent) {
    const value = event.target.value;
    setCurrentSortMethod(value);
  }

  const handleDelete = async () => {
    if (!deck?.id) {
      navigate('/');
      return;
    }
    try {
      const token = await getAccessTokenSilently();
      const res = await deleteDeck(deck!.id!, token);
      if (res && res.isSuccess) {
        navigate('/');
      } else {
        setErrorMsg('Failed to delete deck');
        setShowError(true);
      }
    } catch (err) {
      setErrorMsg('Error deleting deck');
      setShowError(true);
    }
  };

  const handleSave = async () => {
    if (!deck?.name || deck.name.trim() === '') {
      setNameError(true);
      return;
    }
    setNameError(false);
    try {
      const token = await getAccessTokenSilently();
      let res;
      if (deck?.id) {
        res = await updateDeck(deck, token);
      } else {
        res = await createDeck(deck!, token);
      }
      if (res && res.isSuccess) {
        setDeck(res.data as DeckDto);
      } else {
        setErrorMsg('Failed to save deck');
        setShowError(true);
      }
    } catch (err) {
      setErrorMsg('Error saving deck');
      setShowError(true);
    }
  };

  const handleAddRandomCard = async () => {
    // For now request a single random card from the backend by using the "random" id.
    // Backend should route GET /api/cards/random to return a card object.
    try {
      const res = await fetchCard('random');
      if (res && res.isSuccess) {
        const card = res.data as any; // typed as unknown from api client
        setDeck(prev => prev ? { ...prev, cards: [...prev.cards, card] } : prev);
      } else {
        setErrorMsg('Failed to fetch random card');
        setShowError(true);
      }
    } catch (err) {
      setErrorMsg('Error fetching random card');
      setShowError(true);
    }
  };

  function AddCard(){
    setShowAddCardModal(true);
  }

  return (
    <div className="page">
      <Snackbar open={showError} autoHideDuration={6000} onClose={() => setShowError(false)}>
        <Alert severity="error" onClose={() => setShowError(false)}>{errorMsg}</Alert>
      </Snackbar>
      <div>
        <div className="deck-header">
          <div style={{ display: 'flex', gap: 8 }}>
            <Button startIcon={<ArrowBackIcon />} onClick={() => navigate('/')}>
              Back
            </Button>

            <div>
              <FormControl error={(!deck?.name || deck.name.trim() === '')} variant="standard">
                <Input
                  value={deck?.name ?? ''}
                  onChange={e => {
                    const value = e.target.value;
                    setDeck(prev => prev ? { ...prev, name: value } : prev);
                    if (nameError && value.trim() !== '') {
                      setNameError(false);
                    }
                  }}
                  placeholder={(!deck?.name || deck.name.trim() === '') ? "Name is required" : "Deck name"}
                  aria-label="Deck name"
                />
                {(!deck?.name || deck.name.trim() === '') && <FormHelperText>Name is required</FormHelperText>}
              </FormControl>
              <p>
                Deck price: {
                  deck?.cards && deck.cards.length > 0
                    ? deck.cards.reduce((sum, card) => sum + (card.prices?.usd ? parseFloat(card.prices.usd) : 0), 0).toFixed(2)
                    : '0.00'
                } $
              </p>
            </div>
          </div>

          <div style={{ display: 'flex', gap: 8 }}>
            <Button variant="contained" color="primary" startIcon={<SaveIcon />} onClick={handleSave}>
              Save deck
            </Button>
            <Button variant="contained" color="error" startIcon={<DeleteIcon />} onClick={handleDelete}>
              Delete deck
            </Button>
          </div>
        </div>
        
          <Chart deck={deck!} />

          <div className='cards'>
          <Box sx={{
              borderRadius: 2,
              border: '1.5px solid #E0E0E0',
              bgcolor: '#FFFFFF',
              display: 'flex',
              flexDirection: 'column',
              padding: 3,
          }}>
              <div className='header'>
                <div className='header-left'>
                  <p>All cards</p>
                  <p className='num-cards'>{deck?.cards.length} cards in this deck</p>
                </div>

                <div className='header-right'>
                  <Button variant="contained" onClick={AddCard}>Add Card</Button>
                  <Button variant="contained" startIcon={<CasinoIcon />} onClick={handleAddRandomCard}>Add random card</Button>
                  
                  <Select
                    value={currentSortMethod}
                    onChange={gridSortMethodChanged}
                  >
                    <MenuItem value={SortMethod.PRICE.toString()}>Price</MenuItem>
                    <MenuItem value={SortMethod.COLOR.toString()}>Color</MenuItem>
                    <MenuItem value={SortMethod.TYPE.toString()}>Type</MenuItem>
                    <MenuItem value={SortMethod.RARITY.toString()}>Rarity</MenuItem>
                  </Select>
                </div>
              </div>

              {!deck || deck.cards.length === 0 ? (
                  <div className='no-cards'>
                      <p className='num-cards'>Your deck is empty.</p>
                      <p className='num-cards'>Start adding cards to build your deck.</p>
                  </div>
              ) : (
                  <div style={{ display: 'grid', gridTemplateColumns: 'repeat(3, 1fr)', gap: '1rem' }}>
                    {(() => {
                      let sortedCards = [...deck.cards];
                      switch (Number(currentSortMethod)) {
                        case SortMethod.PRICE:
                          sortedCards.sort((a, b) => {
                            const priceA = a.prices?.usd ? parseFloat(a.prices.usd) : 0;
                            const priceB = b.prices?.usd ? parseFloat(b.prices.usd) : 0;
                            return priceB - priceA;
                          });
                          break;
                        case SortMethod.COLOR:
                          sortedCards.sort((a, b) => {
                            const colorA = a.colors?.[0] || '';
                            const colorB = b.colors?.[0] || '';
                            return colorA.localeCompare(colorB);
                          });
                          break;
                        case SortMethod.TYPE:
                          sortedCards.sort((a, b) => (a.type || '').localeCompare(b.type || ''));
                          break;
                        case SortMethod.RARITY:
                          sortedCards.sort((a, b) => (a.rarity || '').localeCompare(b.rarity || ''));
                          break;
                        default:
                          break;
                      }
                      return sortedCards.map((card, idx) => (
                        <DeckCard
                          key={card.id ?? idx}
                          card={card}
                          onDelete={() => {
                            setDeck(prev => prev ? { ...prev, cards: prev.cards.filter((_, i) => i !== idx) } : prev);
                          }}
                          showPrice={true}
                        />
                      ));
                    })()}
                  </div>
              )}

          </Box>
        {showAddCardModal && (
          <AddNewCardModal
            open={showAddCardModal}
            onClose={() => setShowAddCardModal(false)}
            onAddCard={(card) => {
              setDeck(prev => prev ? { ...prev, cards: [...prev.cards, card] } : prev);
              setShowAddCardModal(false);
            }}
          />
        )}
        </div>

      </div>
    </div>
  );
};

export default DeckPage;
