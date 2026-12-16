<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2506 — Count Pairs Of Similar Strings

### *Bit Manipulation & Math · Array, Hash Table, String, Bit Manipulation, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2506** | 🟢 Easy | Array, Hash Table, String, Bit Manipulation, Counting | [`Solution2506_CountPairsOfSimilarStrings_Approach1.java`](./Solution2506_CountPairsOfSimilarStrings_Approach1.java) · [`Solution2506_CountPairsOfSimilarStrings_Approach2.java`](./Solution2506_CountPairsOfSimilarStrings_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-pairs-of-similar-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string array `words`.

Two strings are **similar** if they consist of the same characters.

  * For example, `"abca"` and `"cba"` are similar since both consist of characters `'a'`, `'b'`, and `'c'`.
  * However, `"abacba"` and `"bcfd"` are not similar since they do not consist of the same characters.



Return _the number of pairs_`(i, j)`_such that_`0 <= i < j <= word.length - 1` _and the two strings_`words[i]`_and_`words[j]`_are similar_.

**Example 1:**
    
    
    **Input:** words = ["aba","aabb","abcd","bac","aabc"]
    **Output:** 2
    **Explanation:** There are 2 pairs that satisfy the conditions:
    - i = 0 and j = 1 : both words[0] and words[1] only consist of characters 'a' and 'b'. 
    - i = 3 and j = 4 : both words[3] and words[4] only consist of characters 'a', 'b', and 'c'. 
    

**Example 2:**
    
    
    **Input:** words = ["aabb","ab","ba"]
    **Output:** 3
    **Explanation:** There are 3 pairs that satisfy the conditions:
    - i = 0 and j = 1 : both words[0] and words[1] only consist of characters 'a' and 'b'. 
    - i = 0 and j = 2 : both words[0] and words[2] only consist of characters 'a' and 'b'.
    - i = 1 and j = 2 : both words[1] and words[2] only consist of characters 'a' and 'b'.
    

**Example 3:**
    
    
    **Input:** words = ["nba","cba","dba"]
    **Output:** 0
    **Explanation:** Since there does not exist any pair that satisfies the conditions, we return 0.

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Python3 || set, sort, tuple, Counter   ||   T/S: 92% / 99% — [`Solution2506_CountPairsOfSimilarStrings_Approach1.java`](./Solution2506_CountPairsOfSimilarStrings_Approach1.java)

#### 📝 Explanation

Here's the plan:

1. We map each string to its set of characters.

2. We map the set to a sorted list. Any two of theses lists are equal if and only if the original strings are *similar*.
3. W map the sorted lists to tuples so they are *hashable*.
4. We determine `c`,  a Counter of the tuples.
4. We use `c` to count the similar pairs.

A one-liner in Python3:

[https://leetcode.com/problems/count-pairs-of-similar-strings/submissions/918995318/](https://leetcode.com/problems/count-pairs-of-similar-strings/submissions/918995318/)

I could be wrong, but I think that time complexity is *O*(*NK* log *K*) and space complexity is *O*(*NK*), in which *N* ~ `len(words)` and *N* ~ *maxLength(words)*.

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-similar-strings/solutions/3162221/)_

```java
import java.util.*;

public class Solution2506_CountPairsOfSimilarStrings_Approach1 {
    public int similarPairs(String[] words) {
        Map<String, Integer> c = new HashMap<>();

        for (String word : words) {
            Set<Character> uniqueChars = new HashSet<>();  // Step 1
            for (char ch : word.toCharArray()) {
                uniqueChars.add(ch);
            }
            List<Character> sortedList = new ArrayList<>(uniqueChars);  // Step 2
            Collections.sort(sortedList);
            StringBuilder sortedWord = new StringBuilder();  
            for (char ch : sortedList) sortedWord.append(ch);
            c.put(sortedWord.toString(), c.getOrDefault(sortedWord.toString(), 0) + 1);  // Step 4
        }

        int ans = 0;
        for (int n : c.values()) {
            ans += n * (n - 1) / 2;  // Step 5
        }

        return ans;
    }
}
```

### 💡 Approach 2: Easy Solution with HashMap — [`Solution2506_CountPairsOfSimilarStrings_Approach2.java`](./Solution2506_CountPairsOfSimilarStrings_Approach2.java)

#### 📝 Explanation

**Intuition**

Two words are considered similar if they contain exactly the same set of distinct characters, regardless of their order or frequency.

For example:

"aba" and "aabb" → similar (both contain {a, b})

"abc" and "ab" → not similar

So instead of comparing words directly, we can:

Convert each word into a set of unique characters

Count how many words share the same character set

If k words have the same character set, then the number of similar pairs among them is:
                        k∗(k−1)/2

**Approach**

1) Create a HashMap<Set<Character>, Integer>
    i) Key → Set of unique characters
    ii) Value → Frequency of that character set
2) For each word:
    i) Convert it into a HashSet<Character>
    ii) Update its frequency in the map
3) For each frequency count in the map:
    i) Add (count * (count - 1)) / 2 to result
4) Return the final result

**Complexity**

- Time complexity:
Building sets → O(N × M)
    (N = number of words, M = max word length)
    Counting pairs → O(N)
Overall: O(N × M)

- Space complexity:
HashMap + Sets → O(N × 26)
Since each word can have at most 26 characters.

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-similar-strings/solutions/7613473/)_

```java
import java.util.*;

public class Solution2506_CountPairsOfSimilarStrings_Approach2 {
    public int similarPairs(String[] words) {
        Map<Set<Character>,Integer> map = new HashMap<>();
        for(String s : words)
        {
            Set<Character> hs = new HashSet<>();
            for(char ch : s.toCharArray())
                hs.add(ch);
            map.put(hs,map.getOrDefault(hs,0)+1);
        }
        int res = 0;
        for(int count : map.values())
        {
            res += (count*(count-1))/2;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2506_CountPairsOfSimilarStrings_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2506_count_pairs_of_similar_strings/java/Solution2506_CountPairsOfSimilarStrings_Approach1Test.java)
- [`Solution2506_CountPairsOfSimilarStrings_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2506_count_pairs_of_similar_strings/java/Solution2506_CountPairsOfSimilarStrings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
