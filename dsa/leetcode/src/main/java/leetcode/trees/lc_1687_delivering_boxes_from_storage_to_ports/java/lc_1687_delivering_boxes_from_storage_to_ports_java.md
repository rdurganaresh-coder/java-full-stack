<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1687 — Delivering Boxes from Storage to Ports

### *Trees & Tries · Array, Dynamic Programming, Segment Tree, Queue, Heap (Priority Queue), Prefix Sum, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1687** | 🔴 Hard | Array, Dynamic Programming, Segment Tree, Queue, Heap (Priority Queue), Prefix Sum, Monotonic Queue | [`Solution1687_DeliveringBoxesFromStorageToPorts.java`](./Solution1687_DeliveringBoxesFromStorageToPorts.java) | [Open Problem](https://leetcode.com/problems/delivering-boxes-from-storage-to-ports/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have the task of delivering some boxes from storage to their ports using only one ship. However, this ship has a **limit** on the **number of boxes** and the **total weight** that it can carry.

You are given an array `boxes`, where `boxes[i] = [ports_​​i​, weight_i]`, and three integers `portsCount`, `maxBoxes`, and `maxWeight`.

  * `ports_​​i` is the port where you need to deliver the `i^th` box and `weights_i` is the weight of the `i^th` box.
  * `portsCount` is the number of ports.
  * `maxBoxes` and `maxWeight` are the respective box and weight limits of the ship.



The boxes need to be delivered **in the order they are given**. The ship will follow these steps:

  * The ship will take some number of boxes from the `boxes` queue, not violating the `maxBoxes` and `maxWeight` constraints.
  * For each loaded box **in order** , the ship will make a **trip** to the port the box needs to be delivered to and deliver it. If the ship is already at the correct port, no **trip** is needed, and the box can immediately be delivered.
  * The ship then makes a return **trip** to storage to take more boxes from the queue.



The ship must end at storage after all the boxes have been delivered.

Return _the**minimum** number of **trips** the ship needs to make to deliver all boxes to their respective ports._

**Example 1:**
    
    
    **Input:** boxes = [[1,1],[2,1],[1,1]], portsCount = 2, maxBoxes = 3, maxWeight = 3
    **Output:** 4
    **Explanation:** The optimal strategy is as follows: 
    - The ship takes all the boxes in the queue, goes to port 1, then port 2, then port 1 again, then returns to storage. 4 trips.
    So the total number of trips is 4.
    Note that the first and third boxes cannot be delivered together because the boxes need to be delivered in order (i.e. the second box needs to be delivered at port 2 before the third box).
    

**Example 2:**
    
    
    **Input:** boxes = [[1,2],[3,3],[3,1],[3,1],[2,4]], portsCount = 3, maxBoxes = 3, maxWeight = 6
    **Output:** 6
    **Explanation:** The optimal strategy is as follows: 
    - The ship takes the first box, goes to port 1, then returns to storage. 2 trips.
    - The ship takes the second, third and fourth boxes, goes to port 3, then returns to storage. 2 trips.
    - The ship takes the fifth box, goes to port 2, then returns to storage. 2 trips.
    So the total number of trips is 2 + 2 + 2 = 6.
    

**Example 3:**
    
    
    **Input:** boxes = [[1,4],[1,2],[2,1],[2,1],[3,2],[3,4]], portsCount = 3, maxBoxes = 6, maxWeight = 7
    **Output:** 6
    **Explanation:** The optimal strategy is as follows:
    - The ship takes the first and second boxes, goes to port 1, then returns to storage. 2 trips.
    - The ship takes the third and fourth boxes, goes to port 2, then returns to storage. 2 trips.
    - The ship takes the fifth and sixth boxes, goes to port 3, then returns to storage. 2 trips.
    So the total number of trips is 2 + 2 + 2 = 6.
    

**Constraints:**

  * `1 <= boxes.length <= 10^5`
  * `1 <= portsCount, maxBoxes, maxWeight <= 10^5`
  * `1 <= ports_​​i <= portsCount`
  * `1 <= weights_i <= maxWeight`

---

## ☕ Java Solutions

### 💡 Approach 1: Java | O (nlogn) | DP + Segment Tree + Binary Search + Prefix sum — [`Solution1687_DeliveringBoxesFromStorageToPorts.java`](./Solution1687_DeliveringBoxesFromStorageToPorts.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
See Hints

**Approach**

<!-- Describe your approach to solving the problem. -->
From the i-th box, you can extend your current shipment to the right—adding boxes one by one until you either hit the weight limit or reach the maximum box count—and then choose to stop (say at the j-th box). At that point you pay the cost of unloading boxes i…j, then add DP 𝑗 + 1, which handles all remaining boxes. Hence, DP 𝑖 represents the total trips needed to deliver every box from i through the end, and our overall goal is DP 0. You compute DP by iterating from right to left. The base case is the last box: DP[n–1] = 2 (or dp[n] = 0)

since you must sail out to its port and then return. For each earlier index i, you must find the optimal stopping point. First, determine the furthest box you can include by using a prefix-sum of weights (and enforcing the max-box constraint) combined with a binary search. Then, among all candidates K in [i, maxReach], choose the one minimizing cost(i…K) + DP[K+1]

where cost(i…K) is the number of port visits for that segment. To get cost(i…K) in O(1), build another prefix array that adds +1 whenever the destination port changes.

To pick K efficiently, maintain a segment tree (or any RMQ structure) over the array accumulatedPortVisits[i] + DP[i+1]

At each step i, update the tree at position i with this value, then query the minimum over [i, maxReach] in O(log N). Repeating this for i = n–1 down to 0 yields DP 0, the minimum total trips to deliver all boxes.

**Complexity**

- Time complexity: O(nlogn)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n) somewhat O(7n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/delivering-boxes-from-storage-to-ports/solutions/7028195/)_

```java
import java.util.*;

public class Solution1687_DeliveringBoxesFromStorageToPorts {
    static class SegmentTree {
        long[] tree;
        int n;
        long INF = Long.MAX_VALUE;
        public SegmentTree(int size) {
            n = size;
            tree = new long[4 * n];
            Arrays.fill(tree, INF);
        }
        public long query(int L, int R) { return query(1, 0, n - 1, L, R); }
        private long query(int o, int l, int r, int L, int R) {
            if (r < L || R < l) return INF;
            if (L <= l && r <= R) return tree[o];
            int m = (l + r) >>> 1;
            long a = query(o<<1, l, m, L, R);
            long b = query(o<<1|1, m+1, r, L, R);
            return a < b ? a : b;
        }
        public void update(int i, long v) { update(1, 0, n - 1, i, v); }
        private void update(int o, int l, int r, int i, long v) {
            if (l == r) tree[o] = v;
            else {
                int m = (l + r) >>> 1;
                if (i <= m) update(o<<1, l, m, i, v);
                else update(o<<1|1, m+1, r, i, v);
                tree[o] = Math.min(tree[o<<1], tree[o<<1|1]);
            }
        }
    }

    public int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        int n = boxes.length;
        long[] prefixW = new long[n + 1];
        long[] prefixP = new long[n + 1];
        for (int i = 1, last = -1; i <= n; i++) {
            int p = boxes[i - 1][0], w = boxes[i - 1][1];
            prefixW[i] = prefixW[i - 1] + w;
            prefixP[i] = prefixP[i - 1] + (p != last ? 1 : 0);
            last = p;
        }

        SegmentTree seg = new SegmentTree(n + 1);
        long[] dp = new long[n + 1];
        dp[n] = 0;
        seg.update(n, dp[n] + prefixP[n]);

        for (int i = n - 1; i >= 0; i--) {
            int j = Math.min(n, i + maxBoxes);
            int k = findLimit(prefixW, i, maxWeight);
            int end = Math.min(j, k);
            long best = seg.query(i + 1, end);
            int corr = (i > 0 && boxes[i][0] == boxes[i - 1][0]) ? 1 : 0;
            dp[i] = best - prefixP[i] + corr + 1;
            seg.update(i, dp[i] + prefixP[i]);
        }
        return (int) dp[0];
    }

    private int findLimit(long[] arr, int start, int maxAdd) {
        long limit = arr[start] + maxAdd;
        int lo = start, hi = arr.length - 1, ans = hi;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (arr[mid] <= limit) {
                ans = mid;
                lo = mid + 1;
            } else hi = mid - 1;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1687_DeliveringBoxesFromStorageToPortsTest.java`](../../../../../../test/java/leetcode/trees/lc_1687_delivering_boxes_from_storage_to_ports/java/Solution1687_DeliveringBoxesFromStorageToPortsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
