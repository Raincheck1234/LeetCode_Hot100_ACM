package com.raincheck;

import java.util.Scanner;

public class LongestPalindromicSubstring {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();
        boolean[][] dp =  new boolean[n][n];
        int maxL = 0, start = -1;
        for (int i = n-1; i>= 0; i--){
            for (int j = i; j < n; j++){
                if (s.charAt(j) == s.charAt(i)){
                    if (j-i+1 <= 2 || dp[i+1][j-1]){
                        dp[i][j] = true;
                        if (j-i+1 > maxL){
                            start = i;
                            maxL = j-i+1;
                        }
                    }
                }
            }
        }
        System.out.println(s.substring(start, start + maxL));
    }

}
