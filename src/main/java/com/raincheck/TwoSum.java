package com.raincheck;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class TwoSum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++)
            nums[i] = sc.nextInt();
        Map<Integer, Integer> map = new HashMap<>();
        int target = sc.nextInt();
        for (int i = 0; i < n; i++){
            if (map.containsKey(target - nums[i])){
                System.out.println(i + " " + map.get(target - nums[i]));
            }
            map.put(nums[i], i);
        }
    }
}