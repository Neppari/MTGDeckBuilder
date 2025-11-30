import React, { useState, useEffect } from 'react';

import { Button } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SaveIcon from '@mui/icons-material/Save';
import CasinoIcon from '@mui/icons-material/Casino';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';

import Chart from '../Components/Charts/Charts';
import DeckCard from '../Components/Card';

import type { DeckDto } from '../dto/DeckDto';
import { fetchCard } from '../api/cards';
import { deleteDeck, createDeck } from '../api/decks';

import { useAuth0 } from '@auth0/auth0-react';
import { useNavigate } from 'react-router-dom';

const DeckPage: React.FC = () => {
  const [deck, setDeck] = useState<DeckDto>();
  const navigate = useNavigate();

  const { user, isAuthenticated } = useAuth0();

  const handleDelete = async () => {
    const res = await deleteDeck(deck!.id!);
    if (res && res.isSuccess) {
      navigate('/');
    }
  };

  const handleSave = async () => {
    try {
      // Use createDeck API to persist the current local deck
      const res = await createDeck(deck!);
      if (res && res.isSuccess) {
        // Notify parent and optionally pass the created deck
        setDeck(res.data as DeckDto);
      } else {
        console.error('Failed to save deck', res);
      }
    } catch (err) {
      console.error('Error saving deck', err);
    }
  };

  // TODO eti random kortti scryfallista ja lisää se näkymään
  const handleAddRandomCard = async () => {
    // For now request a single random card from the backend by using the "random" id.
    // Backend should route GET /api/cards/random to return a card object.
    const res = await fetchCard('random');
    if (res && res.isSuccess) {
      const card = res.data as any; // typed as unknown from api client
      // setLocalDeck(prev => ({ ...prev, cards: [...prev.cards, card] }));
    } else {
      console.error('Failed to fetch random card', res);
    }
  };

  return (
    <div className="page">
      <div style={{ width: '100%', maxWidth: 1200 }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <div style={{ display: 'flex', gap: 8 }}>
            <Button variant="outlined" startIcon={<ArrowBackIcon />} onClick={() => navigate('/')}>
              Back
            </Button>
            <Button variant="contained" startIcon={<CasinoIcon />} onClick={handleAddRandomCard}>
              Add random card
            </Button>
            <Button variant="contained" color="primary" startIcon={<SaveIcon />} onClick={handleSave}>
              Save deck
            </Button>
            <Button variant="contained" color="error" disabled={deck?.id === null} startIcon={<DeleteIcon />} onClick={handleDelete}>
              Delete deck
            </Button>
          </div>
        </div>
                {/* Deck analytics / charts */}
        <div style={{ marginTop: 32 }}>
          <h3>Deck analytics</h3>
          <Chart />
        </div>


        <h3 style={{ marginTop: 16 }}>Cards</h3>
        <div className='cards-grid' style={{ marginTop: 8 }}>
          {deck?.cards.map((card) => (
            <DeckCard key={card.id} card={card} />
          ))}
        </div>


      </div>
    </div>
  );
};

export default DeckPage;
