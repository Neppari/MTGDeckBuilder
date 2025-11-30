import { CardDto } from "../dto/CardDto";

const DEFAULT_CARDS: CardDto[] = [
  { id: '1', scryfall_id: '', type_line: '', oracle_text: '', set_name: '', rarity: '', scryfall_uri: '', prices: undefined, image_uris: undefined, name: 'Fire Dragon', type: 'Dragon', description: 'A mighty dragon that breathes fire', mana_cost: '{3}{R}', colors: ['R'] },
  { id: '2', scryfall_id: '', type_line: '', oracle_text: '', set_name: '', rarity: '', scryfall_uri: '', prices: undefined, image_uris: undefined, name: 'Ice Wizard', type: 'Wizard', description: 'A wizard with powerful ice magic', mana_cost: '{2}{U}', colors: ['U'] },
  { id: '3', scryfall_id: '', type_line: '', oracle_text: '', set_name: '', rarity: '', scryfall_uri: '', prices: undefined, image_uris: undefined, name: 'Forest Guardian', type: 'Nature', description: 'Protects the forest from harm', mana_cost: '{1}{G}', colors: ['G'] },
  { id: '4', scryfall_id: '', type_line: '', oracle_text: '', set_name: '', rarity: '', scryfall_uri: '', prices: undefined, image_uris: undefined, name: 'Shadow Knight', type: 'Dark', description: 'A knight who fights in darkness', mana_cost: '{2}{B}', colors: ['B'] },
  { id: '5', scryfall_id: '', type_line: '', oracle_text: '', set_name: '', rarity: '', scryfall_uri: '', prices: undefined, image_uris: undefined, name: 'Holy Priest', type: 'Light', description: 'Heals allies and dispels darkness', mana_cost: '{1}{W}', colors: ['W'] },
  { id: '6', scryfall_id: '', type_line: '', oracle_text: '', set_name: '', rarity: '', scryfall_uri: '', prices: undefined, image_uris: undefined, name: 'Storm Elemental', type: 'Elemental', description: 'Controls the power of storms', mana_cost: '{4}{U}', colors: ['U'] },
];

export { DEFAULT_CARDS };
export type { CardDto };
