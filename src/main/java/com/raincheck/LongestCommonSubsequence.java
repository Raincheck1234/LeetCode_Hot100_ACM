package com.raincheck;

import java.util.*;

public class LongestCommonSubsequence {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String text1 = sc.next();
        String text2 = sc.next();
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m+1][n+1];
//        int cnt = 0;
        for (int i = 1; i <= m; i++){
            for (int j = 1; j <= n; j++){
                if (text1.charAt(i-1) == text2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1]+1;
                }
                else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        System.out.println(dp[m][n]);
    }

}
