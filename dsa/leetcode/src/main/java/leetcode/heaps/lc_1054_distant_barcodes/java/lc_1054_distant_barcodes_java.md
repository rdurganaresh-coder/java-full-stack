<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1054 — Distant Barcodes

### *Heaps & Priority Queues · Array, Hash Table, Greedy, Sorting, Heap (Priority Queue), Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1054** | 🟡 Medium | Array, Hash Table, Greedy, Sorting, Heap (Priority Queue), Counting | [`Solution1054_DistantBarcodes_Approach1.java`](./Solution1054_DistantBarcodes_Approach1.java) · [`Solution1054_DistantBarcodes_Approach2.java`](./Solution1054_DistantBarcodes_Approach2.java) | [Open Problem](https://leetcode.com/problems/distant-barcodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a warehouse, there is a row of barcodes, where the `i^th` barcode is `barcodes[i]`.

Rearrange the barcodes so that no two adjacent barcodes are equal. You may return any answer, and it is guaranteed an answer exists.

**Example 1:**
    
    
    **Input:** barcodes = [1,1,1,2,2,2]
    **Output:** [2,1,2,1,2,1]
    

**Example 2:**
    
    
    **Input:** barcodes = [1,1,1,1,2,2,3,3]
    **Output:** [1,3,1,3,1,2,1,2]
    

**Constraints:**

  * `1 <= barcodes.length <= 10000`
  * `1 <= barcodes[i] <= 10000`

---

## ☕ Java Solutions

### 💡 Approach 1: 34 ms Beats 52.84% || with INDIAN tAdka || [CPP / Java / py]  -code — [`Solution1054_DistantBarcodes_Approach1.java`](./Solution1054_DistantBarcodes_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Imagine you're sorting boxes in a warehouse. Each box has a barcode, and you must arrange them so that no two identical barcodes are placed next to each other. The trick is to **start placing the barcodes with the highest frequency first, and keep them as far apart as possible.**

If we always place the most frequent barcode in the next available **spot** (skipping one index to leave room between same items), and if we run out of space, we start from index 1.

This way, the most frequent elements are spaced out first, which ensures no adjacent duplicates.

---

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Count frequencies using a hash map.

2. Push barcodes into a max-heap based on their frequency.

3. Place barcodes in the result array at every second index (i = 0, 2, 4, ...).

4. If even indices are full, continue at odd indices (i = 1, 3, ...).

5. Return the result.

---

**Complexity**

- Time complexity: $$O(N log K)$$ where N is the number of barcodes and K is the number of unique barcodes.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(N + K)$$ for the result array, heap, and map.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**Indian tAdka :)**

So bhai, ek godown mein barcodes pade hain (jaise box ke upar chipka hota hai number). Tumhe unko is tarah se arrange karna hai ki koi bhi 2 same barcode wale boxes side by side na ho.

Agar ek barcode zyada baar repeat ho raha hai, toh usko pehle use karna hai — sabse zyada quantity wale box ko sabse door door rakhna hai.

Hum kya karenge:

1. Sab barcode ke counts ginte hai (frequency).

2. Fir unko max-heap (priority queue) mein daalte hai, taaki humesha sabse zyada wala milta rahe.

3. Array ke har doosre index (0, 2, 4...) mein fill karenge.

4. Agar even index khatam ho gaya, toh odd (1,3,...) se bharna shuru.

_Explanation source: [original post](https://leetcode.com/problems/distant-barcodes/solutions/6954453/)_

```java
import java.util.*;

public class Solution1054_DistantBarcodes_Approach1 {
    public int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int code : barcodes) {
            freq.put(code, freq.getOrDefault(code, 0) + 1);
        }

        // Max-heap based on frequency
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[0] - a[0]
        );

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            pq.add(new int[]{entry.getValue(), entry.getKey()});
        }

        int n = barcodes.length;
        int[] res = new int[n];
        int i = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int count = curr[0], val = curr[1];
            while (count-- > 0) {
                if (i >= n) i = 1;
                res[i] = val;
                i += 2;
            }
        }

        return res;
    }
}
```

### 💡 Approach 2: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution1054_DistantBarcodes_Approach2.java`](./Solution1054_DistantBarcodes_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**📝 **Code with Line-by-Line Comments**

---

**🔍 **Step-by-Step Example Walkthrough**

Let's run through a small example: `barcodes = [1,1,2,2]`

| Step | Action                                                         | Heap (after action)         | `prev`       | `res`          |
| :--- | :------------------------------------------------------------- | :-------------------------- | :----------- | :------------- |
| 0    | Initial heap: `[[2,1], [2,2]]`                                | `[[2,1], [2,2]]`            | `null`       | `[0,0,0,0]`    |
| 1    | Poll `[2,1]`. Use `1`. Count→1.                               | `[[2,2]]`                   | `[1,1]`      | `[1,0,0,0]`    |
| 2    | Poll `[2,2]`. Use `2`. Count→1. Offer prev `[1,1]` back.      | `[[1,1]]`                   | `[1,2]`      | `[1,2,0,0]`    |
| 3    | Poll `[1,1]`. Use `1`. Count→0. Offer prev `[1,2]` back.      | `[[1,2]]`                   | `[0,1]`      | `[1,2,1,0]`    |
| 4    | Poll `[1,2]`. Use `2`. Count→0. prev `[0,1]` not offered back | `[]` (empty)                | `[0,2]`      | `[1,2,1,2]`    |

**Final Result:** `[1,2,1,2]` ✅ (No adjacent duplicates!)

_Explanation source: [original post](https://leetcode.com/problems/distant-barcodes/solutions/7184883/)_

```java
import java.util.*;

public class Solution1054_DistantBarcodes_Approach2 {
    public int[] rearrangeBarcodes(int[] barcodes) {
        int n = barcodes.length; // How many items total? Let's remember that.

        // 🧮 Step 1: Count those barcodes! (Like counting how many of each candy you have)
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int barcode : barcodes) {
            // For each barcode, add 1 to its count. If it's new, start counting from 0.
            freqMap.put(barcode, freqMap.getOrDefault(barcode, 0) + 1);
        }

        // 🥇 Step 2: Create a MAX HEAP (a special queue that always gives the most frequent item first)
        // We store pairs: [count, barcode_number]. The comparator (a, b) -> b[0] - a[0] sorts by count descending.
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);

        // Put each barcode and its count into our max heap
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            maxHeap.offer(new int[]{entry.getValue(), entry.getKey()}); // [count, barcode]
        }

        // 🏗️ Step 3: Build the result array (our new, nicely arranged conveyor belt)
        int[] res = new int[n];
        int index = 0; // Start at the beginning of the new conveyor belt
        int[] prev = null; // This will remember the last pile we took from (so we don't use it twice in a row)

        // Keep going until we've placed all items
        while (!maxHeap.isEmpty()) {
            // Grab the pile with the most items currently
            int[] curr = maxHeap.poll();

            // Take one item from this pile and put it on the conveyor belt
            res[index++] = curr[1];
            curr[0]--; // One less item in this pile now

            // If we used a pile previously and it still has items left...
            if (prev != null && prev[0] > 0) {
                maxHeap.offer(prev); // ...put it back in the heap so we can use it later
            }
            
            // Remember this current pile as the "previous" one for the next iteration
            prev = curr;
        }

        return res; // 🎉 Here's your perfectly arranged conveyor belt!
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1054_DistantBarcodes_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1054_distant_barcodes/java/Solution1054_DistantBarcodes_Approach1Test.java)
- [`Solution1054_DistantBarcodes_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1054_distant_barcodes/java/Solution1054_DistantBarcodes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
