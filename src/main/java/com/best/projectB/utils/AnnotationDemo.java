package com.best.projectB.utils;


import com.best.projectB.controller.FPVController;
import com.best.projectB.dto.User;

import java.io.*;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class AnnotationDemo {


    public static void main(String[] args) throws IOException {

        //Map map = new HashMap();
        //map.put("@RestController+ LoginController", LoginController.class)
        //map.put("@RestController+ FPVController", FPVController.class)
//        FPVController fpvController = new FPVController();
//        fpvController.getFPVs();
//        Reader reader = null;
//        try {
//            reader= new InputStreamReader(new FileInputStream("/Users/tianhaoliu/Desktop/demo.txt"));
//
//
//
//        int data;
//        while ((data = reader.read()) != -1) {
//            System.out.print((char) data);
//        }} catch (Exception e) {
//            throw new RuntimeException(e);
//        }finally {
//            try {
//                reader.close();
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//        }
//
//        PrintWriter printWriter = new PrintWriter(new FileWriter("/Users/tianhaoliu/Desktop/demo.txt"),true);
//        printWriter.print("ddd");
//        printWriter.close();
//
//        String s = new String();
//
//        LocalDate localDate = LocalDate.now();
//        LocalDateTime localDateTime = LocalDateTime.now();
//        System.out.println(localDate);
//        System.out.println(localDateTime);

        User u1 = new User();
        u1.setUsername("admin");
        u1.setPassword("abc");
        User u2 = new User();
        u2.setUsername("admin");
        u2.setPassword("abc");

        System.out.println(u1);
        System.out.println(u2);
        System.out.println(System.identityHashCode(u1));
        System.out.println(System.identityHashCode(u2));
        System.out.println(u1 == u2);

        System.out.println(u1.equals(u2));

    }
}
