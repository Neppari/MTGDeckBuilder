import { apiRequest } from "./restClient";

// Get a card by Scryfall ID
export async function getCardById(scryfallId: string) {
	return await apiRequest(`http://localhost:8080/api/cards/${scryfallId}`, {
		method: "GET"
	});
}

// Get a random card
export async function getRandomCard() {
	return await apiRequest("http://localhost:8080/api/cards/random", {
		method: "GET"
	});
}

// Get a card by name
export async function getCardByName(name: string) {
	return await apiRequest("http://localhost:8080/api/cards/named?exact=" + name, {
		method: "GET",
	});
}