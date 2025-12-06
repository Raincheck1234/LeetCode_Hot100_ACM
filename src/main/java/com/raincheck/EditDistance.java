package com.raincheck;

import java.util.Scanner;

public class EditDistance {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String t1 = sc.next(); String t2 = sc.next();
        int m = t1.length(), n = t2.length();
        int[][] dp = new int[m+1][n+1];
        for (int i = 1; i <= n; i++)
            dp[0][i] = i;
        for (int i = 1; i <= m; i++){
            dp[i][0] = i;
            for (int j = 1; j <= n; j++){
                dp[i][j] = t1.charAt(i-1) == t2.charAt(j-1) ? dp[i-1][j-1] :
                        Math.min(dp[i-1][j-1], Math.min(dp[i-1][j], dp[i][j-1])) + 1;
            }
        }
        System.out.println(dp[m][n]);
    }

}
