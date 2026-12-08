package com.dsa.Graph_DFS_BFS;
import java.util.*;

public class KosarajusAlgorithm {

    private void dfs(int i, ArrayList<ArrayList<Integer>> edges, int[] vis, Stack<Integer> stack) {
        vis[i] = 1;
        for(int edge : edges.get(i)) {
            if(vis[edge] != 1){
                dfs(edge, edges, vis, stack);
            }
        }
        stack.add(i);
    }

    private void dfsRev(int i, ArrayList<ArrayList<Integer>> edges, int[] vis) {
        vis[i] = 1;
        for(int edge : edges.get(i)) {
            if(vis[edge] != 1){
                dfsRev(edge, edges, vis);
            }
        }
    }

    private int getStronglyConnectedComponents(ArrayList<ArrayList<Integer>> edges){
        Stack<Integer> stack = new Stack<Integer>();
        int[] vis = new int[edges.size()];
        for(int i = 0; i < edges.size() ; i++) {
            if(vis[i] != 1){
                dfs(i, edges,vis, stack);
            }
        }

        // Reverse the graph
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
        for(int i = 0; i < edges.size(); i++){
            rev.add(new ArrayList<Integer>());
        }

        for(int i = 0; i < edges.size(); i++) {
            for(int j : edges.get(i)) {
                rev.get(j).add(i);
            }
        }

        Arrays.fill(vis, 0);
        int scc =  0;
        while(!stack.isEmpty()) {
            int n = stack.pop();
            if( vis[n] != 1){
                scc++;
                dfsRev(n, rev, vis);
            }
        }

        return scc;
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> edges = new ArrayList<>();
        edges.add( new ArrayList<>(Arrays.asList(2,3)));
        edges.add( new ArrayList<>(Arrays.asList(0)));
        edges.add( new ArrayList<>(Arrays.asList(1)));
        edges.add( new ArrayList<>(Arrays.asList(4)));
        edges.add( new ArrayList<>());

        KosarajusAlgorithm kosarajusAlgorithm = new KosarajusAlgorithm();
        System.out.println(kosarajusAlgorithm.getStronglyConnectedComponents(edges));
    }

}
