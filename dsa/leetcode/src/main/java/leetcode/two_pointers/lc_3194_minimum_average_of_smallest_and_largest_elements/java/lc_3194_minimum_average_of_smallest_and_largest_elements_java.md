<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3194 — Minimum Average of Smallest and Largest Elements

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3194** | 🟢 Easy | Array, Two Pointers, Sorting | [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1.java`](./Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1.java) · [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2.java`](./Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-average-of-smallest-and-largest-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have an array of floating point numbers `averages` which is initially empty. You are given an array `nums` of `n` integers where `n` is even.

You repeat the following procedure `n / 2` times:

  * Remove the **smallest** element, `minElement`, and the **largest** element `maxElement`, from `nums`.
  * Add `(minElement + maxElement) / 2` to `averages`.



Return the **minimum** element in `averages`.

**Example 1:**

**Input:** nums = [7,8,3,4,15,13,4,1]

**Output:** 5.5

**Explanation:**

step | nums | averages  
---|---|---  
0 | [7,8,3,4,15,13,4,1] | []  
1 | [7,8,3,4,13,4] | [8]  
2 | [7,8,4,4] | [8,8]  
3 | [7,4] | [8,8,6]  
4 | [] | [8,8,6,5.5]  
The smallest element of averages, 5.5, is returned.

**Example 2:**

**Input:** nums = [1,9,8,3,10,5]

**Output:** 5.5

**Explanation:**

step | nums | averages  
---|---|---  
0 | [1,9,8,3,10,5] | []  
1 | [9,8,3,5] | [5.5]  
2 | [8,5] | [5.5,6]  
3 | [] | [5.5,6,6.5]  
  
**Example 3:**

**Input:** nums = [1,2,3,7,8,9]

**Output:** 5.0

**Explanation:**

step | nums | averages  
---|---|---  
0 | [1,2,3,7,8,9] | []  
1 | [2,3,7,8] | [5]  
2 | [3,7] | [5,5]  
3 | [] | [5,5,5]  
  
**Constraints:**

  * `2 <= n == nums.length <= 50`
  * `n` is even.
  * `1 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡ — [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1.java`](./Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to repeatedly remove the minimum and maximum elements from an array, calculate their average, and find the minimum of all these averages. By sorting the array first, we can efficiently pair the smallest with the largest elements using two pointers, avoiding repeated minimum/maximum searches.

**Approach**

We'll use a sorted two-pointer pairing strategy:
1. **Sorting**: Sort the array to arrange elements from smallest to largest
2. **Two-pointer initialization**: Left pointer at start, right pointer at end
3. **Pairing iteration**: Pair elements from opposite ends for n/2 iterations
4. **Average calculation**: Compute average of paired elements (nums[i] + nums[j]) / 2.0
5. **Minimum tracking**: Keep track of the smallest average encountered
6. **Pointer convergence**: Move pointers inward after each pairing

This approach efficiently pairs extremes by leveraging the sorted order.

**Complexity**

- Time complexity: $$O(n \log n)$$
  Where n is the array length, dominated by the sorting operation. Pairing is O(n).

- Space complexity: $$O(1)$$
  We use only constant extra space for pointers and minimum tracker (sorting is typically in-place).

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-of-smallest-and-largest-elements/solutions/7505902/)_

```java
import java.util.*;

public class Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1 {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        double minAvg = Double.MAX_VALUE;
        int j = nums.length - 1;

        for (int i = 0; i < nums.length / 2; i++) {
            double avg = (nums[i] + nums[j]) / 2.0;
            minAvg = Math.min(minAvg, avg);
            j--;
        }

        return minAvg;
    }
}
```

### 💡 Approach 2: Minimal Approach | Two pointers — [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2.java`](./Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2.java)

#### 📝 Explanation

**Approach**

**Sort the Numbers:** Arrange the numbers in ascending order.

**Start with the Biggest Number:** Assume the largest number is the minimum average (for now).

**Compare Averages:**
-    Take numbers from the start (left) and end (right) of the array.
-    Calculate their average and check if it's smaller than the current minimum.
-    Move inward: increase left and decrease right to check the next pair.

**Return the Smallest Average:** After checking all pairs, the smallest average is returned.
**Complexity**

- Time complexity: O(NLogN)
- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-average-of-smallest-and-largest-elements/solutions/6103938/)_

```java
import java.util.*;

public class Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2 {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        int left = 0, right = nums.length-1;
        double average = nums[right];
        while(left < right)
            average = Math.min(((nums[left++]+nums[right--])/2D) , average); 
        return average;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3194_minimum_average_of_smallest_and_largest_elements/java/Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1Test.java)
- [`Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3194_minimum_average_of_smallest_and_largest_elements/java/Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
