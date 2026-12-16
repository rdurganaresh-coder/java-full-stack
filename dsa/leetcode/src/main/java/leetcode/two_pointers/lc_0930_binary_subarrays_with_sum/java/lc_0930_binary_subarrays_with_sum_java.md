<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #930 — Binary Subarrays With Sum

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#930** | 🟡 Medium | Array, Hash Table, Sliding Window, Prefix Sum | [`Solution0930_BinarySubarraysWithSum_Approach1.java`](./Solution0930_BinarySubarraysWithSum_Approach1.java) · [`Solution0930_BinarySubarraysWithSum_Approach2.java`](./Solution0930_BinarySubarraysWithSum_Approach2.java) · [`Solution0930_BinarySubarraysWithSum_Approach3.java`](./Solution0930_BinarySubarraysWithSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-subarrays-with-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary array `nums` and an integer `goal`, return _the number of non-empty**subarrays** with a sum_ `goal`.

A **subarray** is a contiguous part of the array.

**Example 1:**
    
    
    **Input:** nums = [1,0,1,0,1], goal = 2
    **Output:** 4
    **Explanation:** The 4 subarrays are bolded and underlined below:
    [_**1,0,1**_ ,0,1]
    [_**1,0,1,0**_ ,1]
    [1,_**0,1,0,1**_]
    [1,0,_**1,0,1**_]
    

**Example 2:**
    
    
    **Input:** nums = [0,0,0,0,0], goal = 0
    **Output:** 15
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `nums[i]` is either `0` or `1`.
  * `0 <= goal <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0930_BinarySubarraysWithSum_Approach1.java`](./Solution0930_BinarySubarraysWithSum_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Why Usual Sliding Window Fails**

**Approach Explanation**

1. **Breaking Down the Solution:**
   - The solution employs a helper function `atMost(nums, goal)` to find the number of subarrays with sum at most equal to `goal`.
   - The `numSubarraysWithSum` function returns the difference between `atMost(nums, goal)` and `atMost(nums, goal - 1)`, effectively finding the number of subarrays with sum exactly equal to `goal`.

2. **Understanding `atMost` Function:**
   - This function iterates through the `nums` array from left to right using two pointers (`head` and `tail`) to define a sliding window.
   - `sum` keeps track of the current sum of elements within the window.
   - Whenever `sum` exceeds `goal`, it shrinks the window from the left (`tail`) until `sum` is less than or equal to `goal`.
   - For each valid window, it calculates the number of subarrays it can form and adds it to the `result`.

3. **Understanding `numSubarraysWithSum` Function:**
   - It computes the total number of subarrays with sum equal to `goal` by subtracting the count of subarrays with sum less than `goal` from the count of subarrays with sum less than or equal to `goal - 1`.
   - This is based on the idea that by subtracting `atMost(nums, goal - 1)` from `atMost(nums, goal)`, we are effectively removing subarrays whose sum is strictly less than `goal`.

4. **Understanding the Algorithm\'s Efficiency:**
   - The algorithm utilizes a sliding window technique, which allows it to traverse the `nums` array only once, resulting in a time complexity of O(N), where N is the length of the input array.
   - It uses constant space for storing variables like `head`, `tail`, `sum`, and `result`, leading to an overall space complexity of O(1).

**If you are not able to understand, I have made a video too.**

**Upvote the solution**

_Explanation source: [original post](https://leetcode.com/problems/binary-subarrays-with-sum/solutions/4873917/)_

```java
import java.util.*;

public class Solution0930_BinarySubarraysWithSum_Approach1 {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int totalCount = 0;
        int currentSum = 0;
        // {prefix: number of occurrence}
        Map<Integer, Integer> freq = new HashMap<>(); // To store the frequency of prefix sums

        for (int num : nums) {
            currentSum += num;
            if (currentSum == goal){
                totalCount++;
            }

            // Check if there is any prefix sum that can be subtracted from the current sum to get the desired goal
            if (freq.containsKey(currentSum - goal)){
                totalCount += freq.get(currentSum - goal);
            }

            freq.put(currentSum, freq.getOrDefault(currentSum, 0) + 1);
        }

        return totalCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0930_BinarySubarraysWithSum_Approach2.java`](./Solution0930_BinarySubarraysWithSum_Approach2.java)

```java
import java.util.*;

public class Solution0930_BinarySubarraysWithSum_Approach2 {
    // Helper function to count the number of subarrays with sum at most the given goal
    private int slidingWindowAtMost(int[] nums, int goal) {
        int start = 0, currentSum = 0, totalCount = 0;

        // Iterate through the array using a sliding window approach
        for (int end = 0; end < nums.length; end++) {
            currentSum += nums[end];

            // Adjust the window by moving the start pointer to the right
            // until the sum becomes less than or equal to the goal
            while (start <= end && currentSum > goal) {
                currentSum -= nums[start++];
            }

            // Update the total count by adding the length of the current subarray
            totalCount += end - start + 1;
        }
        return totalCount;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        return slidingWindowAtMost(nums, goal) - slidingWindowAtMost(nums, goal - 1);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0930_BinarySubarraysWithSum_Approach3.java`](./Solution0930_BinarySubarraysWithSum_Approach3.java)

```java
import java.util.*;

public class Solution0930_BinarySubarraysWithSum_Approach3 {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int start = 0;
        int prefixZeros = 0;
        int currentSum = 0;
        int totalCount = 0;

        // Loop through the array using end pointer
        for (int end = 0; end < nums.length; end++) {
            // Add current element to the sum
            currentSum += nums[end];
            
            // Slide the window while condition is met
            while (start < end && (nums[start] == 0 || currentSum > goal)) {
                if (nums[start] == 1) {
                    prefixZeros = 0;
                } else {
                    prefixZeros++;
                }
                
                currentSum -= nums[start];
                start++;
            }
            
            // Count subarrays when window sum matches the goal
            if (currentSum == goal) {
                totalCount += 1 + prefixZeros;
            }
        }
        
        return totalCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0930_BinarySubarraysWithSum_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0930_binary_subarrays_with_sum/java/Solution0930_BinarySubarraysWithSum_Approach1Test.java)
- [`Solution0930_BinarySubarraysWithSum_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0930_binary_subarrays_with_sum/java/Solution0930_BinarySubarraysWithSum_Approach2Test.java)
- [`Solution0930_BinarySubarraysWithSum_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0930_binary_subarrays_with_sum/java/Solution0930_BinarySubarraysWithSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
