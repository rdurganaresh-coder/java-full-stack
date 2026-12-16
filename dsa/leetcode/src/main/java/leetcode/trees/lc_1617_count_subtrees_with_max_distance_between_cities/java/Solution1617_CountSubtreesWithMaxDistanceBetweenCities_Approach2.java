package leetcode.trees.lc_1617_count_subtrees_with_max_distance_between_cities.java;

// Problem: Count Subtrees With Max Distance Between Cities
// Approach 2/2: Adjacency matrix, Dynamic Programming , Graph Traversal  , Bit Manipulation ..
// Source: https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/

import java.util.*;

import java.util.Arrays; 
 
/**
 * [PROBLEM STATEMENT]
 * #1617 - Count Subtrees With Max Distance Between Cities (Hard)
 *
 * There are n cities numbered from 1 to n. You are given an array edges of size n-1, where edges[i] = [u_i,
 * v_i] represents a bidirectional edge between cities u_i and v_i. There exists a unique path between each
 * pair of cities. In other words, the cities form a tree.
 *
 * A subtree is a subset of cities where every city is reachable from every other city in the subset, where
 * the path between each pair passes through only the cities from the subset. Two subtrees are different if
 * there is a city in one subtree that is not present in the other.
 *
 * For each d from 1 to n-1, find the number of subtrees in which the maximum distance between any two
 * cities in the subtree is equal to d.
 *
 * Return an array of size n-1 where the d^th element (1-indexed) is the number of subtrees in which the
 * maximum distance between any two cities is equal to d.
 *
 * Notice that the distance between the two cities is the number of edges in the path between them.
 *
 * Example 1:
 *
 * Input: n = 4, edges = [[1,2],[2,3],[2,4]]
 * Output: [3,4,0]
 * Explanation:
 * The subtrees with subsets {1,2}, {2,3} and {2,4} have a max distance of 1.
 * The subtrees with subsets {1,2,3}, {1,2,4}, {2,3,4} and {1,2,3,4} have a max distance of 2.
 * No subtree has two nodes where the max distance between them is 3.
 *
 * Example 2:
 *
 * Input: n = 2, edges = [[1,2]]
 * Output: [1]
 *
 * Example 3:
 *
 * Input: n = 3, edges = [[1,2],[2,3]]
 * Output: [2,1]
 *
 * Constraints:
 *
 * - 2 <= n <= 15
 *
 * - edges.length == n-1
 *
 * - edges[i].length == 2
 *
 * - 1 <= u_i, v_i <= n
 *
 * - All pairs (u_i, v_i) are distinct.
 */
public class Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2 {  
    public static int[][] matrix ;    
    public static int[][] resonance ;    
    public static int[][] reference ;   
    public static int[] visited  ;  
    static {
        int spans=  (int)Math.pow(2,15) ; 
         reference = new int[spans][15] ; 
        for (int fc=0;fc<spans;fc++){
            int[] phase = convert (fc,15) ; 
            reference[fc] = phase ;  
        } 
    //    System.out.println (Arrays.deepToString (reference)) ; 
    }
    public static void traverse(int index){
        Queue<int[]> elements = new LinkedList<int[]>()   ; 
        elements.offer (new int[]{index,0}) ; 
        resonance[index][index] = 0 ; 
         while(elements.size()>0){
            int[] phase  = elements.element() ; 
            elements.poll() ; 
            int[] sequence =  matrix[phase[0]] ; 
            for(int fc=0;fc<sequence.length;fc++){
                int temps = fc;  
                if(sequence[temps]!=-2){
                    if(resonance[index][temps]<=phase[1]+1){continue ; } 
                    resonance[index][temps] = phase[1]+1 ; 
                    elements.offer ( new int[]{temps,phase[1]+1})  ;
                }
            }
         }
    }  
    public static int[] convert(int initial,int range){
        int[] theta = new int[range] ; 
        int index = 0  ;  
        int delta = initial ; 
        while(delta>0){
            theta[index] = delta%2 ; 
            delta = delta/2  ; 
            index = index+1 ;  
        } 
        return  theta ; 
    }
    public int[] countSubgraphsForEachDiameter(int n, int[][] edges) {
        int range = (int)Math.pow(2,n ) ;        
        int[] dynamics = new int[range ] ;
       // int [][] dynamics = new int[n][range ] ;   
        resonance = new int[n][ n] ;  //[range][range] ; 
        matrix = new int[n][n] ;    
        visited = new int[n] ; 
        for(int fe=n-1;fe>=0;fe--){ 
            Arrays.fill(matrix[fe],-2) ;   
            Arrays.fill(resonance[fe],n*n) ; 
            visited[fe] = -2 ;  
        } 
        for(int fe=0;fe<edges.length;fe++){
            int[] phase = edges[fe]  ;
            matrix[phase[1]-1][phase[0]-1] = -1 ; 
            matrix[phase[0]-1][phase[1]-1] = -1 ; 
        }   
        for(int fe=n-1;fe>=0;fe--){
            traverse(fe) ;   
         //   Arrays.fill(dynamics[fe],-2) ; 
        }  
    System.out.println(Arrays.deepToString (resonance)) ; 
       // dynamics[0][0] = -1 ;   
       Arrays.fill (dynamics,-1) ;  
       // dynamics[0] = 0 ;    
       Queue<Integer> capacitor = new LinkedList<Integer>() ; 
    capacitor.offer (Integer.valueOf(n-1)) ; 
  //   int[] visited = new int 
  visited[n-1]  =  -1 ; 
        while(capacitor.size()>0){
        Integer temps = capacitor.element() ;
     //  for(int fc=n-1;fc>=0;fc--){  
          //  dynamics[fc] =  
          capacitor.poll() ; 
          int previousC = (int)Math.pow(2,temps);  //fc) ; 
        dynamics[previousC] = 0 ; 
            for(int fe=range-1;fe>=0;fe--){
                if(dynamics[fe]!=-1){
                    int[] previous = reference[fe] ;   
                    boolean predicate = false ;  
                    int  delta = 0 ;   
        //            System.out.println(Arrays.toString(previous))  ; 
                     for(int fg=n-1;fg>=0;fg--){    
                        if(previous[fg]==1){
                        if(resonance[fg][temps]==1){predicate = true ; }  
                        delta = Math.max(resonance[fg][temps],delta) ;//(matrix[fg][fc],delta) ; }
                    }  }
                    if(predicate==true|fe==0){   
                         dynamics[fe|previousC] =  delta ;  
                    }
                }
            }  
            for(int fg=n-1;fg>=0;fg--){
               // int  temps = fg ; 
                if(matrix[temps][fg]==-1){
                    if(visited[fg]!=-1){
                        visited[fg] = -1  ;  
                        capacitor.offer(Integer.valueOf(fg)) ;
                      //  elements.offer(Integer.valueOf(fg)) ;
                    }  
                }
            }
        }   
      //  System.out.println(Arrays.toString(dynamics)) ;  
      int[] inductor = new int[n-1] ; 
      for(int fe=range-1;fe>=0;fe--){
        if(dynamics[fe]>=1){
            inductor[dynamics[fe]-1]++ ; 
        }
      }
        return inductor ;  // matrix[n-1] ; 
     }
}
