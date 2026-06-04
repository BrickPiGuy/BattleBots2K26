package com.example.battlebots;

import org.junit.Test;
import static org.junit.Assert.*;

public class BotTest {

    @Test
    public void testBotFullConstructor() {
        Bot bot = new Bot(1, "Roborto", "Tank", 80, 100, 5, 2, "http://url.com");
        assertEquals(1, bot.getId());
        assertEquals("Roborto", bot.getName());
        assertEquals("Tank", bot.getType());
        assertEquals(80, bot.getPower());
        assertEquals(100, bot.getHealth());
        assertEquals(5, bot.getWins());
        assertEquals(2, bot.getLosses());
        assertEquals("http://url.com", bot.getImageUrl());
    }

    @Test
    public void testBotNewConstructor() {
        Bot bot = new Bot("Slim", "Scout", 40, 60, "http://slim.com");
        assertEquals(0, bot.getId()); // Default for int if not set in this constructor
        assertEquals("Slim", bot.getName());
        assertEquals("Scout", bot.getType());
        assertEquals(40, bot.getPower());
        assertEquals(60, bot.getHealth());
        assertEquals(0, bot.getWins());
        assertEquals(0, bot.getLosses());
        assertEquals("http://slim.com", bot.getImageUrl());
    }

    @Test
    public void testWinsLossesSetters() {
        Bot bot = new Bot("Test", "Class", 10, 10, "url");
        bot.setWins(10);
        bot.setLosses(5);
        assertEquals(10, bot.getWins());
        assertEquals(5, bot.getLosses());
    }

    @Test
    public void testIdSetterGetter() {
        Bot bot = new Bot(99, "Test", "Class", 10, 10, 0, 0, "url");
        assertEquals(99, bot.getId());
    }
}