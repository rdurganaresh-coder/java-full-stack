<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #480 — Sliding Window Median

### *Heaps & Priority Queues · Array, Hash Table, Sliding Window, Heap (Priority Queue), Treap*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#480** | 🔴 Hard | Array, Hash Table, Sliding Window, Heap (Priority Queue), Treap | [`Solution0480_SlidingWindowMedian.java`](./Solution0480_SlidingWindowMedian.java) | [Open Problem](https://leetcode.com/problems/sliding-window-median/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **median** is the middle value in an ordered integer list. If the size of the list is even, there is no middle value. So the median is the mean of the two middle values.

  * For examples, if `arr = [2,_3_ ,4]`, the median is `3`.
  * For examples, if `arr = [1,_2,3_ ,4]`, the median is `(2 + 3) / 2 = 2.5`.



You are given an integer array `nums` and an integer `k`. There is a sliding window of size `k` which is moving from the very left of the array to the very right. You can only see the `k` numbers in the window. Each time the sliding window moves right by one position.

Return _the median array for each window in the original array_. Answers within `10^-5` of the actual value will be accepted.

**Example 1:**
    
    
    **Input:** nums = [1,3,-1,-3,5,3,6,7], k = 3
    **Output:** [1.00000,-1.00000,-1.00000,3.00000,5.00000,6.00000]
    **Explanation:** 
    Window position                Median
    ---------------                -----
    [**1  3  -1**] -3  5  3  6  7        1
     1 [**3  -1  -3**] 5  3  6  7       -1
     1  3 [**-1  -3  5**] 3  6  7       -1
     1  3  -1 [**-3  5  3**] 6  7        3
     1  3  -1  -3 [**5  3  6**] 7        5
     1  3  -1  -3  5 [**3  6  7**]       6
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,2,3,1,4,2], k = 3
    **Output:** [2.00000,3.00000,3.00000,3.00000,2.00000,3.00000,2.00000]
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `-2^31 <= nums[i] <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Sliding Window Median Using Two Set Approach (Easy Explanation with Example) — [`Solution0480_SlidingWindowMedian.java`](./Solution0480_SlidingWindowMedian.java)

#### 📝 Explanation

**🧠 Sliding Window Median**

**Intuition**

To find the median of every sliding window of size `k`, a brute force approach would sort each window and compute the median. However, this would take **O(n · k log k)**, which is too slow.

Instead, we maintain the window in a **sorted structure dynamically** using two sets:

* `maxset` → stores the **smaller half** (acts like max heap)
* `minset` → stores the **larger half** (acts like min heap)

This allows us to:

* Insert in O(log k)
* Delete in O(log k)
* Get median in O(1)

---

**Approach**

We divide the window into two parts:

**Steps**

1. Insert first `k` elements into `minset`
2. Move `k/2` smallest elements into `maxset`
3. Compute median:

   * If `k` is odd → median = smallest element of `minset`
   * If `k` is even → median = average of:

     * max of `maxset`
     * min of `minset`

---

**Sliding Window**

For each step:

1. Remove outgoing element
2. Insert incoming element
3. Rebalance sets
4. Compute median

---

**❓ Why use `set<pair<int,int>>`?**

* Maintains sorted order
* Supports deletion in O(log k)
* Handles duplicates using index

---

**❓ What is `f` variable?**

It tracks **which set the removed element belonged to**:

* If removed from `maxset` → `f = 0`
* If removed from `minset` → `f = 1`

**Why needed?**

After removal, balance is disturbed.
So we decide insertion:

| f | Meaning             | Action             |
| - | ------------------- | ------------------ |
| 1 | removed from minset | insert into maxset |
| 0 | removed from maxset | insert into minset |

---

**Example**

**Window 1: [1,3,-1]**

**Window 2: [3,-1,-3]**

---

**Complexity**

* Time Complexity: **O(n log k)**
* Space Complexity: **O(k)**

**🚀 Key Takeaways**

* Two balanced sets simulate median efficiently
* `pair(value, index)` handles duplicates
* `f` helps maintain balance after deletion
* Overall complexity is optimal: **O(n log k)**
---

---

_Explanation source: [original post](https://leetcode.com/problems/sliding-window-median/solutions/7881506/)_

```java
import java.util.*;

public class Solution0480_SlidingWindowMedian {
    public double[] medianSlidingWindow(int[] nums, int k) {
        List<Double> res = new ArrayList<>();

        // store first half [0 ... n/2]
        TreeSet<int[]> maxset = new TreeSet<>((a, b) -> {
            if (a[0] != b[0]) return b[0] - a[0];
            return b[1] - a[1];
        });

        // store second half [n/2 .... n]
        TreeSet<int[]> minset = new TreeSet<>((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1];
        });

        for (int i = 0; i < k; i++) {
            minset.add(new int[]{nums[i], i});
        }

        for (int i = 0; i < k / 2; i++) {
            int[] it = minset.first();
            maxset.add(it);
            minset.remove(it);
        }

        double median;
        if (k % 2 == 1)
            median = minset.first()[0];
        else
            median = (1.0 * maxset.first()[0] + 1.0 * minset.first()[0]) / 2.0;

        res.add(median);

        int r = k, l = 0;

        while (r < nums.length) {

            int[] add = new int[]{nums[r], r};
            int[] remove = new int[]{nums[l], l};
            int f = 1;

            if (maxset.contains(remove)) {
                maxset.remove(remove);
                f--;
            } else {
                minset.remove(remove);
            }

            if (f == 1) {
                maxset.add(add);
                int[] it = maxset.first();
                minset.add(it);
                maxset.remove(it);
            } else {
                minset.add(add);
                int[] it = minset.first();
                maxset.add(it);
                minset.remove(it);
            }

            if (k % 2 == 1)
                median = minset.first()[0];
            else
                median = (1.0 * maxset.first()[0] + 1.0 * minset.first()[0]) / 2.0;

            res.add(median);

            r++;
            l++;
        }

        double[] ans = new double[res.size()];
        for (int i = 0; i < res.size(); i++) ans[i] = res.get(i);
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0480_SlidingWindowMedianTest.java`](../../../../../../test/java/leetcode/heaps/lc_0480_sliding_window_median/java/Solution0480_SlidingWindowMedianTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
