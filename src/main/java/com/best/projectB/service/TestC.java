package com.best.projectB.service;

public class TestC implements TestFather{
    @Override
    public int getNumber() {
        return 3;
    }

    @Override
    public String numberVsName() {
        return "3";
    }
}
