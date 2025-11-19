import type { Card } from './cards';

// Map a single Scryfall card object (from the test JSON) to our local Card type
export function mapScryfallCard(raw: any): Card {
  const id = raw.id ?? raw.oracle_id ?? String(Math.random()).slice(2);
  const name = raw.name ?? 'Unknown';
  const type = raw.type_line ?? raw.type ?? 'Unknown';
  const description = raw.oracle_text ?? '';

  const mana_cost = raw.mana_cost ?? null;
  const colors = Array.isArray(raw.colors) ? raw.colors : [];

  return { id, name, type, description, mana_cost, colors };
}

export function mapScryfallList(list: any[] = []): Card[] {
  return list.map(mapScryfallCard);
}
