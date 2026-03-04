package com.best.projectB.service;

public class TestB implements TestFather{

    @Override
    public int getNumber() {
        return 2;
    }

    @Override
    public String numberVsName() {
        return "B";
    }
}
