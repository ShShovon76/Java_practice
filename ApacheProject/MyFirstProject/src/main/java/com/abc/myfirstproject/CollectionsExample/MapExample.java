
package com.abc.myfirstproject.CollectionsExample;

import static java.lang.System.out;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;


public class MapExample {
    public static void main(String[] args) {
        Map<String, Integer> hashmap= new HashMap<>();
        hashmap.put("Apple", 50);
        hashmap.put("Banana", 60);
        hashmap.put("Orange", 70);
        hashmap.put("Apple", 55);
        hashmap.put(null, 0);
        
        System.out.println("HashMap: "+ hashmap);
        System.out.println("Price of Banana: "+ hashmap.get("Banana"));
         System.out.println("HashMap: "+ hashmap.size());
        
         Map<Integer, String> std= new TreeMap<>();
        std.put(10, "Shovon");
        std.put(20, "Mamun");
        std.put(30, "Kamal");
        std.put(40, "Jamal");
        System.out.println("HashMap: "+ std);
        
        //Map key set
        
        for (String key : hashmap.keySet() ) {
            System.out.println("Key: "+key+ ", Value: "+hashmap.get(key));
        }
        
//        Set<String> hs= hashmap.keySet();
//        for (String key : hs) {
//            System.out.println("Key: "+key+ ", Value: "+hashmap.get(key));
//        }
        
        // Using EntrySet
        
        for (Map.Entry<Integer, String> entry : std.entrySet()) {
           System.out.println("Key: " + entry.getKey()+ ", Value: " +entry.getValue());
            
        }
        
        System.out.println("\nContains: "+std.containsKey(10));
        
        
    }
}
