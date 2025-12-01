import React, { useState, useEffect } from 'react';

import { Box, Button, MenuItem, Select } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SaveIcon from '@mui/icons-material/Save';
import CasinoIcon from '@mui/icons-material/Casino';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';

import Chart from '../Components/Charts/Charts';
import DeckCard from '../Components/Card';
import AddNewCardModal from '../Components/AddNewCardModal/AddNewCardModal';

import type { DeckDto } from '../dto/DeckDto';
import { fetchCard } from '../api/cards';
import { deleteDeck, createDeck } from '../api/decks';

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
  const [currentSortMethod, setCurrentSortMethod] = React.useState<SortMethod>(SortMethod.PRICE);
  const [deck, setDeck] = useState<DeckDto>();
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
      console.log('DeckPage loaded with deck-id:', deckId);
      // Here you would fetch the deck by id
      // fetchDeck(deckId).then(setDeck);
    } else {
      setDeck({
        name: '',
        cards: [],
        createdAt: new Date().toISOString(),
      });
    }
  }, [location.key, searchParams]);

  function gridSortMethodChanged(event: React.ChangeEvent<{ name?: string; value: unknown }>) {
    const value = event.target.value as SortMethod;
    setCurrentSortMethod(value);
    console.log("Grid sort method changed to: ", value);
  }

  const handleDelete = async () => {
    if (!deck?.id)
      navigate('/');

    try {
      const token = await getAccessTokenSilently();
      const res = await deleteDeck(deck!.id!, token);
      if (res && res.isSuccess) {
        navigate('/');
      } else {
        console.error('Failed to delete deck', res);
      }
    } catch (err) {
      console.error('Error deleting deck', err);
    }
  };

  const handleSave = async () => {
    try {
      const token = await getAccessTokenSilently();
      const res = await createDeck(deck!, token);
      if (res && res.isSuccess) {
        setDeck(res.data as DeckDto);
      } else {
        console.error('Failed to save deck', res);
      }
    } catch (err) {
      console.error('Error saving deck', err);
    }
  };

  const handleAddRandomCard = async () => {
    // For now request a single random card from the backend by using the "random" id.
    // Backend should route GET /api/cards/random to return a card object.
    const res = await fetchCard('random');
    if (res && res.isSuccess) {
      const card = res.data as any; // typed as unknown from api client
      setDeck(prev => prev ? { ...prev, cards: [...prev.cards, card] } : prev);
    } else {
      console.error('Failed to fetch random card', res);
    }
  };

  function AddCard(){
    setShowAddCardModal(true);
  }

  return (
    <div className="page">
      <div>
        <div className="deck-header">
          <div style={{ display: 'flex', gap: 8 }}>
            <Button startIcon={<ArrowBackIcon />} onClick={() => navigate('/')}>
              Back
            </Button>

            <div>
              <p>{deck?.name}</p>
              <p>Deck stats</p>
            </div>
          </div>

          <div style={{ display: 'flex', gap: 8 }}>
            <Button variant="contained" color="primary" startIcon={<SaveIcon />} onClick={handleSave}>
              Save deck
            </Button>
            <Button variant="contained" color="error" disabled={deck?.id === null} startIcon={<DeleteIcon />} onClick={handleDelete}>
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
                    //onChange={gridSortMethodChanged}
                  >
                    <MenuItem value={SortMethod.PRICE}>Price</MenuItem>
                    <MenuItem value={SortMethod.COLOR}>Color</MenuItem>
                    <MenuItem value={SortMethod.TYPE}>Type</MenuItem>
                    <MenuItem value={SortMethod.RARITY}>Rarity</MenuItem>
                  </Select>
                </div>
              </div>

              {!deck || deck.cards.length === 0 ? (
                  <div className='no-cards'>
                      <p className='num-cards'>Your deck is empty.</p>
                      <p className='num-cards'>Start adding cards to build your deck.</p>
                  </div>
              ) : (
                  <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(220px, 1fr))', gap: '1rem' }}>
                      {deck.cards.map((card) => (
                          <DeckCard key={card.id} card={card} />
                      ))}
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
