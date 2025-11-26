import { CardPrices } from "./CardPrices";
import { CardImageUris } from "./CardImageUris";
import { MtgjsonPriceSummary } from "./MtgjsonPriceSummary";

export interface CardDto {
  id?: string;
  scryfallId: string;
  name: string;
  manaCost: string;
  typeLine: string;
  oracleText: string;
  setName: string;
  rarity: string;
  scryfallUri: string;
  prices: CardPrices;
  imageUris: CardImageUris;
  mtgjsonPrices?: MtgjsonPriceSummary;
}