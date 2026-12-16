<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2559 — Count Vowel Strings in Ranges

### *Strings · Array, String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2559** | 🟡 Medium | Array, String, Prefix Sum | [`Solution2559_CountVowelStringsInRanges_Approach1.java`](./Solution2559_CountVowelStringsInRanges_Approach1.java) · [`Solution2559_CountVowelStringsInRanges_Approach2.java`](./Solution2559_CountVowelStringsInRanges_Approach2.java) · [`Solution2559_CountVowelStringsInRanges_Approach3.java`](./Solution2559_CountVowelStringsInRanges_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-vowel-strings-in-ranges/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of strings `words` and a 2D array of integers `queries`.

Each query `queries[i] = [l_i, r_i]` asks us to find the number of strings present at the indices ranging from `l_i` to `r_i` (both **inclusive**) of `words` that start and end with a vowel.

Return _an array_`ans` _of size_`queries.length` _, where_`ans[i]`_is the answer to the_`i`^th _query_.

**Note** that the vowel letters are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

**Example 1:**
    
    
    **Input:** words = ["aba","bcb","ece","aa","e"], queries = [[0,2],[1,4],[1,1]]
    **Output:** [2,3,0]
    **Explanation:** The strings starting and ending with a vowel are "aba", "ece", "aa" and "e".
    The answer to the query [0,2] is 2 (strings "aba" and "ece").
    to query [1,4] is 3 (strings "ece", "aa", "e").
    to query [1,1] is 0.
    We return [2,3,0].
    

**Example 2:**
    
    
    **Input:** words = ["a","e","i"], queries = [[0,2],[0,1],[2,2]]
    **Output:** [3,2,1]
    **Explanation:** Every string satisfies the conditions, so we return [3,2,1].

**Constraints:**

  * `1 <= words.length <= 10^5`
  * `1 <= words[i].length <= 40`
  * `words[i]` consists only of lowercase English letters.
  * `sum(words[i].length) <= 3 * 10^5`
  * `1 <= queries.length <= 10^5`
  * `0 <= l_i <= r_i < words.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2559_CountVowelStringsInRanges_Approach1.java`](./Solution2559_CountVowelStringsInRanges_Approach1.java)

```java
import java.util.*;

public class Solution2559_CountVowelStringsInRanges_Approach1 {

    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] ans = new int[queries.length];
        HashSet<Character> vowels = new HashSet<>(
            Arrays.asList('a', 'e', 'i', 'o', 'u')
        );
        int[] prefixSum = new int[words.length];
        int sum = 0;
        for (int i = 0; i < words.length; i++) {
            String currentWord = words[i];
            if (
                vowels.contains(currentWord.charAt(0)) &&
                vowels.contains(currentWord.charAt(currentWord.length() - 1))
            ) {
                sum++;
            }
            prefixSum[i] = sum;
        }

        for (int i = 0; i < queries.length; i++) {
            int[] currentQuery = queries[i];
            ans[i] =
                prefixSum[currentQuery[1]] -
                (currentQuery[0] == 0 ? 0 : prefixSum[currentQuery[0] - 1]);
        }

        return ans;
    }
}
```

### 💡 Approach 2: Detailed Explanation Prefix Sum Solution 100%Beats  — [`Solution2559_CountVowelStringsInRanges_Approach2.java`](./Solution2559_CountVowelStringsInRanges_Approach2.java)

#### 📝 Explanation

**🌟 **Intuition**

The task is to count the number of "vowel-strings" in a list of words efficiently for multiple queries. A **vowel-string** is defined as a word that:
- Starts and ends with a vowel (like "apple" 🍎 or "avocado" 🥑).
- For example, "apple" ✅ and "banana" ❌.

To solve this, we use the **prefix sum** technique. Think of it as a **library counter** 📚 that keeps track of how many qualifying books (words) have been encountered up to a given point. This allows us to quickly answer range-based queries in constant time ⏱️.

**Hey everyone! 😊**

**I'm thinking of creating a video solution for this. Would you beinterested in watching it?**
**Please let me know your thoughts in the comments! 🙏**
**FOllOW FOR TIPS AND TRICKS - https://www.instagram.com/reel/DEUf7LBAlzoKq8qnUkRMsLlxwBba1k9UTy2X8Y0/**

---

**🛠️ **Approach**

**1. Problem Breakdown** 🔍**

- **Vowel-checking**:
  A word qualifies as a vowel-string if:
  - It starts with a vowel (a, e, i, o, u) 🍏
  - It ends with a vowel 🍇

- **Task**: For each query, count how many vowel-strings exist in a given range of the list.

**2. Use Prefix Sum for Efficient Querying** 📊**

- **Prefix sum analogy**:
  Imagine a **running tally** 🧮 where you keep adding the count of vowel-strings as you go through the list. This allows you to **answer any query** in constant time.

- **Prefix sum structure**:
  Build a `Prefix` array where `Prefix[i]` stores the total number of vowel-strings from the start up to index `i-1`. For any range `[L, R]`, the result can be calculated as:
  **Result =Prefix[R + 1] - Prefix[L]**
  This way, we avoid recalculating the counts for each query.

---

**🧩 **Steps to Solve**

**Step 1: Identify Vowel-Strings** 🔠**

1. Traverse through the list of words.
2. Check each word:
   - Does it start with a vowel? 🍏
   - Does it end with a vowel? 🍇

| **Index** | **Word**   | **Starts with a Vowel?** | **Ends with a Vowel?** | **Qualifies?** |
|-----------|------------|--------------------------|------------------------|----------------|
| 0         | "apple"    | ✅ Yes                   | ✅ Yes                 | ✅ Yes         |
| 1         | "orange"   | ✅ Yes                   | ✅ Yes                 | ✅ Yes         |
| 2         | "grape"    | ❌ No                    | ✅ Yes                 | ❌ No          |
| 3         | "banana"   | ❌ No                    | ✅ Yes                 | ❌ No          |
| 4         | "avocado"  | ✅ Yes                   | ✅ Yes                 | ✅ Yes         |

---

**Step 2: Build the Prefix Sum Array** 📊**

- Maintain a prefix sum array `Prefix[]` where `Prefix[i]` tracks the count of vowel-strings from index `0` to `i-1`.

| **Index** | **Prefix (Cumulative Count)** |
|-----------|-------------------------------|
| 0         | 0                             |
| 1         | 1                             |
| 2         | 2                             |
| 3         | 2                             |
| 4         | 2                             |
| 5         | 3                             |

Here, each index in `Prefix[]` stores how many vowel-strings exist up to that point in the list of words.

---

**Step 3: Answer Queries Using Prefix Sum** 🎯**

For each query `[L, R]`, we can quickly compute the result using the prefix sum array:
**Result= Prefix[R + 1] - {Prefix}[L]**

**Example Queries**

- **Query [0, 2]**:
  **Result =Prefix}[3] - Prefix[0] = 2 - 0 = 2**
  (Words: "apple", "orange")

- **Query [1, 3]**:
  **Result = Prefix[4] - Prefix[1] = 2 - 1 = 1**
  (Words: "orange" only)

- **Query [2, 4]**:
  **Result = Prefix[5] - Prefix[2] = 3 - 2 = 1**
  (Word: "avocado" only)

**Guys SHow Some Support On My Fist SOlution Video It Will Help**

---

**💡 **Code Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-vowel-strings-in-ranges/solutions/6215452/)_

```java
import java.util.*;

public class Solution2559_CountVowelStringsInRanges_Approach2 {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int n = words.length;
        int[] Prefix = new int[n + 1];
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));

        for (int i = 0; i < n; i++) {
            Prefix[i + 1] = Prefix[i];
            if (vowels.contains(words[i].charAt(0)) && vowels.contains(words[i].charAt(words[i].length() - 1))) {
                Prefix[i + 1]++;
            }
        }

        int[] ANS = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            ANS[i] = Prefix[queries[i][1] + 1] - Prefix[queries[i][0]];
        }
        return ANS;
    }
}
```

### 💡 Approach 3: 💯Faster Efficient Prefix Sum — [`Solution2559_CountVowelStringsInRanges_Approach3.java`](./Solution2559_CountVowelStringsInRanges_Approach3.java)

#### 📝 Explanation

**Approach**

1. **Check Vowel Words**: Identify words starting and ending with vowels.
2. **Prefix Sum Array**: Precompute cumulative counts of vowel words for efficient range queries.
3. **Query Resolution**: Use the prefix sum to quickly calculate counts in the range [l, r]:
    - Pre[r] if l == 0
    - Pre[r] - Pre[l-1] otherwise.

**Complexity**

- Time complexity:
0(N)
- Space complexity:
0(N)

_Explanation source: [original post](https://leetcode.com/problems/count-vowel-strings-in-ranges/solutions/6217134/)_

```java
import java.util.*;

public class Solution2559_CountVowelStringsInRanges_Approach3 {
    public boolean isVowel(char ch) {
        String str = "aeiou";
        return str.indexOf(ch) != -1;
    }
    public int[] vowelStrings(String[] words, int[][] queries) {
        int n = words.length;
        int[] Pre = new int[n];
        for (int i = 0; i < n; i++) {
            String temp = words[i];
            if (isVowel(temp.charAt(0)) && isVowel(temp.charAt(temp.length() - 1))) {
                Pre[i]++;
            }
        }
        for (int i = 1; i < n; i++) {
            Pre[i] += Pre[i - 1];
        }
        int[] ans = new int[queries.length];
        int index = 0;
        for (int[] query : queries) {
            int l = query[0];
            int r = query[1];
            if (l == 0) {
                ans[index++] = Pre[r];
            } else {
                ans[index++] = Pre[r] - Pre[l - 1];
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2559_CountVowelStringsInRanges_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2559_count_vowel_strings_in_ranges/java/Solution2559_CountVowelStringsInRanges_Approach1Test.java)
- [`Solution2559_CountVowelStringsInRanges_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2559_count_vowel_strings_in_ranges/java/Solution2559_CountVowelStringsInRanges_Approach2Test.java)
- [`Solution2559_CountVowelStringsInRanges_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2559_count_vowel_strings_in_ranges/java/Solution2559_CountVowelStringsInRanges_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
