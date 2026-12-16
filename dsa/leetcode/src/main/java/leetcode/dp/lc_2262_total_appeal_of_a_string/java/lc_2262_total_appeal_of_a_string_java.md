<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2262 — Total Appeal of A String

### *Dynamic Programming · Hash Table, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2262** | 🔴 Hard | Hash Table, String, Dynamic Programming | [`Solution2262_TotalAppealOfAString_Approach1.java`](./Solution2262_TotalAppealOfAString_Approach1.java) · [`Solution2262_TotalAppealOfAString_Approach2.java`](./Solution2262_TotalAppealOfAString_Approach2.java) | [Open Problem](https://leetcode.com/problems/total-appeal-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **appeal** of a string is the number of **distinct** characters found in the string.

  * For example, the appeal of `"abbca"` is `3` because it has `3` distinct characters: `'a'`, `'b'`, and `'c'`.



Given a string `s`, return _the**total appeal of all of its**substrings**.**_

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "abbca"
    **Output:** 28
    **Explanation:** The following are the substrings of "abbca":
    - Substrings of length 1: "a", "b", "b", "c", "a" have an appeal of 1, 1, 1, 1, and 1 respectively. The sum is 5.
    - Substrings of length 2: "ab", "bb", "bc", "ca" have an appeal of 2, 1, 2, and 2 respectively. The sum is 7.
    - Substrings of length 3: "abb", "bbc", "bca" have an appeal of 2, 2, and 3 respectively. The sum is 7.
    - Substrings of length 4: "abbc", "bbca" have an appeal of 3 and 3 respectively. The sum is 6.
    - Substrings of length 5: "abbca" has an appeal of 3. The sum is 3.
    The total sum is 5 + 7 + 7 + 6 + 3 = 28.
    

**Example 2:**
    
    
    **Input:** s = "code"
    **Output:** 20
    **Explanation:** The following are the substrings of "code":
    - Substrings of length 1: "c", "o", "d", "e" have an appeal of 1, 1, 1, and 1 respectively. The sum is 4.
    - Substrings of length 2: "co", "od", "de" have an appeal of 2, 2, and 2 respectively. The sum is 6.
    - Substrings of length 3: "cod", "ode" have an appeal of 3 and 3 respectively. The sum is 6.
    - Substrings of length 4: "code" has an appeal of 4. The sum is 4.
    The total sum is 4 + 6 + 6 + 4 = 20.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2262_TotalAppealOfAString_Approach1.java`](./Solution2262_TotalAppealOfAString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

> Note: there is even a simpler [combinatorics solution](https://leetcode.com/problems/total-appeal-of-a-string/discuss/1999226/Combinatorics), proposed by [geekykant](https://leetcode.com/geekykant/).

What is the appeal of all substrings that end at `i`-th position?
- It is the same as the appeal of all substrings that end at `i - 1` position, plus:
- number of substrings (ending at `i`-th position) that do not contain `s[i]` character.
\t- to count those substrings, we just track the previous (`prev`) position of `s[i]` character.

**C++**
Since we initialize `last` with zero, we need to do `+ 1`

**Python 3**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/total-appeal-of-a-string/solutions/1996203/)_

```java
import java.util.*;

public class Solution2262_TotalAppealOfAString_Approach1 {

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            ans += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2262_TotalAppealOfAString_Approach2.java`](./Solution2262_TotalAppealOfAString_Approach2.java)

```java
import java.util.*;

public class Solution2262_TotalAppealOfAString_Approach2 {

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long ans = 0;
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            sum += i - last[c];
            ans += sum;
            last[c] = i;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2262_TotalAppealOfAString_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2262_total_appeal_of_a_string/java/Solution2262_TotalAppealOfAString_Approach1Test.java)
- [`Solution2262_TotalAppealOfAString_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2262_total_appeal_of_a_string/java/Solution2262_TotalAppealOfAString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
