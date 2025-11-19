import React from 'react';
import { Button } from '@mui/material';
import DeleteIcon from '@mui/icons-material/Delete';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';
import type { Card } from './data/cards';
import Chart from './Components/Charts/Charts';

interface DeckPageProps {
  cards: Card[];
  onBack: () => void;
  onDelete: () => void;
}

const DeckPage: React.FC<DeckPageProps> = ({ cards, onBack, onDelete }) => {
  return (
    <div className="page">
      <div style={{ width: '100%', maxWidth: 1200 }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <h2>Your Random Deck</h2>
          <div style={{ display: 'flex', gap: 8 }}>
            <Button variant="outlined" startIcon={<ArrowBackIcon />} onClick={onBack}>
              Back
            </Button>
            <Button variant="contained" color="error" startIcon={<DeleteIcon />} onClick={onDelete}>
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
          {cards.map((card) => (
            <div key={card.id} className='card'>
              <h4>{card.name}</h4>
              <p><strong>Type:</strong> {card.type}</p>
              <p><strong>Power:</strong> {card.power}</p>
              <p className='description'>{card.description}</p>
            </div>
          ))}
        </div>


      </div>
    </div>
  );
};

export default DeckPage;
