<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3291 — Minimum Number of Valid Strings to Form Target I

### *Trees & Tries · Array, String, Binary Search, Dynamic Programming, Greedy, Trie, Segment Tree, Rolling Hash, String Matching, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3291** | 🟡 Medium | Array, String, Binary Search, Dynamic Programming, Greedy, Trie, Segment Tree, Rolling Hash, String Matching, Hash Function | [`Solution3291_MinimumNumberOfValidStringsToFormTargetI.java`](./Solution3291_MinimumNumberOfValidStringsToFormTargetI.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `words` and a string `target`.

A string `x` is called **valid** if `x` is a prefix of **any** string in `words`.

Return the **minimum** number of **valid** strings that can be _concatenated_ to form `target`. If it is **not** possible to form `target`, return `-1`.

**Example 1:**

**Input:** words = ["abc","aaaaa","bcdef"], target = "aabcdabc"

**Output:** 3

**Explanation:**

The target string can be formed by concatenating:

  * Prefix of length 2 of `words[1]`, i.e. `"aa"`.
  * Prefix of length 3 of `words[2]`, i.e. `"bcd"`.
  * Prefix of length 3 of `words[0]`, i.e. `"abc"`.



**Example 2:**

**Input:** words = ["abababab","ab"], target = "ababaababa"

**Output:** 2

**Explanation:**

The target string can be formed by concatenating:

  * Prefix of length 5 of `words[0]`, i.e. `"ababa"`.
  * Prefix of length 5 of `words[0]`, i.e. `"ababa"`.



**Example 3:**

**Input:** words = ["abcdef"], target = "xyz"

**Output:** -1

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 5 * 10^3`
  * The input is generated such that `sum(words[i].length) <= 10^5`.
  * `words[i]` consists only of lowercase English letters.
  * `1 <= target.length <= 5 * 10^3`
  * `target` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: java solution || Trie — [`Solution3291_MinimumNumberOfValidStringsToFormTargetI.java`](./Solution3291_MinimumNumberOfValidStringsToFormTargetI.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: o(n*m)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-i/solutions/7496486/)_

```java
import java.util.*;

class Trie{
    List<List<Integer>> list;
    public Trie(){
        list = new ArrayList<>();
        
        list.add(new ArrayList<>());
        for(int i=0; i<26; i++){
            list.get(0).add(-1);
        }
    }
    
    public void insert(String word){
        int curr = 0;
        for(char ch:word.toCharArray()){
            int idx = ch-'a';
            if(list.get(curr).get(idx)==-1){
                list.get(curr).set(idx, list.size());
                
                List<Integer> newl = new ArrayList<>();
                for(int i=0; i<26; i++){
                    newl.add(-1);
                }
                list.add(newl);
            }
            curr = list.get(curr).get(idx);
        }
    }
    
    public int findPrefix(String target, int start, int[] dp){
        int current = 0;
        for (int i = start; i < target.length(); i++) {
            int index = target.charAt(i) - 'a';
            if (list.get(current).get(index) == -1) {
                return -1;
            }
            current = list.get(current).get(index);
            dp[i + 1] = Math.min(dp[i + 1], dp[start] + 1);
        }
        return dp[target.length()];
    }
}


public class Solution3291_MinimumNumberOfValidStringsToFormTargetI{
    public int minValidStrings(String[] words, String target) {
        Trie trie = new Trie();
        for(String word:words){
            trie.insert(word);
        }
        
        int[] dp = new int[target.length()+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        
        dp[0]=0;
        for(int i=0; i<target.length(); i++){
            if(dp[i]!=Integer.MAX_VALUE){
                trie.findPrefix(target, i, dp);
            }
        }
        return dp[target.length()]==Integer.MAX_VALUE?-1:dp[target.length()];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3291_MinimumNumberOfValidStringsToFormTargetITest.java`](../../../../../../test/java/leetcode/trees/lc_3291_minimum_number_of_valid_strings_to_form_target_i/java/Solution3291_MinimumNumberOfValidStringsToFormTargetITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
