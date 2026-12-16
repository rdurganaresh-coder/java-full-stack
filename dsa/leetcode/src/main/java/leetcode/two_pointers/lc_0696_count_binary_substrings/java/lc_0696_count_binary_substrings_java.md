<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #696 — Count Binary Substrings

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#696** | 🟢 Easy | Two Pointers, String | [`Solution0696_CountBinarySubstrings_Approach1.java`](./Solution0696_CountBinarySubstrings_Approach1.java) · [`Solution0696_CountBinarySubstrings_Approach2.java`](./Solution0696_CountBinarySubstrings_Approach2.java) · [`Solution0696_CountBinarySubstrings_Approach3.java`](./Solution0696_CountBinarySubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-binary-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s`, return the number of non-empty substrings that have the same number of `0`'s and `1`'s, and all the `0`'s and all the `1`'s in these substrings are grouped consecutively.

Substrings that occur multiple times are counted the number of times they occur.

**Example 1:**
    
    
    **Input:** s = "00110011"
    **Output:** 6
    **Explanation:** There are 6 substrings that have equal number of consecutive 1's and 0's: "0011", "01", "1100", "10", "0011", and "01".
    Notice that some of these substrings repeat and are counted the number of times they occur.
    Also, "00110011" is not a valid substring because all the 0's (and 1's) are not grouped together.
    

**Example 2:**
    
    
    **Input:** s = "10101"
    **Output:** 4
    **Explanation:** There are 4 substrings: "10", "01", "10", "01" that have equal number of consecutive 1's and 0's.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0696_CountBinarySubstrings_Approach1.java`](./Solution0696_CountBinarySubstrings_Approach1.java)

```java
import java.util.*;

public class Solution0696_CountBinarySubstrings_Approach1 {
    public int countBinarySubstrings(String s) {
        int[] groups = new int[s.length()];
        int t = 0;
        groups[0] = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i-1) != s.charAt(i)) {
                groups[++t] = 1;
            } else {
                groups[t]++;
            }
        }

        int ans = 0;
        for (int i = 1; i <= t; i++) {
            ans += Math.min(groups[i-1], groups[i]);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0696_CountBinarySubstrings_Approach2.java`](./Solution0696_CountBinarySubstrings_Approach2.java)

```java
import java.util.*;

public class Solution0696_CountBinarySubstrings_Approach2 {
    public int countBinarySubstrings(String s) {
        int ans = 0, prev = 0, cur = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i-1) != s.charAt(i)) {
                ans += Math.min(prev, cur);
                prev = cur;
                cur = 1;
            } else {
                cur++;
            }
        }
        return ans + Math.min(prev, cur);
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0696_CountBinarySubstrings_Approach3.java`](./Solution0696_CountBinarySubstrings_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We need to count all substrings in a binary string where the number of zeros equals the number of ones, and all zeros and ones are grouped together consecutively. This means valid substrings look like "0011", "1100", "01", "10" but NOT "0101".

**Key Insight:** Instead of checking every possible substring (which would be too slow), we can break the string into blocks of consecutive identical characters and use the relationship between adjacent blocks.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Blocks: [2, 2, 2, 2] (two zeros, two ones, two zeros, two ones)
- Adjacent pairs: min(2,2) + min(2,2) + min(2,2) = 2 + 2 + 2 = 6
- Valid substrings: "0011", "01", "1100", "10", "0011", "01"
- **Answer:** 6

**💠 **Example 2**

**Analysis:**
- Blocks: [1, 1, 1, 1, 1] (alternating ones and zeros)
- Adjacent pairs: min(1,1) + min(1,1) + min(1,1) + min(1,1) = 1 + 1 + 1 + 1 = 4
- Valid substrings: "10", "01", "10", "01"
- **Answer:** 4

**💠 **Example 3**

**Analysis:**
- Blocks: [2, 1, 2] (two zeros, one one, two zeros)
- Adjacent pairs: min(2,1) + min(1,2) = 1 + 1 = 2
- Valid substrings: "01", "10"
- **Answer:** 2

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION</span>**

**What's happening:**
- `n = s.length()` → Get the length of the input string
- `blocks = new int[n]` → Create an array to store lengths of consecutive character blocks
- `idx = 0` → Initialize index for storing blocks in the array

**Why this works:** The maximum number of blocks we can have is equal to the string length (in the extreme case where every character alternates).

---

**<span style="color:#1E90FF">STEP 2: COUNTING CONSECUTIVE BLOCKS</span>**

**What's happening:**
- `count = 1` → Start counting from the first character
- `for (int i = 1; i < n; i++)` → Iterate through the string starting from the second character
- `if (s.charAt(i) == s.charAt(i - 1))` → If current character equals previous character
- `count++` → Increase the count of current block
- `else` → When characters change
- `blocks[idx++] = count` → Store the length of completed block
- `count = 1` → Reset counter for new block
- `blocks[idx++] = count` → Store the final block after loop ends

**Example for "00110011":**
- Start: count = 1
- i=1: '0' == '0' → count = 2
- i=2: '1' != '0' → store 2, reset count = 1
- i=3: '1' == '1' → count = 2
- i=4: '0' != '1' → store 2, reset count = 1
- i=5: '0' == '0' → count = 2
- i=6: '1' != '0' → store 2, reset count = 1
- i=7: '1' == '1' → count = 2
- Final: store 2
- Result: blocks = [2, 2, 2, 2]

---

**<span style="color:#1E90FF">STEP 3: COUNTING VALID SUBSTRINGS</span>**

**What's happening:**
- `res = 0` → Initialize result counter
- `for (int i = 0; i < idx - 1; i++)` → Iterate through adjacent block pairs
- `Math.min(blocks[i], blocks[i + 1])` → Take minimum of two adjacent blocks
- `res += ...` → Add to total count of valid substrings

**Why min() works:** When we have two adjacent blocks of lengths a and b, we can form min(a, b) valid substrings at their boundary. For example, with blocks [3, 2]:
- From the zero block: take 2, 1, or 0 characters from the end
- From the one block: take 2, 1, or 0 characters from the beginning
- But we're limited by the shorter block (2), so we get substrings of length 4 ("0011") and length 2 ("01")

**Final result:** Return the total count of valid substrings.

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

_Explanation source: [original post](https://leetcode.com/problems/count-binary-substrings/solutions/7591243/)_

```java
import java.util.*;

public class Solution0696_CountBinarySubstrings_Approach3 {
    public int countBinarySubstrings(String s) {
        int n = s.length();
        int[] blocks = new int[n];
        int idx = 0;
        
        int count = 1;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                blocks[idx++] = count;
                count = 1;
            }
        }
        blocks[idx++] = count;
        
        int res = 0;
        for (int i = 0; i < idx - 1; i++) {
            res += Math.min(blocks[i], blocks[i + 1]);
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0696_CountBinarySubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0696_count_binary_substrings/java/Solution0696_CountBinarySubstrings_Approach1Test.java)
- [`Solution0696_CountBinarySubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0696_count_binary_substrings/java/Solution0696_CountBinarySubstrings_Approach2Test.java)
- [`Solution0696_CountBinarySubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0696_count_binary_substrings/java/Solution0696_CountBinarySubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
