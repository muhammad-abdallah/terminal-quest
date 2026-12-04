package fr.emse.terminalquest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Tests combat outcomes, progression, healing restrictions, and resets. */
class GameRulesTest {

    @TempDir
    Path tempDir;

    private GameEngine game() {
        return new GameEngine(
                new Random(17),
                new SaveRepository(tempDir.resolve("progress.json")));
    }

    @Test
    void defeatingRegularEnemyAwardsGoldAndEvenRoomPotion() {
        GameEngine game = game();
        GameState state = game.getState();

        state.setRoomsCleared(1);
        game.execute("explore");

        Monster enemy = state.getMonster();
        assertNotNull(enemy);
        assertFalse(enemy.isBoss());

        // Make the next attack fatal to isolate reward calculations.
        enemy.setHealth(1);

        String response = game.execute("attack");

        assertTrue(response.contains("defeated"));
        assertEquals(2, state.getRoomsCleared());
        assertEquals(15, state.getGold());
        assertEquals(4, state.getPotions());
        assertNull(state.getMonster());
        assertFalse(state.isWon());
    }

    @Test
    void defeatingDragonCompletesFifthRoomAndWinsGame() {
        GameEngine game = game();
        GameState state = game.getState();

        state.setRoomsCleared(4);
        game.execute("explore");

        Monster dragon = state.getMonster();
        assertNotNull(dragon);
        assertTrue(dragon.isBoss());
        assertEquals("Ancient Dragon", dragon.getName());

        // Isolate the boss-defeat transition from repeated combat.
        dragon.setHealth(1);

        String response = game.execute("attack");

        assertTrue(response.contains("VICTORY"));
        assertTrue(state.isWon());
        assertEquals(5, state.getRoomsCleared());
        assertEquals(100, state.getGold());
        assertNull(state.getMonster());
        assertTrue(game.execute("explore").contains("already won"));
    }

    @Test
    void fatalCounterattackEndsAdventure() {
        GameEngine game = game();
        GameState state = game.getState();

        state.setHealth(1);
        game.execute("explore");

        // Ensure the player cannot defeat the enemy in one attack.
        state.getMonster().setHealth(100);

        String response = game.execute("attack");

        assertTrue(response.contains("GAME OVER"));
        assertEquals(0, state.getHealth());
        assertTrue(state.isDead());
        assertTrue(game.execute("attack").contains("Start a new game"));
    }

    @Test
    void healingIsRejectedWhenFullOrWithoutPotions() {
        GameEngine game = game();
        GameState state = game.getState();

        assertEquals("Your health is already full.", game.execute("heal"));
        assertEquals(3, state.getPotions());

        state.setHealth(20);
        state.setPotions(0);

        assertEquals("No potions left.", game.execute("heal"));
        assertEquals(20, state.getHealth());
        assertEquals(0, state.getPotions());
    }

    @Test
    void newGameResetsAllProgress() {
        GameEngine game = game();
        GameState oldState = game.getState();

        oldState.setHealth(0);
        oldState.setPotions(0);
        oldState.setGold(80);
        oldState.setRoomsCleared(3);
        oldState.setWon(true);
        oldState.setMonster(new Monster("Goblin", 10, 4, 10, false));

        assertTrue(game.execute("new").contains("New adventure"));

        GameState reset = game.getState();

        assertEquals(50, reset.getHealth());
        assertEquals(3, reset.getPotions());
        assertEquals(0, reset.getGold());
        assertEquals(0, reset.getRoomsCleared());
        assertNull(reset.getMonster());
        assertFalse(reset.isWon());
        assertFalse(reset.isDead());
    }
}
