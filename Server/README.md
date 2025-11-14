# Client

This component works as a gateway between the client's React frontend and the Server. The project handles user state and authentication.

## Debugging

Make sure you have the JAVA SDK 25 installed.

In this directory, run the following command
```batch
gradlew.bat bootRun
```

## Magic card lookups

The server proxies Scryfall's card API to simplify client usage:

- `GET /api/cards/named?exact=Lightning%20Bolt` fetches a single card (including price data) by its exact name.
- `GET /api/cards/{scryfallId}` fetches a card by its Scryfall UUID.
- Deck operations (`/api/decks/**`) accept a list of cards containing either a `name` or `id`; the server resolves each entry through Scryfall before persisting.

Sample HTTP requests for local testing live in `http/cards.http`.

## Release build

TODO