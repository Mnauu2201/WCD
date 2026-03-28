package com.example.player.model;

public class Indexer {
    private int indexId;
    private String name;
    private float valueMin;
    private float valueMax;

    public Indexer() {}
    public Indexer(int indexId, String name, float valueMin, float valueMax) {
        this.indexId = indexId;
        this.name = name;
        this.valueMin = valueMin;
        this.valueMax = valueMax;
    }

    public int getIndexId()           { return indexId; }
    public void setIndexId(int v)     { this.indexId = v; }
    public String getName()           { return name; }
    public void setName(String v)     { this.name = v; }
    public float getValueMin()        { return valueMin; }
    public void setValueMin(float v)  { this.valueMin = v; }
    public float getValueMax()        { return valueMax; }
    public void setValueMax(float v)  { this.valueMax = v; }
}