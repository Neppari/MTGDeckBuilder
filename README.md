
<div align="center">
    <a href="#"><img align="center" width="100" src="./logo.png"></a>
</div>
<br/>
<h1 align="center">
    Deck Manager    
</h1>

# Description
Deck manager enables you to build Magic the Gathering (MtG) decks using the cards exposed by the scryfall API.

This repository is meant for storing the work for a group assignment in the Software Design (COMP.SE.110) course.

# Setup

NOTE: When accessing the frontend, you can use these credentials when logging in:
> Email: test.user@gmail.com  
> Password: test123

## Required dependencies
- For both the Client and the Server projects you need the [JDK 21](https://www.oracle.com/java/technologies/downloads/#jdk21) installed.
- For running the React frontend you need to have [node and npm](https://docs.npmjs.com/downloading-and-installing-node-js-and-npm) installed.

The server database can be run locally using [postgreSQL](https://www.postgresql.org/download/) or using the [Aiven](https://aiven.io/) project maintained by the team. If you wish use use Aiven, you need to contact the team for credentials.

## Required environment variables
The server requires setting up the .env using the credentials for postgreSQL.  
 These may differ based on the installation wizard of postgres, but these should be default.

> DB_URL=jdbc:postgresql://localhost:5432/mydb  
> DB_USER=postgres  
> DB_PASSWORD={Your postgreSQL Database Password}

# Running the application

Each part of the application can be run independantly but are required for the application to work fully.
For example, if you want to build a new REST API within the Client project, you can only start that one.

NOTE: running these commands may depend on the terminal you are running. E.g. you may need to use `./` when using powershell.  

E.g.
>./gradlew.bat bootRun

## Running using the provided script

We have provided a `execute.bat` file that you can run to start all three components at the same time in new terminal windows for easier debugging.

In the root of the repository:
> execute.bat

The script also starts the OpenAPI swagger REST API documentation sites for the server and client. NOTE: You might need to refresh them after a second when those components take longer to start.

NOTE: It's recommended that you only run `execute.bat` once and terminate the execution for each component using `CTRL + C` if needed.

If you need to restart the application, in the existing window you can execute `gradlew.bat bootRun` for running Client and Server, and `npm start` for restarting the `frontend`. 

## Running through the commandline

You can run each component in the terminal with the following instructions, assuming for each component you are in the root of this repository.

NOTE: You need to pass the `.env` variables <u>ONE TIME</u> into the server project manually if you want to go this route.
E.g. 
>set NEWVAR=SOMETHING

Client: 
> cd Client  
> gradlew.bat bootRun

Server:
> cd Server  
> gradlew.bat bootRun

Frontend:
> cd frontend  
> npm install  
> npm start

For more information on running the application:
- [Server documentation](./Server/README.md)
- [Client documentation](./Client/README.md)
- [Frontend documentation](./frontend/README.md)

If you're not starting this project from a completely fresh table,
it is advised to run the [postgres migration script](./postgre_migration.sql) in eg. PgAdmin4.

## Running through Visual Studio Code

In visual studio, we have setup the [launch.json](./.vscode/launch.json) file which displays all three projects in visual studio.

In the `Debug and Run` you can select either one of the components to run or the `Run all` to start using the `exeucte.bat` as specified in '[Running using the provided script](#running-using-the-provided-script)'.

More details can be found here:  
https://code.visualstudio.com/docs/debugtest/debugging

# Issues
If you encounter any issues while running the application, do not hesitate to create a new issue in the repository backlog and tagging one of the developers.

# Design

The application implements a Server-Client architecture for retrieving Magic the Gathering cards and decks through their third-party REST interfaces.

## Client
A Backend for frontend (BFF) component that routes the frontend REST APIs to a shared backend Server.

For more information about the Client  
[Client documentation](./Client/README.md)

## Server
A 3-tier application that hosts a postgreSQL database and makes connections to services like scryfall. The server is responsible for hosting users, their decks and the cards of those decks in a database.

For more information about the Server:  
[Server documentation](./Server/README.md)

## Frontend
A React project used to display all the user decks and the price information of the cards and decks in a centralized place.

For more information about the Frontend:  
[Frontend documentation](./frontend/README.md)


For further information about the design decisions for the application:
- [Initial design document](https://tuni.sharepoint.com/:w:/s/TG-SoftwareDesign2/EZLw2z0l81hDngNj66Wey-QBC0b-FrY6osQmp7mj2Gf_Og?e=VRzdA3)
- [Initial UI design](https://www.figma.com/make/N0MIiDlhxnEwSCizIenvxi/UI-Flow-for-Software-Project?fullscreen=1)

The UI design is made using Figma Make, which is an AI-powered tool for Figma.