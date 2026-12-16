<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1790 — Check if One String Swap Can Make Strings Equal

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1790** | 🟢 Easy | Hash Table, String, Counting | [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1.java`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1.java) · [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2.java`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2.java) · [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3.java`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-one-string-swap-can-make-strings-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s1` and `s2` of equal length. A **string swap** is an operation where you choose two indices in a string (not necessarily different) and swap the characters at these indices.

Return `true` _if it is possible to make both strings equal by performing**at most one string swap** on **exactly one** of the strings. _Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s1 = "bank", s2 = "kanb"
    **Output:** true
    **Explanation:** For example, swap the first character with the last character of s2 to make "bank".
    

**Example 2:**
    
    
    **Input:** s1 = "attack", s2 = "defend"
    **Output:** false
    **Explanation:** It is impossible to make them equal with one string swap.
    

**Example 3:**
    
    
    **Input:** s1 = "kelb", s2 = "kelb"
    **Output:** true
    **Explanation:** The two strings are already equal, so no string swap operation is required.
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 100`
  * `s1.length == s2.length`
  * `s1` and `s2` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1.java`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1.java)

```java
import java.util.*;

public class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1 {

    public boolean areAlmostEqual(String s1, String s2) {
        if (s1.equals(s2)) {
            return true;
        }
        char[] s1FrequencyMap = new char[26];
        char[] s2FrequencyMap = new char[26];
        int numDiffs = 0;

        for (int i = 0; i < s1.length(); i++) {
            char s1Char = s1.charAt(i);
            char s2Char = s2.charAt(i);

            if (s1Char != s2Char) {
                numDiffs++;
                // numDiffs is more than 2, one string swap will not make two strings equal
                if (numDiffs > 2) return false;
            }

            // increment frequencies
            s1FrequencyMap[s1Char - 'a']++;
            s2FrequencyMap[s2Char - 'a']++;
        }

        // check if frequencies are equal
        return Arrays.equals(s1FrequencyMap, s2FrequencyMap);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2.java`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2.java)

```java
import java.util.*;

public class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2 {

    public boolean areAlmostEqual(String s1, String s2) {
        int firstIndexDiff = 0;
        int secondIndexDiff = 0;
        int numDiffs = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                numDiffs++;
                // numDiffs is more than 2, one string swap will not make two strings equal
                if (numDiffs > 2) return false;
                else if (numDiffs == 1) {
                    // store the index of first difference
                    firstIndexDiff = i;
                } else {
                    // store the index of second difference
                    secondIndexDiff = i;
                }
            }
        }
        // check if swap is possible
        return (
            s1.charAt(firstIndexDiff) == s2.charAt(secondIndexDiff) &&
            s1.charAt(secondIndexDiff) == s2.charAt(firstIndexDiff)
        );
    }
}
```

### 💡 Approach 3: Beats 100% | Solution for LeetCode#1790 — [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3.java`](./Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When comparing two strings, we need to determine if we can make them equal by swapping at most one pair of characters. If the strings are already identical, we can return true immediately. Otherwise, we need to check if exactly two characters can be swapped to make the strings equal.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize Variables:
	- Use variables i and j to store the indices of characters that differ between the two strings. Initialize them to -1.
	- Use a counter cnt to count the number of differing positions.
2. Iterate Through the Strings:
	- Traverse each character of the strings using a loop.
	- If characters at the current position differ, increment the counter cnt.
	- Store the index of the differing characters in i and j when cnt is 1 and 2 respectively.
3. Check Conditions:
	- If cnt is 0, the strings are already equal, so return true.
	- If cnt is 2, check if swapping the characters at positions i and j in one string makes it equal to the other string.
	- If both conditions are met, return true; otherwise, return false.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-one-string-swap-can-make-strings-equal/solutions/6376377/)_

```java
import java.util.*;

public class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3 {
    public boolean areAlmostEqual(String s1, String s2) {
        int i=-1, j=-1;
        int cnt=0;

        for(int k=0; k<s1.length(); k++){
            if(s1.charAt(k)!=s2.charAt(k)){
                cnt++;
                if(i==-1) i=k;
                else if(j==-1) j=k;
            }
        }

        if(cnt==0) return true;
        else if(cnt==2 && s1.charAt(i)==s2.charAt(j) && s1.charAt(j)==s2.charAt(i)){
            return true;
        }


        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1790_check_if_one_string_swap_can_make_strings_equal/java/Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach1Test.java)
- [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1790_check_if_one_string_swap_can_make_strings_equal/java/Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2Test.java)
- [`Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1790_check_if_one_string_swap_can_make_strings_equal/java/Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
