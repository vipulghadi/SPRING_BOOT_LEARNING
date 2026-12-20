package org.example;

import org.example.amazonNotificationSystem.NotificationManager;
import org.example.config.AppConfig;
import org.example.service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.*;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext contex= new AnnotationConfigApplicationContext(AppConfig.class);
        NotificationManager nm=contex.getBean(NotificationManager.class);
        nm.sendNotification("Your Otp is 12345");




    }


}

class Solution {
    public List<Character> frequencySort(String s) {
     Map<Character,Integer>mp=new HashMap<>();
     for(Character ch:s.toCharArray()){
         mp.put(ch,mp.getOrDefault(ch,0)+1);

     }
     List<Map.Entry<Character,Integer>>list=new ArrayList<>(mp.entrySet());
     list.sort((a,b)->{
         if(a.getValue().equals(b.getValue())){
             return b.getValue() - a.getValue();
         }
         else{
             return return a.getKey() - b.getKey();
         }
     });
        List<Character> result = new ArrayList<>();

        for (Map.Entry<Character, Integer> entry : list) {
            result.add(entry.getKey());
        }

        return result;


    }
}