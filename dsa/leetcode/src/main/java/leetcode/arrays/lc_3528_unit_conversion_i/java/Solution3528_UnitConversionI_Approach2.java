package leetcode.arrays.lc_3528_unit_conversion_i.java;

// Problem: Unit Conversion I
// Approach 2/3: BFS : O(N)~ similar to Dijkstra's algo 
// Source: https://leetcode.com/problems/unit-conversion-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3528 - Unit Conversion I (Medium)
 *
 * There are n types of units indexed from 0 to n - 1. You are given a 2D integer array conversions of
 * length n - 1, where conversions[i] = [sourceUnit_i, targetUnit_i, conversionFactor_i]. This indicates
 * that a single unit of type sourceUnit_i is equivalent to conversionFactor_i units of type targetUnit_i.
 *
 * Return an array baseUnitConversion of length n, where baseUnitConversion[i] is the number of units of
 * type i equivalent to a single unit of type 0. Since the answer may be large, return each
 * baseUnitConversion[i] modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: conversions = [[0,1,2],[1,2,3]]
 *
 * Output: [1,2,6]
 *
 * Explanation:
 *
 * - Convert a single unit of type 0 into 2 units of type 1 using conversions[0].
 *
 * - Convert a single unit of type 0 into 6 units of type 2 using conversions[0], then conversions[1].
 *
 * Example 2:
 *
 * Input: conversions = [[0,1,2],[0,2,3],[1,3,4],[1,4,5],[2,5,2],[4,6,3],[5,7,4]]
 *
 * Output: [1,2,3,8,10,6,30,24]
 *
 * Explanation:
 *
 * - Convert a single unit of type 0 into 2 units of type 1 using conversions[0].
 *
 * - Convert a single unit of type 0 into 3 units of type 2 using conversions[1].
 *
 * - Convert a single unit of type 0 into 8 units of type 3 using conversions[0], then conversions[2].
 *
 * - Convert a single unit of type 0 into 10 units of type 4 using conversions[0], then conversions[3].
 *
 * - Convert a single unit of type 0 into 6 units of type 5 using conversions[1], then conversions[4].
 *
 * - Convert a single unit of type 0 into 30 units of type 6 using conversions[0], conversions[3], then
 * conversions[5].
 *
 * - Convert a single unit of type 0 into 24 units of type 7 using conversions[1], conversions[4], then
 * conversions[6].
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - conversions.length == n - 1
 *
 * - 0 <= sourceUnit_i, targetUnit_i < n
 *
 * - 1 <= conversionFactor_i <= 10^9
 *
 * - It is guaranteed that unit 0 can be converted into any other unit through a unique combination of
 * conversions without using any conversions in the opposite direction.
 */
public class Solution3528_UnitConversionI_Approach2 {
    int[] solve(List<int[]>[] g,int src){

        Queue<int[]> q = new LinkedList<int[]>();
        q.offer(new int[]{src,1});

        int[] dist = new int[g.length];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src] = 1;

        int mod = (int)(1e9+7);

        while(!q.isEmpty()){
            int[] top = q.poll();

            for(int[] adj:g[top[0]]){

                int w =(int) (((long)top[1]*adj[1])%mod);

                if(w<dist[adj[0]]){
                    dist[adj[0]] = w;
                    q.offer(new int[]{adj[0],w});
                }
            }
        }
        return dist;
    }
    public int[] baseUnitConversions(int[][] conversions) {
        int n = conversions.length+1;
        List<int[]>[] g= new List[n];

        for(int i = 0;i<n;i++)
            g[i] = new ArrayList<int[]>();

        for(int[] e:conversions){
            g[e[0]].add(new int[]{e[1],e[2]});
        }

        int[] dist = solve(g,0);
        return dist;
    }
}
