package com.best.projectB.utils;

public class FPVTest {

    public final static FPVTest fpv = new FPVTest();


    private String id;

    private String name;


    private FPVTest() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
