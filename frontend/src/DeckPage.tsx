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
  const manaColorMap: Record<string, string> = {
    W: '#FFFFFF',
    U: '#3b54e2',
    B: '#000000',
    R: '#d32626',
    G: '#00a000',
    C: '#bfbfbf',
  };

  function renderManaCost(manaCost?: string | null) {
    if (!manaCost) return null;
    // extract tokens like {1} {W} {U}
    const tokens = Array.from(manaCost.matchAll(/\{([^}]+)\}/g)).map(m => m[1]);
    return (
      <span style={{ display: 'inline-flex', gap: 6, alignItems: 'center' }}>
        {tokens.map((t, i) => {
          const upper = String(t).toUpperCase();
          const colorKey = upper.length === 1 && manaColorMap[upper] ? upper : null;
          const bg = colorKey ? manaColorMap[colorKey] : '#e0e0e0';
          const isWhite = colorKey === 'W';
          return (
            <span key={i} style={{ display: 'inline-flex', alignItems: 'center', gap: 6 }}>
              <span style={{
                width: 18,
                height: 18,
                borderRadius: 10,
                background: bg,
                border: isWhite ? '1px solid #ccc' : 'none',
                boxSizing: 'border-box'
              }} aria-hidden></span>
              <small style={{ color: '#444' }}>{t}</small>
            </span>
          );
        })}
      </span>
    );
  }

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
              <p><strong>Mana cost:</strong> {renderManaCost(card.mana_cost)}</p>
              {card.colors && card.colors.length > 0 && (
                <p><strong>Colors:</strong> {card.colors.map((c) => (
                  <span key={c} style={{ display: 'inline-flex', alignItems: 'center', gap: 6, marginRight: 8 }}>
                    <span style={{
                      width: 14,
                      height: 14,
                      borderRadius: 8,
                      background: manaColorMap[c] ?? '#e0e0e0',
                      border: c === 'W' ? '1px solid #ccc' : 'none'
                    }} aria-hidden></span>
                    <small style={{ color: '#444' }}>{c}</small>
                  </span>
                ))}</p>
              )}
              <p className='description'>{card.description}</p>
            </div>
          ))}
        </div>


      </div>
    </div>
  );
};

export default DeckPage;
