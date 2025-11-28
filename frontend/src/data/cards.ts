interface Card {
  id: string;
  name: string;
  type: string;
  description: string;
  // mana_cost example: "{1}{W}"; optional because some test/default cards may not have it
  mana_cost?: string | null;
  // colors are Scryfall color identity letters, e.g. ["W"]
  colors?: string[];
}

const DEFAULT_CARDS: Card[] = [
  { id: '1', name: 'Fire Dragon', type: 'Dragon', description: 'A mighty dragon that breathes fire', mana_cost: '{3}{R}', colors: ['R'] },
  { id: '2', name: 'Ice Wizard', type: 'Wizard', description: 'A wizard with powerful ice magic', mana_cost: '{2}{U}', colors: ['U'] },
  { id: '3', name: 'Forest Guardian', type: 'Nature', description: 'Protects the forest from harm', mana_cost: '{1}{G}', colors: ['G'] },
  { id: '4', name: 'Shadow Knight', type: 'Dark', description: 'A knight who fights in darkness', mana_cost: '{2}{B}', colors: ['B'] },
  { id: '5', name: 'Holy Priest', type: 'Light', description: 'Heals allies and dispels darkness', mana_cost: '{1}{W}', colors: ['W'] },
  { id: '6', name: 'Storm Elemental', type: 'Elemental', description: 'Controls the power of storms', mana_cost: '{4}{U}', colors: ['U'] },
];

export { DEFAULT_CARDS };
export type { Card };
