[← Back to topic](../../branch_and_bound_README.md)

# Implementation Of 0 1 Knapsack Using Branch And Bound (Python)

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

![0-1-Knapsack-using-Branch-and-Bound3](../java/images/gfg_2151_implementation_of_0_1_knapsack_using_branch_and_bound_diagram_1.jpg)Implementation of 0/1 Knapsack using Branch and Bound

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

## Python Solutions

_No Python solution was found on the page._
