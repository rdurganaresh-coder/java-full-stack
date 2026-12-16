<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2425 — Bitwise XOR of All Pairings

### *Bit Manipulation & Math · Array, Bit Manipulation, Brainteaser*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2425** | 🟡 Medium | Array, Bit Manipulation, Brainteaser | [`Solution2425_BitwiseXorOfAllPairings_Approach1.java`](./Solution2425_BitwiseXorOfAllPairings_Approach1.java) · [`Solution2425_BitwiseXorOfAllPairings_Approach2.java`](./Solution2425_BitwiseXorOfAllPairings_Approach2.java) · [`Solution2425_BitwiseXorOfAllPairings_Approach3.java`](./Solution2425_BitwiseXorOfAllPairings_Approach3.java) | [Open Problem](https://leetcode.com/problems/bitwise-xor-of-all-pairings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** arrays, `nums1` and `nums2`, consisting of non-negative integers. Let there be another array, `nums3`, which contains the bitwise XOR of **all pairings** of integers between `nums1` and `nums2` (every integer in `nums1` is paired with every integer in `nums2` **exactly once**).

Return _the**bitwise XOR** of all integers in _`nums3`.

**Example 1:**
    
    
    **Input:** nums1 = [2,1,3], nums2 = [10,2,5,0]
    **Output:** 13
    **Explanation:**
    A possible nums3 array is [8,0,7,2,11,3,4,1,9,1,6,3].
    The bitwise XOR of all these numbers is 13, so we return 13.
    

**Example 2:**
    
    
    **Input:** nums1 = [1,2], nums2 = [3,4]
    **Output:** 0
    **Explanation:**
    All possible pairs of bitwise XORs are nums1[0] ^ nums2[0], nums1[0] ^ nums2[1], nums1[1] ^ nums2[0],
    and nums1[1] ^ nums2[1].
    Thus, one possible nums3 array is [2,5,1,6].
    2 ^ 5 ^ 1 ^ 6 = 0, so we return 0.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `0 <= nums1[i], nums2[j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2425_BitwiseXorOfAllPairings_Approach1.java`](./Solution2425_BitwiseXorOfAllPairings_Approach1.java)

```java
import java.util.*;

public class Solution2425_BitwiseXorOfAllPairings_Approach1 {

    public int xorAllNums(int[] nums1, int[] nums2) {
        // Get lengths of arrays
        int len1 = nums1.length;
        int len2 = nums2.length;

        // Map to store frequency of each number
        Map<Integer, Integer> freq = new HashMap<>();

        // Add frequencies for nums1 elements
        // Each element appears n2 times in final result
        for (int num : nums1) {
            freq.put(num, freq.getOrDefault(num, 0) + len2);
        }

        // Add frequencies for nums2 elements
        // Each element appears n1 times in final result
        for (int num : nums2) {
            freq.put(num, freq.getOrDefault(num, 0) + len1);
        }

        // XOR numbers that appear odd number of times
        int ans = 0;
        for (int num : freq.keySet()) {
            if (freq.get(num) % 2 == 1) {
                ans ^= num;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2425_BitwiseXorOfAllPairings_Approach2.java`](./Solution2425_BitwiseXorOfAllPairings_Approach2.java)

```java
import java.util.*;

public class Solution2425_BitwiseXorOfAllPairings_Approach2 {

    public int xorAllNums(int[] nums1, int[] nums2) {
        // Initialize XOR results for both arrays
        int xor1 = 0;
        int xor2 = 0;

        // Get lengths of both arrays
        int len1 = nums1.length;
        int len2 = nums2.length;

        // If nums2 length is odd, each element in nums1 appears odd times in final result
        if (len2 % 2 != 0) {
            for (int num : nums1) {
                xor1 ^= num;
            }
        }

        // If nums1 length is odd, each element in nums2 appears odd times in final result
        if (len1 % 2 != 0) {
            for (int num : nums2) {
                xor2 ^= num;
            }
        }

        // Return XOR of both results
        return xor1 ^ xor2;
    }
}
```

### 💡 Approach 3: ✅🔥Beating 100%: Python One-Liner vs. C++ One-Liner Showdown 🚀 — [`Solution2425_BitwiseXorOfAllPairings_Approach3.java`](./Solution2425_BitwiseXorOfAllPairings_Approach3.java)

#### 📝 Explanation

**Intuition**

To solve the problem efficiently, we need to analyze the XOR operation properties and leverage mathematical patterns. Specifically:
1. XOR is commutative and associative, meaning the order of operations doesn't matter.
2. Any number XORed with itself results in 0.
3. For every even occurrence, the XOR cancels out (e.g., \( x \oplus x = 0 \)).

Given these properties, the XOR of all pairings can be simplified:
- If the length of one array is even, all XOR contributions from that array cancel out.
- If the length is odd, only the XOR of the elements of the other array matters.

**Approach**

**Detailed Explanation**

1. Calculate the XOR of all elements in `nums1` (`x1`) and `nums2` (`x2`).
2. Check the lengths of `nums1` and `nums2`:
   - If the length of `nums1` is odd, the XOR of `nums2` contributes to the result.
   - If the length of `nums2` is odd, the XOR of `nums1` contributes to the result.
3. Return the combined result of these XOR operations.

This approach ensures we don't explicitly compute all pairings, keeping the solution efficient.

**Complexity**

- **Time complexity**: \( O(n + m) \), where \( n \) and \( m \) are the lengths of `nums1` and `nums2`. We calculate the XOR for both arrays individually.
- **Space complexity**: \( O(1) \), as we use only constant extra space.

**BONUS FOR Python And CPP: One-Line Solution**

Using Python's `reduce` and `xor` from the `operator` module, we can reduce the code to a single line:

Thanks to **An-Wen Deng**, here's a concise one-liner for C++ using `accumulate` and bitwise XOR:

**Comparison**

- **First Approach**: Step-by-step, easy to follow, and adaptable for most programming languages.
- **Bonus Python Approach**: Extremely concise, leveraging Python's functional programming capabilities, ideal for compact code.
- **Bonus C++ Approach**: Combines clarity with brevity using functional programming tools in C++.

---

💡 **Feedback Matters!**
If you found this explanation helpful, consider upvoting and leaving your feedback. It encourages me to share more such insights. 🚀

_Explanation source: [original post](https://leetcode.com/problems/bitwise-xor-of-all-pairings/solutions/6286483/)_

```java
import java.util.*;

public class Solution2425_BitwiseXorOfAllPairings_Approach3 {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int c1 = nums1.length;
        int c2 = nums2.length;
        int x1 = 0, x2 = 0;

        if (c1 % 2 != 0) {
            for (int num : nums2) {
                x2 ^= num;
            }
        }
        if (c2 % 2 != 0) {
            for (int num : nums1) {
                x1 ^= num;
            }
        }
        return x1 ^ x2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2425_BitwiseXorOfAllPairings_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2425_bitwise_xor_of_all_pairings/java/Solution2425_BitwiseXorOfAllPairings_Approach1Test.java)
- [`Solution2425_BitwiseXorOfAllPairings_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2425_bitwise_xor_of_all_pairings/java/Solution2425_BitwiseXorOfAllPairings_Approach2Test.java)
- [`Solution2425_BitwiseXorOfAllPairings_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2425_bitwise_xor_of_all_pairings/java/Solution2425_BitwiseXorOfAllPairings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
