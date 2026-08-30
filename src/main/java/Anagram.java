package main.java;

import java.util.HashMap;

public class Anagram {
    public static boolean anagram(String a, String b){
        if(a.length()!=b.length()){
            return false;
        }
        HashMap<Character,Integer> map = new HashMap<>();
        for (int i =0 ; i<a.length();i++){
            char ch = a.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        for(int i =0 ; i<b.length();i++){
            char ch = b.charAt(i);
            if(!map.containsKey(ch)){
                return false;
            }
            map.put(ch,map.get(ch)-1);
            if (map.get(ch) == 0) {
                map.remove(ch);
            }
        }



        return map.isEmpty();
    }
    public static void main(String[] args){
        String a = "MOMOs";
        String b = "OMOM";
        boolean result  = anagram(a,b);
        if(result){
            System.out.println("anagram ho yo");
        }else{
            System.out.println("Haina anagram");
        }


    }

}
