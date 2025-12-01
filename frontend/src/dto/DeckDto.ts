import { CardDto } from "./CardDto";

export interface DeckDto {
  id?: string;
  name: string;
  cards: CardDto[];
  ownerId?: string;
  createdAt: string;
  // price: number;
}