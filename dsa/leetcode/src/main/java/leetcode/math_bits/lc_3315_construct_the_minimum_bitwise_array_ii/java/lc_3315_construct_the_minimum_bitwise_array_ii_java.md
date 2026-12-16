<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3315 — Construct the Minimum Bitwise Array II

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3315** | 🟡 Medium | Array, Bit Manipulation | [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach1.java`](./Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach1.java) · [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach2.java`](./Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach2.java) · [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3.java`](./Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/construct-the-minimum-bitwise-array-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of `n` prime integers.

You need to construct an array `ans` of length `n`, such that, for each index `i`, the bitwise `OR` of `ans[i]` and `ans[i] + 1` is equal to `nums[i]`, i.e. `ans[i] OR (ans[i] + 1) == nums[i]`.

Additionally, you must **minimize** each value of `ans[i]` in the resulting array.

If it is _not possible_ to find such a value for `ans[i]` that satisfies the **condition** , then set `ans[i] = -1`.

**Example 1:**

**Input:** nums = [2,3,5,7]

**Output:** [-1,1,4,3]

**Explanation:**

  * For `i = 0`, as there is no value for `ans[0]` that satisfies `ans[0] OR (ans[0] + 1) = 2`, so `ans[0] = -1`.
  * For `i = 1`, the smallest `ans[1]` that satisfies `ans[1] OR (ans[1] + 1) = 3` is `1`, because `1 OR (1 + 1) = 3`.
  * For `i = 2`, the smallest `ans[2]` that satisfies `ans[2] OR (ans[2] + 1) = 5` is `4`, because `4 OR (4 + 1) = 5`.
  * For `i = 3`, the smallest `ans[3]` that satisfies `ans[3] OR (ans[3] + 1) = 7` is `3`, because `3 OR (3 + 1) = 7`.



**Example 2:**

**Input:** nums = [11,13,31]

**Output:** [9,12,15]

**Explanation:**

  * For `i = 0`, the smallest `ans[0]` that satisfies `ans[0] OR (ans[0] + 1) = 11` is `9`, because `9 OR (9 + 1) = 11`.
  * For `i = 1`, the smallest `ans[1]` that satisfies `ans[1] OR (ans[1] + 1) = 13` is `12`, because `12 OR (12 + 1) = 13`.
  * For `i = 2`, the smallest `ans[2]` that satisfies `ans[2] OR (ans[2] + 1) = 31` is `15`, because `15 OR (15 + 1) = 31`.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `2 <= nums[i] <= 10^9`
  * `nums[i]` is a prime number.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach1.java`](./Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach1.java)

```java
import java.util.*;

public class Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach1 {

    public int[] minBitwiseArray(List<Integer> nums) {
        int n = nums.size();
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            int x = nums.get(i);
            int res = -1;
            int d = 1;
            while ((x & d) != 0) {
                res = x - d;
                d <<= 1;
            }
            result[i] = res;
        }
        return result;
    }
}
```

### 💡 Approach 2: B K's Solution(100% Beats🚀|| Bitwise Magic Tricks✨|| Same yesterday's code☠️)  — [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach2.java`](./Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach2.java)

#### 📝 Explanation

**[Construct the Minimum Bitwise Array I](https://leetcode.com/problems/construct-the-minimum-bitwise-array-i/solutions/7508399/b-ks-solution100-beats-single-loop-by-su-8q1x/)**

**Intuition**

`ans[i] OR (ans[i] + 1) == nums[i]`
`ans[i]` and `ans[i] + 1` are **one odd and one even**.
`nums[i]` is an **odd**.
**From Constraints**

**`Here 2 is the only even number in nums[i]`**
**Approach**

**1101 || (1101 + 1) = 1111**
The change is the rightmost 0 to 1.

For each n in array nums,
find the rightmost 0,
and set the next bit from 1 to 0.

`n + 1` will filp the suffix -> 1 to suffix -> 0,
and flip the rightmost 0 to 1.
`n & -n` is the trick to get the rightmost 1.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(n)**

_Explanation source: [original post](https://leetcode.com/problems/construct-the-minimum-bitwise-array-ii/solutions/7511147/)_

```java
import java.util.*;

public class Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach2 {
    public int[] minBitwiseArray(List<Integer> nums) {
        int ans[] = new int[nums.size()];
        for(int i = 0; i < nums.size(); i++) {
            int n = nums.get(i);
            if(n != 2) ans[i] = n - ((n + 1) & (-n - 1)) / 2;
            else ans[i] = -1;
        }  
        return ans;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3.java`](./Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We're given prime numbers, and for each one, we need to find the smallest number `x` such that `x OR (x+1)` equals that prime. If no such number exists, we return -1.

**Key Insight:** Instead of checking every possible `x` (which would be too slow for large primes up to 10⁹), we can use a clever bitwise trick that gives us the answer in just a few operations.

---

Look, the relationship between `x` and `x+1` in binary is like two adjacent rooms in a hotel — they share a wall. When you combine them with OR, you're essentially filling in the gaps in their binary representations. The magic happens when `x` ends with a zero followed by ones, because then `x+1` ends with a one followed by zeros, and their OR gives you a solid block of ones at the end.

We just need to find the first zero in the prime number's binary form, starting from the right. The smallest `x` will be the prime number minus the value of the highest 1-bit in that trailing block of ones.

> We're looking for the first zero bit from the right in the prime number. When we find it, the number `x` we want is just the prime minus the value of the bit right before that zero. That's it.

For example, take 13 (binary 1101). The first zero from the right is at the second position. The bit before it (at the first position) is worth 2. So `x = 13 - 2 = 11`, and indeed `11 OR 12 = 13`.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- For 2 (10): The first bit from the right is 0 immediately, so no solution → **-1**
- For 3 (11): First zero appears at bit position 2, previous bit value is 2 → `3-2=1` → **1**
- For 5 (101): First zero at bit position 1, previous bit value is 1 → `5-1=4` → **4**
- For 7 (111): First zero at bit position 3, previous bit value is 4 → `7-4=3` → **3**

**💠 **Example 2**

**Analysis:**
- For 11 (1011): First zero at bit position 2, previous bit value is 2 → `11-2=9` → **9**
- For 13 (1101): First zero at bit position 1, previous bit value is 1 → `13-1=12` → **12**
- For 31 (11111): First zero at bit position 5, previous bit value is 16 → `31-16=15` → **15**

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SETTING UP THE ANSWER ARRAY</span>**

We create an output array of the same length as the input list. This is where we'll put our answers for each prime number.

**<span style="color:#1E90FF">STEP 2: LOOPING THROUGH EACH PRIME NUMBER</span>**

For each prime number `k`, we initialize three variables:
- `k` is the prime number we're working with
- `n` starts at 1 (binary 000...001) - this will be our moving bit mask
- `ans` starts at -1 (default "no solution" case)

**<span style="color:#1E90FF">STEP 3: THE CORE ALGORITHM - FINDING THE FIRST ZERO</span>**

We're walking along the binary representation of `k` from right to left, looking for the first zero bit.

**How it works:**
1. `(k & n) != 0` checks if the bit at the current position `n` is 1
2. If it is 1, we compute `k - n` and store it — this becomes our current best guess for `x`
3. Then we shift `n` left to check the next bit position

**Why this gives the right answer:**
Imagine `k` in binary is like `...011...1` (a zero followed by some ones). The loop keeps going while we see ones, updating `ans` each time. When we finally hit a zero, the loop stops, and the last `ans` we stored is exactly `k` minus the highest 1-bit in that trailing block of ones.

**<span style="color:#1E90FF">STEP 4: STORING THE RESULT</span>**

We put the computed value (or -1 if the loop never ran, meaning the first bit was zero) into our answer array.

**The intuition:** When `x` ends with a zero followed by `m` ones, then `x|(x+1)` creates exactly `m+1` ones at the end. So we're just looking for that pattern in the prime number's binary form.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/construct-the-minimum-bitwise-array-ii/solutions/7510447/)_

```java
import java.util.*;

public class Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3 {
    public int[] minBitwiseArray(List<Integer> nums) {
        int[] answer = new int[nums.size()];
        
        for (int i = 0; i < answer.length; i++) {
            int k = nums.get(i), n = 1, ans = -1; 

            while ((k & n) != 0) {
                ans = k - n;
                n <<= 1;
            }

            answer[i] = ans;
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3315_construct_the_minimum_bitwise_array_ii/java/Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach1Test.java)
- [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3315_construct_the_minimum_bitwise_array_ii/java/Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach2Test.java)
- [`Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3315_construct_the_minimum_bitwise_array_ii/java/Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
