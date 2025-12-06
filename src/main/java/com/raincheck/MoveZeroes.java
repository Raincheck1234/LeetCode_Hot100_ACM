package com.raincheck;

import java.util.*;

public class MoveZeroes {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++)
            nums[i] = sc.nextInt();
        int l = 0;
        for (int r = 0; r < n; r++){
            if (nums[r]!=0){
                int tmp = nums[l];
                nums[l] = nums[r];
                nums[r] = tmp;
                l++;
            }
        }
        for (int i = 0; i < n; i++)
            System.out.print(nums[i] + " ");
    }

}
