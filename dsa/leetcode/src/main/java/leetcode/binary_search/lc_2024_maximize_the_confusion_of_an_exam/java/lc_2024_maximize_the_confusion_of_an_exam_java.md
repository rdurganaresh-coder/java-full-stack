<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2024 — Maximize the Confusion of an Exam

### *Binary Search · String, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2024** | 🟡 Medium | String, Binary Search, Sliding Window, Prefix Sum | [`Solution2024_MaximizeTheConfusionOfAnExam.java`](./Solution2024_MaximizeTheConfusionOfAnExam.java) | [Open Problem](https://leetcode.com/problems/maximize-the-confusion-of-an-exam/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A teacher is writing a test with `n` true/false questions, with `'T'` denoting true and `'F'` denoting false. He wants to confuse the students by **maximizing** the number of **consecutive** questions with the **same** answer (multiple trues or multiple falses in a row).

You are given a string `answerKey`, where `answerKey[i]` is the original answer to the `i^th` question. In addition, you are given an integer `k`, the maximum number of times you may perform the following operation:

  * Change the answer key for any question to `'T'` or `'F'` (i.e., set `answerKey[i]` to `'T'` or `'F'`).



Return _the**maximum** number of consecutive_ `'T'`s or `'F'`s _in the answer key after performing the operation at most_ `k` _times_.

**Example 1:**
    
    
    **Input:** answerKey = "TTFF", k = 2
    **Output:** 4
    **Explanation:** We can replace both the 'F's with 'T's to make answerKey = "_TTTT_ ".
    There are four consecutive 'T's.
    

**Example 2:**
    
    
    **Input:** answerKey = "TFFT", k = 1
    **Output:** 3
    **Explanation:** We can replace the first 'T' with an 'F' to make answerKey = "_FFF_ T".
    Alternatively, we can replace the second 'T' with an 'F' to make answerKey = "T _FFF_ ".
    In both cases, there are three consecutive 'F's.
    

**Example 3:**
    
    
    **Input:** answerKey = "TTFTTFTT", k = 1
    **Output:** 5
    **Explanation:** We can replace the first 'F' to make answerKey = "_TTTTT_ FTT"
    Alternatively, we can replace the second 'F' to make answerKey = "TTF _TTTTT_ ". 
    In both cases, there are five consecutive 'T's.
    

**Constraints:**

  * `n == answerKey.length`
  * `1 <= n <= 5 * 10^4`
  * `answerKey[i]` is either `'T'` or `'F'`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅CLEAN CODE✅| BEATS 💯 [C++/JAVA/PYTHON/JS]⚡| OPTIMAL SOLUTION with EXPLANATION🗝️ — [`Solution2024_MaximizeTheConfusionOfAnExam.java`](./Solution2024_MaximizeTheConfusionOfAnExam.java)

#### 📝 Explanation

**Intuition**

The goal of this problem is to find the longest subarray where we can change at most `k` characters ('T' or 'F') to make all characters in the subarray the same. Since there are only two types of characters ('T' and 'F'), we use a sliding window technique to maintain a window where the number of 'T's or 'F's exceeds `k`. We attempt to extend the window while keeping track of the counts of 'T' and 'F' and adjust the left side of the window when either of the counts exceeds `k`.

**Approach**

- Initialize pointers `l` (left) and `r` (right) for the sliding window, both set to the start of the string.
- Keep track of the counts of 'T' (`trueCnt`) and 'F' (`falseCnt`) inside the window.
- Traverse the string with `r` as the right pointer:
  - Increment the corresponding counter (`trueCnt` or `falseCnt`) based on whether the character at `r` is 'T' or 'F'.
  - If the counts of both 'T' and 'F' exceed `k`, shift the left pointer `l` to the right, reducing the counts accordingly, until we have at most `k` of one type.
- Keep track of the maximum length of the valid window (`r - l + 1`).
- Return the maximum length found.

**Complexity**

- **Time Complexity**: O(n), where `n` is the size of the input string. This is because we only traverse the string once, adjusting the left pointer as needed, ensuring each element is processed at most twice.
- **Space Complexity**: O(1), since we use only a fixed amount of extra space (counters and pointers).

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-confusion-of-an-exam/solutions/6299412/)_

```java
import java.util.*;

public class Solution2024_MaximizeTheConfusionOfAnExam {
    public int maxConsecutiveAnswers(String s, int k) {
        int l = 0;
        int maxf = 0;
        int result = 0;
        int n = s.length();
        int[] count = new int[26];
        
        for (int r = 0; r < n; r++) {
            maxf = Math.max(maxf, ++count[s.charAt(r) - 'A']);
            
            while (r - l + 1 > maxf + k) {
                --count[s.charAt(l++) - 'A'];
            }
            
            result = Math.max(result, r - l + 1);
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2024_MaximizeTheConfusionOfAnExamTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2024_maximize_the_confusion_of_an_exam/java/Solution2024_MaximizeTheConfusionOfAnExamTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
