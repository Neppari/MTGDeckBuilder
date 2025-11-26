import { DeckDto } from "../dto/DeckDto";
import { apiRequest } from "./restClient";

// Create a new deck
export async function createDeck(deckData: any) {
	return await apiRequest<DeckDto>("http://localhost:8080/api/decks", {
		method: "POST",
		body: deckData
	});
}

// Update an existing deck
export async function updateDeck(deckId: string, deckData: any) {
	return await apiRequest<DeckDto>(`http://localhost:8080/api/decks/${deckId}`, {
		method: "PUT",
		body: deckData
	});
}

// Get a deck by ID
export async function getDeck(deckId: string) {
	return await apiRequest<DeckDto>(`http://localhost:8080/api/decks/${deckId}`, {
		method: "GET"
	});
}

// Delete a deck by ID
export async function deleteDeck(deckId: string) {
	return await apiRequest(`http://localhost:8080/api/decks/${deckId}`, {
		method: "DELETE"
	});
}

// Get a random deck
export async function getRandomDeck() {
	return await apiRequest<DeckDto>("http://localhost:8080/api/decks/random", {
		method: "GET"
	});
}

// Get all decks for a user
export async function getUserDecks(userId: string) {
	return await apiRequest<DeckDto[]>(`http://localhost:8080/api/users/${userId}/decks`, {
		method: "GET"
	});
}