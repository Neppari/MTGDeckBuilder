interface Card {
  id: string;
  name: string;
  type: string;
  description: string;
  power: number;
}

const DEFAULT_CARDS: Card[] = [
  { id: '1', name: 'Fire Dragon', type: 'Dragon', description: 'A mighty dragon that breathes fire', power: 8 },
  { id: '2', name: 'Ice Wizard', type: 'Wizard', description: 'A wizard with powerful ice magic', power: 7 },
  { id: '3', name: 'Forest Guardian', type: 'Nature', description: 'Protects the forest from harm', power: 6 },
  { id: '4', name: 'Shadow Knight', type: 'Dark', description: 'A knight who fights in darkness', power: 7 },
  { id: '5', name: 'Holy Priest', type: 'Light', description: 'Heals allies and dispels darkness', power: 5 },
  { id: '6', name: 'Storm Elemental', type: 'Elemental', description: 'Controls the power of storms', power: 8 },
];

export { DEFAULT_CARDS };
export type { Card };
