# Project Name

Slides URL: https://docs.google.com/presentation/d/1CeK7r9KIEr2H6gU19B89nUWq2FnPfcO9hr4CEthp_zw/edit?usp=sharing

## Team Information

### Team Members
- Michael Mao
- Michael Olson
- Will Chen

---

## Project Description

### Domain

A fast paced card game that has 3 phases, a variety of cards with unique abilities. The phases are preparation phase, action phase, and battle phase. Decks will consist a few cards, which allows for strategic building of decks to make the most of card abilities and interactions.
---

## User Stories


### As a competitive online gamer, I want to play live online battles against other players my skill level

### As a person with a short attention span, I want to interact with my cards throughout the phases of the battle.

### As a casual gamer, I want to be able to create an account and login, and to only play against other players who are logged in so there isn't bots or unverified opponents.

(Add additional user stories as needed.)

---

## Use Cases

### The user can queue for a match and will get put in a match when a match is found - Michael M
### User moves and interactions are sent to their opponent in real time - Michael M

### Battle card interaction use case: user can click card and perform an available action - Michael O
### Battle preparation use case: User can choose a card to play during the preparation phase - Michael O
### Battle action use case (ability charge assignment): User can add ability charges to their cards, allowing them to use abilities later - Michael O
### Battle battle phase use case: User can click on cards to attack opponent and kill their cards - Michael O

### Users are required to create an account or login to access game and their data is stored in a JSON file- Will

### Email authentication: Users are emailed a code when registering, or if they forgot their password - Will


---

## Minimal Viable Product (MVP)

| Team Member | MVP Use Case |
|-------------|--------------|
| Michael Mao | Queueing for a match and receiving real time game updates |
| Michael O | Prep, action, and battle phases of the game |
| Will | User login and data persistence in file, email authentication |

---


## Entities (not all of them)

### BattleCard

### ActionCard

### SpellCard

### PrepCard

### HandCard

### Board

### User


---

## API Usage

**API Name:** Mailjet

**Documentation:** [Link](https://dev.mailjet.com/docs/email-api/email-api-overview/about-mailjet-api)

**How it is used in the program:** Sending emails to user to verify account

## API Usage

**API Name:** Github REST API

**Documentation:** [Link](https://docs.github.com/en/rest)

**How it is used in the program:** Storing user data

## API Keys and Environment Variables (Needed to run the program)
MAILJET_API_KEY=30a0ad1034441b37043f682c9ed9da35;MAILJET_SECRET_KEY=04c9753e1a911d0729b28a16245a3b89;MAILJET_SENDER_EMAIL=mollusk_riverbed664@simplelogin.com;GITHUB_TOKEN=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;GITHUB_URL=https://api.github.com/repos/Olsonmichael147/MMWteam-project/contents/

To run the program, first run the Server.java in the server package, then run the Main.java in the app package with the environment variable. To play against yourself, run another instance of the Main.java file.

---

## Design Diagrams

### UML Class Diagram

[Card UML diagrams](https://drive.google.com/file/d/1oIoTKmomPt72aPcFHcOv7aD3GrvA7iov/view?usp=sharing)

### Sequence Diagrams

[End turn sequence diagram](https://drive.google.com/file/d/1Ga5iVdmWz2OY4j-5Lt88r0OMgg1T7h9S/view?usp=sharing)

---

## Notes

A few things are currently unfinished. The enter queue use case does not update the view after the player joins the matchmaking queue. Also after the match ends there is no way to return to the home page. We also hope to implement abilities for cards in the future, and deck creation.
