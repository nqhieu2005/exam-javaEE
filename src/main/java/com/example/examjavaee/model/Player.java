package com.example.examjavaee.model;

public class Player {
    private int id;
    private String name;
    private String age;
    private String indexerName;
    private float value;
    private int indexId;

    public Player() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }
    public String getIndexerName() { return indexerName; }
    public void setIndexerName(String indexerName) { this.indexerName = indexerName; }
    public float getValue() { return value; }
    public void setValue(float value) { this.value = value; }
    public int getIndexId() { return indexId; }
    public void setIndexId(int indexId) { this.indexId = indexId; }
}