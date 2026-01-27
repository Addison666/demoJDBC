package com.best.projectB.service;

import com.best.projectB.service.fpv.DJIFPV;
import com.best.projectB.service.fpv.FPV;
import com.best.projectB.service.fpv.MarioFPV;
import com.best.projectB.service.fpv.TJFPV;
import org.junit.jupiter.api.Test;

import static com.best.projectB.service.fpv.DJIFPV.DJI;
import static com.best.projectB.service.fpv.MarioFPV.MARIO;
import static com.best.projectB.service.fpv.TJFPV.TJ;

public class FactoryTest {


    @Test
    public void testFactory0(){
        //乞丐版
        System.out.println("乞丐版----");

        DJIFPV djifpv = new DJIFPV();
        djifpv.print();
        djifpv.frame();
        djifpv.motor();
        System.out.println("------");

        TJFPV tjfpv = new TJFPV();
        tjfpv.print();
        tjfpv.frame();
        tjfpv.motor();
        System.out.println("------");

        MarioFPV marioFPV = new MarioFPV();
        marioFPV.print();
        marioFPV.frame();
        marioFPV.motor();
        System.out.println("------");
        System.out.println("乞丐版----");
    }

    @Test
    public void testFactory() {
        System.out.println("豪华版---");
        FPVFactory fpvFactory = new FPVFactory();

        FPV fpv = fpvFactory.createFPV("DJI");

        fpv.print();
        fpv.frame();
        fpv.motor();
        System.out.println("------");
        fpv = fpvFactory.createFPV(TJ);

        fpv.print();
        fpv.frame();
        fpv.motor();
        System.out.println("------");
        fpv = fpvFactory.createFPV(MARIO);

        fpv.print();
        fpv.frame();
        fpv.motor();
        System.out.println("------");
        System.out.println("豪华版---");

    }
}
