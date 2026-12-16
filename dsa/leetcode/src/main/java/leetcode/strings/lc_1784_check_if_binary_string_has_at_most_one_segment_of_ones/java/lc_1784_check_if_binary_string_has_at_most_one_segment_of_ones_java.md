<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1784 — Check if Binary String Has at Most One Segment of Ones

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1784** | 🟢 Easy | String | [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1.java`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1.java) · [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2.java`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2.java) · [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3.java`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s` **​​​​​without leading zeros** , return `true`​​​ _if_`s` _contains**at most one contiguous segment of ones**_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s = "1001"
    **Output:** false
    **Explanation:** The string has two segments of size 1.
    

**Example 2:**
    
    
    **Input:** s = "110"
    **Output:** true

**Constraints:**

  * `1 <= s.length <= 100`
  * `s[i]`​​​​ is either `'0'` or `'1'`.
  * `s[0]` is `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1.java`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1.java)

```java
import java.util.*;

public class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1 {

    public boolean checkOnesSegment(String s) {
        return !s.contains("01");
    }
}
```

### 💡 Approach 2: 🔥Naruto Beats 100% VIDEO - SEE IT VISUALLY 🔥 — [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2.java`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2.java)

#### 📝 Explanation

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1784-check-binary-string-one-segment)👆🔗**

> [potd/1784-check-binary-string-one-segment](https://code-crusaders-leetcode.vercel.app/potd/1784-check-binary-string-one-segment)👆🔗

---
---

**🍥 Extra: Naruto Analogy For People Who Like It**

> (Skip the section if not interested)

During the **Chunin Exams**, Naruto fights **Neji Hyuga**.

Early in the fight, Neji shuts down Naruto’s tenketsu (chakra points) using the **Gentle Fist**.

Naruto:
“My chakra flow stopped…”

From the stands, **Shikamaru Nara** explains:

“Once Neji closes the chakra points, the flow shouldn’t start again.”

But if suddenly chakra bursts again:

Naruto:
“Wait… my chakra came back!”

Shikamaru:
“Then something unusual happened.”

Same rule as the string:

But if it becomes:

Shikamaru:

“Once it stops, it shouldn’t start again.”

---
---

**What Is The Question Really Asking?**

Given a **binary string `s`**.

Check if **all `1`s appear in only ONE continuous block**.

Valid:

Invalid:

Rule:

---

**Understand With Example**

| String   | Visual    | Segments of `1` | Result  |
| -------- | --------- | --------------- | ------- |
| `110`    | `11 0`    | 1 segment       | ✅ True  |
| `1001`   | `1 00 1`  | 2 segments      | ❌ False |
| `111000` | `111 000` | 1 segment       | ✅ True  |
| `101`    | `1 0 1`   | 2 segments      | ❌ False |

---

**Core Idea**

We track **whether a `0` has appeared after `1`s**.

> "Naruto: Once the shadow clone disappears, it shouldn't suddenly appear again. 😅"

Simple rule:

---

**Pattern Used**

**Single Pass + State Tracking**

Common interview pattern:

Pattern template:

---

**Step-by-Step Logic**

| Step | Current Char | State (`seenZero`) | Action                   |
| ---- | ------------ | ------------------ | ------------------------ |
| 1    | Start        | false              | begin scan               |
| 2    | `1`          | false              | continue                 |
| 3    | `1`          | false              | continue                 |
| 4    | `0`          | true               | mark zero seen           |
| 5    | `0`          | true               | continue                 |
| 6    | `1`          | true               | ❌ invalid → return false |

---

**Why This Is Efficient**

| Metric           | Value    |
| ---------------- | -------- |
| Time Complexity  | **O(n)** |
| Space Complexity | **O(1)** |

Reason:

---

**One-Line Trick**

Many people solve it with:

Simplest trick:

But **interviews prefer the loop version** because it shows your logic.

---

✅ **Key Notes**

---

**Upvote If It Helped 👍**

_Explanation source: [original post](https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/solutions/7628333/)_

```java
import java.util.*;

public class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2 {
    public boolean checkOnesSegment(String s) {
        boolean seenZero = false;

        for(char c : s.toCharArray()) {
            if(c == '0') {
                seenZero = true;
            } else if(seenZero) {
                return false;
            }
        }

        return true;
    }
}
```

### 💡 Approach 3: B K's Solution (100% Beats || HINT: No Leading Zeros || 1Line Solution) — [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3.java`](./Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3.java)

#### 📝 Explanation

**Hint: No Leading Zeros and s[0] is always 1**

**If the String has "01" as a substring the output is always FALSE**

**Question in Simple English**

**No 1(One's) will appear after the occurance of 0(Zero's)**

**Examples**

**Example 1**

**Example 2**

**Example 3**

**Condition to check**

**Intuition**

1. We need to check if all the 1s in the binary string s form at most one contiguous segment.
2. My first thought was to iterate through the string and detect if there is any '1' appearing after a '0' has already followed previous 1s.
3. If such a situation occurs, it means there are multiple segments of 1s.

**Approach**

1. Start iterating from the second character of the string.

2. Whenever we find a 1 that is immediately after a 0, return False.

3. If we finish the iteration without finding such a case, return True.

This ensures that all 1s, if present, are part of a single contiguous segment.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**
**Solution 1**

**Solution 2**

**The if condition can be re-written as String without "01" as Substring**

_Explanation source: [original post](https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/solutions/7628429/)_

```java
import java.util.*;

public class Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3 {
    public boolean checkOnesSegment(String s) {
        char[] c = s.toCharArray();
        for(int i = 1; i < c.length; i++) {
            if(c[i] == '1' && c[i - 1] == '0') return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones/java/Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach1Test.java)
- [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones/java/Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2Test.java)
- [`Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones/java/Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
