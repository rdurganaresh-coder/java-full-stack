<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2593 — Find Score of an Array After Marking All Elements

### *Heaps & Priority Queues · Array, Hash Table, Sorting, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2593** | 🟡 Medium | Array, Hash Table, Sorting, Heap (Priority Queue), Simulation | [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1.java`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1.java) · [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2.java`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2.java) · [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3.java`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-score-of-an-array-after-marking-all-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of positive integers.

Starting with `score = 0`, apply the following algorithm:

  * Choose the smallest integer of the array that is not marked. If there is a tie, choose the one with the smallest index.
  * Add the value of the chosen integer to `score`.
  * Mark **the chosen element and its two adjacent elements if they exist**.
  * Repeat until all the array elements are marked.



Return _the score you get after applying the above algorithm_.

**Example 1:**
    
    
    **Input:** nums = [2,1,3,4,5,2]
    **Output:** 7
    **Explanation:** We mark the elements as follows:
    - 1 is the smallest unmarked element, so we mark it and its two adjacent elements: [_2_ ,_1_ ,_3_ ,4,5,2].
    - 2 is the smallest unmarked element, so we mark it and its left adjacent element: [_2_ ,_1_ ,_3_ ,4,_5_ ,_2_].
    - 4 is the only remaining unmarked element, so we mark it: [_2_ ,_1_ ,_3_ ,_4_ ,_5_ ,_2_].
    Our score is 1 + 2 + 4 = 7.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,5,1,3,2]
    **Output:** 5
    **Explanation:** We mark the elements as follows:
    - 1 is the smallest unmarked element, so we mark it and its two adjacent elements: [2,3,_5_ ,_1_ ,_3_ ,2].
    - 2 is the smallest unmarked element, since there are two of them, we choose the left-most one, so we mark the one at index 0 and its right adjacent element: [_2_ ,_3_ ,_5_ ,_1_ ,_3_ ,2].
    - 2 is the only remaining unmarked element, so we mark it: [_2_ ,_3_ ,_5_ ,_1_ ,_3_ ,_2_].
    Our score is 1 + 2 + 2 = 5.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1.java`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approch 1: Stack (Most Optimal Beats 99 % soln)**

**Intuition**

The goal is to compute a score by summing specific elements in the array, following a rule where alternate elements are skipped. To achieve this efficiently, we use a deque to temporarily store elements as we traverse the array.

The main idea is:

1. Process elements in a sequential manner.
2. Use a condition to flush and process the queue when the current number is greater than or equal to the last element in the queue.
3. Skip alternate elements during processing.

This ensures an efficient traversal while maintaining the required logic.

**Approach**

1. Use a `deque` (double-ended queue) to temporarily store elements.
2. Traverse the array:
- If the current element is greater than or equal to the last element in the queue:
- Process the queue by summing elements alternately.
- Otherwise, add the current element to the queue.
3. After traversing the array, process any remaining elements in the queue, summing alternate values.
4. Return the computed score.

This approach avoids redundant checks and ensures an efficient solution.

**Complexity**

- **Time complexity:**
$$O(N)$$
Each element is added to and removed from the queue at most once.

- **Space complexity:**
$$O(N)$$
The deque can grow to hold all elements in the worst case.

**Approch 2 : Sorting**

**Intuition**

The problem involves finding the score by selecting elements from an array `nums` and marking the selected element and its adjacent neighbors (left and right) as "processed." The score is incremented by the value of the selected element, and no element can be selected more than once.

**Approach**

1. **Sorting**: First, sort the elements of nums along with their original indices to process the elements in increasing order.
2. **Processing the elements:** For each element in the sorted list:
- If it has not been marked as "processed" (i.e., its value is not -1):
- Add its value to the score.
- Mark the current element and its adjacent neighbors as "processed" by setting them to -1.
3. **Final Result:** The total score after processing all valid elements is returned.

**Complexity**

- **Time complexity:**
$$O(N log N)$$

- **Space complexity:**
$$O(N)$$

**Approch 3: Heap**

**Approach**

1. Using a min-heap (priority queue) to process elements in ascending order of their values.
2. modify nums directly by setting the marked elements to -1 (or any value that is not in the range of valid numbers in nums).
3. Just ensure that the heap operates based on the current values of nums.

**Complexity**

- **Time complexity:**
$$O(N log N)$$

- **Space complexity:**
$$O(N)$$

_Explanation source: [original post](https://leetcode.com/problems/find-score-of-an-array-after-marking-all-elements/solutions/6141171/)_

```java
import java.util.*;

public class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1 {

    public long findScore(int[] nums) {
        long ans = 0;
        int[][] customSorted = new int[nums.length][2];
        boolean[] marked = new boolean[nums.length];

        for (int i = 0; i < nums.length; i++) {
            customSorted[i][0] = nums[i];
            customSorted[i][1] = i;
        }

        Arrays.sort(customSorted, (arr1, arr2) -> arr1[0] - arr2[0]);

        for (int i = 0; i < nums.length; i++) {
            int number = customSorted[i][0];
            int index = customSorted[i][1];
            if (!marked[index]) {
                ans += number;
                marked[index] = true;
                // mark adjacent elements if they exist
                if (index - 1 >= 0) {
                    marked[index - 1] = true;
                }
                if (index + 1 < nums.length) {
                    marked[index + 1] = true;
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2.java`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2.java)

```java
import java.util.*;

public class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2 {

    public long findScore(int[] nums) {
        long ans = 0;
        boolean[] marked = new boolean[nums.length];

        PriorityQueue<int[]> heap = new PriorityQueue<>((arr1, arr2) -> {
            if (arr1[0] != arr2[0]) return arr1[0] - arr2[0];
            return arr1[1] - arr2[1];
        });

        for (int i = 0; i < nums.length; i++) {
            heap.add(new int[] { nums[i], i });
        }

        while (!heap.isEmpty()) {
            int[] element = heap.remove();
            int number = element[0];
            int index = element[1];
            if (!marked[index]) {
                ans += number;
                marked[index] = true;
                // mark adjacent elements if they exist
                if (index - 1 >= 0) {
                    marked[index - 1] = true;
                }
                if (index + 1 < nums.length) {
                    marked[index + 1] = true;
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3.java`](./Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3.java)

```java
import java.util.*;

public class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3 {

    public long findScore(int[] numbers) {
        long ans = 0;
        for (int i = 0; i < numbers.length; i += 2) {
            int currentStart = i;
            while (i + 1 < numbers.length && numbers[i + 1] < numbers[i]) {
                i++;
            }
            for (
                int currentIndex = i;
                currentIndex >= currentStart;
                currentIndex -= 2
            ) {
                ans += numbers[currentIndex];
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2593_find_score_of_an_array_after_marking_all_elements/java/Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1Test.java)
- [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2593_find_score_of_an_array_after_marking_all_elements/java/Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach2Test.java)
- [`Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2593_find_score_of_an_array_after_marking_all_elements/java/Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
