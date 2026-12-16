<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3049 — Earliest Second to Mark Indices II

### *Heaps & Priority Queues · Array, Binary Search, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3049** | 🔴 Hard | Array, Binary Search, Greedy, Heap (Priority Queue) | [`Solution3049_EarliestSecondToMarkIndicesIi_Approach1.java`](./Solution3049_EarliestSecondToMarkIndicesIi_Approach1.java) · [`Solution3049_EarliestSecondToMarkIndicesIi_Approach2.java`](./Solution3049_EarliestSecondToMarkIndicesIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/earliest-second-to-mark-indices-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **1-indexed** integer arrays, `nums` and, `changeIndices`, having lengths `n` and `m`, respectively.

Initially, all indices in `nums` are unmarked. Your task is to mark **all** indices in `nums`.

In each second, `s`, in order from `1` to `m` (**inclusive**), you can perform **one** of the following operations:

  * Choose an index `i` in the range `[1, n]` and **decrement** `nums[i]` by `1`.
  * Set `nums[changeIndices[s]]` to any **non-negative** value.
  * Choose an index `i` in the range `[1, n]`, where `nums[i]` is **equal** to `0`, and **mark** index `i`.
  * Do nothing.



Return _an integer denoting the**earliest second** in the range _`[1, m]`_when**all** indices in _`nums` _can be marked by choosing operations optimally, or_`-1` _if it is impossible._

**Example 1:**
    
    
    **Input:** nums = [3,2,3], changeIndices = [1,3,2,2,2,2,3]
    **Output:** 6
    **Explanation:** In this example, we have 7 seconds. The following operations can be performed to mark all indices:
    Second 1: Set nums[changeIndices[1]] to 0. nums becomes [0,2,3].
    Second 2: Set nums[changeIndices[2]] to 0. nums becomes [0,2,0].
    Second 3: Set nums[changeIndices[3]] to 0. nums becomes [0,0,0].
    Second 4: Mark index 1, since nums[1] is equal to 0.
    Second 5: Mark index 2, since nums[2] is equal to 0.
    Second 6: Mark index 3, since nums[3] is equal to 0.
    Now all indices have been marked.
    It can be shown that it is not possible to mark all indices earlier than the 6th second.
    Hence, the answer is 6.
    

**Example 2:**
    
    
    **Input:** nums = [0,0,1,2], changeIndices = [1,2,1,2,1,2,1,2]
    **Output:** 7
    **Explanation:** In this example, we have 8 seconds. The following operations can be performed to mark all indices:
    Second 1: Mark index 1, since nums[1] is equal to 0.
    Second 2: Mark index 2, since nums[2] is equal to 0.
    Second 3: Decrement index 4 by one. nums becomes [0,0,1,1].
    Second 4: Decrement index 4 by one. nums becomes [0,0,1,0].
    Second 5: Decrement index 3 by one. nums becomes [0,0,0,0].
    Second 6: Mark index 3, since nums[3] is equal to 0.
    Second 7: Mark index 4, since nums[4] is equal to 0.
    Now all indices have been marked.
    It can be shown that it is not possible to mark all indices earlier than the 7th second.
    Hence, the answer is 7.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], changeIndices = [1,2,3]
    **Output:** -1
    **Explanation:** In this example, it can be shown that it is impossible to mark all indices, as we don't have enough seconds. 
    Hence, the answer is -1.
    

**Constraints:**

  * `1 <= n == nums.length <= 5000`
  * `0 <= nums[i] <= 10^9`
  * `1 <= m == changeIndices.length <= 5000`
  * `1 <= changeIndices[i] <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Greedy + Heap [EXPLAINED] — [`Solution3049_EarliestSecondToMarkIndicesIi_Approach1.java`](./Solution3049_EarliestSecondToMarkIndicesIi_Approach1.java)

#### 📝 Explanation

**Intuition**

I need to find the earliest time where I can mark all indices while considering the order of changes. Some numbers can be zero, so I have to be careful when marking them. The goal is to determine the smallest second where this marking is possible.

**Approach**

I use binary search to find the minimum time and check if it’s valid by simulating the process with a priority queue (to track the smallest values removed) and a hashmap (to track first appearances of indices), ensuring I don't run out of operations before marking everything.

**Complexity**

- Time complexity:
O(m log m)

- Space complexity:
O(n + m)

_Explanation source: [original post](https://leetcode.com/problems/earliest-second-to-mark-indices-ii/solutions/6346235/)_

```java
import java.util.*;

public class Solution3049_EarliestSecondToMarkIndicesIi_Approach1 {
    public boolean check(int[] nums, int[] changeIndices, int mid) {
        int n = nums.length;
        int m = changeIndices.length;

        long tot = 0;
        for (int num : nums) {
            tot += num;
        }

        java.util.PriorityQueue<Integer> pq = new java.util.PriorityQueue<>();
        java.util.HashMap<Integer, Integer> mp = new java.util.HashMap<>();

        for (int i = 0; i < mid; i++) {
            if (!mp.containsKey(changeIndices[i])) {
                mp.put(changeIndices[i], i);
            }
        }

        long mark = 1;

        for (int i = mid - 1; i >= 0; i--) {
            if (nums[changeIndices[i] - 1] == 0) {
                mark++;
            } else if (mp.get(changeIndices[i]) == i) {
                pq.offer(nums[changeIndices[i] - 1]);
                mark--;
                tot -= nums[changeIndices[i] - 1];
                if (mark < 0) {
                    mark += 2;
                    tot += pq.poll();
                }
            } else {
                mark++;
            }
        }

        long toti = tot + n + pq.size();
        return toti <= (mid + 1);
    }

    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        int n = nums.length;
        int m = changeIndices.length;

        int low = 0;
        int high = m - 1;

        int ans = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (check(nums, changeIndices, mid)) {
                ans = mid + 1;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: GreedyProblem — [`Solution3049_EarliestSecondToMarkIndicesIi_Approach2.java`](./Solution3049_EarliestSecondToMarkIndicesIi_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The best operation is operation 2 for a non-zero nums value because it can reduce any non-zero number to zero in a single second.

**Approach**

<!-- Describe your approach to solving the problem. -->
Greedily if we think then applying 2nd opeartion for an index would be applied only once and at it s first ever occurence in changeIndices array. For every such index we also req one more second to mark it, So here every index going to 2nd op req 2 second i.e two place in changeIndices array, but every time it is not possible to applly op2 for all indices, so we need to find out the most optimal combination, i.e. combiinaiton which has collection of least nums values.For that we have used min-Heap.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/earliest-second-to-mark-indices-ii/solutions/7555908/)_

```java
import java.util.*;

public class Solution3049_EarliestSecondToMarkIndicesIi_Approach2 {

    int n, m;
    int[] nums;
    int[] change;
public boolean check(int mid){
//Works as min-Heap(Ordered Set)
    TreeSet<int[]> pq = new TreeSet<>(
        (a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[1], b[1]);
        }
    );
  //marking first occureneces in changeIndices array for every ele
    HashMap<Integer, Integer> first = new HashMap<>();

    for (int i = 0; i <= mid; i++) {
        if (!first.containsKey(change[i] - 1)) {
            first.put(change[i] - 1, i);
        }
    }
    //it stores the indices of nums array at index = it s first occ in changeindices array.
    int[] arr = new int[mid + 1];
    Arrays.fill(arr, -1); // -1 denotes spaces which will be used to mark the indices which has been already made 0 after 2nd operation.

    for (Map.Entry<Integer, Integer> e : first.entrySet()) {
        arr[e.getValue()] = e.getKey();
    }

    int c = 0;
    for (int i = mid; i >= 0; i--) {
        //Spaces and 0-valued nums element.
        if (arr[i] == -1 || nums[arr[i]] == 0) {
            c++;
            continue;
        }
         // can be marked 0.
        if (c > 0) {
            c--;
            pq.add(new int[]{nums[arr[i]], arr[i]});
        }
        //no spaces in front to mark 0;
         else {
            // check if we should replace the already marked one with the curr index, to form most optimal set of elements in pq.
            if (!pq.isEmpty()) {
                if (nums[arr[i]] <= pq.first()[0]) {
                    c++;
                } else {
                    c++;
                    pq.pollFirst();
                    pq.add(new int[]{nums[arr[i]], arr[i]});
                }
            } else {
                c++;
            }
        }
    }
 // the indices which are marked, through 2nd op.
    boolean[] used = new boolean[n];
    for (int[] p : pq) {
        used[p[1]] = true;
    }
  // all 2nd op one req 2 op to get marked.
    long val = (long) pq.size() * 2;
    for (int i = 0; i < n; i++) {
        if (!used[i]) {
            val += nums[i] + 1;
        }
    }
   // if req cost is <= total places or seconds.
    return val <= mid + 1;
}

    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        this.n = nums.length;
        this.m = changeIndices.length;
        this.nums = nums;
        this.change = changeIndices;

        int L = 0;
        int R = m - 1;
        int ans = -1;

        while (L <= R) {
            int mid = (L + R) >>> 1;
            if (check(mid)) {
                ans = mid;
                R = mid - 1;
            } else {
                L = mid + 1;
            }
        }
        if(ans == -1)
        return ans;
        return ans+1;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3049_EarliestSecondToMarkIndicesIi_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3049_earliest_second_to_mark_indices_ii/java/Solution3049_EarliestSecondToMarkIndicesIi_Approach1Test.java)
- [`Solution3049_EarliestSecondToMarkIndicesIi_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3049_earliest_second_to_mark_indices_ii/java/Solution3049_EarliestSecondToMarkIndicesIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
