<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3572 — Maximize Y‑Sum by Picking a Triplet of Distinct X‑Values

### *Heaps & Priority Queues · Array, Hash Table, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3572** | 🟡 Medium | Array, Hash Table, Greedy, Sorting, Heap (Priority Queue) | [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1.java`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1.java) · [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2.java`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2.java) · [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3.java`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `x` and `y`, each of length `n`. You must choose three **distinct** indices `i`, `j`, and `k` such that:

  * `x[i] != x[j]`
  * `x[j] != x[k]`
  * `x[k] != x[i]`



Your goal is to **maximize** the value of `y[i] + y[j] + y[k]` under these conditions. Return the **maximum** possible sum that can be obtained by choosing such a triplet of indices.

If no such triplet exists, return -1.

**Example 1:**

**Input:** x = [1,2,1,3,2], y = [5,3,4,6,2]

**Output:** 14

**Explanation:**

  * Choose `i = 0` (`x[i] = 1`, `y[i] = 5`), `j = 1` (`x[j] = 2`, `y[j] = 3`), `k = 3` (`x[k] = 3`, `y[k] = 6`).
  * All three values chosen from `x` are distinct. `5 + 3 + 6 = 14` is the maximum we can obtain. Hence, the output is 14.



**Example 2:**

**Input:** x = [1,2,1,2], y = [4,5,6,7]

**Output:** -1

**Explanation:**

  * There are only two distinct values in `x`. Hence, the output is -1.



**Constraints:**

  * `n == x.length == y.length`
  * `3 <= n <= 10^5`
  * `1 <= x[i], y[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: 💡Three Solutions| Multiple Language | Beats 100% 🔥 (O(n) Time, O(1) Space) — [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1.java`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1.java)

#### 📝 Explanation

**Problem overview 🔍**

To maximize the sum of a triplet with distinct `x[i]` values, we can:
1. Pair each `x[i]` with its corresponding `y[i]`.
2. For each unique `x[i]`, keep only the maximum `y[i]` value.
3. From these values, select the top 3 maximum values and return their sum.

This can be done efficiently using a hashmap and a max-heap (priority queue).

**🌟 Approach 1: Using HashMap + PriorityQueue**

**<!-- Describe your approach to solving the problem. -->Intuition**

- First, use a HashMap to store the maximum y[i] value for each distinct x[i].

- Then use a max-heap (PriorityQueue) to extract the top 3 largest values.

**Code 👨‍💻**

**⏱️Time complexity**

- <!-- Add your time complexity here, e.g. $$O(n)$$ -->Building map: O(n)

- Inserting k elements in heap: O(k log k)

- Popping top 3: O(3 log k) ≈ O(log k)

- Total: O(n + k log k) where k = unique elements in x

**📊Space complexity**

- <!-- Add your space complexity here, e.g. $$O(n)$$ -->HashMap: O(n) worst-case

- PriorityQueue: O(k) (but only 3 elements matter)

**Results**

This may change after so many submissions so consider the last solution with best time complexity

**🌟 Approach 2: Using HashMap + Sort**

**<!-- Describe your approach to solving the problem. -->Intuition**

- Store max y per unique x using a HashMap.

- Collect values into a vector, sort them descending, and sum top 3.

**Code 👨‍💻**

**⏱️Time complexity**

- <!-- Add your time complexity here, e.g. $$O(n)$$ -->Build map: O(n)

- Sorting: O(k log k)

- Total: O(n + k log k)

**📊Space complexity**

- <!-- Add your space complexity here, e.g. $$O(n)$$ -->HashMap: O(n)

- Vector: O(k)
**Results**

This may change after so many submissions so consider the last solution with best time complexity

**🚀 Approach 3: Greedy Style (Best Approach)**

<!-- Describe your approach to solving the problem. -->

- We initialize three slots (`a`, `b`, `c`) to store the top 3 values and their corresponding unique `x[i]` values (`ind1`, `ind2`, `ind3`).
- For each `(x[i], y[i])`, we check:
  - If the `x[i]` matches one of the existing three indices, we update the max if `y[i]` is better.
  - If it doesn't match any, and `y[i]` is greater than the current minimum among `a`, `b`, and `c`, we replace the minimum with this new value and update the corresponding index.
- At the end, if we have found three distinct `x[i]` values (i.e., no slot is still zero), we return the sum. Otherwise, return `-1`.

**Code 👨‍💻**

**Complexity**

- ⏱️ Time complexity:
  $$O(n)$$
  We make a single pass through the array and perform only constant-time operations per element.

- 📊 Space complexity:
  $$O(1)$$
  We use only a constant amount of additional space (three variables for values and three for indices).
**Results**

**🙌 If this helped you, please consider giving an upvote so more people can benefit from this approach!**

Happy Coding! 🚀💻🧩

_Explanation source: [original post](https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/solutions/6820841/)_

```java
import java.util.*;

public class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1 {
    public int maxSumDistinctTriplet(int[] x, int[] y) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < x.length; i++) {
            map.put(x[i], Math.max(map.getOrDefault(x[i], 0), y[i]));
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int val : map.values()) {
            maxHeap.add(val);
        }

        if (maxHeap.size() < 3) return -1;

        int sum = 0;
        for (int i = 0; i < 3; i++) {
            sum += maxHeap.poll();
        }

        return sum;
    }
}
```

### 💡 Approach 2: Optimal Appracoh || easy Solution || c++|| java|| python || explantion with example — [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2.java`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2.java)

#### 📝 Explanation

**Max Sum of Distinct Triplets**

**Problem Statement**

You are given two integer arrays `x` and `y`, both of size `n`.

Each pair `(x[i], y[i])` represents a key-value pair.

Your task is to:

* Select **three distinct keys** from `x`,
* For each of those keys, pick the **maximum value** from `y` (for all occurrences of the key),
* Return the **maximum possible sum** of these three values.

If there are less than three unique keys in `x`, return `-1`.

---

**Intuition**

We want to pick the 3 best key-value pairs such that all keys are different and each value is the **maximum** for its key. This can be done using a hash map:

* For each key, store its highest value.
* Then, select the top 3 highest values among all these.

---

**Explanation with Example**

**Input:**

Let's pair `x[i]` and `y[i]`:

Now, for each **unique key**, keep the **maximum value**:

Values to consider: `[9, 7, 2, 10]`
Pick the top 3: `10 + 9 + 7 = 26`

So, the answer is **26**.

---

**Time & Space Complexity**

* **Time Complexity:** O(N + M log M)

  * N = length of input arrays
  * M = number of unique keys
* **Space Complexity:** O(M) to store key-value pairs

**🙌 Found this helpful?**

**Give it an upvote!**

_Explanation source: [original post](https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/solutions/6820518/)_

```java
import java.util.*;

public class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2 {
    public int maxSumDistinctTriplet(int[] x, int[] y) {
        int n = x.length;
        Map<Integer, Integer> map = new HashMap<>();

        // Store max value for each key
        for (int i = 0; i < n; i++) {
            map.put(x[i], Math.max(map.getOrDefault(x[i], 0), y[i]));
        }

        if (map.size() < 3) return -1;

        List<Integer> vals = new ArrayList<>(map.values());
        vals.sort(Collections.reverseOrder()); // Sort descending

        return vals.get(0) + vals.get(1) + vals.get(2);
    }
}
```

### 💡 Approach 3: [HashMap🔥] | Easiest Explanation and Code🚀 | Java, C++, Python, JavaScript — [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3.java`](./Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

We are given two arrays `x[]` and `y[]` of the same length. Each `x[i]` can have multiple `y[i]` values. We need to select 3 **distinct x-values** and pick the best (maximum) y-value for each, then maximize the sum of these 3 best y-values.
So, the goal is to:
1. Group y-values by x.
2. For each unique x, keep the **maximum y**.
3. If we have at least 3 unique x-values, return the **sum of the top 3 y-values**.

---

**🛠️ Approach**

- Create a `Map<Integer, Integer>` to store each x with its best (maximum) y.
- If the number of unique x-values < 3, return -1.
- Otherwise, collect all best y-values and sort them in descending order.
- Return the sum of the top 3 y-values.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n + m \log m)$$ where n = input size and m = number of unique x-values
- **Space complexity:** $$O(m)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/solutions/6820862/)_

```java
import java.util.*;

public class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3 {
    public int maxSumDistinctTriplet(int[] x, int[] y) {
        int n = x.length;
        if (n < 3) return -1;

        Map<Integer, Integer> xToBestY = new HashMap<>();

        for (int i = 0; i < n; i++) {
            xToBestY.put(x[i], Math.max(xToBestY.getOrDefault(x[i], Integer.MIN_VALUE), y[i]));
        }

        if (xToBestY.size() < 3) return -1;

        List<Integer> bestYValues = new ArrayList<>(xToBestY.values());
        bestYValues.sort(Collections.reverseOrder());

        return bestYValues.get(0) + bestYValues.get(1) + bestYValues.get(2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values/java/Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1Test.java)
- [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values/java/Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2Test.java)
- [`Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values/java/Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
