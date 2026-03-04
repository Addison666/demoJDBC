package com.best.projectB.service;

public class TestA implements TestFather{


    @Override
    public int getNumber() {
        return 1;
    }

    @Override
    public String numberVsName() {
        return "1+A";
    }
}
