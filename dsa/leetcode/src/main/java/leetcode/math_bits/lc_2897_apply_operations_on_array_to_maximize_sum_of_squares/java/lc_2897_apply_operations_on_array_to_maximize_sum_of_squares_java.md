<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2897 — Apply Operations on Array to Maximize Sum of Squares

### *Bit Manipulation & Math · Array, Hash Table, Greedy, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2897** | 🔴 Hard | Array, Hash Table, Greedy, Bit Manipulation | [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1.java`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1.java) · [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2.java`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2.java) · [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3.java`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3.java) | [Open Problem](https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and a **positive** integer `k`.

You can do the following operation on the array **any** number of times:

  * Choose any two distinct indices `i` and `j` and **simultaneously** update the values of `nums[i]` to `(nums[i] AND nums[j])` and `nums[j]` to `(nums[i] OR nums[j])`. Here, `OR` denotes the bitwise `OR` operation, and `AND` denotes the bitwise `AND` operation.



You have to choose `k` elements from the final array and calculate the sum of their **squares**.

Return _the**maximum** sum of squares you can achieve_.

Since the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [2,6,5,8], k = 2
    **Output:** 261
    **Explanation:** We can do the following operations on the array:
    - Choose i = 0 and j = 3, then change nums[0] to (2 AND 8) = 0 and nums[3] to (2 OR 8) = 10. The resulting array is nums = [0,6,5,10].
    - Choose i = 2 and j = 3, then change nums[2] to (5 AND 10) = 0 and nums[3] to (5 OR 10) = 15. The resulting array is nums = [0,6,0,15].
    We can choose the elements 15 and 6 from the final array. The sum of squares is 15^2 + 6^2 = 261.
    It can be shown that this is the maximum value we can get.
    

**Example 2:**
    
    
    **Input:** nums = [4,5,4,7], k = 3
    **Output:** 90
    **Explanation:** We do not need to apply any operations.
    We can choose the elements 7, 5, and 4 with a sum of squares: 7^2 + 5^2 + 4^2 = 90.
    It can be shown that this is the maximum value we can get.
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1.java`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1.java)

```java
import java.util.*;

public class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1 {

    public int maxSum(List<Integer> nums, int k) {
        final int MOD = 1000000007;
        int[] cnt = new int[30];

        // Count the number of 1 bits at each position
        for (int num : nums) {
            for (int i = 0; i < 30; i++) {
                if ((num & (1 << i)) != 0) {
                    cnt[i]++;
                }
            }
        }

        long res = 0;
        for (int i = 0; i < k; i++) {
            long cur = 0;
            // Construct the current number from the most significant bit to the least significant bit
            for (int j = 29; j >= 0; j--) {
                if (cnt[j] > 0) {
                    cur |= 1L << j;
                    cnt[j]--;
                }
            }
            res = (res + cur * cur) % MOD;
        }

        return (int) res;
    }
}
```

### 💡 Approach 2: ✅ Bits Are Coins, Stack Them Up Explained | O(n + k) | 2 Lines — [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2.java`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2.java)

#### 📝 Explanation

**Intuition**

Picture every 1-bit as a **coin**, sitting in the column for its bit position.

Example 1 is :

**Step 1: The Operation Only Moves Coins**

 leaves the coins both numbers share where they are. Every coin that only one of them has goes to the  number. Coins never appear or disappear, so , the number of coins in each column, **never changes**.

Apply the operation to enough pairs and every column's coins can be pushed into the top rows:

**Step 2: Stacking Is Optimal**

Squares reward unevenness. With the same total of 3, $3^2 + 0^2 = 9$ beats $2^2 + 1^2 = 5$. In general, moving an amount $d$ from a smaller number $b$ to a bigger number $a$ changes the sum of squares by

$(a + d)^2 + (b - d)^2 - a^2 - b^2 = 2d(a - b) + 2d^2 > 0$

So a coin is always worth more in a bigger number, and coins left in numbers we don't choose are wasted.

A number can hold at most one coin per column. So the biggest number takes one coin from **every** column, the next one takes one from every column that still has a coin, and so on.

**Step 3: Read the Rows**

Row  gets a coin from column  exactly when . Build the first  rows and add up their squares.

For Example 1 with , that's $15^2 + 6^2 = 261$ ✅

**Complexity**

- Time: $O(30 \cdot (n + k)) = O(n + k)$
- Space: $O(30) = O(1)$

**2 Lines**

**At Most 30 Different Rows | Beats 100%**

*Idea by [@Deniska](https://leetcode.com/u/Someth1ngFunny/) in the comments, thanks!*

A row only changes when some column runs out of coins. There are only 30 columns, so most of the  rows are repeats.

Walk the columns in the order they run out. A column with  coins feeds rows , so all rows from  to  are equal: add  in one step, then drop the empty column's bit from . Cap  at  so we stop after  rows. Columns that run out together just add zero rows.

For Example 1,  is 1 for bit0 and bit3 and 2 for bit1 and bit2:

$225 + 36 = 261$ ✅

- Time: $O(30 \cdot n + 30 \log 30) = O(n)$
- Space: $O(30) = O(1)$

Since , the main solution is $O(n)$ too. This one just skips the $30 \cdot k$ row loop, which makes it roughly 2× faster at .

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/solutions/8568541/)_

```java
import java.util.*;

public class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2 {
    public int maxSum(List<Integer> nums, int k) {
        final long MOD = 1_000_000_007;
        int[] cnt = new int[30];  // coins in each bit column, never changes
        for (int x : nums)
            for (int b = 0; b < 30; b++) cnt[b] += x >> b & 1;
        long total = 0;
        for (int i = 0; i < k; i++) {  // build row i of the stacked picture
            long row = 0;
            for (int b = 0; b < 30; b++)
                if (cnt[b] > i) row |= 1L << b;  // a coin from every column with more than i coins
            total = (total + row * row) % MOD;
        }
        return (int) total;
    }
}
```

### 💡 Approach 3: ✅ Optimal Solution → O(n + k) | Greedy + Bit Manipulation | C++, Python, Java, JavaScript, Go — [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3.java`](./Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3.java)

#### 📝 Explanation

**Idea**

To maximize the sum of squares, **combine as many available set bits as possible into each number**.

Use a **bit-count array** to count how many numbers contain each bit. Greedily construct each of the `k` numbers by taking every available bit.

> **Bit Counting + Greedy Construction = Optimal Solution.**

---

**Solution**

---

**Approach**

**Step 1: Count Set Bits**

Count the occurrences of each set bit across all numbers.

**Step 2: Construct Numbers Greedily**

Build each of the `k` numbers using every bit position with a positive count, decreasing its count after use.

**Step 3: Calculate the Answer**

Square each constructed number, accumulate the sum, and apply modulo \(10^9+7\).

---

**Complexity**

- **Time Complexity:** \(O(31(n+k))\)
- **Space Complexity:** \(O(1)\)

Here, \(n\) is the array length and 31 is the number of bit positions required for values up to \(10^9\).

---

**Key Insight**

Every operation preserves the total number of set bits at each position. Greedily combining available bits into the same number maximizes the sum of squares.

---

**⬆️ Upvote if it helps ⬆**

---

**💬 Feedback**

- Suggestions or better optimization ideas are always welcome.
- Feel free to ask if anything is unclear.

**👉 [Follow me](https://leetcode.com/u/BijoySingh7/) for more clean and structured problem-solving approaches.**

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/solutions/8567918/)_

```java
import java.util.*;

public class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3 {
    public int maxSum(List<Integer> nums, int k) {
        final long MOD = 1_000_000_007L;
        int[] bits = new int[31];

        for (int x : nums)
            for (int b = 0; b < 31; b++)
                if ((x & (1 << b)) != 0)
                    bits[b]++;

        long ans = 0;

        while (k-- > 0) {
            long x = 0;

            for (int b = 0; b < 31; b++)
                if (bits[b] > 0) {
                    x |= 1L << b;
                    bits[b]--;
                }

            ans = (ans + x * x) % MOD;
        }

        return (int) ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2897_apply_operations_on_array_to_maximize_sum_of_squares/java/Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach1Test.java)
- [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2897_apply_operations_on_array_to_maximize_sum_of_squares/java/Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2Test.java)
- [`Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2897_apply_operations_on_array_to_maximize_sum_of_squares/java/Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
