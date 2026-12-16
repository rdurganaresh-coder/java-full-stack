<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3133 — Minimum Array End

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3133** | 🟡 Medium | Bit Manipulation | [`Solution3133_MinimumArrayEnd_Approach1.java`](./Solution3133_MinimumArrayEnd_Approach1.java) · [`Solution3133_MinimumArrayEnd_Approach2.java`](./Solution3133_MinimumArrayEnd_Approach2.java) · [`Solution3133_MinimumArrayEnd_Approach3.java`](./Solution3133_MinimumArrayEnd_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-array-end/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `n` and `x`. You have to construct an array of **positive** integers `nums` of size `n` where for every `0 <= i < n - 1`, `nums[i + 1]` is **greater than** `nums[i]`, and the result of the bitwise `AND` operation between all elements of `nums` is `x`.

Return the **minimum** possible value of `nums[n - 1]`.

**Example 1:**

**Input:** n = 3, x = 4

**Output:** 6

**Explanation:**

`nums` can be `[4,5,6]` and its last element is 6.

**Example 2:**

**Input:** n = 2, x = 7

**Output:** 15

**Explanation:**

`nums` can be `[7,15]` and its last element is 15.

**Constraints:**

  * `1 <= n, x <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3133_MinimumArrayEnd_Approach1.java`](./Solution3133_MinimumArrayEnd_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Aproach 1: Bitmasking (All beats 100%)**

**Complexity**

- Time complexity: O(1)() ( O(b) but integers have a fixed size (32/64) )

- Space complexity: O(1)

**Explanation**

1. We start with a number `x` and store it in `result`
2. `remaining` keeps track of how many bits we still need to process (n-1)
3. `position` helps us check individual bits, starting from rightmost (1)

4. Main Loop:

    - Checks each bit position in `x`
    - If there\'s a **0** bit in `x` at current position:
        - Takes the last bit of `remaining` (using & 1)
        - Places that bit in `result` at current position
        - Shifts `remaining` right by 1 to get next bit
    - Moves to next bit position by shifting left

Done.

---
**Aproach 2: PDEP Directly CPU instruction**

Parallel Bits Deposit - most efficient, rarely supported. Time O(1) in practice  & Space O(1)

**Oryginal Sergei [Solution](https://leetcode.com/problems/minimum-array-end/solutions/6024965/bit-deposit-one-liner-beating-100-in-c-c-rust-and-python)**

---

**Aproach 3:  Bit Manipulation, Greedy**

**without comments**

**Complexity**

- Time complexity: O(log n)

- Space complexity: O(1)

**Explanation**

---

**Intuition**

1. Create an array of increasing numbers
2. When we perform AND operation on all numbers, we should get x
3. Find the smallest possible last number

**Aproach**

1. First, it finds all bit positions where x has 0s (stored in shifts)

    - For example, if x = 4 (binary 100), then shifts will have 0,1 positions
2. It also adds higher bit positions (32-63) to have enough spots to work with

3. The main logic:

- Starts with x as the minimum value
- Uses the remaining count (n-1) in binary form to add 1s at available bit positions
- This ensures:
    - All numbers can be arranged in increasing order
    -Their AND operation will give x
    - The final number is minimum possible

**Example**

- If n=3 and x=4
- We need 3 numbers where their AND is 4
- The solution might give numbers like: [4, 5, 6]
- These numbers satisfy all conditions:
    - They are increasing
    - 4 AND 5 AND 6 = 4
    - 6 is the minimum possible last number

**Step by Step**

1. Input Setup:

- Initialize empty shifts array
- Set cur to input x
- Set calc to n-1 (number of elements before last)
2. Finding Zero Bit Positions:

- Check first 32 bits
- If bit position i in x is 0, add i to shifts
- These positions can be used to increase numbers while maintaining AND result
3. Adding Extra Bit Positions:

- Add higher bit positions (32-63)
- Ensures enough positions for larger n values
4. Building Final Number:

- Take binary representation of (n-1)
- For each 1 bit in (n-1):
    - Add 1 at available position from shifts
    - This creates minimum increment needed
    - Ensures array can be constructed
5. Return Result:

---

**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

**Most common Array Interview Problems**

List based on my research (interviews, reddit, github) Probably not 100% accurate but very close to my recruitments. Leetcode Premium is probably more accurate [I don\'t have]

**Easy:** [[1. Two Sum]](https://leetcode.com/problems/two-sum/solutions/5999466/beats-100-explained-step-by-step-list-most-common-array-inverview) **(common warm-up)** [[121. Best Time to Buy and Sell Stock]](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/description/?envType=problem-list-v2&envId=atbyk0mj) [[88. Merge Sorted Array]](https://leetcode.com/problems/merge-sorted-array/description/) [[27. Remove Element]](https://leetcode.com/problems/remove-element/description/) [[929. Unique Email Addresses]](https://leetcode.com/problems/unique-email-addresses/description/) [[482. License Key Formatting]](https://leetcode.com/problems/license-key-formatting/description/)

**Medium/Hard:** [[15. 3Sum]](https://leetcode.com/problems/3sum/description/) [[42. Trapping Rain Water]](https://leetcode.com/problems/trapping-rain-water/?envType=problem-list-v2&envId=atbyk0mj) [[56. Merge Intervals]](https://leetcode.com/problems/merge-intervals/description/) [[57. Insert Interval]](https://leetcode.com/problems/insert-interval/description/) [[46. Permutations]](https://leetcode.com/problems/permutations/description/) [[53. Maximum Subarray]](https://leetcode.com/problems/maximum-subarray/description/) [[73. Set Matrix Zeroes]](https://leetcode.com/problems/set-matrix-zeroes/description/) [[284. Peeking Iterator]](https://leetcode.com/problems/peeking-iterator/description/)

_Explanation source: [original post](https://leetcode.com/problems/minimum-array-end/solutions/6024884/)_

```java
import java.util.*;

public class Solution3133_MinimumArrayEnd_Approach1 {

    public long minEnd(int n, int x) {
        long result = x;

        // Step 1: Iterate n-1 times (since we already initialized result with x)
        while (--n > 0) {
            // Step 2: Increment result and perform bitwise OR with x
            result = (result + 1) | x;
        }

        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3133_MinimumArrayEnd_Approach2.java`](./Solution3133_MinimumArrayEnd_Approach2.java)

```java
import java.util.*;

public class Solution3133_MinimumArrayEnd_Approach2 {

    public long minEnd(int n, int x) {
        long result = 0, bit;
        // Reducing n by 1 to exclude x from the iteration
        --n;

        // Step 1: Initialize vectors to hold the binary representation of x and n-1
        int[] binaryX = new int[64]; // Binary representation of x
        int[] binaryN = new int[64]; // Binary representation of n-1

        long longX = x; // Convert x to long for 64-bit manipulation
        long longN = n; // Convert n-1 to long for 64-bit manipulation

        // Step 2: Build binary representations of x and n-1
        for (int i = 0; i < 64; ++i) {
            bit = (longX >> i) & 1; // Extract i-th bit of x
            binaryX[i] = (int) bit;

            bit = (longN >> i) & 1; // Extract i-th bit of n-1
            binaryN[i] = (int) bit;
        }

        int posX = 0, posN = 0;

        // Step 3: Combine binary representation of x and n-1
        while (posX < 64) {
            // Traverse binaryX until we find a 0 bit
            while (binaryX[posX] != 0 && posX < 64) {
                ++posX;
            }
            // Copy bits from binaryN (n-1) into binaryX (x) starting from the first 0
            binaryX[posX] = binaryN[posN];
            ++posX;
            ++posN;
        }

        // Step 4: Rebuild the final result from the combined binary representation
        for (int i = 0; i < 64; ++i) {
            if (binaryX[i] == 1) {
                // convert binary bit to decimal value
                result += Math.pow(2, i);
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3133_MinimumArrayEnd_Approach3.java`](./Solution3133_MinimumArrayEnd_Approach3.java)

```java
import java.util.*;

public class Solution3133_MinimumArrayEnd_Approach3 {

    public long minEnd(int n, int x) {
        long result = x;
        long mask;
        n--; // Reducing n by 1 to exclude x from the iteration

        // Step 1: Iterate over each bit position with mask starting at 1 and shifting left
        for (mask = 1; n > 0; mask <<= 1) {
            // Step 2: If the corresponding bit in x is 0
            if ((mask & x) == 0) {
                // Set the bit in result based on the least significant bit of n
                result |= (n & 1) * mask;
                // Shift n to the right by 1 to process the next bit
                n >>= 1;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3133_MinimumArrayEnd_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3133_minimum_array_end/java/Solution3133_MinimumArrayEnd_Approach1Test.java)
- [`Solution3133_MinimumArrayEnd_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3133_minimum_array_end/java/Solution3133_MinimumArrayEnd_Approach2Test.java)
- [`Solution3133_MinimumArrayEnd_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3133_minimum_array_end/java/Solution3133_MinimumArrayEnd_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
