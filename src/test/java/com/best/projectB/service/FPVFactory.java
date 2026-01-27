package com.best.projectB.service;

import com.best.projectB.service.fpv.DJIFPV;
import com.best.projectB.service.fpv.FPV;
import com.best.projectB.service.fpv.MarioFPV;
import com.best.projectB.service.fpv.TJFPV;

public class FPVFactory {


    public FPV createFPV(String type){

        if("DJIFPV".equals(type)) {
            return new DJIFPV();
        }else if("TJFPV".equals(type)){
            return new TJFPV();
        }else if ("MarioFPV".equals(type)){
            return new MarioFPV();
        }
        throw new RuntimeException("没有对应FPV");
    }
}
