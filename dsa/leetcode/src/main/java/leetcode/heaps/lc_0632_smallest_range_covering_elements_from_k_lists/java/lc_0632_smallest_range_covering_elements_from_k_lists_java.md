<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #632 — Smallest Range Covering Elements from K Lists

### *Heaps & Priority Queues · Array, Hash Table, Greedy, Sliding Window, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#632** | 🔴 Hard | Array, Hash Table, Greedy, Sliding Window, Sorting, Heap (Priority Queue) | [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1.java`](./Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1.java) · [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2.java`](./Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2.java) · [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach3.java`](./Solution0632_SmallestRangeCoveringElementsFromKLists_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `k` lists of sorted integers in **non-decreasing order**. Find the **smallest** range that includes at least one number from each of the `k` lists.

We define the range `[a, b]` is smaller than range `[c, d]` if `b - a < d - c` **or** `a < c` if `b - a == d - c`.

**Example 1:**
    
    
    **Input:** nums = [[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]
    **Output:** [20,24]
    **Explanation:**
    List 1: [4, 10, 15, 24,26], 24 is in range [20,24].
    List 2: [0, 9, 12, 20], 20 is in range [20,24].
    List 3: [5, 18, 22, 30], 22 is in range [20,24].
    

**Example 2:**
    
    
    **Input:** nums = [[1,2,3],[1,2,3],[1,2,3]]
    **Output:** [1,1]
    

**Constraints:**

  * `nums.length == k`
  * `1 <= k <= 3500`
  * `1 <= nums[i].length <= 50`
  * `-10^5 <= nums[i][j] <= 10^5`
  * `nums[i]` is sorted in **non-decreasing** order.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1.java`](./Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The key takeaway is to utilize a **min-heap** to track the minimum element from each list and a **sliding window** to track the range of numbers.
**Approach**

1. Initialize a min-heap (`smallest element from each list`, `list index`, `index of element within the list`)
2. Track `current_max` across all the k lists (for range)
3. Iterate through the lists by always **popping** the minimum element from the heap (by heap\'s nature) and checking the range between the minimum and the current maximum.
4. Update the `smallest range` whenever a smaller one is found.
5. Push the next element from the same list (the list from which the popped element came) into the heap. Update the current maximum as necessary.
6. Stop the iteration once any list runs out of elements.

**Example**

**Complexity**

- Time complexity: $$O(Nlogk)$$
    - $$\uD835\uDC41$$: Total number of elements across all lists
    - $$\uD835\uDC58$$: Number of lists
    - $$O(logk)$$: Heap Operations(add & remove)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(k)$$
    - $$\uD835\uDC58$$: Number of lists
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Thank you @perez_mercado for your comment on unnecessary second condition while updating smallRange!**

_Explanation source: [original post](https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/solutions/5905062/)_

```java
import java.util.*;

public class Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1 {

    public int[] smallestRange(List<List<Integer>> nums) {
        int k = nums.size();
        // Stores the current index of each list
        int[] indices = new int[k];
        // To track the smallest range
        int[] range = new int[] { 0, Integer.MAX_VALUE };

        while (true) {
            int curMin = Integer.MAX_VALUE, curMax =
                Integer.MIN_VALUE, minListIndex = 0;

            // Find the current minimum and maximum values across the lists
            for (int i = 0; i < k; i++) {
                int currentElement = nums.get(i).get(indices[i]);

                // Update the current minimum
                if (currentElement < curMin) {
                    curMin = currentElement;
                    minListIndex = i;
                }

                // Update the current maximum
                if (currentElement > curMax) {
                    curMax = currentElement;
                }
            }

            // Update the range if a smaller one is found
            if (curMax - curMin < range[1] - range[0]) {
                range[0] = curMin;
                range[1] = curMax;
            }

            // Move to the next element in the list that had the minimum value
            if (++indices[minListIndex] == nums.get(minListIndex).size()) break;
        }

        return range;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2.java`](./Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2.java)

```java
import java.util.*;

public class Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2 {

    public int[] smallestRange(List<List<Integer>> nums) {
        // Priority queue to store (value, list index, element index)
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );
        int maxVal = Integer.MIN_VALUE, rangeStart = 0, rangeEnd =
            Integer.MAX_VALUE;

        // Insert the first element from each list into the min-heap
        for (int i = 0; i < nums.size(); i++) {
            pq.offer(new int[] { nums.get(i).get(0), i, 0 });
            maxVal = Math.max(maxVal, nums.get(i).get(0));
        }

        // Continue until we can't proceed further
        while (pq.size() == nums.size()) {
            int[] data = pq.poll();
            int minVal = data[0], row = data[1], col = data[2];

            // Update the smallest range
            if (maxVal - minVal < rangeEnd - rangeStart) {
                rangeStart = minVal;
                rangeEnd = maxVal;
            }

            // If possible, add the next element from the same row to the heap
            if (col + 1 < nums.get(row).size()) {
                int nextVal = nums.get(row).get(col + 1);
                pq.offer(new int[] { nextVal, row, col + 1 });
                maxVal = Math.max(maxVal, nextVal);
            }
        }

        return new int[] { rangeStart, rangeEnd };
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach3.java`](./Solution0632_SmallestRangeCoveringElementsFromKLists_Approach3.java)

```java
import java.util.*;

public class Solution0632_SmallestRangeCoveringElementsFromKLists_Approach3 {

    public int[] smallestRange(List<List<Integer>> nums) {
        List<int[]> merged = new ArrayList<>();

        // Merge all lists with their list index
        for (int i = 0; i < nums.size(); i++) {
            for (int num : nums.get(i)) {
                merged.add(new int[] { num, i });
            }
        }

        // Sort the merged list
        merged.sort(Comparator.comparingInt(a -> a[0]));

        // Two pointers to track the smallest range
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0, count = 0;
        int rangeStart = 0, rangeEnd = Integer.MAX_VALUE;

        for (int right = 0; right < merged.size(); right++) {
            freq.put(
                merged.get(right)[1],
                freq.getOrDefault(merged.get(right)[1], 0) + 1
            );
            if (freq.get(merged.get(right)[1]) == 1) count++;

            // When all lists are represented, try to shrink the window
            while (count == nums.size()) {
                int curRange = merged.get(right)[0] - merged.get(left)[0];
                if (curRange < rangeEnd - rangeStart) {
                    rangeStart = merged.get(left)[0];
                    rangeEnd = merged.get(right)[0];
                }

                freq.put(
                    merged.get(left)[1],
                    freq.get(merged.get(left)[1]) - 1
                );
                if (freq.get(merged.get(left)[1]) == 0) count--;
                left++;
            }
        }

        return new int[] { rangeStart, rangeEnd };
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0632_smallest_range_covering_elements_from_k_lists/java/Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1Test.java)
- [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0632_smallest_range_covering_elements_from_k_lists/java/Solution0632_SmallestRangeCoveringElementsFromKLists_Approach2Test.java)
- [`Solution0632_SmallestRangeCoveringElementsFromKLists_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_0632_smallest_range_covering_elements_from_k_lists/java/Solution0632_SmallestRangeCoveringElementsFromKLists_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
