import { CardDto } from "./CardDto";

export interface DeckDto {
  id?: string;
  name: string;
  cards: CardDto[];
  // User ownership is handled on the server/BFF side via JWT-authenticated requests; no user id is required from the browser.
  createdAt: string;
  // price: number;
}