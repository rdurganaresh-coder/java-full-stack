<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2997 — Minimum Number of Operations to Make Array XOR Equal to K

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2997** | 🟡 Medium | Array, Bit Manipulation | [`Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1.java`](./Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1.java) · [`Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2.java`](./Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-array-xor-equal-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and a positive integer `k`.

You can apply the following operation on the array **any** number of times:

  * Choose **any** element of the array and **flip** a bit in its **binary** representation. Flipping a bit means changing a `0` to `1` or vice versa.



Return _the**minimum** number of operations required to make the bitwise _`XOR` _of**all** elements of the final array equal to _`k`.

**Note** that you can flip leading zero bits in the binary representation of elements. For example, for the number `(101)_2` you can flip the fourth bit and obtain `(1101)_2`.

**Example 1:**
    
    
    **Input:** nums = [2,1,3,4], k = 1
    **Output:** 2
    **Explanation:** We can do the following operations:
    - Choose element 2 which is 3 == (011)_2, we flip the first bit and we obtain (010)_2 == 2. nums becomes [2,1,2,4].
    - Choose element 0 which is 2 == (010)_2, we flip the third bit and we obtain (110)_2 = 6. nums becomes [6,1,2,4].
    The XOR of elements of the final array is (6 XOR 1 XOR 2 XOR 4) == 1 == k.
    It can be shown that we cannot make the XOR equal to k in less than 2 operations.
    

**Example 2:**
    
    
    **Input:** nums = [2,0,2,0], k = 0
    **Output:** 0
    **Explanation:** The XOR of elements of the array is (2 XOR 0 XOR 2 XOR 0) == 0 == k. So no operation is needed.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`
  * `0 <= k <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1.java`](./Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

The problem `Minimum Number of Operations to Make Array XOR Equal to K` asks you to find the minimum number of operations needed to make the XOR of the elements of a given array equal to a target value `k`. Each operation involves choosing an integer from the array and flipping one bit in its binary representation.
**\uD83D\uDCE5Input**

- `nums[]`: An array of integers.
- `k`: The target XOR value.

**\uD83D\uDCE4Output**

The output should be an integer representing the minimum number of operations required to make the XOR of the array equal to `k`.

**\uD83E\uDDE0Thinking Behind the Solution**

1. **Calculate XOR of all elements:** Compute the XOR of all elements in the array and store it as `final_xor`.

2. **Iterate through binary representations:** Iterate through the binary representations of `final_xor` and `k`.

3. **Compare bits and perform operations:** At each position, compare the corresponding bits of `final_xor` and `k`. If they don\'t match, increment a counter indicating the number of operations required to make them match.

4. **Return the final count:** After iterating through all bits, return the final count, which represents the minimum number of operations required.

**\u2705Approach**

1. **Calculate XOR of `nums[]`:**
   - Initialize `final_xor` to `0`.
   - Iterate through each element `n` in `nums[]`.
   - Update `final_xor` by performing bitwise XOR (`^`) with each element `n`.
   - After this loop, `final_xor` will contain the XOR of all integers in the array.

2. **Iterate to Compare Bits:**
   - Initialize `count` to `0`.
   - Start a while loop which continues until either `k` or `final_xor` becomes zero.
   - Within the loop:
     - Compare the rightmost bits of `k` and `final_xor`.
     - If the rightmost bits are not equal, increment the `count` by `1`. This indicates that an operation is required to make the bits match.
     - Right shift `k` and `final_xor` by `1` to remove the rightmost bit.

3. **Return the Count:**
   - Once the while loop finishes, return the `count`, which represents the minimum number of operations required to make the XOR of the array equal to `k`.
**Let\'s walkthrough\uD83D\uDEB6\uD83C\uDFFB\u200D\u2642\uFE0F the implementation process with an example for better understanding\uD83C\uDFAF**

Let\'s walk through the code step by step with the given input `nums = [2,1,3,4]` and `k = 1`.

1. **Initialization**:
   - Initialize `final_xor` to 0.
   - Initialize `count` to 0.

2. **Calculate `final_xor`**:
   - Perform XOR operation on all integers in the array to get `final_xor`.

3. **Iteration**:
   - Enter the while loop.
   - Loop until either `k` or `final_xor` becomes zero.

4. **Iteration 1**:
   - At this step, `k` is 1 and `final_xor` is 4.
   - Check if the rightmost bits of `k` and `final_xor` are different.
   - Increment `count` if they are different.

   - Right shift `k` and `final_xor` to remove their rightmost bits.

5. **Iteration 2**:
   - At this step, `k` is 0 and `final_xor` is 2.
   - Check if the rightmost bits of `k` and `final_xor` are different.
   - Increment `count` if they are different.

   - Right shift `k` and `final_xor` to remove their rightmost bits.

6. **Iteration 3**:
   - At this step, `k` is 0 and `final_xor` is 1.
   - Check if the rightmost bits of `k` and `final_xor` are different.
   - Increment `count` if they are different.

   - Right shift `k` and `final_xor` to remove their rightmost bits.

7. **Iteration 4**:
   - At this step, `k` is 0 and `final_xor` is 0.
   - Both `k` and `final_xor` are now 0, so exit the while loop.

8. **Return result**:
   - Return the final value of `count`.

So, the output for the given input `nums = [2,1,3,4]`, `k = 1` is 2.

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-array-xor-equal-to-k/solutions/5086226/)_

```java
import java.util.*;

public class Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1 {
    public int minOperations(int[] nums, int k) {
        int finalXor = 0;
        // XOR of all integers in the array.
        for (int n : nums) {
            finalXor = finalXor ^ n;
        }
        
        int count = 0;
        // Keep iterating until any of k or finalXor becomes zero.
        while (k > 0 || finalXor > 0) {
            // k % 2 returns the rightmost bit in k,
            // finalXor % 2 returns the rightmost bit in finalXor.
            // Increment counter, if the bits don't match.
            if ((k % 2) != (finalXor % 2)) {
                count++;
            }
            
            // Remove the last bit from both integers.
            k /= 2;
            finalXor /= 2;
        }
        
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2.java`](./Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2.java)

```java
import java.util.*;

public class Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2 {
    public int minOperations(int[] nums, int k) {
        int finalXor = 0;
        for (int n : nums) {
            finalXor = finalXor ^ n;
        }
        
        return Integer.bitCount(finalXor ^ k);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2997_minimum_number_of_operations_to_make_array_xor_equal_to_k/java/Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1Test.java)
- [`Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2997_minimum_number_of_operations_to_make_array_xor_equal_to_k/java/Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
