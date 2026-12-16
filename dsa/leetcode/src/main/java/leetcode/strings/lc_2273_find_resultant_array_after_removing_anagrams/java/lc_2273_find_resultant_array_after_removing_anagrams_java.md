<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2273 — Find Resultant Array After Removing Anagrams

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2273** | 🟢 Easy | Array, Hash Table, String, Sorting | [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1.java`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1.java) · [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2.java`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2.java) · [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3.java`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string array `words`, where `words[i]` consists of lowercase English letters.

In one operation, select any index `i` such that `0 < i < words.length` and `words[i - 1]` and `words[i]` are **anagrams** , and **delete** `words[i]` from `words`. Keep performing this operation as long as you can select an index that satisfies the conditions.

Return `words` _after performing all operations_. It can be shown that selecting the indices for each operation in **any** arbitrary order will lead to the same result.

An **Anagram** is a word or phrase formed by rearranging the letters of a different word or phrase using all the original letters exactly once. For example, `"dacb"` is an anagram of `"abdc"`.

**Example 1:**
    
    
    **Input:** words = ["abba","baba","bbaa","cd","cd"]
    **Output:** ["abba","cd"]
    **Explanation:**
    One of the ways we can obtain the resultant array is by using the following operations:
    - Since words[2] = "bbaa" and words[1] = "baba" are anagrams, we choose index 2 and delete words[2].
      Now words = ["abba","baba","cd","cd"].
    - Since words[1] = "baba" and words[0] = "abba" are anagrams, we choose index 1 and delete words[1].
      Now words = ["abba","cd","cd"].
    - Since words[2] = "cd" and words[1] = "cd" are anagrams, we choose index 2 and delete words[2].
      Now words = ["abba","cd"].
    We can no longer perform any operations, so ["abba","cd"] is the final answer.

**Example 2:**
    
    
    **Input:** words = ["a","b","c","d","e"]
    **Output:** ["a","b","c","d","e"]
    **Explanation:**
    No two adjacent strings in words are anagrams of each other, so no operations are performed.

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 10`
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1.java`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1.java)

```java
import java.util.*;

public class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1 {

    public List<String> removeAnagrams(String[] words) {
        List<String> res = new ArrayList<>();
        res.add(words[0]); // result array
        int n = words.length;
        for (int i = 1; i < n; i++) {
            if (!compare(words[i], words[i - 1])) {
                res.add(words[i]);
            }
        }
        return res;
    }

    // determine if two words are anagrams
    private boolean compare(String word1, String word2) {
        int[] freq = new int[26];
        for (char ch : word1.toCharArray()) {
            freq[ch - 'a']++;
        }
        for (char ch : word2.toCharArray()) {
            freq[ch - 'a']--;
        }
        for (int x : freq) {
            if (x != 0) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: ✅ Easy Description + Hashmap/Sorting Approach [C++/Python/Java] — [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2.java`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem / Description**

- **Anagram :** For two strings `a` and `b`, `a` is an anagram is `b` if `a` can be formed by rearranging the characters in `b`.
- Think of it like, the frequency of each character in `a` must be equal to `b`, or the map of the two strings must be equal (as they can be formed by rearranging characters).
- So we're basically asked to return the strings such that, no two strings are adjacent and an anagram.
- This problem will be clear after these two simple examples below :
- **1️⃣ Example 1 :**

- **2️⃣ Example 2 :**

---
**🚀 Approach 1 → Hashmap**

- This is the simplest solution, where we take a **vector of map**.
- Store the map of each `word[i]` in the vector.
- And then simply compare adjacent maps.
- **⏱️ Time Complexity :** $O(n * L) \ ≈ \ O(n)$, where `L` is the length of each word and `L <= 10`.
---
**💻 Implementation**

---
**🔥 Approach 2 → Using Sorting**

- In this approach we simply, copy `words[i]` and `words[i - 1]`, then **sort them both** and check whether they're the **same or not**.
- **⏱️ Time Complexity :** $$O(n * L \ log \ L) \ ≈ \ O(n)$$, sorting each word takes $$L \ log \ L$$ times, where `L` is the length of the word.
---
**🛠️ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/solutions/7270485/)_

```java
import java.util.*;

public class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2 {
    public List<String> removeAnagrams(String[] words) {
        int n = words.length;
        List<Map<Character, Integer>> freq = new ArrayList<>();
        for (String w : words) {
            Map<Character, Integer> map = new HashMap<>();
            for (char c : w.toCharArray())
                map.put(c, map.getOrDefault(c, 0) + 1);
            freq.add(map);
        }

        List<String> ans = new ArrayList<>();
        ans.add(words[0]);
        for (int i = 1; i < n; i++) {
            if (!freq.get(i).equals(freq.get(i - 1)))
                ans.add(words[i]);
        }
        return ans;
    }
}
```

### 💡 Approach 3: Prime Factorization || Beats 100% — [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3.java`](./Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3.java)

#### 📝 Explanation

> note the 1st prime is not intended to be 1, but for some reason it works here. If you change it, it will no longer be 100%.

**Approach**

The fundamental theorem of arithmetic states that every integer has a unique prime factorization. We can leverage this property to create a unique identifier for each word based on its character composition.

**Prime Number Hashing**

- Assign each letter a unique prime number: $a = 2, b = 3, c = 5, ..., z = 97$
- For a word, compute its hash as the product of primes corresponding to its letters
- Two words are anagrams if and only if they have the same hash value

$\textbf{For example:}$
- $``abca" \rightarrow 2 \times 3 \times 5 \times 2 = 60$
- $``bcaa" \rightarrow 3 \times 5 \times 2 \times 2 = 60$ (same hash value, they are anagrams)
- $``abad" \rightarrow 2 \times 3 \times 2 \times 7 = 84$ (different hash value, not an anagram)

This works because multiplication is commutative, so the order of letters doesn't matter, but the prime factorization uniquely identifies the character composition.

---

Here's how we map each letter to a prime number:

$$
\begin{aligned}
prime[letter] = \begin{cases}
2 & \text{if } letter = a \\
3 & \text{if } letter = b \\
5 & \text{if } letter = c \\
\vdots & \\
101 & \text{if } letter = z
\end{cases}
\end{aligned}
$$

For any word $w = c_1c_2...c_n$, its hash is:

$$
\begin{aligned}
hash(w) = \prod_{i=1}^{n} prime[c_i]
\end{aligned}
$$

Since anagrams contain the same letters with the same frequencies, they produce identical hash values due to the uniqueness of prime factorization.

---

Putting everything together, we get the following algorithm:

- Initialize prime mapping: Create an array of the first $26$ prime numbers corresponding to letters $a$ to $z$.

- Define hash function: Create a function that computes the product of prime numbers for all characters in a string:

$$
\begin{aligned}
normal(s) = \prod_{c \in s} primes[c - 97]
\end{aligned}
$$

- Process words sequentially:
  - Add the first word to result array
  - Compute its hash and store as $prev$

---

- Iterate through remaining words: For each word at index $i$ (from $1$ to $n-1$):

Compute current hash:
$$
\begin{aligned}
key = normal(words[i])
\end{aligned}
$$

Compare with previous:
$$\text{if } key \neq prev:$$
  - Words are not anagrams
  - Add $words[i]$ to result
  - Update: $prev = key$

Otherwise:
  - Words are anagrams, skip current word

Finally, return the result array containing only non-consecutive anagrams.

---
**Caveat**

For C++, Java, the product of prime numbers can grow very large.
So, even for a word of length $10$ but with all letters being $z$ (prime $97$), the value becomes very very large:
$$
\begin{aligned}
hash_{max} = 97^{10} \approx 8.3 \times 10^{19}
\end{aligned}
$$

This exceeds the range of $int$ and $long~long$.
Therefore, we need to mod the hash by $10^9+7$ to prevent overflow.

---

NOTE: I set $a=1$ which is not a prime, but for some reason it is accepted by leetcode. (maybe because of poor test cases)
There are obvious counter examples where it should not work!

The uniqueness should preserved even with the modulo operation only because the max word length is quite small.

Hence, this only applies to this very specific problem.

---

Time Complexity: $O(n \times m)$
Space Complexity: $O(n \times m)$

>where $m$ is the length of the word.

---

_Explanation source: [original post](https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/solutions/7271195/)_

```java
import java.util.*;

public class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3 {
    private int[] primes = {1, 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97};
    private int mod = 1000000007;

    private int normal(String s) {
        long res = 1;
        for (char c : s.toCharArray())
            res = (res * primes[c - 'a']) % mod;
        return (int) res;
    }

    public List<String> removeAnagrams(String[] words) {
        List<String> res = new ArrayList<>();
        res.add(words[0]);
        int prev = normal(words[0]);

        for (int i = 1; i < words.length; i++) {
            int key = normal(words[i]);
            if (key != prev) {
                res.add(words[i]);
                prev = key;
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2273_find_resultant_array_after_removing_anagrams/java/Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach1Test.java)
- [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2273_find_resultant_array_after_removing_anagrams/java/Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2Test.java)
- [`Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2273_find_resultant_array_after_removing_anagrams/java/Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
