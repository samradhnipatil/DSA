package com.dsa.Graph_DFS_BFS;
import java.util.*;

public class MakingALargeIsland {

    public int[] size ;
    public int[] parent;

    public MakingALargeIsland(int n){
        size = new int[n];
        parent = new int[n];

        for(int i = 0 ; i < n; i++){
            parent[i] = i;
            size[i] = 1;
        }
    }

    private void getParent(int[][] sea, int i, int j, int[][] dirs, int[][] vis){
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{i, j});
        vis[i][j] = 1;
        int p = i * sea[0].length + j;
        while(!queue.isEmpty()) {
            int[] t = queue.poll();
            for(int[] dir : dirs) {
                int x = t[0] + dir[0];
                int y = t[1] + dir[1];
                if( x >= 0 && y >= 0 && x < sea.length && y < sea[0].length && sea[x][y] == 1 && vis[x][y] != 1) {
                    int p1 = x * sea[0].length + y;
                    parent[p1] = p;
                    size[p]++;
                    vis[x][y] = 1;
                    queue.add(new int[]{x,y});
                }
            }
        }
    }

    private int expandTheLand(int[][] sea) {
        Queue<int[]> zeros = new LinkedList<>();
        int[][] dirs = {{-1,0}, {0,1},{1,0},{0,-1}};
        int[][] vis = new int[sea.length][sea[0].length];

        for(int i = 0; i < sea.length; i++) {
            for(int j = 0; j < sea[0].length; j++) {
                if(sea[i][j] == 1 && vis[i][j] != 1) {
                    getParent(sea, i, j, dirs, vis);
                }
                else if(sea[i][j] == 0 && vis[i][j] != 1) {
                    zeros.add(new int[]{i, j});
                }
            }
        }

        int max = Integer.MIN_VALUE;

        while(!zeros.isEmpty()){
            int[] t = zeros.poll();
            HashSet<Integer> set = new HashSet<>();
            int total = 0;
            for( int[] dir : dirs){
                int x = t[0] + dir[0];
                int y = t[1] + dir[1];

                if( x >= 0 && y >= 0 && x < sea.length && y < sea[0].length && sea[x][y] == 1) {
                    int p = x * sea[0].length + y;
                    set.add(parent[p]);
                }
            }

            for(int i : set) {
                total += size[i];
            }
            max = Math.max(max, total+1);
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] sea = {{1,1,0,1,1},
                       {0,0,0,0,0},
                       {1,1,0,1,1},
                       {1,0,1,1,1},
                       {1,0,0,0,1}};

        int n = sea.length * sea[0].length;

        MakingALargeIsland makingALargeIsland = new MakingALargeIsland(n);
        System.out.println(makingALargeIsland.expandTheLand(sea));
    }
}
