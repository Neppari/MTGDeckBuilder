import './Card.css';
import DeleteIcon from '@mui/icons-material/Delete';
import type { CardDto } from '../dto/CardDto';
import { Button } from '@mui/material';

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
    <span className="mana-cost">
      {tokens.map((t, i) => {
        const upper = String(t).toUpperCase();
        const colorKey = upper.length === 1 && manaColorMap[upper] ? upper : null;
        const bg = colorKey ? manaColorMap[colorKey] : '#e0e0e0';
        const isWhite = colorKey === 'W';
        return (
          <span key={i} className="mana-token">
            <span
              className="mana-circle"
              style={{ background: bg, border: isWhite ? '1px solid #ccc' : 'none' }}
              aria-hidden
            ></span>
            <small className="mana-small">{t}</small>
          </span>
        );
      })}
    </span>
  );
}

function DeckCard({ card, onDelete, showPrice }: DeckCardProps) {
  return (
    <div className="card">
      {card.image_uris?.normal && (
        <img src={card.image_uris.normal} alt={card.name} />
      )}
      <h4>{card.name}</h4>
      {showPrice && (
        <div className="price">
          <span>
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
            <span key={c} className="color-token">
              <span
                className="color-circle"
                style={{ background: manaColorMap[c] ?? '#e0e0e0', border: c === 'W' ? '1px solid #ccc' : 'none' }}
                aria-hidden
              ></span>
              <small className="mana-small">{c}</small>
            </span>
          ))}
        </p>
      )}
      <p className="description">{card.description}</p>
      {typeof onDelete === 'function' && (
        <Button className="delete-btn" onClick={onDelete} title="Remove card">
          <DeleteIcon fontSize="small" />
        </Button>
      )}
    </div>
  );
}

export default DeckCard;
