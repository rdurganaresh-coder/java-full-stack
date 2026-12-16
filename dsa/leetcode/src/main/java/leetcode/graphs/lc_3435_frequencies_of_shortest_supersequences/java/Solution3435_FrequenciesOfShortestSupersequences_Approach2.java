package leetcode.graphs.lc_3435_frequencies_of_shortest_supersequences.java;

// Problem: Frequencies of Shortest Supersequences
// Approach 2/2: JAVA || Easy Implementation
// Source: https://leetcode.com/problems/frequencies-of-shortest-supersequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3435 - Frequencies of Shortest Supersequences (Hard)
 *
 * You are given an array of strings words. Find all shortest common supersequences (SCS) of words that are
 * not permutations of each other.
 *
 * A shortest common supersequence is a string of minimum length that contains each string in words as a
 * subsequence.
 *
 * Return a 2D array of integers freqs that represent all the SCSs. Each freqs[i] is an array of size 26,
 * representing the frequency of each letter in the lowercase English alphabet for a single SCS. You may
 * return the frequency arrays in any order.
 *
 * Example 1:
 *
 * Input: words = ["ab","ba"]
 *
 * Output: [[1,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0],[2,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0
 * ,0,0,0,0,0]]
 *
 * Explanation:
 *
 * The two SCSs are "aba" and "bab". The output is the letter frequencies for each one.
 *
 * Example 2:
 *
 * Input: words = ["aa","ac"]
 *
 * Output: [[2,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]]
 *
 * Explanation:
 *
 * The two SCSs are "aac" and "aca". Since they are permutations of each other, keep only "aac".
 *
 * Example 3:
 *
 * Input: words = ["aa","bb","cc"]
 *
 * Output: [[2,2,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]]
 *
 * Explanation:
 *
 * "aabbcc" and all its permutations are SCSs.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 256
 *
 * - words[i].length == 2
 *
 * - All strings in words will altogether be composed of no more than 16 unique lowercase letters.
 *
 * - All strings in words are unique.
 */
public class Solution3435_FrequenciesOfShortestSupersequences_Approach2 {
    // Credit : https://youtu.be/cQwZPDBN2To?feature=shared
    public static ArrayList<Integer>gr[];
    public List<List<Integer>> supersequences(String[] words) {
        HashMap<Character,Integer>hs=new HashMap<>();
        int id=0;
        for(String x:words){
            if(!hs.containsKey(x.charAt(0))){
                hs.put(x.charAt(0),id);
                id++;
            }
            if(!hs.containsKey(x.charAt(1))){
                hs.put(x.charAt(1),id);
                id++;
            }
        }
        int n=hs.size();
        char chars[]=new char[n];
        for(var x:hs.entrySet()){
            chars[x.getValue()]=x.getKey();
        }
        gr=new ArrayList[n];
        for(int i=0;i<n;i++){
            gr[i]=new ArrayList<>();
        }
        for(String x:words){
            int u=hs.get(x.charAt(0)),v=hs.get(x.charAt(1));
            gr[u].add(v);
        }
        List<List<Integer>>ans=new ArrayList<>();
        if(!cycle(n,0)){
            List <Integer>all=new ArrayList<>();
            for(int i=0;i<26;i++){
                all.add(0);
            }
            for(int i=0;i<n;i++){
                all.set((chars[i]-'a'),1);
            }
            ans.add(all);
            return ans;
        }
        int len=Integer.MAX_VALUE;
        for(int i=1;i<(1<<n);i++){
            int tl=0,tmp=i;
            while(tmp>0){
                tl+=(tmp&1);
                tmp=tmp>>1;
            }
            if(tl>len)continue;
            if(!cycle(n,i)){
                if(tl<len){
                    len=tl;
                    ans=new ArrayList<>();
                }
                int fr[]=new int[26];
                for(int p=0;p<n;p++){
                    int index=chars[p]-'a';
                    if((i&(1<<p))!=0){
                        fr[index]=2;
                    }else{
                        fr[index]=1;
                    }
                }
                List<Integer>all=new ArrayList<>();
                for(int p=0;p<26;p++){
                    all.add(fr[p]);
                }
                ans.add(all);
            }
        }
        return ans;

    }
    public static boolean vis[];
    public static boolean cycle(int n,int mask){
        for(int i=0;i<n;i++){
            if((mask&(1<<i))!=0){
                continue;
            }
            vis=new boolean[n];
            if(helper(i,mask)){
                return true;
            }
        }
        return false;
    }
    public static boolean helper(int curr, int mask){
        vis[curr]=true;
        for(int i=0;i<gr[curr].size();i++){
            int v=gr[curr].get(i);
            if((mask&(1<<v))!=0){
                continue;
            }
            if(vis[v]){
                return true;
            }
            if(helper(v,mask)){
                return true;
            }
        }
        vis[curr]=false;
        return false;
    }
}
