<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #643 — Maximum Average Subarray I

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#643** | 🟢 Easy | Array, Sliding Window | [`Solution0643_MaximumAverageSubarrayI_Approach1.java`](./Solution0643_MaximumAverageSubarrayI_Approach1.java) · [`Solution0643_MaximumAverageSubarrayI_Approach2.java`](./Solution0643_MaximumAverageSubarrayI_Approach2.java) · [`Solution0643_MaximumAverageSubarrayI_Approach3.java`](./Solution0643_MaximumAverageSubarrayI_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-average-subarray-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` consisting of `n` elements, and an integer `k`.

Find a contiguous subarray whose **length is equal to** `k` that has the maximum average value and return _this value_. Any answer with a calculation error less than `10^-5` will be accepted.

**Example 1:**
    
    
    **Input:** nums = [1,12,-5,-6,50,3], k = 4
    **Output:** 12.75000
    **Explanation:** Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
    

**Example 2:**
    
    
    **Input:** nums = [5], k = 1
    **Output:** 5.00000
    

**Constraints:**

  * `n == nums.length`
  * `1 <= k <= n <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 99.97%✅| Sliding Window | Easy and Beginner's friendly | JAVA | C++| Python | JS — [`Solution0643_MaximumAverageSubarrayI_Approach1.java`](./Solution0643_MaximumAverageSubarrayI_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

- To find the contiguous subarray of length k with the maximum average, we can use the sliding window technique. Instead of recalculating the sum for every subarray, we maintain a running sum of size k, updating it by subtracting the element leaving the window and adding the new element entering the window. This efficiently tracks the maximum sum.

**🛠️ Approach**

1. Initialize the sum of the first k elements as the initial window sum.
2. Set maxSum = sum.
3. Slide the window through the array from index k to n-1:
   - Subtract nums[i - k] (element leaving the window)
   - Add nums[i] (element entering the window)
   - Update maxSum if the current sum is greater.
4. After processing all windows, return maxSum / k as the maximum average.

**📊 Complexity**

- Time complexity: $$O(n)$$ → Single pass through the array using the sliding window.
- Space complexity: $$O(1)$$ → Only a few variables are used; no extra data structures.

_Explanation source: [original post](https://leetcode.com/problems/maximum-average-subarray-i/solutions/7699015/)_

```java
import java.util.*;

public class Solution0643_MaximumAverageSubarrayI_Approach1 {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        int maxSum = sum;
        for (int i = k; i < n; i++) {
            sum = sum - nums[i - k] + nums[i];
            if (sum > maxSum) {
                maxSum = sum;
            }
        }
        return (double) maxSum / k;
    }
}
```

### 💡 Approach 2: Sliding Window || 🔍 Best Approach with O(n) || Java — [`Solution0643_MaximumAverageSubarrayI_Approach2.java`](./Solution0643_MaximumAverageSubarrayI_Approach2.java)

#### 📝 Explanation

**🚀 Maximum Average Subarray**

---

**🧠 Intuition**

Imagine you have a long list of numbers, and you want to find the best `k`-sized group that gives the highest average.
Instead of checking every possible group from scratch (which is slow), we can **slide a window** across the array to efficiently keep track of the sum.

**🔍 Approach**

1️⃣ **Start with the first `k` elements**
   - Compute the sum of the first `k` numbers.
   - This forms our **initial window**.

2️⃣ **Slide the window across the array**
   - Move the window **one step to the right**.
   - Subtract the element that is leaving the window.
   - Add the new element that is entering.
   - Update the maximum sum if this new sum is greater.

3️⃣ **Compute the final answer**
   - Divide the maximum sum by `k` to get the maximum average.

**⏳ Complexity**

- **O(n)** → Since we traverse the array just once.
- This is much better than the naive **O(n × k)** approach that recalculates the sum for every subarray.
- Space complexity: O(1)

This technique is called **Sliding Window** and helps solve many similar problems efficiently! 🚀🔥

---

**🚀 Sliding Window Concept (For Beginners)**

The Sliding Window technique is used to efficiently process a contiguous section of data (like a substring or subarray) while avoiding unnecessary recomputation.

**💡 How It Works?**

🔹 Fixed Size Window: Maintain a window of size k, process it, and slide it forward.
🔹 Dynamic Window: Expand or shrink the window based on conditions.
🔹 Efficiency: Instead of recalculating for every new window, update counts smartly as elements enter and leave.

**✨ Why Use It?**

✅ Faster than brute force (O(N) instead of O(N*K)).
✅ Saves computation by reusing previous results.
✅ Common in substring, subarray, and pattern-matching problems.

🚀 Perfect for problems involving contiguous elements!

_Explanation source: [original post](https://leetcode.com/problems/maximum-average-subarray-i/solutions/6490657/)_

```java
import java.util.*;

public class Solution0643_MaximumAverageSubarrayI_Approach2 {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0;

        // Compute initial window sum
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        double maxSum = sum;

        // Slide the window
        for (int i = k; i < nums.length; i++) {
            sum = sum - nums[i - k] + nums[i]; // Remove leftmost, add rightmost
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum / k; // Return the maximum average
    }
}
```

### 💡 Approach 3: 🚀 Sliding Window | O(n) Time | Max Average Subarray (Java) — [`Solution0643_MaximumAverageSubarrayI_Approach3.java`](./Solution0643_MaximumAverageSubarrayI_Approach3.java)

#### 📝 Explanation

**Intuition**

We need the maximum average of any subarray of length k.
Since the window size is fixed, recalculating the sum for every subarray would be inefficient.
Instead, we can reuse the previous sum by sliding the window forward and updating it in constant time.

**Approach**

1. Compute the sum of the first k elements.
2. Store this sum as the current maximum.
3. Slide the window one element at a time:
4. Add the new element entering the window.
5. Remove the element leaving the window.
6. Update the maximum sum after each slide.
7. Divide the maximum sum by k to get the maximum average.

This avoids repeated calculations and keeps the solution optimal.

**Complexity**

- Time complexity:
O(n) — each element is processed exactly once.

- Space complexity:
O(1) — only constant extra space is used.

_Explanation source: [original post](https://leetcode.com/problems/maximum-average-subarray-i/solutions/7561809/)_

```java
import java.util.*;

public class Solution0643_MaximumAverageSubarrayI_Approach3 {
    public double findMaxAverage(int[] nums, int k) {
        int windowSum = 0;

        // first window
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;

        // slide the window
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i];        // add new element
            windowSum -= nums[i - k];    // remove old element
            maxSum = Math.max(maxSum, windowSum);
        }

        return (double) maxSum / k;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0643_MaximumAverageSubarrayI_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0643_maximum_average_subarray_i/java/Solution0643_MaximumAverageSubarrayI_Approach1Test.java)
- [`Solution0643_MaximumAverageSubarrayI_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0643_maximum_average_subarray_i/java/Solution0643_MaximumAverageSubarrayI_Approach2Test.java)
- [`Solution0643_MaximumAverageSubarrayI_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0643_maximum_average_subarray_i/java/Solution0643_MaximumAverageSubarrayI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
