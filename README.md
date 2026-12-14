# Finals Week

A text adventure about surviving the last Friday of the semester at UIUC.
The more tired you get, the less the game understands you.

## How to run

```bash
clojure -M:run
```

## Goal

Before the day ends, you need to:

1. Attend CHEM lab at Noyes. Bring a clean lab coat.
2. Attend CS lecture at Foellinger. Bring your iClicker.
3. Submit your MP at Siebel. Bring your laptop.

You win by typing `submit mp` at Siebel with your laptop after attending both classes.

You lose if your energy reaches 0 and you collapse from exhaustion.

## Rules

- Your backpack holds only 2 items, so you will need to return to your dorm to swap items.
- Every successful move costs 1 energy.
- The lab coat becomes dirty after CHEM lab. You can wash it in the laundry room.
- If you try to submit before attending both classes, your GPA disagrees.

## Energy and the parser

Your energy decides how well the game understands your commands.

| Energy | State | What happens |
| --- | --- | --- |
| 7 to 10 | Awake | Everything works normally |
| 4 to 6 | Sleepy | A command has a 25% chance to be misheard |
| 1 to 3 | Delirious | A command has a 50% chance to be misheard, and directions can flip |
| 0 | Asleep | You collapse and the game ends |

When a command is misheard, the game prints:

```text
Your tired brain hears: ...
```

Ways to get energy back:

- `buy coffee` at the Illini Union, then `drink coffee`: +3 energy. The empty cup still takes up inventory space.
- `nap` in your dorm: energy returns to 10, but time passes.

## Map


```text
                   Union
                     |
              Siebel |
                |    |
  Laundry -- Dorm -- Main Quad -- Foellinger
                       |
                     Noyes
                       |
                    Grainger
```

| Room | What you can do |
| --- | --- |
| Dorm | Start here. Your items are here. `nap` |
| Laundry Room | `wash coat` |
| Main Quad | Central hub |
| Noyes Lab | Attend CHEM lab |
| Foellinger | Attend CS lecture |
| Siebel | `submit mp` |
| Illini Union | `buy coffee` |
| Grainger Library | A quiet place to hide from finals week |

## Items

- laptop: needed to submit your MP
- iclicker: needed for CS lecture
- lab coat: needed for CHEM lab. It becomes a dirty coat after use
- coffee: restores 3 energy when you drink it
- empty cup: what remains after drinking coffee. It still takes up space

## Commands

```text
n, s, e, w
go <direction>
look
examine <item>
i, inventory
take <item>
drop <item>
attend
wash coat
buy coffee
drink coffee
nap
submit mp
quit
```

## Walkthrough

```text
take lab coat
take iclicker
east
south
attend
north
east
attend
west
west
nap
drop iclicker
take laptop
north
submit mp
```

If a command is misheard because your energy is low, try it again or return to your dorm and `nap`.