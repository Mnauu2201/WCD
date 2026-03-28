package com.example.player.model;

public class Player {
    private int playerId;
    private String name;
    private String fullName;
    private String age;

    public Player() {}
    public Player(int playerId, String name, String fullName, String age) {
        this.playerId = playerId;
        this.name = name;
        this.fullName = fullName;
        this.age = age;
    }

    public int getPlayerId()          { return playerId; }
    public void setPlayerId(int v)    { this.playerId = v; }
    public String getName()           { return name; }
    public void setName(String v)     { this.name = v; }
    public String getFullName()       { return fullName; }
    public void setFullName(String v) { this.fullName = v; }
    public String getAge()            { return age; }
    public void setAge(String v)      { this.age = v; }
}