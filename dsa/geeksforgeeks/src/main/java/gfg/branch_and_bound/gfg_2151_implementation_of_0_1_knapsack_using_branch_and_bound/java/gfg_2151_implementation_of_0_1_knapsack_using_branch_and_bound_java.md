[← Back to topic](../../branch_and_bound_README.md)

# Implementation Of 0 1 Knapsack Using Branch And Bound (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/implementation-of-0-1-knapsack-using-branch-and-bound/](https://www.geeksforgeeks.org/implementation-of-0-1-knapsack-using-branch-and-bound/)

---

Given two arrays****v[]**** and****w[]**** that represent values and weights associated with n items respectively. Find out the maximum value subset(Maximum Profit) of ****v[]**** such that the sum of the weights of this subset is smaller than or equal to Knapsack capacity ****Cap(W)****.

****Note:**** The constraint here is we can either put an item completely into the bag or cannot put it at all. It is not possible to put a part of an item into the bag.

****Example:****

> ****Input:**** N = 3, W = 4, v[] = {1, 2, 3}, w[] = {4, 5, 1}  
> ****Output:**** 3  
> ****Explanation:**** There are two items which have weight less than or equal to 4. If we select the item with weight 4, the possible profit is 1. And if we select the item with weight 1, the possible profit is 3. So the maximum possible profit is 3. Note that we cannot put both the items with weight 4 and 1 together as the capacity of the bag is 4.
> 
> ****Input:**** N = 3, W = 4, v[] = {2, 3.14, 1.98, 5, 3}, w[] = {40, 50, 100, 95, 30}  
> ****Output:**** 235

## _Implementation of 0/1 Knapsack using Branch and Bound:_

We strongly recommend to refer below post as a prerequisite for this. [Branch and Bound | Set 1 (Introduction with 0/1 Knapsack)](https://www.geeksforgeeks.org/dsa/0-1-knapsack-using-branch-and-bound/) We discussed different approaches to solve above problem and saw that the Branch and Bound solution is the best suited method when item weights are not integers. In this post implementation of Branch and Bound method for 0/1 knapsack problem is discussed. 

![0-1-Knapsack-using-Branch-and-Bound3](./images/gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound_diagram_1.jpg)Implementation of 0/1 Knapsack using Branch and Bound

###  _****How to find bound for every node for 0/1 Knapsack?****_

The idea is to use the fact that the [Greedy approach](https://www.geeksforgeeks.org/dsa/fractional-knapsack-problem/) provides the best solution for Fractional Knapsack problem. To check if a particular node can give us a better solution or not, we compute the optimal solution (through the node) using Greedy approach. If the solution computed by Greedy approach itself is more than the best so far, then we can't get a better solution through the node. 

****Algorithm:****

  * Sort all items in decreasing order of ratio of value per unit weight so that an upper bound can be computed using Greedy Approach.
  * Initialize maximum profit, maxProfit = 0
  * Create an empty queue, Q.
  * Create a dummy node of decision tree and enqueue it to Q. Profit and weight of dummy node are 0.
  * Do following while Q is not empty.
    * Extract an item from Q. Let the extracted item be u.
    * Compute profit of next level node. If the profit is more than maxProfit, then update maxProfit.
    * Compute bound of next level node. If bound is more than maxProfit, then add next level node to Q.
    * Consider the case when next level node is not considered as part of solution and add a node to queue with level as next, but weight and profit without considering next level nodes.

Following is implementation of above idea. 

  
**Output**

****Time complexity:**** O(2n) because the while loop runs n times, and inside the while loop, there is another loop that also runs n times in the worst case.  
****Auxiliary Space**** : O(n) because the queue stores the nodes, and in the worst case, all nodes are stored, so the size of the queue is proportional to the number of items, which is n.

---

## Java Solutions

### Approach 1 — [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach1.java`](./Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach1.java)

```java
import java.util.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Item {
    float weight;
    int value;

    Item(float weight, int value) {
        this.weight = weight;
        this.value = value;
    }
}

class Node {
    int level, profit, bound;
    float weight;

    Node(int level, int profit, float weight) {
        this.level = level;
        this.profit = profit;
        this.weight = weight;
    }
}

public class Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach1 {
    static Comparator<Item> itemComparator = (a, b) -> {
        double ratio1 = (double) a.value / a.weight;
        double ratio2 = (double) b.value / b.weight;
        // Sorting in decreasing order of value per unit weight
        return Double.compare(ratio2, ratio1); 
    };

    static int bound(Node u, int n, int W, Item[] arr) {
        if (u.weight >= W)
            return 0;

        int profitBound = u.profit;
        int j = u.level + 1;
        float totalWeight = u.weight;

        while (j < n && totalWeight + arr[j].weight <= W) {
            totalWeight += arr[j].weight;
            profitBound += arr[j].value;
            j++;
        }

        if (j < n)
            profitBound += (int) ((W - totalWeight) * arr[j].value / arr[j].weight);

        return profitBound;
    }

    static int knapsack(int W, Item[] arr, int n) {
        Arrays.sort(arr, itemComparator);
        PriorityQueue<Node> priorityQueue = 
          new PriorityQueue<>((a, b) -> Integer.compare(b.bound, a.bound));
        Node u, v;

        u = new Node(-1, 0, 0);
        priorityQueue.offer(u);

        int maxProfit = 0;

        while (!priorityQueue.isEmpty()) {
            u = priorityQueue.poll();

            if (u.level == -1)
                v = new Node(0, 0, 0);
            else if (u.level == n - 1)
                continue;
            else
                v = new Node(u.level + 1, u.profit, u.weight);

            v.weight += arr[v.level].weight;
            v.profit += arr[v.level].value;

            if (v.weight <= W && v.profit > maxProfit)
                maxProfit = v.profit;

            v.bound = bound(v, n, W, arr);

            if (v.bound > maxProfit)
                priorityQueue.offer(v);

            v = new Node(u.level + 1, u.profit, u.weight);
            v.bound = bound(v, n, W, arr);

            if (v.bound > maxProfit)
                priorityQueue.offer(v);
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int W = 10;
        Item[] arr = {
            new Item(2, 40),
            new Item(3.14f, 50),
            new Item(1.98f, 100),
            new Item(5, 95),
            new Item(3, 30)
        };
        int n = arr.length;

        int maxProfit = knapsack(W, arr, n);
        System.out.println("Maximum possible profit = " + maxProfit);
    }
}
```

### Approach 2 — [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach2.java`](./Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach2.java)

```java
import java.util.*;
public class Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach2   { 
      float   weight ; 
      int   value ; 

      Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach2 ( float   weight ,   int   value )   { 
          this . weight   =   weight ; 
          this . value   =   value ; 
      } 
 }
```

### Approach 3 — [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach3.java`](./Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach3.java)

```java
import java.util.*;
public class Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach3   { 
      int   level ,   profit ,   bound ; 
      float   weight ; 

      Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach3 ( int   level ,   int   profit ,   float   weight )   { 
          this . level   =   level ; 
          this . profit   =   profit ; 
          this . weight   =   weight ; 
      } 
 }
```

### Approach 4 — [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach4.java`](./Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach4.java)

```java
import java.util.*;
public   class   Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach4   { 
      static   Comparator < Item >   itemComparator   =   ( a ,   b )   ->   { 
          double   ratio1   =   ( double )   a . value   /   a . weight ; 
          double   ratio2   =   ( double )   b . value   /   b . weight ; 
          // Sorting in decreasing order of value per unit weight 
          return   Double . compare ( ratio2 ,   ratio1 );   
      }; 

      static   int   bound ( Node   u ,   int   n ,   int   W ,   Item []   arr )   { 
          if   ( u . weight   >=   W ) 
              return   0 ; 

          int   profitBound   =   u . profit ; 
          int   j   =   u . level   +   1 ; 
          float   totalWeight   =   u . weight ; 

          while   ( j   <   n   &&   totalWeight   +   arr [ j ] . weight   <=   W )   { 
              totalWeight   +=   arr [ j ] . weight ; 
              profitBound   +=   arr [ j ] . value ; 
              j ++ ; 
          } 

          if   ( j   <   n ) 
              profitBound   +=   ( int )   (( W   -   totalWeight )   *   arr [ j ] . value   /   arr [ j ] . weight ); 

          return   profitBound ; 
      } 

      static   int   knapsack ( int   W ,   Item []   arr ,   int   n )   { 
          Arrays . sort ( arr ,   itemComparator ); 
          PriorityQueue < Node >   priorityQueue   =   
            new   PriorityQueue <> (( a ,   b )   ->   Integer . compare ( b . bound ,   a . bound )); 
          Node   u ,   v ; 

          u   =   new   Node ( - 1 ,   0 ,   0 ); 
          priorityQueue . offer ( u ); 

          int   maxProfit   =   0 ; 

          while   ( ! priorityQueue . isEmpty ())   { 
              u   =   priorityQueue . poll (); 

              if   ( u . level   ==   - 1 ) 
                  v   =   new   Node ( 0 ,   0 ,   0 ); 
              else   if   ( u . level   ==   n   -   1 ) 
                  continue ; 
              else 
                  v   =   new   Node ( u . level   +   1 ,   u . profit ,   u . weight ); 

              v . weight   +=   arr [ v . level ] . weight ; 
              v . profit   +=   arr [ v . level ] . value ; 

              if   ( v . weight   <=   W   &&   v . profit   >   maxProfit ) 
                  maxProfit   =   v . profit ; 

              v . bound   =   bound ( v ,   n ,   W ,   arr ); 

              if   ( v . bound   >   maxProfit ) 
                  priorityQueue . offer ( v ); 

              v   =   new   Node ( u . level   +   1 ,   u . profit ,   u . weight ); 
              v . bound   =   bound ( v ,   n ,   W ,   arr ); 

              if   ( v . bound   >   maxProfit ) 
                  priorityQueue . offer ( v ); 
          } 

          return   maxProfit ; 
      } 

      public   static   void   main ( String []   args )   { 
          int   W   =   10 ; 
          Item []   arr   =   { 
              new   Item ( 2 ,   40 ), 
              new   Item ( 3.14f ,   50 ), 
              new   Item ( 1.98f ,   100 ), 
              new   Item ( 5 ,   95 ), 
              new   Item ( 3 ,   30 ) 
          }; 
          int   n   =   arr . length ; 

          int   maxProfit   =   knapsack ( W ,   arr ,   n ); 
          System . out . println ( "Maximum possible profit = "   +   maxProfit ); 
      } 
 }
```

### Approach 5 — [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach5.java`](./Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach5.java)

```java
import java.util.*;
public   class   Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach5 
 { 
      public   static   bool   Compare ( Item   a ,   Item   b ) 
      { 
          double   r1   =   ( double ) a . value   /   a . weight ; 
          double   r2   =   ( double ) b . value   /   b . weight ; 
          return   r1   >   r2 ; 
      } 

      public   static   int   Bound ( Node   u ,   int   n ,   int   W ,   Item []   arr ) 
      { 
          if   ( u . weight   >=   W ) 
              return   0 ; 

          int   profitBound   =   u . profit ; 
          int   j   =   u . level   +   1 ; 
          int   totWeight   =   ( int ) u . weight ; 

          while   ( j   <   n   &&   totWeight   +   ( int ) arr [ j ]. weight   <=   W ) 
          { 
              totWeight   +=   ( int ) arr [ j ]. weight ; 
              profitBound   +=   arr [ j ]. value ; 
              j ++ ; 
          } 

          if   ( j   <   n ) 
              profitBound   +=   ( int )(( W   -   totWeight )   *   arr [ j ]. value   /   arr [ j ]. weight ); 

          return   profitBound ; 
      } 

      public   static   int   KnapsackSolution ( int   W ,   Item []   arr ,   int   n ) 
      { 
          Array . Sort < Item > ( arr ,   Compare ); 

          Queue < Node >   q   =   new   Queue < Node > (); 
          Node   u ,   v ; 
          int   maxProfit   =   0 ; 

          u . level   =   - 1 ; 
          u . profit   =   0 ; 
          u . weight   =   0 ; 
          q . Enqueue ( u ); 

          while   ( q . Count   >   0 ) 
          { 
              u   =   q . Dequeue (); 

              if   ( u . level   ==   - 1 ) 
                  v . level   =   0 ; 

              if   ( u . level   ==   n   -   1 ) 
                  continue ; 

              v . level   =   u . level   +   1 ; 
              v . weight   =   u . weight   +   arr [ v . level ]. weight ; 
              v . profit   =   u . profit   +   arr [ v . level ]. value ; 

              if   ( v . weight   <=   W   &&   v . profit   >   maxProfit ) 
                  maxProfit   =   v . profit ; 

              v . bound   =   Bound ( v ,   n ,   W ,   arr ); 

              if   ( v . bound   >   maxProfit ) 
                  q . Enqueue ( v ); 

              v . weight   =   u . weight ; 
              v . profit   =   u . profit ; 
              v . bound   =   Bound ( v ,   n ,   W ,   arr ); 

              if   ( v . bound   >   maxProfit ) 
                  q . Enqueue ( v ); 
          } 

          return   maxProfit ; 
      } 

      public   static   void   Main ( string []   args ) 
      { 
          int   W   =   10 ; 
          Item []   arr   =   new   Item [ 5 ]   {   new   Item   {   weight   =   2 ,   value   =   40   }, 
                                     new   Item   {   weight   =   3.14f ,   value   =   50   }, 
                                     new   Item   {   weight   =   1.98f ,   value   =   100   }, 
                                     new   Item   {   weight   =   5 ,   value   =   95   }, 
                                     new   Item   {   weight   =   3 ,   value   =   30   }   }; 
          int   n   =   arr . Length ; 

          Console . WriteLine ( "Maximum possible profit = {0}" ,   KnapsackSolution ( W ,   arr ,   n )); 
      } 
 }
```

## Tests

- [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach1Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound/java/Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach1Test.java)
- [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach2Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound/java/Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach2Test.java)
- [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach3Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound/java/Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach3Test.java)
- [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach4Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound/java/Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach4Test.java)
- [`Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach5Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound/java/Solution2151_ImplementationOf01KnapsackUsingBranchAndBound_Approach5Test.java)
