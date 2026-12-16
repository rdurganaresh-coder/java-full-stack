package gfg.branch_and_bound.gfg_2149_0_1_knapsack_using_branch_and_bound.java;

// Problem: 0 1 Knapsack Using Branch And Bound
// Source: https://www.geeksforgeeks.org/0-1-knapsack-using-branch-and-bound/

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

/**
 * Given two arrays v[] and w[] that represent values and weights associated with n items respectively.
 * Find out the maximum value subset(Maximum Profit) of v[] such that the sum of the weights of this
 * subset is smaller than or equal to Knapsack capacity W.
 * Note: The constraint here is we can either put an item completely into the bag or cannot put it at
 * all [It is not possible to put a part of an item into the bag.
 * Input: N = 3, W = 4, v = [1, 2, 3], w = [4, 5, 1]Output: 3Explanation: There are two items which
 * have weight less than or equal to 4. If we select the item with weight 4, the possible profit is 1.
 * And if we select the item with weight 1, the possible profit is 3. So the maximum possible profit is
 * 3. Note that we cannot put both the items with weight 4 and 1 together as the capacity of the bag is
 * 4.
 * Input: N = 5, W = 10, v = [40, 50, 100, 95, 30], w = [2, 3.14, 1.98, 5, 3]Output: 235
 * Branch and bound is an algorithm design paradigm which is generally used for solving combinatorial
 * optimization problems. These problems typically exponential in terms of time complexity and may
 * require exploring all possible permutations in worst case. Branch and Bound solve these problems
 * relatively quickly.
 * Firstly let us explore all approaches for this problem.
 */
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
