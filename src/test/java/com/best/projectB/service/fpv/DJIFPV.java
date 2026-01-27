package com.best.projectB.service.fpv;

public class DJIFPV extends AbstractFPV{

    public final static String  DJI = "DJIFPV";

    @Override
    public void print() {
        System.out.println("DJIFPV");
    }

    @Override
    public void frame() {
        System.out.println("ABS");
    }

    @Override
    void motors() {
        System.out.println("DJI大力神");
    }

}
