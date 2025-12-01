import React from 'react';
import DeleteIcon from '@mui/icons-material/Delete';
import type { CardDto } from '../dto/CardDto';

interface DeckCardProps {
  card: CardDto;
  onDelete?: () => void;
  showPrice?: boolean;
}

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
            <span
              style={{
                width: 18,
                height: 18,
                borderRadius: 10,
                background: bg,
                border: isWhite ? '1px solid #ccc' : 'none',
                boxSizing: 'border-box',
              }}
              aria-hidden
            ></span>
            <small style={{ color: '#444' }}>{t}</small>
          </span>
        );
      })}
    </span>
  );
}

function DeckCard({ card, onDelete, showPrice }: DeckCardProps) {
  return (
    <div className="card" style={{ position: 'relative' }}>
      {card.image_uris?.normal && (
        <img src={card.image_uris.normal} alt={card.name} style={{ width: '100%', maxHeight: 180, objectFit: 'contain', borderRadius: 8, marginBottom: 8 }} />
      )}
      <h4>{card.name}</h4>
      {showPrice && (
        <div style={{ marginBottom: 8 }}>
          <span style={{ fontWeight: 500, color: '#1976d2' }}>
            Price: {card.prices?.usd ? parseFloat(card.prices.usd).toFixed(2) : '0.00'} $
          </span>
        </div>
      )}
      <p>
        <strong>Type:</strong> {card.type}
      </p>
      <p>
        <strong>Mana cost:</strong> {renderManaCost(card.mana_cost)}
      </p>
      {card.colors && card.colors.length > 0 && (
        <p>
          <strong>Colors:</strong>{' '}
          {card.colors.map(c => (
            <span key={c} style={{ display: 'inline-flex', alignItems: 'center', gap: 6, marginRight: 8 }}>
              <span
                style={{
                  width: 14,
                  height: 14,
                  borderRadius: 8,
                  background: manaColorMap[c] ?? '#e0e0e0',
                  border: c === 'W' ? '1px solid #ccc' : 'none',
                }}
                aria-hidden
              ></span>
              <small style={{ color: '#444' }}>{c}</small>
            </span>
          ))}
        </p>
      )}
      <p className="description">{card.description}</p>
      {typeof onDelete === 'function' && (
        <button
          style={{ position: 'absolute', top: 8, right: 8, background: '#fff', border: '1px solid #ccc', borderRadius: 4, cursor: 'pointer', padding: '2px 8px' }}
          onClick={onDelete}
          title="Remove card"
        >
          <DeleteIcon fontSize="small" />
        </button>
      )}
    </div>
  );
}

export default DeckCard;
