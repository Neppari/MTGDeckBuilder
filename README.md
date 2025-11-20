# COMP.SE.110 — Group assignment repository

## Description
This repository is meant for storing the work for a group assignment in the Software Design course.

## Contributing

Before creating a merge request for you ideas, please read the following:

1. Make sure there is a well documented issue documenting what you want to add to the repository. Also make sure the maintaining developers have approved that work.
2. Create a new branch. That branch should be based off `main` but can be another branch depending on the case.
The branch should be named in the following format using kebab-case: `{feature/bug}/{your initials}-{issue number}-{some description about the work}`
E.g. `feature/1234-av-create-new-deck`.
3. Add your changes with clear commit messages. All commit messages should start with a `#` following with the issue number and a short description.
E.g. `#1234 Add button to UI for creating new deck`
4. Create merge request and wait for reviews.


### Running the application
- For both the Client and the Server projects you need the [JDK 21](https://www.oracle.com/java/technologies/downloads/#jdk21) installed.
- For running the React frontend you need to have [node and npm](https://docs.npmjs.com/downloading-and-installing-node-js-and-npm) installed.

TODO: postgreSQL
TODO: file for running the application locally and installing the necessary components?

Each part of the application can be run independantly but are required for the application to work fully.
For example, if you want to build a new REST API within the Client project, you can only start that one.

You can run each component in the terminal as follows assuming for each component you are in the root of this repository:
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

## Design

The application implements a Server-Client architecture for retrieving Magic the Gathering cards and decks through their third-party REST interfaces.
For further information about the design decisions for the application:

Initial design document:
https://tuni.sharepoint.com/:w:/s/TG-SoftwareDesign2/EZLw2z0l81hDngNj66Wey-QBC0b-FrY6osQmp7mj2Gf_Og?e=VRzdA3

Initial UI design:
https://www.figma.com/make/N0MIiDlhxnEwSCizIenvxi/UI-Flow-for-Software-Project?fullscreen=1
The UI design is made using Figma Make, which is an AI-powered tool for Figma.