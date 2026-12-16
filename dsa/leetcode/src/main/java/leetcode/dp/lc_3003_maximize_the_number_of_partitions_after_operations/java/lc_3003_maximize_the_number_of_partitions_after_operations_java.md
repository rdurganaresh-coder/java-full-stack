<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3003 — Maximize the Number of Partitions After Operations

### *Dynamic Programming · String, Dynamic Programming, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3003** | 🔴 Hard | String, Dynamic Programming, Bit Manipulation, Bitmask | [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1.java`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1.java) · [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2.java`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2.java) · [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3.java`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-the-number-of-partitions-after-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `k`.

First, you are allowed to change **at most** **one** index in `s` to another lowercase English letter.

After that, do the following partitioning operation until `s` is **empty** :

  * Choose the **longest** **prefix** of `s` containing at most `k` **distinct** characters.
  * **Delete** the prefix from `s` and increase the number of partitions by one. The remaining characters (if any) in `s` maintain their initial order.



Return an integer denoting the **maximum** number of resulting partitions after the operations by optimally choosing at most one index to change.

**Example 1:**

**Input:** s = "accca", k = 2

**Output:** 3

**Explanation:**

The optimal way is to change `s[2]` to something other than a and c, for example, b. then it becomes `"acbca"`.

Then we perform the operations:

  1. The longest prefix containing at most 2 distinct characters is `"ac"`, we remove it and `s` becomes `"bca"`.
  2. Now The longest prefix containing at most 2 distinct characters is `"bc"`, so we remove it and `s` becomes `"a"`.
  3. Finally, we remove `"a"` and `s` becomes empty, so the procedure ends.



Doing the operations, the string is divided into 3 partitions, so the answer is 3.

**Example 2:**

**Input:** s = "aabaab", k = 3

**Output:** 1

**Explanation:**

Initially `s` contains 2 distinct characters, so whichever character we change, it will contain at most 3 distinct characters, so the longest prefix with at most 3 distinct characters would always be all of it, therefore the answer is 1.

**Example 3:**

**Input:** s = "xxyz", k = 1

**Output:** 4

**Explanation:**

The optimal way is to change `s[0]` or `s[1]` to something other than characters in `s`, for example, to change `s[0]` to `w`.

Then `s` becomes `"wxyz"`, which consists of 4 distinct characters, so as `k` is 1, it will divide into 4 partitions.

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists only of lowercase English letters.
  * `1 <= k <= 26`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1.java`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1.java)

```java
import java.util.*;

public class Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1 {

    public int maxPartitionsAfterOperations(String s, int k) {
        int n = s.length();
        int[][] left = new int[n][3];
        int[][] right = new int[n][3];

        int num = 0;
        int mask = 0;
        int count = 0;
        for (int i = 0; i < n - 1; i++) {
            int binary = 1 << (s.charAt(i) - 'a');
            if ((mask & binary) == 0) {
                count++;
                if (count <= k) {
                    mask |= binary;
                } else {
                    num++;
                    mask = binary;
                    count = 1;
                }
            }
            left[i + 1][0] = num;
            left[i + 1][1] = mask;
            left[i + 1][2] = count;
        }

        num = 0;
        mask = 0;
        count = 0;
        for (int i = n - 1; i > 0; i--) {
            int binary = 1 << (s.charAt(i) - 'a');
            if ((mask & binary) == 0) {
                count++;
                if (count <= k) {
                    mask |= binary;
                } else {
                    num++;
                    mask = binary;
                    count = 1;
                }
            }
            right[i - 1][0] = num;
            right[i - 1][1] = mask;
            right[i - 1][2] = count;
        }

        int maxVal = 0;
        for (int i = 0; i < n; i++) {
            int seg = left[i][0] + right[i][0] + 2;
            int totMask = left[i][1] | right[i][1];
            int totCount = Integer.bitCount(totMask);
            if (left[i][2] == k && right[i][2] == k && totCount < 26) {
                seg++;
            } else if (Math.min(totCount + 1, 26) <= k) {
                seg--;
            }
            maxVal = Math.max(maxVal, seg);
        }
        return maxVal;
    }
}
```

### 💡 Approach 2: 🤔 Still confused? See it INSTANTLY clear! | 100% Beats in Java and C++  — [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2.java`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

> 🎯 Java Solutions Only - My main language for Solving Leetcode Problems

---
C++

**Approach**

**<span style="color:green">PART 1</span>**

**THE ESSENCE OF THE PROBLEM**

We have a string and can change at most one character. We need to partition the string into the maximum number of segments where each segment contains at most k distinct characters.

**Key Insight:** Changing one character at the right position can create additional partitions by breaking long segments.

---

**EXAMPLES OF WORK**

**Example 1**

**Analysis:**
- Without change: "accc" → "a" = 2 partitions
- Change s[2] to 'b': "ac" → "bc" → "a" = 3 partitions
- **Answer:** 3

**Example 2**

**Analysis:**
- Only 2 distinct characters, first segment always takes entire string
- **Answer:** 1

**Example 3**

**Analysis:**
- Without change: "xx" → "y" → "z" = 3 partitions
- Change to "wxyz": "w" → "x" → "y" → "z" = 4 partitions
- **Answer:** 4

---

**WHY SIMPLE APPROACHES DON'T WORK**

**❌ Attempt 1: Brute force all changes**

Would timeout for n=10,000 (260 million operations).

**❌ Attempt 2: Greedy without analysis**

Doesn't consider how changes affect future partitions.

**❌ Attempt 3: Dynamic programming with full state**

26-bit mask requires 67 million states per position.

---

**KEY OBSERVATION**

<span style="color:#2E86AB; font-weight:bold">🎯 We only need to track TWO masks: current unique characters and duplicate characters.</span>

**The breakthrough:** By scanning left-to-right and right-to-left, we can find positions where changing a character creates additional partitions without brute force.

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why track duplicates?</span>

Duplicates tell us where we can safely change a character without affecting the distinct count until we want to force a partition.

---

**BIT MANIPULATION STRATEGY**

We use **bit masks** to efficiently track character sets:
- Each bit represents a letter (a=bit0, b=bit1, ..., z=bit25)
- **Mask** = currently unique characters in segment
- **Dup** = characters that have appeared multiple times

**Real-world analogy:** Imagine 26 colored switches. When you see a color, flip its switch. If it was already on, also mark it in the "duplicate" panel.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:red">STEP 1</span>**

**Special case handling:** If k=26, we can always take the entire string as one partition (only 26 letters exist).

---

**<span style="color:red">STEP 2</span>**

**Initialize arrays for left-to-right scan:**
- `leftMask[i]` = character mask up to position i
- `leftDup[i]` = duplicate characters up to position i
- `leftParts[i]` = number of partitions up to position i

---

**<span style="color:red">STEP 3</span>**

**Left-to-right scanning:**

- `bit` = single bit representing current character
- `dup |= mask & bit` = if character already in mask, add to duplicates
- `mask |= bit` = add character to current mask

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ How does duplicate tracking work?</span>

`mask & bit` checks if the current character is already in the mask. If yes, `dup` records this repetition.

---

**<span style="color:red">STEP 4</span>**

**Partition creation:** When distinct characters exceed k, start new partition with current character.

---

**<span style="color:red">STEP 5</span>**

**Store state:** Remember the situation at each position for later analysis.

---

**<span style="color:red">STEP 6</span>**

**Initialize right-to-left scan:** Start from the end to find improvement opportunities.

---

**<span style="color:red">STEP 7</span>**

**Right-to-left scanning:** Same logic as left scan but from the end.

---
**<span style="color:red">STEP 8 - THE CORE LOGIC**

**Finding optimal improvement:**

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ What do these conditions mean?</span>

1. **`(bit & dup) != 0`** = current character appears multiple times in the right segment (can be safely replaced)
2. **`(bit & leftDup[i]) != 0`** = current character appears multiple times in the left segment (can be safely replaced)
3. **`Integer.bitCount(leftMask[i]) == k`** = left segment has exactly k distinct characters (completely full)
4. **`(leftMask[i] | mask) != 0x3FFFFFF)`** = combined character sets from both segments don't use all 26 letters

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why these specific conditions?</span>

**All four conditions together create the perfect scenario:**
- The character is **redundant** in both segments (conditions 1-2)
- Both segments are **completely full** (condition 3)
- There are **available letters** to use (condition 4)

This means changing this character to an unused letter will **force two new partition boundaries** - one before and one after the changed character.

**+2 partitions:** When all conditions are met, we effectively split one long merged segment into three separate segments.

**+1 partition:** If only the duplicate condition is met, we can split one segment into two.

---

**`0x3FFFFFF` = bitmask with all 26 bits set**

**The check:**

means: **"The union of left and right segment characters doesn't cover the entire alphabet"**

**Why this matters:** If there are unused letters available, we can change the current character to one of them, creating a completely new character that forces additional partitions. If all 26 letters are already used, any change would just swap one existing character for another, which might not create new partitions.

---

**WORKING EXAMPLE ON "accca", k=2**

**Left-to-right scan**

- i=0 ('a'): mask=1 (0001), dup=0, parts=1
- i=1 ('c'): mask=5 (0101), dup=0, parts=1
- i=2 ('c'): mask=5 (0101), dup=4 (0100), parts=1
- i=3 ('c'): mask=5 (0101), dup=4 (0100), parts=1
- i=4 ('a'): mask=5 (0101), dup=5 (0101), parts=1

**Right-to-left scan at position 2**

- Current character 'c' (bit=0100)
- Right segment mask=5 (0101 - 'a' and 'c'), bitCount=2
- `(bit & dup) != 0` = (0100 & 0100) = true ('c' is duplicate in right)
- `(bit & leftDup[2]) != 0` = (0100 & 0100) = true ('c' is duplicate in left)
- `Integer.bitCount(leftMask[2]) == 2` = true (left has exactly 2 chars)
- `(leftMask[2] | mask) != 0x3FFFFFF` = (0101 | 0101) = 0101 ≠ 0x3FFFFFF (free letters exist)

**All conditions met → +2 partitions:**
- Change 'c' to unused letter 'b'
- Original: [accca] = 1 partition
- After: [ac][b][ca] = 3 partitions
- **Net gain: +2 partitions**

**Result calculation:** `parts + leftParts[i] + 2 = 0 + 1 + 2 = 3` partitions total

---

**WHAT NOT TO DO**

<span style="color:red; font-weight:bold">❌ DON'T brute force all 26×n changes</span> - exponentially slow

<span style="color:red; font-weight:bold">❌ DON'T use full DP with 2^26 states</span> - too much memory

<span style="color:red; font-weight:bold">❌ DON'T ignore duplicate tracking</span> - crucial for finding optimal changes

<span style="color:green; font-weight:bold">✅ DO use two-pass scanning</span> - finds optimal solution efficiently

<span style="color:green; font-weight:bold">✅ DO track both unique and duplicate characters</span> - identifies safe change positions

<span style="color:green; font-weight:bold">✅ DO use bit manipulation</span> - fast and memory efficient

---

**EDGE CASES HANDLING**

**Case 1: k = 26**

**Case 2: All characters same**

**Case 3: Already optimal**

**Case 4: Single character**

---

---

---
**💡 *Want to go deeper?**

**In my Telegram, I cover**

 • System architecture and low-level concepts
 • Principles of security and cryptography
 • How to apply algorithms in real-world projects
 • Documenting the journey of creating a social network from scratch

**I am writing almost the entire system from scratch to ensure maximum security and complete control. I am creating a closed ecosystem without external dependencies.**

**♦️ I am writing DETAILED guides on various topics.**

**🔗 [Telegram](https://t.me/dima853_code)**

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-partitions-after-operations/solutions/7281504/)_

```java
import java.util.*;

public class Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2 {
    public int maxPartitionsAfterOperations(String s, int k) {
        if (k == 26) return 1;
        
        int n = s.length();
        int[] leftMask = new int[n];
        int[] leftDup = new int[n];
        int[] leftParts = new int[n];
        
        int mask = 0, dup = 0, parts = 1;
        for (int i = 0; i < n; i++) {
            int bit = 1 << (s.charAt(i) - 'a');
            dup |= mask & bit;
            mask |= bit;
            if (Integer.bitCount(mask) > k) {
                mask = bit;
                dup = 0;
                parts++;
            }
            leftMask[i] = mask;
            leftDup[i] = dup;
            leftParts[i] = parts;
        }
        
        int result = parts;
        mask = 0;
        dup = 0;
        parts = 0;
        
        for (int i = n - 1; i >= 0; i--) {
            int bit = 1 << (s.charAt(i) - 'a');
            dup |= mask & bit;
            mask |= bit;
            
            int bitCount = Integer.bitCount(mask);
            if (bitCount > k) {
                mask = bit;
                dup = 0;
                parts++;
            }
            
            if (bitCount == k) {
                if (((bit & dup) != 0) && 
                    ((bit & leftDup[i]) != 0) && 
                    (Integer.bitCount(leftMask[i]) == k) && 
                    ((leftMask[i] | mask) != 0x3FFFFFF)) {
                    result = Math.max(result, parts + leftParts[i] + 2);
                } else if (dup != 0) {
                    result = Math.max(result, parts + leftParts[i] + 1);
                }
            }
        }
        
        return result;
    }
}
```

### 💡 Approach 3: 🌟 565 ms | Beats 51.64% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3.java`](./Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

Here’s how I solved it step by step:

1. I converted every character into a **bitmask** —
   for example, `'a' → 1 << 0`, `'b' → 1 << 1`, etc.

2. Then, I defined a recursive DP function:

   * `i` → current index in the string
   * `canChange` → whether I still can change one character (1 or 0)
   * `mask` → bitmask representing current distinct characters in this partition

3. For each character, I have two choices:

   * Add it to the current partition (if distinct count ≤ k)
   * Start a new partition (if adding it exceeds k)

4. If I still have the change option, I try **changing the current character** to all 26 possibilities and compute the best outcome.

5. Finally, the answer is `dp(0, 1, 0) + 1`
   (we add 1 because the last segment counts as one partition).

6. Memoization ensures we don’t recompute the same states multiple times, making the solution efficient.

---

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-number-of-partitions-after-operations/solutions/7280985/)_

```java
import java.util.*;

public class Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3 {
    private Map<Long, Integer> memo = new HashMap<>();
    private String s;
    private int k;

    private int dp(int i, long mask, boolean canChange) {
        if (i == s.length()) return 0;
        long key = ((long)i << 27) | (mask << 1) | (canChange ? 1 : 0);
        if (memo.containsKey(key)) return memo.get(key);

        int ch = s.charAt(i) - 'a';
        long newMask = mask | (1L << ch);
        int res;

        if (Long.bitCount(newMask) > k)
            res = 1 + dp(i + 1, 1L << ch, canChange);
        else
            res = dp(i + 1, newMask, canChange);

        if (canChange) {
            for (int j = 0; j < 26; j++) {
                long changeMask = mask | (1L << j);
                if (Long.bitCount(changeMask) > k)
                    res = Math.max(res, 1 + dp(i + 1, 1L << j, false));
                else
                    res = Math.max(res, dp(i + 1, changeMask, false));
            }
        }

        memo.put(key, res);
        return res;
    }

    public int maxPartitionsAfterOperations(String s, int k) {
        this.s = s;
        this.k = k;
        memo.clear();
        return dp(0, 0, true) + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3003_maximize_the_number_of_partitions_after_operations/java/Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach1Test.java)
- [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3003_maximize_the_number_of_partitions_after_operations/java/Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2Test.java)
- [`Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3003_maximize_the_number_of_partitions_after_operations/java/Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
