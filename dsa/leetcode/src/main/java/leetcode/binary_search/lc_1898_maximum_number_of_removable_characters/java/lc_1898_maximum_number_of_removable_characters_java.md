<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1898 — Maximum Number of Removable Characters

### *Binary Search · Array, Two Pointers, String, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1898** | 🟡 Medium | Array, Two Pointers, String, Binary Search | [`Solution1898_MaximumNumberOfRemovableCharacters.java`](./Solution1898_MaximumNumberOfRemovableCharacters.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-removable-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `p` where `p` is a **subsequence** of `s`. You are also given a **distinct 0-indexed** integer array `removable` containing a subset of indices of `s` (`s` is also **0-indexed**).

You want to choose an integer `k` (`0 <= k <= removable.length`) such that, after removing `k` characters from `s` using the **first** `k` indices in `removable`, `p` is still a **subsequence** of `s`. More formally, you will mark the character at `s[removable[i]]` for each `0 <= i < k`, then remove all marked characters and check if `p` is still a subsequence.

Return _the**maximum** _`k` _you can choose such that_`p` _is still a**subsequence** of _`s` _after the removals_.

A **subsequence** of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

**Example 1:**
    
    
    **Input:** s = "abcacb", p = "ab", removable = [3,1,0]
    **Output:** 2
    **Explanation** : After removing the characters at indices 3 and 1, "a~~**b**~~ c~~**a**~~ cb" becomes "accb".
    "ab" is a subsequence of "**_a_** cc** _b_** ".
    If we remove the characters at indices 3, 1, and 0, "~~**ab**~~ c~~**a**~~ cb" becomes "ccb", and "ab" is no longer a subsequence.
    Hence, the maximum k is 2.
    

**Example 2:**
    
    
    **Input:** s = "abcbddddd", p = "abcd", removable = [3,2,1,4,5,6]
    **Output:** 1
    **Explanation** : After removing the character at index 3, "abc~~**b**~~ ddddd" becomes "abcddddd".
    "abcd" is a subsequence of "_**abcd**_ dddd".
    

**Example 3:**
    
    
    **Input:** s = "abcab", p = "abc", removable = [0,1,2,3,4]
    **Output:** 0
    **Explanation** : If you remove the first index in the array removable, "abc" is no longer a subsequence.
    

**Constraints:**

  * `1 <= p.length <= s.length <= 10^5`
  * `0 <= removable.length < s.length`
  * `0 <= removable[i] < s.length`
  * `p` is a **subsequence** of `s`.
  * `s` and `p` both consist of lowercase English letters.
  * The elements in `removable` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1898_MaximumNumberOfRemovableCharacters.java`](./Solution1898_MaximumNumberOfRemovableCharacters.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

For each removed position in our string, we store its index in `rem`. That way, we can quickly check if that character was removed for a given `k`.

Then, we binary-search for the largest `k` when we can find a subsequence with characters `rem[i] < k` removed.

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-removable-characters/solutions/1268446/)_

```java
import java.util.*;

public class Solution1898_MaximumNumberOfRemovableCharacters {

    public int maximumRemovals(String s, String p, int[] removable) {
        int left =0;
        int right = removable.length -1;
        int result =0;
        while(left <= right){
            HashSet<Integer> removed = new HashSet<>();
            int mid = (left+right)/2;
            for(int i =0; i <= mid; i++){ // populate the hashset
                removed.add(removable[i]);
            }
            if(isSubseq(s,p,removed)){
                result = Math.max(result,mid+1);
                left = mid+1; // greedy try to find even a higher value
            }else{
                right = mid -1;
            }
        }
        return result;
    }

    private boolean isSubseq(String s , String subseq,HashSet<Integer> removed){
        int i1 =0;
        int i2 =0;
        while(i1 < s.length() && i2 < subseq.length()){
            if( s.charAt(i1) != subseq.charAt(i2) || removed.contains(i1) ){
                i1++;
            }else{
                i1++;
                i2++;
            }
        }
        return i2 == subseq.length();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1898_MaximumNumberOfRemovableCharactersTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1898_maximum_number_of_removable_characters/java/Solution1898_MaximumNumberOfRemovableCharactersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
