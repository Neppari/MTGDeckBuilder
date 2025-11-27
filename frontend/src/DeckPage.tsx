import React, { useState, useEffect } from 'react';
import { Button } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import SaveIcon from '@mui/icons-material/Save';
import CasinoIcon from '@mui/icons-material/Casino';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';
import Chart from './Components/Charts/Charts';
import DeckCard from './Components/Card';

import type { Deck } from './api/decks';
import { fetchCard } from './api/cards';
import { deleteDeck, createDeck } from './api/decks';

interface DeckPageProps {
  deck: Deck;
  onDeckDeleted: () => void;
  onBack: () => void;
  onDeckSaved?: (deck?: Deck) => void;
}



const DeckPage: React.FC<DeckPageProps> = ({ deck, onDeckDeleted, onBack, onDeckSaved }) => {
  const [localDeck, setLocalDeck] = useState<Deck>(deck);

  useEffect(() => {
    setLocalDeck(deck);
  }, [deck]);

  const handleDelete = async () => {
    const res = await deleteDeck(deck.id);
    if (res && res.isSuccess) {
      onDeckDeleted();
    }
  };

  const handleSave = async () => {
    try {
      // Use createDeck API to persist the current local deck
      const payload: Partial<Deck> = {
        name: localDeck.name,
        cards: localDeck.cards,
        createdAt: localDeck.createdAt,
      };
      const res = await createDeck(payload);
      if (res && res.isSuccess) {
        // Notify parent and optionally pass the created deck
        if (typeof (onDeckSaved) === 'function') onDeckSaved(res.data as Deck);
      } else {
        console.error('Failed to save deck', res);
      }
    } catch (err) {
      console.error('Error saving deck', err);
    }
  };

  //TODO eti random kortti scryfallista ja lisää se näkymään
  const handleAddRandomCard = async () => {
    // For now request a single random card from the backend by using the "random" id.
    // Backend should route GET /api/cards/random to return a card object.
    const res = await fetchCard('random');
    if (res && res.isSuccess) {
      const card = res.data as any; // typed as unknown from api client
      setLocalDeck(prev => ({ ...prev, cards: [...prev.cards, card] }));
    } else {
      console.error('Failed to fetch random card', res);
    }
  };

  return (
    <div className="page">
      <div style={{ width: '100%', maxWidth: 1200 }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <h2>Your Random Deck</h2>
          <div style={{ display: 'flex', gap: 8 }}>
            <Button variant="outlined" startIcon={<ArrowBackIcon />} onClick={onBack}>
              Back
            </Button>
            <Button variant="contained" startIcon={<CasinoIcon />} onClick={handleAddRandomCard}>
              Add random card
            </Button>
            <Button variant="contained" color="primary" startIcon={<SaveIcon />} onClick={handleSave}>
              Save deck
            </Button>
            <Button variant="contained" color="error" startIcon={<DeleteIcon />} onClick={handleDelete}>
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
          {localDeck.cards.map((card) => (
            <DeckCard key={card.id} card={card} />
          ))}
        </div>


      </div>
    </div>
  );
};

export default DeckPage;
