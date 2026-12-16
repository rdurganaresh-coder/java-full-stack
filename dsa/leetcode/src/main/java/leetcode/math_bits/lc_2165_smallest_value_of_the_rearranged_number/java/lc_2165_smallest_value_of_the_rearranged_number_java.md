<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2165 — Smallest Value of the Rearranged Number

### *Bit Manipulation & Math · Math, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2165** | 🟡 Medium | Math, Sorting | [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach1.java`](./Solution2165_SmallestValueOfTheRearrangedNumber_Approach1.java) · [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach2.java`](./Solution2165_SmallestValueOfTheRearrangedNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/smallest-value-of-the-rearranged-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `num.` **Rearrange** the digits of `num` such that its value is **minimized** and it does not contain **any** leading zeros.

Return _the rearranged number with minimal value_.

Note that the sign of the number does not change after rearranging the digits.

**Example 1:**
    
    
    **Input:** num = 310
    **Output:** 103
    **Explanation:** The possible arrangements for the digits of 310 are 013, 031, 103, 130, 301, 310. 
    The arrangement with the smallest value that does not contain any leading zeros is 103.
    

**Example 2:**
    
    
    **Input:** num = -7605
    **Output:** -7650
    **Explanation:** Some possible arrangements for the digits of -7605 are -7650, -6705, -5076, -0567.
    The arrangement with the smallest value that does not contain any leading zeros is -7650.
    

**Constraints:**

  * `-10^15 <= num <= 10^15`

---

## ☕ Java Solutions

### 💡 Approach 1: Java | Sorting + Greedy | Beat 84.15% — [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach1.java`](./Solution2165_SmallestValueOfTheRearrangedNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

For a positive number, the smallest value is obtained by arranging digits in ascending order. However, leading zeros are not allowed, so the first non-zero digit is placed at the front and all zeros are placed immediately after it.

For a negative number, we need the smallest value, which means making the magnitude as large as possible. Therefore, the digits are arranged in descending order and the negative sign is added back.

**Approach**

1. If the number is positive:
   - Convert the number to a character array.
   - Sort the digits in ascending order.
   - Count leading zeros.
   - Place the first non-zero digit at the beginning.
   - Append all zeros and then the remaining digits.

2. If the number is negative:
   - Take the absolute value.
   - Sort the digits in ascending order.
   - Reverse the sorted array to get descending order.
   - Build the number and restore the negative sign.

3. Return the resulting number.

**Complexity**

- Time complexity:
O(n log n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/smallest-value-of-the-rearranged-number/solutions/8327320/)_

```java
import java.util.*;

public class Solution2165_SmallestValueOfTheRearrangedNumber_Approach1 {
    public long smallestNumber(long num) {
         if (num > 0) {
            char[] nums = String.valueOf(num).toCharArray();
            Arrays.sort(nums);
            StringBuilder sb = new StringBuilder();
            boolean leadingZero = true;
            int zeroCount = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == '0' && leadingZero) {
                    zeroCount++;
                } else {
                    sb.append(nums[i]);
                    if (zeroCount > 0) {
                        for (int j = 0; j < zeroCount; j++) {
                            sb.append('0');
                        }
                        zeroCount = 0;
                        leadingZero = false;
                    }
                }
            }
            long ans = Long.parseLong(sb.toString());
            return ans;
        } else {
            num = Math.abs(num);
            char[] nums = String.valueOf(num).toCharArray();
            Arrays.sort(nums);
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                char temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right--;
            }
            StringBuilder sb = new StringBuilder();
            for (char c : nums) {
                sb.append(c);
            }
            long ans = -Long.parseLong(sb.toString());
            return ans;
        }
    }
}
```

### 💡 Approach 2: Minimal Effort, Maximum Brilliance (No sorting)✨ — [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach2.java`](./Solution2165_SmallestValueOfTheRearrangedNumber_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(logN)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/smallest-value-of-the-rearranged-number/solutions/7266813/)_

```java
import java.util.*;

public class Solution2165_SmallestValueOfTheRearrangedNumber_Approach2 {
    public long smallestNumber(long num) {
        // Base case: if input number is 0, return 0 directly
        if (num == 0) return 0;

        // Check if number is positive or negative
        boolean isPositive = (num > 0) ? true : false;

        // Work with absolute value (ignore sign for now)
        num = Math.abs(num);

        // Frequency array to count digits (0–9)
        long[] hash = new long[10];

        // Count occurrences of each digit
        while (num != 0) {
            hash[(int)(num % 10)]++; // increase count for that digit
            num /= 10; // remove last digit
        }

        // This will store the final answer
        long ans = 0;

        // ========== CASE 1: POSITIVE NUMBER ==========
        if (isPositive) {

            // Step 1: Find the smallest non-zero digit to avoid leading zeros
            int i = 1;
            while (i <= 9) {
                if (hash[i] > 0) {
                    ans = ans * 10 + i; // place smallest non-zero at start
                    hash[i]--; // use that digit once
                    break;
                }
                i++;
            }

            // Step 2: Add all zeros right after the first non-zero
            while (hash[0] != 0) {
                ans = ans * 10 + 0;
                hash[0]--;
            }

            // Step 3: Add all remaining digits in ascending order
            for (int j = i; j <= 9; j++) {
                while (hash[j] > 0) {
                    ans = ans * 10 + j;
                    hash[j]--;
                }
            }

            // Final smallest number for positive case
            return ans;
        }

        // ========== CASE 2: NEGATIVE NUMBER ==========
        else {
            // For negative numbers, we want the smallest possible value,
            // i.e., the largest number when digits are arranged in descending order,
            // and then multiplied by -1.

            for (int i = 9; i >= 0; i--) {
                while (hash[i] > 0) {
                    ans = ans * 10 + i; // add digits from 9 to 0
                    hash[i]--;
                }
            }

            // Negate the result to restore the sign
            return -1 * ans;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2165_smallest_value_of_the_rearranged_number/java/Solution2165_SmallestValueOfTheRearrangedNumber_Approach1Test.java)
- [`Solution2165_SmallestValueOfTheRearrangedNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2165_smallest_value_of_the_rearranged_number/java/Solution2165_SmallestValueOfTheRearrangedNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
