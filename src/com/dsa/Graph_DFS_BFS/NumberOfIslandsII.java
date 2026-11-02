package com.dsa.Graph_DFS_BFS;

import java.util.Arrays;

public class NumberOfIslandsII {

    public NumberOfIslandsII(){}

    private int[] getNumberOfIslands(int n , int m , int k , int[][] ops){
        if(ops.length == 0 )
            return new int[]{};
        int[][] sea = new int[n][m];
        int[][] dirs = {{-1,0},{0,1},{1,0},{0,-1}};

        int[] ans = new int[k];
        int count = 0;
        for(int x = 0;x < ops.length;x++){
            boolean isNewLand = true;
            for(int[] dir : dirs){
                int i = ops[x][0]+ dir[0];
                int j = ops[x][1]+ dir[1];
                if(i >= 0 && j >= 0 && i < n && j < m && sea[i][j] == 1){
                    isNewLand = false;
                    break;
                }
            }
            sea[ops[x][0]][ops[x][1]] = 1;
            if(isNewLand)
                count++;
            ans[x] = count;
        }
        return ans;
    }
    public static void main(String[] args) {
        int n = 4; int m = 5; int k = 4;
        int[][] ops = {{1,1},{0,1},{3,3},{3,4}};
        NumberOfIslandsII numberOfIslandsII = new NumberOfIslandsII();
        System.out.println(Arrays.toString(numberOfIslandsII.getNumberOfIslands(n, m, k, ops)));
    }
}
