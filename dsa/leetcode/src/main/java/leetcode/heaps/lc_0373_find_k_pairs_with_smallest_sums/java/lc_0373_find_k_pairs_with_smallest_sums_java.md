<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #373 — Find K Pairs with Smallest Sums

### *Heaps & Priority Queues · Array, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#373** | 🟡 Medium | Array, Heap (Priority Queue) | [`Solution0373_FindKPairsWithSmallestSums.java`](./Solution0373_FindKPairsWithSmallestSums.java) | [Open Problem](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` sorted in **non-decreasing order** and an integer `k`.

Define a pair `(u, v)` which consists of one element from the first array and one element from the second array.

Return _the_ `k` _pairs_ `(u_1, v_1), (u_2, v_2), ..., (u_k, v_k)` _with the smallest sums_.

**Example 1:**
    
    
    **Input:** nums1 = [1,7,11], nums2 = [2,4,6], k = 3
    **Output:** [[1,2],[1,4],[1,6]]
    **Explanation:** The first 3 pairs are returned from the sequence: [1,2],[1,4],[1,6],[7,2],[7,4],[11,2],[7,6],[11,4],[11,6]
    

**Example 2:**
    
    
    **Input:** nums1 = [1,1,2], nums2 = [1,2,3], k = 2
    **Output:** [[1,1],[1,1]]
    **Explanation:** The first 2 pairs are returned from the sequence: [1,1],[1,1],[1,2],[2,1],[1,2],[2,2],[1,3],[1,3],[2,3]
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `-10^9 <= nums1[i], nums2[i] <= 10^9`
  * `nums1` and `nums2` both are sorted in **non-decreasing order**.
  * `1 <= k <= 10^4`
  * `k <= nums1.length * nums2.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0373_FindKPairsWithSmallestSums.java`](./Solution0373_FindKPairsWithSmallestSums.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The code aims to find the k smallest pairs from two sorted arrays, `nums1` and `nums2`, based on their pair sums. The approach used in the code is optimized to avoid inserting all pairs into the priority queue, which would result in a time complexity of $O(N^2 log N^2)$ and lead to a Time Limit Exceeded (TLE) error.

To overcome this, the code follows a specific method to find the k smallest pairs efficiently. It starts by inserting the pair sums of each element from `nums1` and the first element of `nums2` into a priority queue. Since both arrays are sorted, the pair sums will be in increasing order.

By utilizing a priority queue, the smallest sum pair is always accessible at the top. The code then pops the smallest pair from the priority queue and adds it to the result vector. Next, it inserts the next pair, which consists of the same element from `nums1` but the next element from `nums2`.

The code repeats this process, gradually inserting pairs with increasing elements from `nums2`, until it has added k pairs to the result vector or the priority queue becomes empty (i.e., all pairs have been explored). This ensures that only the k smallest pairs are considered.

Finally, the code returns the resulting vector containing the k smallest pairs.

Overall, the approach intelligently uses the priority queue to avoid unnecessary computations, allowing for an optimized solution with a time complexity of $O(K log N)$, where N represents the size of `nums1` and K is the given parameter for the number of smallest pairs to find.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create an empty result vector `resV` to store the k smallest pairs.
2. Create a priority queue `pq` to store pairs of elements from `nums1` and `nums2` with the smallest sums. The pairs are sorted by their sum in ascending order.
3. Iterate through each element `x` in `nums1`.
    - Calculate the sum of `x` and the first element of `nums2` (since `nums2` is sorted, the first element has the smallest value).
    - Push the pair consisting of the sum and the index of the first element in `nums2` (which is 0) into the priority queue.
4. While `k` is greater than 0 and the priority queue is not empty, perform the following steps:
    - Get the pair with the smallest sum from the top of the priority queue.
    - Extract the sum and the index from the pair.
    - Create a pair by subtracting the value of the second element in the pair from the sum and the value of the second element itself.
    - Add the created pair to the result vector `resV`.
    - Remove the pair from the priority queue.
    - If there are more elements in `nums2` (i.e., the index of the second element is less than the size of `nums2` minus 1), calculate the sum of the next pair by subtracting the current second element from the sum and adding the next element in `nums2`. Push this new pair into the priority queue.
    - Decrement `k` by 1.
5. Return the resulting vector `resV` containing the k smallest pairs.

The approach essentially involves maintaining a priority queue to keep track of the smallest sums and their corresponding pairs. By iteratively extracting the smallest sum and updating the index of the second element from `nums2`, the code ensures that only the k smallest pairs are included in the result.

**Complexity**

- Time Complexity:
    - The maximum size of the priority queue `pq` is `nums1.size()` (denoted as `n1`), as for each element in nums1, we push one element into the priority queue. The maximum number of iterations that can happen is `k`, as the loop runs until k smallest pairs are found or until the priority queue is empty.
    - **Therefore, the time complexity of the given code is $O(k * log (n1))$, where n1 is the size of nums1 and k is the desired number of smallest pairs to be found.**

- Space Complexity:
    - The additional space used by the code includes the result vector `resV` and the priority queue `pq`.
    - The result vector `resV` will contain at most k pairs, so it occupies $O(k)$ space.
    - The priority queue `pq` can hold at most k pairs as well, resulting in $O(n1)$ space.
    - **Therefore, the overall space complexity is $O(n1 + k)$.**

_Explanation source: [original post](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/solutions/3686980/)_

```java
import java.util.*;

public class Solution0373_FindKPairsWithSmallestSums {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        int m = nums1.length;
        int n = nums2.length;

        List<List<Integer>> ans = new ArrayList<>();
        Set<Pair<Integer, Integer>> visited = new HashSet<>();

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b)->(a[0] - b[0]));
        minHeap.offer(new int[]{nums1[0] + nums2[0], 0, 0});
        visited.add(new Pair<Integer, Integer>(0, 0));

        while (k-- > 0 && !minHeap.isEmpty()) {
            int[] top = minHeap.poll();
            int i = top[1];
            int j = top[2];

            ans.add(List.of(nums1[i], nums2[j]));

            if (i + 1 < m && !visited.contains(new Pair<Integer, Integer>(i + 1, j))) {
                minHeap.offer(new int[]{nums1[i + 1] + nums2[j], i + 1, j});
                visited.add(new Pair<Integer, Integer>(i + 1, j));
            }

            if (j + 1 < n && !visited.contains(new Pair<Integer, Integer>(i, j + 1))) {
                minHeap.offer(new int[]{nums1[i] + nums2[j + 1], i, j + 1});
                visited.add(new Pair<Integer, Integer>(i, j + 1));
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0373_FindKPairsWithSmallestSumsTest.java`](../../../../../../test/java/leetcode/heaps/lc_0373_find_k_pairs_with_smallest_sums/java/Solution0373_FindKPairsWithSmallestSumsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
