package com.dsa.Graph_DFS_BFS;

import java.util.Arrays;

public class MostStonesRemovedWithSameRowORColumn {

    private int removeTheStones(int n , int[][] stones){
        int[][] count = new int[2][n];
        int ans = 0;
        for(int[] c : count){
            Arrays.fill(c, 0);
        }
        for(int[] i : stones){
            count[0][i[0]]++;
            count[1][i[1]]++;
        }

        for(int[] i : stones){
            if(count[0][i[0]] > 1 || count[1][i[1]] > 1 ){
               ans++;
            }
            count[0][i[0]]--;
            count[1][i[1]]--;
        }

        return ans;
    }

    public static void main(String[] args) {
        MostStonesRemovedWithSameRowORColumn stone = new MostStonesRemovedWithSameRowORColumn();
        int[][] stones = {{0, 0}, {0, 2}, {1, 3}, {3, 1}, {3, 2}, {4, 3}};
        int n = 6;
        System.out.println(stone.removeTheStones(n, stones));
    }
}
