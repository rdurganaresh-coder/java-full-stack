<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #567 — Permutation in String

### *Sliding Window & Two Pointers · Hash Table, Two Pointers, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#567** | 🟡 Medium | Hash Table, Two Pointers, String, Sliding Window | [`Solution0567_PermutationInString_Approach1.java`](./Solution0567_PermutationInString_Approach1.java) · [`Solution0567_PermutationInString_Approach2.java`](./Solution0567_PermutationInString_Approach2.java) · [`Solution0567_PermutationInString_Approach3.java`](./Solution0567_PermutationInString_Approach3.java) | [Open Problem](https://leetcode.com/problems/permutation-in-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s1` and `s2`, return `true` if `s2` contains a permutation of `s1`, or `false` otherwise.

In other words, return `true` if one of `s1`'s permutations is the substring of `s2`.

**Example 1:**
    
    
    **Input:** s1 = "ab", s2 = "eidbaooo"
    **Output:** true
    **Explanation:** s2 contains one permutation of s1 ("ba").
    

**Example 2:**
    
    
    **Input:** s1 = "ab", s2 = "eidboaoo"
    **Output:** false
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 10^4`
  * `s1` and `s2` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0567_PermutationInString_Approach1.java`](./Solution0567_PermutationInString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Sliding Window Algorithm: Checking for a Permutation in a String**

This article explains an efficient way to solve the problem of determining if one string is a permutation of a substring in another string. We'll delve into the intuition, walk through the implementation, and analyze its complexity.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Problem Statement**

Given two strings `s1` and `s2`, determine if a permutation of `s1` exists as a substring in `s2`.

**Key Observations**

- A permutation of `s1` must have the same character frequencies as `s1`.
- The problem boils down to checking if any substring of `s2` has the same character frequency as `s1`.

---

**Intuition Behind the Solution**

The sliding window technique allows us to efficiently compare character frequencies in substrings of `s2` with `s1`. Here's the approach:

1. Use a dictionary to count character frequencies for `s1`.
2. Maintain a window of size `len(s1)` on `s2` and keep track of character frequencies in that window.
3. Slide the window across `s2`, updating the character counts and comparing them to `s1`'s counts.

---

**Code Explanation**

---

---

**Key Components**

1. **Frequency Count Initialization**:
   - Use dictionaries (`s1_count` and `s2_count`) to store the frequency of each character in `s1` and the initial window of `s2`.

2. **Sliding Window Logic**:
   - Extend the window by adding a new character from `s2` (`s2[right]`).
   - Shrink the window by removing the leftmost character (`s2[left]`).
   - Compare `s1_count` and `s2_count` after each adjustment.

3. **Edge Cases**:
   - If `s1` is longer than `s2`, immediately return `False`.

---

**Visualizing the Algorithm**

**Example Walkthrough**

**Input**:

**Step 1: Initialization**

- `s1_count = {'a': 1, 'b': 1}`
- `s2_count = {'e': 1, 'i': 1}` (first window in `s2`)

**Step 2: Sliding the Window**

Let’s slide the window across `s2` while updating `s2_count` and checking for a match with `s1_count`.

1. **Window: "ei"**
   - `s2_count = {'e': 1, 'i': 1}`
   - Match? **No**

2. **Window: "id"**
   - Add `d`: `s2_count = {'i': 1, 'd': 1, 'e': 0}`
   - Remove `e`: Clean up `e` since its count is 0: `s2_count = {'i': 1, 'd': 1}`
   - Match? **No**

3. **Window: "db"**
   - Add `b`: `s2_count = {'i': 1, 'd': 1, 'b': 1}`
   - Remove `i`: Clean up `i`: `s2_count = {'d': 1, 'b': 1}`
   - Match? **No**

4. **Window: "ba"**
   - Add `a`: `s2_count = {'d': 1, 'b': 1, 'a': 1}`
   - Remove `d`: Clean up `d`: `s2_count = {'b': 1, 'a': 1}`
   - Match? **Yes**

At this point, the algorithm returns `True` because the substring "ba" is a permutation of `s1`.

---

**Complexity Analysis**

1. **Time Complexity**:
   - Initializing `s1_count` and the first `s2_count` takes `O(L1)`, where `L1` is the length of `s1`.
   - Sliding the window across `s2` takes `O(L2)`, where `L2` is the length of `s2`.
   - Overall: **`O(L1 + L2)`**.

2. **Space Complexity**:
   - The dictionaries `s1_count` and `s2_count` store at most 26 keys (for each letter in the alphabet), resulting in **`O(1)`** space.

---

**Conclusion**

By leveraging the sliding window technique and efficient dictionary operations, this solution checks for permutations in `O(L1 + L2)` time. This approach is optimal and easy to implement, making it a valuable tool for solving similar problems in coding interviews or real-world scenarios.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/permutation-in-string/solutions/6750400/)_

```java
import java.util.*;

public class Solution0567_PermutationInString_Approach1 {
    boolean flag = false;

    public boolean checkInclusion(String s1, String s2) {
        permute(s1, s2, 0);
        return flag;
    }

    public String swap(String s, int i0, int i1) {
        if (i0 == i1)
            return s;
        String s1 = s.substring(0, i0);
        String s2 = s.substring(i0 + 1, i1);
        String s3 = s.substring(i1 + 1);
        return s1 + s.charAt(i1) + s2 + s.charAt(i0) + s3;
    }

    void permute(String s1, String s2, int l) {
        if (l == s1.length()) {
            if (s2.indexOf(s1) >= 0)
                flag = true;
        } else {
            for (int i = l; i < s1.length(); i++) {
                s1 = swap(s1, l, i);
                permute(s1, s2, l + 1);
                s1 = swap(s1, l, i);
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0567_PermutationInString_Approach2.java`](./Solution0567_PermutationInString_Approach2.java)

```java
import java.util.*;

public class Solution0567_PermutationInString_Approach2 {
    public boolean checkInclusion(String s1, String s2) {
        s1 = sort(s1);
        for (int i = 0; i <= s2.length() - s1.length(); i++) {
            if (s1.equals(sort(s2.substring(i, i + s1.length()))))
                return true;
        }
        return false;
    }

    public String sort(String s) {
        char[] t = s.toCharArray();
        Arrays.sort(t);
        return new String(t);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0567_PermutationInString_Approach3.java`](./Solution0567_PermutationInString_Approach3.java)

```java
import java.util.*;

public class Solution0567_PermutationInString_Approach3 {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;
        HashMap<Character, Integer> s1map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++)
            s1map.put(s1.charAt(i), s1map.getOrDefault(s1.charAt(i), 0) + 1);

        for (int i = 0; i <= s2.length() - s1.length(); i++) {
            HashMap<Character, Integer> s2map = new HashMap<>();
            for (int j = 0; j < s1.length(); j++) {
                s2map.put(s2.charAt(i + j), s2map.getOrDefault(s2.charAt(i + j), 0) + 1);
            }
            if (matches(s1map, s2map))
                return true;
        }
        return false;
    }

    public boolean matches(HashMap<Character, Integer> s1map, HashMap<Character, Integer> s2map) {
        for (char key : s1map.keySet()) {
            if (s1map.get(key) - s2map.getOrDefault(key, -1) != 0)
                return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0567_PermutationInString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0567_permutation_in_string/java/Solution0567_PermutationInString_Approach1Test.java)
- [`Solution0567_PermutationInString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0567_permutation_in_string/java/Solution0567_PermutationInString_Approach2Test.java)
- [`Solution0567_PermutationInString_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0567_permutation_in_string/java/Solution0567_PermutationInString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
