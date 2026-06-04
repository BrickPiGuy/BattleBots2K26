package com.example.battlebots;

public class Bot {
    private int id;
    private String name;
    private String type;
    private int power;
    private int health;
    private int wins;
    private int losses;
    private String imageUrl;

    public Bot(int id, String name, String type, int power,
               int health, int wins, int losses, String imageUrl)
    {
        this.id = id;
        this.name = name;
        this.type = type;
        this.power = power;
        this.health = health;
        this.wins = wins;
        this.losses = losses;
        this.imageUrl = imageUrl;
    }

    public Bot (String name, String type, int power, int health, String imageUrl)
    {
        this.name = name;
        this.type = type;
        this.power = power;
        this.health = health;
        this.wins = 0;
        this.losses = 0;
        this.imageUrl = imageUrl;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getPower() {
        return power;
    }

    public int getHealth() {
        return health;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}
