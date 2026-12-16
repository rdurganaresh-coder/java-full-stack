<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2451 — Odd String Difference

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2451** | 🟢 Easy | Array, Hash Table, String | [`Solution2451_OddStringDifference.java`](./Solution2451_OddStringDifference.java) | [Open Problem](https://leetcode.com/problems/odd-string-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of equal-length strings `words`. Assume that the length of each string is `n`.

Each string `words[i]` can be converted into a **difference integer array** `difference[i]` of length `n - 1` where `difference[i][j] = words[i][j+1] - words[i][j]` where `0 <= j <= n - 2`. Note that the difference between two letters is the difference between their **positions** in the alphabet i.e. the position of `'a'` is `0`, `'b'` is `1`, and `'z'` is `25`.

  * For example, for the string `"acb"`, the difference integer array is `[2 - 0, 1 - 2] = [2, -1]`.



All the strings in words have the same difference integer array, **except one**. You should find that string.

Return _the string in_`words` _that has different**difference integer array**._

**Example 1:**
    
    
    **Input:** words = ["adc","wzy","abc"]
    **Output:** "abc"
    **Explanation:** 
    - The difference integer array of "adc" is [3 - 0, 2 - 3] = [3, -1].
    - The difference integer array of "wzy" is [25 - 22, 24 - 25]= [3, -1].
    - The difference integer array of "abc" is [1 - 0, 2 - 1] = [1, 1]. 
    The odd array out is [1, 1], so we return the corresponding string, "abc".
    

**Example 2:**
    
    
    **Input:** words = ["aaa","bob","ccc","ddd"]
    **Output:** "bob"
    **Explanation:** All the integer arrays are [0, 0] except for "bob", which corresponds to [13, -13].
    

**Constraints:**

  * `3 <= words.length <= 100`
  * `n == words[i].length`
  * `2 <= n <= 20`
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy | Beats 100% | Java — [`Solution2451_OddStringDifference.java`](./Solution2451_OddStringDifference.java)

#### 📝 Explanation

**Approach**

- Compute the character difference array for each of the first three words using `getDiff`
    - The `getDiff` method builds the diff array by subtracting `s.charAt(i - 1)` from `s.charAt(i)` for every adjacent pair
- If `first` and `second` are equal, the odd word must be `words[2]` or later
	- Iterate through each word `words[i]` starting from index `2`
	- Compare its diff array with `first`
	- If they are not equal, return `words[i]` as the result
- If `first` and `second` are not equal, check `first` against `third`
	- If they are equal, the odd word is `words[1]`
	- Otherwise the odd word is `words[0]`

**Complexity**

- Time complexity:
O(n * m) - `n` is the number of words and `m` is the length of each word

- Space complexity:
O(m) - diff arrays require space proportional to the length of a word

_Explanation source: [original post](https://leetcode.com/problems/odd-string-difference/solutions/8543010/)_

```java
import java.util.*;

public class Solution2451_OddStringDifference {
    public String oddString(String[] words) {

        int[] first = getDiff(words[0]);
        int[] second = getDiff(words[1]);
        int[] third = getDiff(words[2]);

        if (Arrays.equals(first, second)) {

            for (int i = 2; i < words.length; i++) {

                if (!Arrays.equals(first, getDiff(words[i]))) {
                    return words[i];
                }
            }
        }

        if (Arrays.equals(first, third)) {
            return words[1];
        }

        return words[0];
    }

    private int[] getDiff(String s) {

        int len = s.length();
        int[] diff = new int[len - 1];

        for (int i = 1; i < len; i++) {
            diff[i - 1] = s.charAt(i) - s.charAt(i - 1);
        }

        return diff;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2451_OddStringDifferenceTest.java`](../../../../../../test/java/leetcode/strings/lc_2451_odd_string_difference/java/Solution2451_OddStringDifferenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
