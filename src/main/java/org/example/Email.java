package org.example;

import java.util.Date;

public class Email {
    public String emai() {
        System.out.println("Hello world!");
        Date date = new Date();
        String stringDate = date.toString();
        String email = stringDate.replaceAll("\\s", "").replace(":", "").replace("WedSep", "").replace("ST", "");
        //String RemoveWeekDays=stringDate.replace("(?i)WedSep","");
//        String RemoveWeekDays = noSpceDate.replace("WedSep", "");
//        String RemoveSTDays = RemoveWeekDays.replace("ST", "");
        //dheerajyadav       @gmail.com


        String finalEmail = "dherajk" + email + "@gmail.com";
        //System.out.println(RemoveSTDays);
        return finalEmail;
    }


}