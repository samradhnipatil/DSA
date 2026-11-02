package com.dsa.Graph_DFS_BFS;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AccountMerge {

    public final int[] rank;
    public final int[] parent;
    public AccountMerge(int n){
        rank = new int[n+1];
        parent = new int[n+1];

        for(int i = 0 ; i <= n; i++){
            rank[i] = 0;
            parent[i] = i;
        }
    }

    private int getParent(int u){
        if(parent[u] == u)
            return u;
        return parent[u] = getParent(parent[u]);
    }

    private ArrayList<ArrayList<String>> mergeTheAccount(String[][] mails){
        HashMap<String, Integer> map = new HashMap<>();
        for(int j = 0; j < mails.length; j++) {
            for(int i = 1; i < mails[j].length; i++) {
                if(map.containsKey(mails[j][i])){
                    int pv = getParent(j);
                    int pu =  getParent(map.get(mails[j][i]));

                    if(pv != pu){
                        if(rank[pu] > rank[pv])
                            parent[pv] = pu;
                        else if(rank[pv]> rank[pu])
                            parent[pu] = pv;
                        else {
                            parent[pv] = pu;
                            rank[pu]++;
                        }
                    }
                }
                else {
                    map.put(mails[j][i], getParent(j));
                }
            }
        }

        ArrayList<ArrayList<String>> ans = new ArrayList<>();
        for(int i = 0; i < mails.length; i++){
            ans.add(new ArrayList<>());
        }
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            int val = entry.getValue();
            if(ans.get(val).isEmpty()){
                ans.get(val).add(mails[val][0]);
            }
            ans.get(val).add(entry.getKey());
        }

        for(int i = 0; i< ans.size(); i++){
            if(ans.get(i).isEmpty())
                ans.remove(i);
        }
        return ans;
    }

    public static void main(String[] args) {
        String[][] mails = {{ "John","johnsmith@mail.com","john_newyork@mail.com"}, {"John","johnsmith@mail.com","john00@mail.com"},
                {"Mary","mary@mail.com"}, {"John","johnnybravo@mail.com"}};

        AccountMerge merge =  new AccountMerge(mails.length);
        System.out.println(merge.mergeTheAccount(mails));
    }
}
