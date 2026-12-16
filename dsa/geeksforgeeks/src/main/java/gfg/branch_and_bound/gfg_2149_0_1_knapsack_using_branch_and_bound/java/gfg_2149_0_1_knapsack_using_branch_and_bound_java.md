[← Back to topic](../../branch_and_bound_README.md)

# 0 1 Knapsack Using Branch And Bound (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/0-1-knapsack-using-branch-and-bound/](https://www.geeksforgeeks.org/0-1-knapsack-using-branch-and-bound/)

---

Given two arrays ****v[]**** and ****w[]**** that represent ****values**** and ****weights**** associated with ****n**** items respectively. Find out the maximum value subset(Maximum Profit) of ****v[]**** such that the sum of the weights of this subset is smaller than or equal to Knapsack capacity ****W****.

****Note:**** The constraint here is we can either put an item completely into the bag or cannot put it at all [It is not possible to put a part of an item into the bag.

> ****Input:**** N = 3, W = 4, v[] = {1, 2, 3}, w[] = {4, 5, 1}  
> ****Output:**** 3  
> ****Explanation:**** There are two items which have weight less than or equal to 4. If we select the item with weight 4, the possible profit is 1. And if we select the item with weight 1, the possible profit is 3. So the maximum possible profit is 3. Note that we cannot put both the items with weight 4 and 1 together as the capacity of the bag is 4.
> 
> ****Input:**** N = 5, W = 10, v[] = {40, 50, 100, 95, 30}, w[] = {2, 3.14, 1.98, 5, 3}  
> ****Output:**** 235

##  _Branch and Bound Algorithm:_

> Branch and bound is an algorithm design paradigm which is generally used for solving combinatorial optimization problems. These problems typically exponential in terms of time complexity and may require exploring all possible permutations in worst case. Branch and Bound solve these problems relatively quickly. 

Firstly ____ let us explore all approaches for this problem.

### _1\. 0/1 Knapsack using_[ _Greedy Approach_](https://www.geeksforgeeks.org/dsa/greedy-algorithms/) _:_

> A [****Greedy**** approach](https://www.geeksforgeeks.org/dsa/fractional-knapsack-problem/) is to pick the items in decreasing order of value per unit weight. The Greedy approach works only for [fractional knapsack](https://www.geeksforgeeks.org/dsa/fractional-knapsack-problem/) problem and may not produce correct result for [0/1 knapsack](https://www.geeksforgeeks.org/dsa/0-1-knapsack-problem-dp-10/).

### _2\. 0/1 Knapsack using_[ _Dynamic Programming (DP)_](https://www.geeksforgeeks.org/competitive-programming/dynamic-programming/)_:_

> We can use [****D**** ynamic ****P**** rogramming (****DP****) for 0/1 Knapsack problem](https://www.geeksforgeeks.org/dsa/0-1-knapsack-problem-dp-10/). In DP, we use a 2D table of size n x W. The ****DP Solution doesn't work if item weights are not integers****.

### _3\. 0/1 Knapsack using Brute Force:_

> Since DP solution doesn't always work just like in case of non-integer weight, a solution is to use Brute Force. With ****n**** items, there are ****2n**** solutions to be generated, check each to see if they satisfy the constraint, save maximum solution that satisfies constraint. This solution can be expressed as tree.

![Knapsack-using-Branch-and-Bound](./images/gfg_2149_0_1_knapsack_using_branch_and_bound_diagram_1.jpg)0/1 Knapsack using Brute Force

###  _4\. 0/1 Knapsack using_[ _Backtracking_](https://www.geeksforgeeks.org/dsa/introduction-to-backtracking-2/) _:_

> We can use ****Backtracking**** to optimize the Brute Force solution. In the tree representation, we can do DFS of tree. If we reach a point where a solution no longer is feasible, there is no need to continue exploring. In the given example, backtracking would be much more effective if we had even more items or a smaller knapsack capacity.

![0-1-Knapsack-using-Branch-and-Bound](./images/gfg_2149_0_1_knapsack_using_branch_and_bound_diagram_2.jpg)0/1 Knapsack using Backtracking

###  _5\. 0/1 Knapsack using Branch and Bound:_

> The backtracking based solution works better than brute force by ignoring infeasible solutions. We can do better (than backtracking) if we know a bound on best possible solution subtree rooted with every node. If the best in subtree is worse than current best, we can simply ignore this node and its subtrees. So we compute bound (best solution) for every node and compare the bound with current best solution before exploring the node. 

![0-1-Knapsack-using-Branch-and-Bound3](./images/gfg_2149_0_1_knapsack_using_branch_and_bound_diagram_3.jpg)0/1 Knapsack using Branch and Bound

##  _How to find bound for every node for 0/1 Knapsack?_

> The idea is to use the fact that the Greedy approach provides the best solution for Fractional Knapsack problem. To check if a particular node can give us a better solution or not, we compute the optimal solution (through the node) using Greedy approach. If the solution computed by Greedy approach itself is more than the best so far, then we can’t get a better solution through the node. 

Follow the steps to implement the above idea:

  * Sort all items in decreasing order of ratio of value per unit weight so that an upper bound can be computed using Greedy Approach.
  * Initialize maximum profit, ****maxProfit = 0**** , create an empty queue, ****Q**** , and create a dummy node of decision tree and enqueue it to ****Q****. Profit and weight of dummy node are ****0****.
  * Do following while ****Q**** is not empty.
    * Extract an item from ****Q****. Let the extracted item be ****u****.
    * Compute profit of next level node. If the profit is more than ****maxProfit**** , then update ****maxProfit****.
    * Compute bound of next level node. If bound is more than ****maxProfit**** , then add next level node to ****Q****.
    * Consider the case when next level node is not considered as part of solution and add a node to queue with level as next, but weight and profit without considering next level nodes. 

Below is the implementation of above approach:

  
**Output**

****Time Complexity: O(2********N********)****  
****Auxiliary Space: O(N)****

Branch and bound is very useful technique for searching a solution but in worst case, we need to fully calculate the entire tree. At best, we only need to fully calculate one path through the tree and prune the rest of it.

---

## Java Solutions

### Approach 1 — [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach1.java`](./Solution2149_Problem01KnapsackUsingBranchAndBound_Approach1.java)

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

public class Solution2149_Problem01KnapsackUsingBranchAndBound_Approach1 {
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

### Approach 2 — [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach2.java`](./Solution2149_Problem01KnapsackUsingBranchAndBound_Approach2.java)

```java
import java.util.*;
public class Solution2149_Problem01KnapsackUsingBranchAndBound_Approach2   { 
      float   weight ; 
      int   value ; 

      Solution2149_Problem01KnapsackUsingBranchAndBound_Approach2 ( float   weight ,   int   value )   { 
          this . weight   =   weight ; 
          this . value   =   value ; 
      } 
 }
```

### Approach 3 — [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach3.java`](./Solution2149_Problem01KnapsackUsingBranchAndBound_Approach3.java)

```java
import java.util.*;
public class Solution2149_Problem01KnapsackUsingBranchAndBound_Approach3   { 
      int   level ,   profit ,   bound ; 
      float   weight ; 

      Solution2149_Problem01KnapsackUsingBranchAndBound_Approach3 ( int   level ,   int   profit ,   float   weight )   { 
          this . level   =   level ; 
          this . profit   =   profit ; 
          this . weight   =   weight ; 
      } 
 }
```

### Approach 4 — [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach4.java`](./Solution2149_Problem01KnapsackUsingBranchAndBound_Approach4.java)

```java
import java.util.*;
public   class   Solution2149_Problem01KnapsackUsingBranchAndBound_Approach4   { 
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

### Approach 5 — [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach5.java`](./Solution2149_Problem01KnapsackUsingBranchAndBound_Approach5.java)

```java
import java.util.*;
public class Solution2149_Problem01KnapsackUsingBranchAndBound_Approach5 
 { 
      public   float   Weight   {   get ;   } 
      public   int   Value   {   get ;   } 

      public   Solution2149_Problem01KnapsackUsingBranchAndBound_Approach5 ( float   weight ,   int   value ) 
      { 
          Weight   =   weight ; 
          Value   =   value ; 
      } 
 }
```

### Approach 6 — [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach6.java`](./Solution2149_Problem01KnapsackUsingBranchAndBound_Approach6.java)

```java
import java.util.*;
public class Solution2149_Problem01KnapsackUsingBranchAndBound_Approach6 
 { 
      public   int   Level   {   get ;   } 
      public   int   Profit   {   get ;   set ;   } 
      public   float   Weight   {   get ;   set ;   } 
      public   int   Bound   {   get ;   set ;   } 

      public   Solution2149_Problem01KnapsackUsingBranchAndBound_Approach6 ( int   level ,   int   profit ,   float   weight ) 
      { 
          Level   =   level ; 
          Profit   =   profit ; 
          Weight   =   weight ; 
      } 
 }
```

## Tests

- [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach1Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2149_0_1_knapsack_using_branch_and_bound/java/Solution2149_Problem01KnapsackUsingBranchAndBound_Approach1Test.java)
- [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach2Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2149_0_1_knapsack_using_branch_and_bound/java/Solution2149_Problem01KnapsackUsingBranchAndBound_Approach2Test.java)
- [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach3Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2149_0_1_knapsack_using_branch_and_bound/java/Solution2149_Problem01KnapsackUsingBranchAndBound_Approach3Test.java)
- [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach4Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2149_0_1_knapsack_using_branch_and_bound/java/Solution2149_Problem01KnapsackUsingBranchAndBound_Approach4Test.java)
- [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach5Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2149_0_1_knapsack_using_branch_and_bound/java/Solution2149_Problem01KnapsackUsingBranchAndBound_Approach5Test.java)
- [`Solution2149_Problem01KnapsackUsingBranchAndBound_Approach6Test.java`](../../../../../../test/java/gfg/branch_and_bound/gfg_2149_0_1_knapsack_using_branch_and_bound/java/Solution2149_Problem01KnapsackUsingBranchAndBound_Approach6Test.java)
