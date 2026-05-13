package com.tka.mock;

import java.util.ArrayList;
import java.util.List;

public class MainClass {

    public static void main(String[] args) {
    	 
        List<String> li = new ArrayList<>();
        li.add("java is programming language");
        li.add("hii i am naman");


        li.replaceAll(x -> x.replace(" ", ",").toUpperCase());
            System.out.println(li);
            
        li.replaceAll(x->x.toLowerCase());
            System.out.println(li);  
        
            
            
//            
//          for(int i = 0 ; i<li.size();i++)   {
//            
//            String s = li.get(i);
//            System.out.println(s);
//            s =  s.replace(' ', ',');
//            s = s.toUpperCase();
//            li.set(i, s);
//             
//            }
    }
}
 

