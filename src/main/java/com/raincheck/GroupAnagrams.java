package com.raincheck;

import java.util.*;

public class GroupAnagrams {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        String[] ss = sc.nextLine().trim().split(" ");
        Map<String, List<String>> map = new HashMap<>();
        for (String s : ss){
            char[] c = s.toCharArray();
            Arrays.sort(c);
            String sortedS = new String(c);
            if (map.containsKey(sortedS)){
                map.get(sortedS).add(s);
            } else{
                ArrayList<String> arr = new ArrayList<>();
                arr.add(s);
                map.put(sortedS, arr);
            }
        }
        List<List<String>> res = new ArrayList<>(map.values());
        for (List<String> l : res)
            System.out.println(l);
    }

}
