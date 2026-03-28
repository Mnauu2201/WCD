package com.example.player.model;

public class PlayerIndex {
    private int id;
    private int playerId;
    private int indexId;
    private float value;
    private String playerName;
    private String playerAge;
    private String indexName;

    public PlayerIndex() {}

    public int getId()                  { return id; }
    public void setId(int v)            { this.id = v; }
    public int getPlayerId()            { return playerId; }
    public void setPlayerId(int v)      { this.playerId = v; }
    public int getIndexId()             { return indexId; }
    public void setIndexId(int v)       { this.indexId = v; }
    public float getValue()             { return value; }
    public void setValue(float v)       { this.value = v; }
    public String getPlayerName()       { return playerName; }
    public void setPlayerName(String v) { this.playerName = v; }
    public String getPlayerAge()        { return playerAge; }
    public void setPlayerAge(String v)  { this.playerAge = v; }
    public String getIndexName()        { return indexName; }
    public void setIndexName(String v)  { this.indexName = v; }
}