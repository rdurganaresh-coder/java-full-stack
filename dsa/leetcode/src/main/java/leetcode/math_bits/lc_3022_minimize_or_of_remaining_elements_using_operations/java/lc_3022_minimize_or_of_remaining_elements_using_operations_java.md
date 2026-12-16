<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3022 — Minimize OR of Remaining Elements Using Operations

### *Bit Manipulation & Math · Array, Greedy, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3022** | 🔴 Hard | Array, Greedy, Bit Manipulation | [`Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach1.java`](./Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach1.java) · [`Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2.java`](./Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimize-or-of-remaining-elements-using-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `k`.

In one operation, you can pick any index `i` of `nums` such that `0 <= i < nums.length - 1` and replace `nums[i]` and `nums[i + 1]` with a single occurrence of `nums[i] & nums[i + 1]`, where `&` represents the bitwise `AND` operator.

Return _the**minimum** possible value of the bitwise _`OR` _of the remaining elements of_ `nums` _after applying**at most**_ `k` _operations_.

**Example 1:**
    
    
    **Input:** nums = [3,5,3,2,7], k = 2
    **Output:** 3
    **Explanation:** Let's do the following operations:
    1. Replace nums[0] and nums[1] with (nums[0] & nums[1]) so that nums becomes equal to [1,3,2,7].
    2. Replace nums[2] and nums[3] with (nums[2] & nums[3]) so that nums becomes equal to [1,3,2].
    The bitwise-or of the final array is 3.
    It can be shown that 3 is the minimum possible value of the bitwise OR of the remaining elements of nums after applying at most k operations.

**Example 2:**
    
    
    **Input:** nums = [7,3,15,14,2,8], k = 4
    **Output:** 2
    **Explanation:** Let's do the following operations:
    1. Replace nums[0] and nums[1] with (nums[0] & nums[1]) so that nums becomes equal to [3,15,14,2,8]. 
    2. Replace nums[0] and nums[1] with (nums[0] & nums[1]) so that nums becomes equal to [3,14,2,8].
    3. Replace nums[0] and nums[1] with (nums[0] & nums[1]) so that nums becomes equal to [2,2,8].
    4. Replace nums[1] and nums[2] with (nums[1] & nums[2]) so that nums becomes equal to [2,0].
    The bitwise-or of the final array is 2.
    It can be shown that 2 is the minimum possible value of the bitwise OR of the remaining elements of nums after applying at most k operations.
    

**Example 3:**
    
    
    **Input:** nums = [10,7,10,3,9,14,9,4], k = 1
    **Output:** 15
    **Explanation:** Without applying any operations, the bitwise-or of nums is 15.
    It can be shown that 15 is the minimum possible value of the bitwise OR of the remaining elements of nums after applying at most k operations.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] < 2^30`
  * `0 <= k < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum OR After Operations (Bitwise AND + Greedy) — [`Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach1.java`](./Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The key observation is that merging two adjacent elements using bitwise AND can only clear bits; it can never set a bit. To minimize the final bitwise OR, we greedily try to eliminate each bit from the answer, starting from the highest bit. We check whether the array can be partitioned into segments whose bitwise AND has none of the bits we want to eliminate, using at most k merge operations.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Initialize ans = 0 to store the minimum possible bitwise OR.

- Iterate through each bit from 29 down to 0.

- Temporarily mark the current bit as forbidden, along with all previously eliminated bits.

- Traverse the array and calculate the bitwise AND of consecutive elements in each segment.

- When the segment's AND contains no forbidden bits, finish that segment and reset the running AND.

- Count the merges required to form these segments. If the number of operations exceeds k, the current bit must remain in the answer. Otherwise, keep it eliminated.

- Return ans after checking all bits.
**Complexity**

- Time complexity: (O(30n)=O(n)), since we check 30 bits for each element.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:(O(1)), because we use only a constant number of variables.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimize-or-of-remaining-elements-using-operations/solutions/8568059/)_

```java
import java.util.*;

public class Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach1 {
    public int minOrAfterOperations(int[] nums, int k) {
        int ans = 0;
        int mask = 0;

        for (int bit = 29; bit >= 0; bit--) {
            int testMask = mask | (1 << bit);
            int operations = 0;
            int curr = -1;

            for (int num : nums) {
                curr &= num;

                if ((curr & testMask) == 0) {
                    curr = -1;
                } else {
                    operations++;
                }
            }

            if (operations > k) {
                ans |= (1 << bit);
            } else {
                mask = testMask;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Bitmask solution [EXPLAINED] — [`Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2.java`](./Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2.java)

#### 📝 Explanation

**Intuition**

The intuition behind this problem is to find the smallest possible bitwise OR result after performing at most k operations, where each operation allows us to skip certain elements in the array. To achieve this, I check each bit position from the highest (30) to the lowest (0) and determine if it can be included in the result by counting how many segments of the array can be skipped while keeping the bit set.

**Approach**

The approach involves iterating over each bit, using a mask to track the AND result of elements in segments, and updating the result if the number of segments that can be skipped is within the limit k.

**Complexity**

- Time complexity:
 O(n * 31) (or O(n)) because we process each bit for every element.

- Space complexity:
O(1) since we only use a few variables to track the result and masks.

_Explanation source: [original post](https://leetcode.com/problems/minimize-or-of-remaining-elements-using-operations/solutions/6346213/)_

```java
import java.util.*;

public class Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2 {
    public int minOrAfterOperations(int[] nums, int k) {
        int result = 0; // Initialize the result to 0

        // Iterate over each bit position from 30 down to 0
        for (int bit = 30; bit >= 0; bit--) {
            int segmentCount = 0; // Count of valid segments
            int currentMask = (1 << 30) - 1; // Initialize with all bits set
            int target = result | ((1 << bit) - 1); // Target value for the current bit

            // Check if the current bit can be set in the result
            for (int num : nums) {
                currentMask &= num; // Perform bitwise AND with the current number
                if ((currentMask | target) == target) {
                    segmentCount++; // Increment segment count
                    currentMask = (1 << 30) - 1; // Reset the mask for the next segment
                }
            }

            // If the number of segments is greater than 'k', set the current bit in the result
            if (nums.length - segmentCount > k) {
                result |= (1 << bit);
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3022_minimize_or_of_remaining_elements_using_operations/java/Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach1Test.java)
- [`Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3022_minimize_or_of_remaining_elements_using_operations/java/Solution3022_MinimizeOrOfRemainingElementsUsingOperations_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
