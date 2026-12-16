<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3545 — Minimum Deletions for At Most K Distinct Characters

### *Strings · Hash Table, String, Greedy, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3545** | 🟢 Easy | Hash Table, String, Greedy, Sorting, Counting | [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1.java`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1.java) · [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2.java`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2.java) · [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3.java`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters, and an integer `k`.

Your task is to delete some (possibly none) of the characters in the string so that the number of **distinct** characters in the resulting string is **at most** `k`.

Return the **minimum** number of deletions required to achieve this.

**Example 1:**

**Input:** s = "abc", k = 2

**Output:** 1

**Explanation:**

  * `s` has three distinct characters: `'a'`, `'b'` and `'c'`, each with a frequency of 1.
  * Since we can have at most `k = 2` distinct characters, remove all occurrences of any one character from the string.
  * For example, removing all occurrences of `'c'` results in at most `k` distinct characters. Thus, the answer is 1.



**Example 2:**

**Input:** s = "aabb", k = 2

**Output:** 0

**Explanation:**

  * `s` has two distinct characters (`'a'` and `'b'`) with frequencies of 2 and 2, respectively.
  * Since we can have at most `k = 2` distinct characters, no deletions are required. Thus, the answer is 0.



**Example 3:**

**Input:** s = "yyyzz", k = 1

**Output:** 2

**Explanation:**

  * `s` has two distinct characters (`'y'` and `'z'`) with frequencies of 3 and 2, respectively.
  * Since we can have at most `k = 1` distinct character, remove all occurrences of any one character from the string.
  * Removing all `'z'` results in at most `k` distinct characters. Thus, the answer is 2.



**Constraints:**

  * `1 <= s.length <= 16`
  * `1 <= k <= 16`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1.java`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1.java)

```java
import java.util.*;

public class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1 {

    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        Arrays.sort(cnt);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += cnt[i];
        }
        return sum;
    }
}
```

### 💡 Approach 2: Simple Solution — [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2.java`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/solutions/6732446/)_

```java
import java.util.*;

public class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2 {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        if (map.size() <= k) return 0;
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int count = 0;
        int dst = list.size();
        int i = 0;
        while (dst > k) {
            count += list.get(i);
            i++;
            dst--;
        }
        return count;
    }
}
```

### 💡 Approach 3: Counting + Sorting : O(N )  — [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3.java`](./Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:

        O(N + C) = O(N)
        C is the compexity to sort the count array of size 26
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:

        O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/solutions/6733004/)_

```java
import java.util.*;

public class Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3 {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for(char c:s.toCharArray()){
            count[c-'a']++;
        }
        Arrays.sort(count);
        int ans = 0;
        for(int i = 0;i<26-k;i++)
            ans += count[i];
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3545_minimum_deletions_for_at_most_k_distinct_characters/java/Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach1Test.java)
- [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3545_minimum_deletions_for_at_most_k_distinct_characters/java/Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach2Test.java)
- [`Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3545_minimum_deletions_for_at_most_k_distinct_characters/java/Solution3545_MinimumDeletionsForAtMostKDistinctCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
