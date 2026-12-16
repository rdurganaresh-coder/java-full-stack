<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3442 — Maximum Difference Between Even and Odd Frequency I

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3442** | 🟢 Easy | Hash Table, String, Counting | [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1.java`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1.java) · [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2.java`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2.java) · [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3.java`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters.

Your task is to find the **maximum** difference `diff = freq(a_1) - freq(a_2)` between the frequency of characters `a_1` and `a_2` in the string such that:

  * `a_1` has an **odd frequency** in the string.
  * `a_2` has an **even frequency** in the string.



Return this **maximum** difference.

**Example 1:**

**Input:** s = "aaaaabbc"

**Output:** 3

**Explanation:**

  * The character `'a'` has an **odd frequency** of `5`, and `'b'` has an **even frequency** of `2`.
  * The maximum difference is `5 - 2 = 3`.



**Example 2:**

**Input:** s = "abcabcab"

**Output:** 1

**Explanation:**

  * The character `'a'` has an **odd frequency** of `3`, and `'c'` has an **even frequency** of 2.
  * The maximum difference is `3 - 2 = 1`.



**Constraints:**

  * `3 <= s.length <= 100`
  * `s` consists only of lowercase English letters.
  * `s` contains at least one character with an odd frequency and one with an even frequency.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1.java`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1.java)

```java
import java.util.*;

public class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1 {

    public int maxDifference(String s) {
        Map<Character, Integer> c = new HashMap<>();
        for (char ch : s.toCharArray()) {
            c.put(ch, c.getOrDefault(ch, 0) + 1);
        }
        int maxOdd = 1, minEven = s.length();
        for (int value : c.values()) {
            if (value % 2 == 1) {
                maxOdd = Math.max(maxOdd, value);
            } else {
                minEven = Math.min(minEven, value);
            }
        }
        return maxOdd - minEven;
    }
}
```

### 💡 Approach 2: Max Odd - Min Even |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2.java`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2.java)

#### 📝 Explanation

**🚀 By Tracking Character Frequencies**

- As we want to **maximize the difference** so we simply find the character with **minimum even frequency** and the character with **maximum odd frequency** and return their difference.
- To track the frequencies of these characters we use a vector of size `26`, where `mpp[i]` stores the frequency of the `ith` character (0-based indexing).
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/solutions/6827142/)_

```java
import java.util.*;

public class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2 {
    public int maxDifference(String s) {
        int[] mpp = new int[26];
        int maxi = 0, mini = s.length();
        for (char c : s.toCharArray()) {
            mpp[c - 'a']++;
        }
        for (int i = 0; i < 26; i++) {
            if (mpp[i] % 2 != 0) {
                maxi = Math.max(maxi, mpp[i]);
            }
            if (mpp[i] % 2 == 0 && mpp[i] > 0) {
                mini = Math.min(mini, mpp[i]);
            }
        }
        return maxi - mini;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3.java`](./Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3.java)

#### 📝 Explanation

----
-----

---

**Intuition**

The task involves finding the maximum difference between the frequency of a character with the highest **odd** frequency and the **smallest non-zero even** frequency in a string. The goal is to iterate through the characters in the string, count their frequencies, and analyze them based on parity. This is helpful in problems where character parity plays a role in operations like palindromes or string rearrangements.

**Approach**

1. Initialize a frequency array `freq` of size 26 to store the frequency of each lowercase alphabet character.
2. Traverse the string and increment the count in `freq` for each character.
3. Initialize two variables:

   * `odd` to track the **maximum** odd frequency.
   * `even` to track the **minimum** non-zero even frequency, initialized with the string length.
4. Iterate over the frequency array:

   * If the frequency is **odd**, update `odd` to the maximum of its current value and the frequency.
   * If the frequency is **even** and not zero, update `even` to the minimum of its current value and the frequency.
5. Return `odd - even` as the result.

**Complexity**

* **Time complexity:**
  $O(n + 26) = O(n)$

  * Counting frequencies takes $O(n)$ where $n$ is the length of the string.
  * Processing 26 characters in the frequency array takes constant time.

* **Space complexity:**
  $O(1)$

  * The frequency array is fixed at 26 elements regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/solutions/6828194/)_

```java
import java.util.*;

public class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3 {
    public int maxDifference(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int odd = 0;
        int even = s.length();
        for (int n : freq) {
            if ((n & 1) == 1) {
                odd = Math.max(odd, n);
            } else if (n != 0) {
                even = Math.min(even, n);
            }
        }

        return odd - even;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3442_maximum_difference_between_even_and_odd_frequency_i/java/Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1Test.java)
- [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3442_maximum_difference_between_even_and_odd_frequency_i/java/Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2Test.java)
- [`Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3442_maximum_difference_between_even_and_odd_frequency_i/java/Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
