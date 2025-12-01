import type { CardDto } from './cards';

// Map a single Scryfall card object (from the test JSON) to our local Card type
export function mapScryfallCard(raw: any): CardDto {
  const id = raw.id ?? raw.oracle_id ?? String(Math.random()).slice(2);
  const name = raw.name ?? 'Unknown';
  const type = raw.type_line ?? raw.type ?? 'Unknown';
  const description = raw.oracle_text ?? '';

  const mana_cost = raw.mana_cost ?? null;
  const colors = Array.isArray(raw.colors) ? raw.colors : [];

  return { id, name, type, description, mana_cost, colors,
    scryfall_id: id, type_line: raw.type_line ?? '', oracle_text: raw.oracle_text ?? '', set_name: raw.set_name ?? '', rarity: raw.rarity ?? '', scryfall_uri: raw.scryfall_uri ?? '', prices: raw.prices, image_uris: raw.image_uris
   };
}

export function mapScryfallList(list: any[] = []): CardDto[] {
  return list.map(mapScryfallCard);
}
