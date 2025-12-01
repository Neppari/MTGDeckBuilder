import { DeckDto } from "../dto/DeckDto"
import { CardDto } from "../dto/CardDto"
import { MtgjsonPriceSummary } from "../dto/MtgjsonPriceSummary";

const resellerKeys: (keyof MtgjsonPriceSummary | 'scryfall')[] = [
    "paperTcgplayer",
    "paperCardmarket",
    "paperCardkingdom",
    "mtgoCardhoarder",
    "scryfall"
];

interface RaritySummary {
    label: string;
    sums: { [reseller: string]: number };
    counts: { [reseller: string]: number };
}


type RarityOrder = "common" | "uncommon" | "rare" | "special" | "mythic" | "bonus";

const RARITY_ORDER: RarityOrder[] = ["common", "uncommon", "rare", "special", "mythic", "bonus"];


const rarityData: RaritySummary[] = [];


export function calculateRaritySums(cards: CardDto[]): RaritySummary[] {
    const rarityData: RaritySummary[] = [];

    cards.forEach(card => {
        const rarityLabel = card.rarity.toLowerCase();
        let existing = rarityData.find(r => r.label === rarityLabel);

        if (!existing) {
            // Alustetaan uusi rarity-objekti
            const sums: { [key: string]: number } = {};
            const counts: { [key: string]: number } = {};

            resellerKeys.forEach(key => {
                if (key === 'scryfall') {
                    sums[key] = Number(card.prices?.eur) || 0;
                    counts[key] = card.prices?.eur ? 1 : 0;
                } else {
                    const value = card.mtgjson_prices?.[key];
                    sums[key] = Number(value) || 0;
                    counts[key] = value ? 1 : 0;
                }
            });

            rarityData.push({ label: rarityLabel, sums, counts });
        } else {
            // Päivitetään olemassa oleva rarity
            resellerKeys.forEach(key => {
                if (key === 'scryfall') {
                    if (card.prices?.eur) {
                        existing!.sums[key] += Number(card.prices.eur);
                        existing!.counts[key] += 1;
                    }
                } else {
                    const value = card.mtgjson_prices?.[key];
                    if (value) {
                        existing!.sums[key] += Number(value);
                        existing!.counts[key] += 1;
                    }
                }
            });
        }
    });

    return rarityData;
}



export function convertRaritySumsToArrays(raritySums: RaritySummary[]) {
    const result: { [reseller: string]: number[] } = {};

    resellerKeys.forEach(key => {
        result[key] = [];

        RARITY_ORDER.forEach(rarity => {
            const rarityData = raritySums.find(r => r.label === rarity);

            if (!rarityData) {
                result[key].push(0); // rarityä ei ole dekissä
                return;
            }

            const sum = rarityData.sums[key] || 0;
            const count = rarityData.counts[key] || 0;

            const avg = count > 0 ? sum / count : 0;

            result[key].push(avg);
        });
    });

    return result;
}


const PRIMARY_TYPES = [
    "Artifact",
    "Battle",
    "Conspiracy",
    "Creature",
    "Dungeon",
    "Enchantment",
    "Instant",
    "Kindred",
    "Land",
    "Phenomenon",
    "Plane",
    "Planeswalker",
    "Scheme",
    "Sorcery",
    "Vanguard",
];

const typeData: TypeData[] = [];
interface TypeData {
    label: string;
    sums: { [key: string]: number };
    counts: { [key: string]: number };
}


export function updateLineChartDataTypes(cards: CardDto[], newAvgScryfallPrice: number[], newAvgCardboarderPrice: number[], newAvgpaperCardkingdomPrice: number[], newAvgPaperCardMarketPrice: number[], newAvgTcgplayerPrice: number[]) {

    cards.forEach(card => {
        // PÄIVITETÄÄN LINE CHART TYPE HINNOILLA
        const primary = PRIMARY_TYPES.find(t => card.type_line.includes(t));

        if (primary) {
            let existing = typeData.find(t => t.label === primary);

            if (!existing) {
                const sums: { [key: string]: number } = {};
                const counts: { [key: string]: number } = {};

                resellerKeys.forEach(key => {
                    if (key === 'scryfall') {
                        sums[key] = Number(card.prices?.eur) || 0;
                        counts[key] = card.prices?.eur ? 1 : 0;
                    } else {
                        sums[key] = Number(card.mtgjson_prices?.[key]) || 0;  // PÄIVITETÄÄN LINE CHART TYPE HINNOILLA
                        counts[key] = card.mtgjson_prices?.[key] ? 1 : 0;
                    }
                });

                typeData.push({ label: primary, sums, counts });
            } else {
                // Päivitetään olemassaoleva
                resellerKeys.forEach(key => {
                    if (key === 'scryfall') {
                        if (card.prices?.eur) {
                            existing!.sums[key] += Number(card.prices.eur);
                            existing!.counts[key] += 1;
                        }
                    } else {
                        if (card.mtgjson_prices?.[key]) {
                            existing!.sums[key] += Number(card.mtgjson_prices[key]);
                            existing!.counts[key] += 1;
                        }
                    }
                });
            }
        }

        newAvgScryfallPrice.push(parseFloat(card.prices?.eur ?? "0"));
        newAvgCardboarderPrice.push(Number(card.mtgjson_prices?.mtgoCardhoarder ?? 0));
        newAvgpaperCardkingdomPrice.push(Number(card.mtgjson_prices?.paperCardkingdom ?? 0));
        newAvgPaperCardMarketPrice.push(Number(card.mtgjson_prices?.paperCardmarket ?? 0));
        newAvgTcgplayerPrice.push(Number(card.mtgjson_prices?.paperTcgplayer ?? 0));

    });

    return typeData
}

