<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3120 — Count the Number of Special Characters I

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3120** | 🟢 Easy | Hash Table, String | [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach1.java`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach1.java) · [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach2.java`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach2.java) · [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach3.java`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-special-characters-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word`. A letter is called **special** if it appears **both** in lowercase and uppercase in `word`.

Return the number of __**special** letters in __`word`.

**Example 1:**

**Input:** word = "aaAbcBC"

**Output:** 3

**Explanation:**

The special characters in `word` are `'a'`, `'b'`, and `'c'`.

**Example 2:**

**Input:** word = "abc"

**Output:** 0

**Explanation:**

No character in `word` appears in uppercase.

**Example 3:**

**Input:** word = "abBCab"

**Output:** 1

**Explanation:**

The only special character in `word` is `'b'`.

**Constraints:**

  * `1 <= word.length <= 50`
  * `word` consists of only lowercase and uppercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach1.java`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach1.java)

```java
import java.util.*;

public class Solution3120_CountTheNumberOfSpecialCharactersI_Approach1 {

    public int numberOfSpecialChars(String word) {
        Set<Character> s = new HashSet<>();
        for (char c : word.toCharArray()) {
            s.add(c);
        }
        int ans = 0;
        for (char c = 'a'; c <= 'z'; c++) {
            if (s.contains(c) && s.contains((char) (c - 'a' + 'A'))) {
                ans++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: beats 100% | Using Bit masking | O(1) space | video solution available — [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach2.java`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. marks the bits in the lower(if in lowercase) and upper (if in uppercase)
2. select the bits that are present in both lowercase and uppercase
common = lower & upper
3. count number of special letters = number of set bits in common
__builtin_popcount(common)

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-special-characters-i/solutions/8293678/)_

```java
import java.util.*;

public class Solution3120_CountTheNumberOfSpecialCharactersI_Approach2 {
    public int numberOfSpecialChars(String word) {
        int lower = 0;
        int upper = 0;

        for(char ch : word.toCharArray()) {
            if(Character.isLowerCase(ch)) {
                lower |= (1 << (ch - 'a'));
            }
            else {
                upper |= (1 << (ch - 'A'));
            }
        }

        int common = lower & upper;

        // counting number of set bits
        return Integer.bitCount(common);
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach3.java`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach3.java)

#### 📝 Explanation

---

**Approach**

I used a set to store all characters from the string.

Then I looped through all lowercase letters from `'a'` to `'z'`.

For every character:

* I checked whether the lowercase letter exists in the set.
* I also checked whether its uppercase version exists.

If both were present, I increased the answer count.

At the end, I returned the total count.

---

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-special-characters-i/solutions/8293945/)_

```java
import java.util.*;

public class Solution3120_CountTheNumberOfSpecialCharactersI_Approach3 {
    public int numberOfSpecialChars(String word) {
        
        HashSet<Character> set = new HashSet<>();

        for(char ch : word.toCharArray()) {
            set.add(ch);
        }

        int count = 0;

        for(char ch = 'a'; ch <= 'z'; ch++) {

            if(set.contains(ch) && set.contains((char)(ch - 'a' + 'A'))) {
                count++;
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3120_count_the_number_of_special_characters_i/java/Solution3120_CountTheNumberOfSpecialCharactersI_Approach1Test.java)
- [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3120_count_the_number_of_special_characters_i/java/Solution3120_CountTheNumberOfSpecialCharactersI_Approach2Test.java)
- [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3120_count_the_number_of_special_characters_i/java/Solution3120_CountTheNumberOfSpecialCharactersI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
