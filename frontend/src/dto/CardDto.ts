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
<<<<<<< HEAD
  prices: CardPrices;
  image_uris: CardImageUris;
  mtgjsonPrices?: MtgjsonPriceSummary;
}
=======
  prices?: CardPrices;
  //prices: CardPrices;
  image_uris?: CardImageUris;
  //image_uris: CardImageUris;
  mtgjson_prices?: MtgjsonPriceSummary;
  
  // Temp from combining data sources
  type: string;
  description: string;
  // mana_cost example: "{1}{W}"; optional because some test/default cards may not have it
  // colors are Scryfall color identity letters, e.g. ["W"]
  colors?: string[];
}
>>>>>>> origin/main
