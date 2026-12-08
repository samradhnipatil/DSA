package com.dsa.Graph_DFS_BFS;

import java.util.*;

public class BridgesInGraph {

    public BridgesInGraph(){}
    private int timer =  1;
    private void DFS(int node , int parent, int[][] adj,int[] ins, int[] low, int[] vis, ArrayList<ArrayList<Integer>> dfs) {

        ins[node] = timer;
        low[node] = timer;
        timer++;
        vis[node] = 1;

        for(int n : adj[node]) {
            if(n == parent)
                continue;
            if(vis[n] != 1){
                DFS(n, node, adj, ins, low, vis, dfs);
                low[node] = Math.min(low[node], low[n]);
                if(low[n] > ins[node]) {
                    ArrayList<ArrayList<Integer>> bridge = new ArrayList<>();
                    bridge.add(new ArrayList<>(Arrays.asList(n, node)));
                    dfs.addAll(bridge);
                }
            }
            else {
                low[node] = Math.min(low[node], low[n]);
            }
        }
    }

    public static void main(String[] args) {
        int[][] adj = {{},{2,4},{1,3},{2,4},{1,3,5},{4,6},{5,7,9},{6,8},{7,9,10},{6,8},{8,11,12},{10,12},{10,11}};
        int v = 12;
        int[] ins = new int[v+1];
        int[] low = new int[v+1];
        int[] vis = new int[v+1];
        int node = 1;
        ArrayList<ArrayList<Integer>> dfs = new ArrayList<>();

        BridgesInGraph bridgesInGraph = new BridgesInGraph();
        bridgesInGraph.DFS(node, -1, adj, ins, low, vis, dfs);
        System.out.println(dfs);
    }
}
