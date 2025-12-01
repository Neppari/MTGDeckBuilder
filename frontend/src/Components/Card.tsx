import React from 'react';
import type { CardDto } from '../data/cards';

interface DeckCardProps {
  card: CardDto;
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

export default function DeckCard({ card }: DeckCardProps) {
  return (
    <div className="card">
      <h4>{card.name}</h4>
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
    </div>
  );
}
