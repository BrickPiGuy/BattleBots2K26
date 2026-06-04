package com.example.battlebots;

import android.content.Context;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.ArrayList;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class BotDatabaseTest {
    private BotDatabaseHelper dbHelper;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        // Use null for name to create an in-memory database for testing
        dbHelper = new BotDatabaseHelper(context);
    }

    @After
    public void tearDown() {
        dbHelper.close();
    }

    @Test
    public void testAddAndGetAllBots() {
        Bot bot = new Bot("TestBot", "Warrior", 50, 50, "url");
        dbHelper.addBot(bot);

        ArrayList<Bot> bots = dbHelper.getAllBots();
        assertFalse(bots.isEmpty());
        
        Bot retrieved = null;
        for (Bot b : bots) {
            if (b.getName().equals("TestBot")) {
                retrieved = b;
                break;
            }
        }
        
        assertNotNull(retrieved);
        assertEquals("Warrior", retrieved.getType());
        assertEquals(50, retrieved.getPower());
    }

    @Test
    public void testUpdateBattleRecord() {
        Bot bot = new Bot("Combatant", "Brawler", 70, 70, "url");
        dbHelper.addBot(bot);
        
        ArrayList<Bot> bots = dbHelper.getAllBots();
        Bot savedBot = bots.get(bots.size() - 1);
        
        savedBot.setWins(1);
        savedBot.setLosses(0);
        dbHelper.updateBattleRecord(savedBot);
        
        ArrayList<Bot> updatedBots = dbHelper.getAllBots();
        Bot updatedBot = null;
        for (Bot b : updatedBots) {
            if (b.getId() == savedBot.getId()) {
                updatedBot = b;
                break;
            }
        }
        
        assertNotNull(updatedBot);
        assertEquals(1, updatedBot.getWins());
        assertEquals(0, updatedBot.getLosses());
    }

    @Test
    public void testDeleteBot() {
        Bot bot = new Bot("Disposable", "Fodder", 1, 1, "url");
        dbHelper.addBot(bot);
        
        ArrayList<Bot> bots = dbHelper.getAllBots();
        int idToDelete = bots.get(bots.size() - 1).getId();
        
        dbHelper.deleteBot(idToDelete);
        
        ArrayList<Bot> remainingBots = dbHelper.getAllBots();
        for (Bot b : remainingBots) {
            assertNotEquals(idToDelete, b.getId());
        }
    }
}