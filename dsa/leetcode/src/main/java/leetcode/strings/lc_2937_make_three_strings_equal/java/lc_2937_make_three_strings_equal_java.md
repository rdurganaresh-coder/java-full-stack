<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2937 — Make Three Strings Equal

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2937** | 🟢 Easy | String | [`Solution2937_MakeThreeStringsEqual_Approach1.java`](./Solution2937_MakeThreeStringsEqual_Approach1.java) · [`Solution2937_MakeThreeStringsEqual_Approach2.java`](./Solution2937_MakeThreeStringsEqual_Approach2.java) | [Open Problem](https://leetcode.com/problems/make-three-strings-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three strings: `s1`, `s2`, and `s3`. In one operation you can choose one of these strings and delete its **rightmost** character. Note that you **cannot** completely empty a string.

Return the _minimum number of operations_ required to make the strings equal _._ If it is impossible to make them equal, return `-1`.

**Example 1:**

**Input:** s1 = "abc", s2 = "abb", s3 = "ab"

**Output:** 2

**Explanation:** Deleting the rightmost character from both `s1` and `s2` will result in three equal strings.

**Example 2:**

**Input:** s1 = "dac", s2 = "bac", s3 = "cac"

**Output:** -1

**Explanation:** Since the first letters of `s1` and `s2` differ, they cannot be made equal.

**Constraints:**

  * `1 <= s1.length, s2.length, s3.length <= 100`
  * `s1`, `s2` and `s3` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy | Beats 100% | Java — [`Solution2937_MakeThreeStringsEqual_Approach1.java`](./Solution2937_MakeThreeStringsEqual_Approach1.java)

#### 📝 Explanation

**Approach**

- Variables `len1` `len2` `len3` store the lengths of `s1` `s2` `s3`
- Variable `minLen` is set to the smallest of the three lengths to avoid out-of-bounds access during comparison
- Variable `i` starts at `0` and advances while the characters at position `i` are equal across all three strings
	- Loop continues as long as `i < minLen` and `s1.charAt(i) == s2.charAt(i)` and `s1.charAt(i) == s3.charAt(i)`
	- Each iteration confirms one more character of a shared prefix
- If `i == 0` after the loop, no common prefix exists and the result is `-1`
- Otherwise, calculate the minimum number of operations required
	- The common prefix length is stored in `i`
	- Each string must be reduced to this common prefix
	- The number of removed characters from all strings equals `len1 + len2 + len3 - (i * 3)`

**Complexity**

- Time complexity:
O(min(len1, len2, len3)) - We compare characters only up to the length of the shortest string

- Space complexity:
O(1) - Only a few integer variables are used regardless of input size

_Explanation source: [original post](https://leetcode.com/problems/make-three-strings-equal/solutions/8337550/)_

```java
import java.util.*;

public class Solution2937_MakeThreeStringsEqual_Approach1 {
    public int findMinimumOperations(String s1, String s2, String s3) {

        int len1 = s1.length();
        int len2 = s2.length();
        int len3 = s3.length();

        int minLen = len3;
        minLen = minLen > len2 ? len2 : minLen;
        minLen = minLen > len1 ? len1 : minLen;

        int i = 0;

        while (i < minLen && s1.charAt(i) == s2.charAt(i) && s1.charAt(i) == s3.charAt(i)) {
            i++;
        }

        if (i == 0) {
            return -1;
        }

        return len1 + len2 + len3 - (i * 3);
    }
}
```

### 💡 Approach 2: Mohan's Solution🔥/\/\ ||Longest Common Prefix Logic||100🔥 — [`Solution2937_MakeThreeStringsEqual_Approach2.java`](./Solution2937_MakeThreeStringsEqual_Approach2.java)

#### 📝 Explanation

**Intuition**

We want all three strings `s1`, `s2`, `s3` to become **exactly equal** by only removing characters from the **end** of each string.

This means:
👉 The only part that can remain is the **longest common prefix** among all three strings.

If the three strings share a common prefix of length `i`, then:
- We must remove everything after index `i - 1` in each string.

If **no common prefix exists**, i.e., `i == 0`, it is impossible → return `-1`.

---

**Approach**

1. Find the smallest length among the three strings (we can't compare beyond that).
2. Traverse character-by-character from index `0`:
   - Stop when the characters differ across any of the three strings.
3. If mismatch occurs at `i == 0`:
   - Return `-1` (no common prefix)
4. Otherwise:
   - Remove suffixes from all three strings:

5. Return the computed number of operations.

---

**Complexity**

- **Time complexity: O(n)**
  Compare characters until the shortest string length.

- **Space complexity: O(1)**
  Only counters used.

---

_Explanation source: [original post](https://leetcode.com/problems/make-three-strings-equal/solutions/7406783/)_

```java
import java.util.*;

public class Solution2937_MakeThreeStringsEqual_Approach2 {
    public int findMinimumOperations(String s1, String s2, String s3) {
        int i=0;
        int n=Math.min(s1.length(),Math.min(s2.length(),s3.length()));
        int ans=-1;
        for(i=0;i<n;i++){
            if(s1.charAt(i)==s2.charAt(i)&&s2.charAt(i)==s3.charAt(i)){
                continue;
            }
            break;
        }
        if(i==0){
            return -1;
        }
        ans=0;
        ans+=s1.length()-i;
        ans+=s2.length()-i;
        ans+=s3.length()-i;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2937_MakeThreeStringsEqual_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2937_make_three_strings_equal/java/Solution2937_MakeThreeStringsEqual_Approach1Test.java)
- [`Solution2937_MakeThreeStringsEqual_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2937_make_three_strings_equal/java/Solution2937_MakeThreeStringsEqual_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
