package com.best.projectB.service;

import java.util.ArrayList;
import java.util.List;

public class TestAB {


    public static void main(String[] args) {

        TestFather a = new TestA();

        TestFather b = new TestB();

        TestFather c = new TestC();


        List<TestFather> fathers = new ArrayList<>();

        fathers.add(a);
        fathers.add(b);
        fathers.add(c);


        fathers.forEach(v -> {
          int i =   v.getNumber();
          String name =  v.numberVsName();
            System.out.println(i);
            System.out.println(name);
        });




    }
}
