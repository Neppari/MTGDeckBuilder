import { CardPrices } from "./CardPrices";
import { CardImageUris } from "./CardImageUris";
import { MtgjsonPriceSummary } from "./MtgjsonPriceSummary";

export interface CardDto {
  id?: string;
  scryfall_id: string;
  name: string;
  mana_cost: string;
  type_line: string;
  oracle_text: string;
  set_name: string;
  rarity: string;
  scryfall_uri: string;
  prices: CardPrices;
  image_uris: CardImageUris;
  mtgjson_prices?: MtgjsonPriceSummary;
}
