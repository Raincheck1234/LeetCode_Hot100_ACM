package com.raincheck;

import java.util.*;

public class LongestConsecutiveSequence {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> l = new ArrayList<>();
        for (int i = 0; i < n; i++)
             l.add(sc.nextInt());
        Set<Integer> set = new HashSet<>(l);
        int maxL = 0;
        for (Integer num : set){
            if (set.contains(num-1)) continue;
            int cnt = 1, tmp = num;
            while (set.contains(tmp + 1)){
                cnt++; tmp++;
            }
            maxL = Math.max(maxL, cnt);
        }
        System.out.println(maxL);
    }

}
