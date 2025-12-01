# COMP.SE.110 — Group assignment repository

## Description
Deck manager enables you to build Magic the Gathering (MtG) decks using the cards exposed by the scryfall API.

This repository is meant for storing the work for a group assignment in the Software Design course.

### Running the application

NOTE: When accessing the frontend, you can use these credentials when logging in:
> Email: test.user@gmail.com  
> Password: test123

#### Required dependencies
- For both the Client and the Server projects you need the [JDK 21](https://www.oracle.com/java/technologies/downloads/#jdk21) installed.
- For running the React frontend you need to have [node and npm](https://docs.npmjs.com/downloading-and-installing-node-js-and-npm) installed.

The server can be run locally using [postgreSQL](https://www.postgresql.org/download/) or using developer credentials from [Aiven](https://aiven.io/).

The server requires setting up the .env using the credentials for postgreSQL.  
NOTE: These may differ based on the installation wizard of postgres, but these should be default.
> DB_URL=jdbc:postgresql://localhost:5432/mydb  
> DB_USER=postgres  
> DB_PASSWORD={Your postgreSQL Database Password}

TODO: file for running the application locally and installing the necessary components?

Each part of the application can be run independantly but are required for the application to work fully.
For example, if you want to build a new REST API within the Client project, you can only start that one.

#### Running through the commandline

You can run each component in the terminal as follows assuming for each component you are in the root of this repository.  
NOTE: running these commands may depend on the environment you are running. You may need to use `./` e.g. when running `./gradlew.bat bootRun`
Client: 
> cd Client  
> gradlew.bat bootRun

Server:
> cd Server  
> gradlew.bat bootRun

Frontend:
> npm install
> cd frontend  
> npm start

For more information on running the application:
- [Server documentation](./Server/README.md)
- [Client documentation](./Client/README.md)
- [Frontend documentation](./frontend/README.md)

If you're not starting this project from a completely fresh table, it is advised to run the following postgres query/script in eg. PgAdmin4:
ALTER TABLE cards
ALTER COLUMN scryfall_id TYPE text,
ALTER COLUMN image_uris TYPE text,
ALTER COLUMN oracle_text TYPE text,
ALTER COLUMN prices TYPE text,
ALTER COLUMN scryfall_uri TYPE text,
ALTER COLUMN set_name TYPE text;

#### Running through Visual Studio Code

## Design

The application implements a Server-Client architecture for retrieving Magic the Gathering cards and decks through their third-party REST interfaces.
For further information about the design decisions for the application:

Initial design document:
https://tuni.sharepoint.com/:w:/s/TG-SoftwareDesign2/EZLw2z0l81hDngNj66Wey-QBC0b-FrY6osQmp7mj2Gf_Og?e=VRzdA3

Initial UI design:
https://www.figma.com/make/N0MIiDlhxnEwSCizIenvxi/UI-Flow-for-Software-Project?fullscreen=1
The UI design is made using Figma Make, which is an AI-powered tool for Figma.