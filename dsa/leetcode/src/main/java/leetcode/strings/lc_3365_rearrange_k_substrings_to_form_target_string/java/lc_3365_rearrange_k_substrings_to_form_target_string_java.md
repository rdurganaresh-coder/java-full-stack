<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3365 — Rearrange K Substrings to Form Target String

### *Strings · Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3365** | 🟡 Medium | Hash Table, String, Sorting | [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach1.java`](./Solution3365_RearrangeKSubstringsToFormTargetString_Approach1.java) · [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach2.java`](./Solution3365_RearrangeKSubstringsToFormTargetString_Approach2.java) · [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach3.java`](./Solution3365_RearrangeKSubstringsToFormTargetString_Approach3.java) | [Open Problem](https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `t`, both of which are anagrams of each other, and an integer `k`.

Your task is to determine whether it is possible to split the string `s` into `k` equal-sized substrings, rearrange the substrings, and concatenate them in _any order_ to create a new string that matches the given string `t`.

Return `true` if this is possible, otherwise, return `false`.

An **anagram** is a word or phrase formed by rearranging the letters of a different word or phrase, using all the original letters exactly once.

A **substring** is a contiguous **non-empty** sequence of characters within a string.

**Example 1:**

**Input:** s = "abcd", t = "cdab", k = 2

**Output:** true

**Explanation:**

  * Split `s` into 2 substrings of length 2: `["ab", "cd"]`.
  * Rearranging these substrings as `["cd", "ab"]`, and then concatenating them results in `"cdab"`, which matches `t`.



**Example 2:**

**Input:** s = "aabbcc", t = "bbaacc", k = 3

**Output:** true

**Explanation:**

  * Split `s` into 3 substrings of length 2: `["aa", "bb", "cc"]`.
  * Rearranging these substrings as `["bb", "aa", "cc"]`, and then concatenating them results in `"bbaacc"`, which matches `t`.



**Example 3:**

**Input:** s = "aabbcc", t = "bbaacc", k = 2

**Output:** false

**Explanation:**

  * Split `s` into 2 substrings of length 3: `["aab", "bcc"]`.
  * These substrings cannot be rearranged to form `t = "bbaacc"`, so the output is `false`.



**Constraints:**

  * `1 <= s.length == t.length <= 2 * 10^5`
  * `1 <= k <= s.length`
  * `s.length` is divisible by `k`.
  * `s` and `t` consist only of lowercase English letters.
  * The input is generated such that `s` and `t` are anagrams of each other.

---

## ☕ Java Solutions

### 💡 Approach 1: Mohan's Solution🔥|| Rearrange String into Equal Substrings || HashMap Frequency Matching — [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach1.java`](./Solution3365_RearrangeKSubstringsToFormTargetString_Approach1.java)

#### 📝 Explanation

**Intuition**

We are given two strings `s` and `t` of equal length, and an integer `k`.
Both strings are divided into `k` equal-length substrings.
The task is to check whether the substrings of `s` can be rearranged to form `t`.

Key observation:
- If both strings are split into substrings of the same length,
  then the problem reduces to checking whether both have the same
  multiset of substrings.
- Order does not matter, only frequency matters.
- A HashMap is ideal to count and match substring frequencies.

---

**Approach**

1. If the lengths of `s` and `t` are different, return false immediately.
2. Compute the length of each part as `part = s.length() / k`.
3. Split string `s` into `k` substrings of length `part`:
   - Store each substring in a HashMap with its frequency.
4. Split string `t` in the same way:
   - For each substring, check if it exists in the map.
   - Decrease its frequency.
   - Remove it from the map if the frequency becomes zero.
5. If all substrings are matched correctly, the map will be empty.
6. Return true if the map is empty; otherwise, return false.

---

**Complexity**

- Time complexity: O(n)
  Where `n` is the length of the string. Each character is processed once through substring creation.

- Space complexity: O(n)
  In the worst case, all substrings are unique and stored in the HashMap.

---

_Explanation source: [original post](https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/solutions/7565769/)_

```java
import java.util.*;

public class Solution3365_RearrangeKSubstringsToFormTargetString_Approach1 {
    public boolean isPossibleToRearrange(String s, String t, int k) {
        HashMap<String,Integer>hm=new HashMap<>();
        if(s.length()!=t.length())return false;
        int part=s.length()/k;
        for(int st=0,end=part;end<=s.length();st+=part,end+=part){
            hm.put(s.substring(st,end),hm.getOrDefault(s.substring(st,end),0)+1);
        }
        for(int st=0,end=part;end<=s.length();st+=part,end+=part){
            String sub=t.substring(st,end);
            if(!hm.containsKey(sub))return false;
            hm.put(sub,hm.get(sub)-1);
            if(hm.get(sub)==0)hm.remove(sub);
        }
        return hm.size()==0;
    }
}
```

### 💡 Approach 2: JAVA SOLUTION — [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach2.java`](./Solution3365_RearrangeKSubstringsToFormTargetString_Approach2.java)

```java
import java.util.*;

public class Solution3365_RearrangeKSubstringsToFormTargetString_Approach2 {
    public boolean isPossibleToRearrange(String s, String t, int k) {
        int winSize = s.length()/k;
        int i = 0;
        int j = winSize;
        Map<String,Integer> map = new HashMap<>();
        while(j<=s.length()){
            String subStr = s.substring(i,j);
            map.put(subStr,map.getOrDefault(subStr,0)+1);
            i = j;
            j+=winSize;
        }
        i = 0;
        j = winSize;
        while(j<=t.length()){
            String subStr = t.substring(i,j);
            if(!map.containsKey(subStr) || map.getOrDefault(subStr,0) == 0) return false;
            map.put(subStr,map.get(subStr)-1);
            i = j;
            j+=winSize;
        }
        return true;
    }
}
```

### 💡 Approach 3: Using HashMap — [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach3.java`](./Solution3365_RearrangeKSubstringsToFormTargetString_Approach3.java)

#### 📝 Explanation

**Approach**

    HashMap

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N/2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/solutions/6523796/)_

```java
import java.util.*;

public class Solution3365_RearrangeKSubstringsToFormTargetString_Approach3 {
    public boolean isPossibleToRearrange(String s, String t, int k) {
        if (s.length() != t.length() || k <= 0) return false;
        int d = s.length() / k;
        if (s.length() % k != 0) return false;
        Map<String, Integer> countS = new HashMap<>();
        Map<String, Integer> countT = new HashMap<>();
        for (int i = 0; i < s.length(); i += d) {
            String str = s.substring(i, i + d);
            countS.put(str, countS.getOrDefault(str, 0) + 1);
        }
        for (int i = 0; i < t.length(); i += d) {
            String str = t.substring(i, i + d);
            countT.put(str, countT.getOrDefault(str, 0) + 1);
        }
        return countS.equals(countT);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3365_rearrange_k_substrings_to_form_target_string/java/Solution3365_RearrangeKSubstringsToFormTargetString_Approach1Test.java)
- [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3365_rearrange_k_substrings_to_form_target_string/java/Solution3365_RearrangeKSubstringsToFormTargetString_Approach2Test.java)
- [`Solution3365_RearrangeKSubstringsToFormTargetString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3365_rearrange_k_substrings_to_form_target_string/java/Solution3365_RearrangeKSubstringsToFormTargetString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
