import { CardDto } from "./CardDto";

export interface DeckDto {
  id?: string;
  name: string;
  cards: CardDto[];
  ownerId?: string;
  // price: number;
}