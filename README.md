# Finals Week

A text adventure about surviving the last Friday of the semester at UIUC.
The more tired you get, the less the game understands you.

## How to run
clojure -M:run

## Goal
It is Friday morning. Before 5 PM you need to:
1. Attend CHEM lab at Noyes at 10 AM (bring a clean lab coat)
2. Attend CS lecture at Foellinger at 1 PM (bring your iClicker)
3. Submit your MP at Siebel by 5 PM (bring your laptop)

Win: type `submit mp` at Siebel with your laptop before 5 PM.
Lose: your energy hits 0 and you fall asleep, or you miss the deadline.

## Rules
- Your backpack holds only 2 items, so you will need to go back to your dorm to swap.
- Every move takes time and costs energy.
- The lab coat gets dirty after lab. Wash it at the laundry room before you can use it again.

## Energy and the parser
Your energy decides how well the game understands your commands.

| Energy | State | What happens |
| --- | --- | --- |
| 7 to 10 | Awake | Everything works normally |
| 4 to 6 | Sleepy | Sometimes a word gets misheard |
| 1 to 3 | Delirious | Commands often go wrong, directions can flip |
| 0 | Asleep | Every command becomes `sleep`. Game over |

Ways to get energy back:
- `drink coffee` (buy it at the Union): +3 energy, but your hands shake and you may drop things
- `nap` (at your dorm): back to full energy, but it takes a lot of time

## Map
              Siebel
                |
  Laundry -- Dorm -- Main Quad -- Foellinger
                       |   \
                     Noyes   Union
                       |
                    Grainger

| Room | What you can do |
| --- | --- |
| Dorm | Start here. All your items are here. `nap` |
| Laundry Room | `wash coat` |
| Main Quad | Central hub |
| Noyes Lab | CHEM lab at 10 AM |
| Foellinger | CS lecture at 1 PM |
| Siebel | `submit mp` |
| Illini Union | Buy coffee |
| Grainger Library | `charge laptop` |

## Items
- laptop: needed to submit your MP
- iclicker: needed for CS lecture
- lab coat: needed for CHEM lab. Clean becomes dirty after use
- coffee: restores energy. Full cup becomes empty cup after drinking

## Commands
n, s, e, w, go <direction>, look, examine <item>, i, inventory,
take <item>, drop <item>, attend, wash coat, charge laptop,
drink coffee, nap, submit mp, quit


# adventure

Starter project for the text adventure. See `adventure.md` for the requirements.

The code in `src/adventure/core.clj` already runs: you can walk between two rooms
and quit. Replace the world with your own and add the verbs you need.

## Running it

```
clojure -M:run
```

This calls `-main` in `adventure.core`. This is the command used for your demo,
so make sure it works.

## Running the tests

```
clojure -M:test
```

## Working at a REPL

In VS Code with Calva, jack in (`Ctrl+Alt+C Ctrl+Alt+J`, project type
**deps.edn**, no aliases) and evaluate forms with `Alt+Enter`.

From a terminal:

```clojure
$ clojure -M -r
user=> (require 'adventure.core :reload)
user=> (in-ns 'adventure.core)
adventure.core=> (go init-state :south)
```

## Layout

```
deps.edn                         dependencies; :run and :test aliases
src/adventure/core.clj           your game
test/adventure/core_test.clj     tests
```
