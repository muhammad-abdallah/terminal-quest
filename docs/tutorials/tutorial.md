# Tutorial: Your First Adventure in Terminal Quest

Welcome! This tutorial walks you through your first dungeon
adventure, from launching the game to saving your progress.

**Audience:** Beginners who can use a terminal.
**Estimated duration:** 10–15 minutes.

## What you will learn

By completing this tutorial, you will learn to:

1. Build and launch Terminal Quest.
2. Explore a room and fight an enemy.
3. Monitor health and use healing potions.
4. Save an adventure and restore it.
5. Understand how to complete the dungeon.

## Step 1 — Prepare your environment

You need JDK 17+ and Apache Maven 3.9+.

Check that both tools are available:

    java -version
    mvn -version

Clone Terminal Quest and enter the directory:

    git clone https://github.com/muhammad-abdallah/terminal-quest.git
    cd terminal-quest

Build the application:

    mvn -B clean package

Maven downloads the dependencies, compiles the Java source,
runs the tests, and produces an executable JAR.

## Step 2 — Start your adventure

Run:

    TERMINAL_QUEST_SAVE="$HOME/.terminal-quest/tutorial-save.json" java -jar target/terminal-quest-1.1.0.jar

You should see the Terminal Quest welcome message and a list
of commands.

The game displays a `>` prompt. From this point onward,
type game commands at that prompt, not in a separate shell.

Type:

    status

Your new character starts with:

- 50 health points.
- 3 healing potions.
- 0 gold.
- 0 rooms cleared.

You must clear five rooms to win.

## Step 3 — Explore your first room

At the game prompt, type:

    explore

The game generates an encounter. You might meet a Goblin,
Skeleton, Cave Spider, or Orc.

The enemy's name and health are displayed.

Type:

    status

Notice that the status now includes the current enemy.

Try typing:

    explore

The game prevents you from skipping the enemy. You must
defeat the current opponent before exploring another room.

## Step 4 — Fight the enemy

Type:

    attack

Your character attacks the enemy, dealing a random amount
of damage.

If the enemy survives, it strikes back.

Continue entering:

    attack

until the enemy is defeated.

Notice that the exact damage and number of attacks may
differ between games.

After defeating an enemy:

- You receive gold.
- Your rooms-cleared counter increases.
- The enemy disappears from your status.
- Some rooms reward you with an additional potion.

Type:

    status

Observe the changes in your health, gold, and progress.

## Step 5 — Learn to heal

If you have lost health, type:

    heal

A potion restores up to 20 health points, without exceeding
the maximum of 50.

Type:

    status

Check how your health and potion count changed.

If your health is already full, the game refuses to use
a potion.

If you have no potions remaining, the game also refuses
the action.

During combat, healing may allow the enemy to counterattack.
Use potions strategically.

## Step 6 — Save your adventure

Type:

    save

The game should respond:

    Game saved successfully.

Your progress is stored as JSON in the tutorial save file
specified when you launched the application.

Now type:

    new

Your health, gold, inventory, and cleared-room count are reset.

Confirm the reset:

    status

Next, restore your previous adventure:

    load

You should see:

    Game loaded successfully.

Type:

    status

Compare your restored progress with the state you had
before starting the new game.

You have now demonstrated persistence with Jackson JSON
serialization.

## Step 7 — Continue toward the final boss

Keep exploring and fighting:

    explore
    attack

Repeat the combat process until you have cleared four
ordinary rooms.

The fifth room contains the Ancient Dragon, the final boss.

Defeating the dragon completes the fifth room and displays
a victory message.

If your health reaches zero, the adventure ends. Type
`new` to start another game.

You can save between encounters to preserve your progress.

## Step 8 — Exit the application

Type:

    quit

The application prints a goodbye message and exits.

Remember that quitting does not automatically save
your adventure. Use `save` first when appropriate.

## What you accomplished

You have successfully:

- Built a Java application using Maven.
- Explored the dungeon and fought an enemy.
- Managed health and healing potions.
- Saved and restored your progress.
- Learned how victory and defeat work.

## Further exploration

Try experimenting with the following:

- Enter an unknown command and observe the response.
- Use `attack` before entering a room.
- Try healing at full health.
- Run the game with detailed logging enabled.

For detailed logs, start the application using:

    TQ_LOG_LEVEL=TRACE java -jar target/terminal-quest-1.1.0.jar

Watch how the game records encounters and combat calculations.

For build instructions and development documentation,
return to the [project README](../../README.md).
