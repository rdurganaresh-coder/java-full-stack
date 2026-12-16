<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1576 — Replace All ?'s to Avoid Consecutive Repeating Characters

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1576** | 🟢 Easy | String | [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1.java`](./Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1.java) · [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2.java`](./Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2.java) | [Open Problem](https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` containing only lowercase English letters and the `'?'` character, convert **all** the `'?'` characters into lowercase letters such that the final string does not contain any **consecutive repeating** characters. You **cannot** modify the non `'?'` characters.

It is **guaranteed** that there are no consecutive repeating characters in the given string **except** for `'?'`.

Return _the final string after all the conversions (possibly zero) have been made_. If there is more than one solution, return **any of them**. It can be shown that an answer is always possible with the given constraints.

**Example 1:**
    
    
    **Input:** s = "?zs"
    **Output:** "azs"
    **Explanation:** There are 25 solutions for this problem. From "azs" to "yzs", all are valid. Only "z" is an invalid modification as the string will consist of consecutive repeating characters in "zzs".
    

**Example 2:**
    
    
    **Input:** s = "ubv?w"
    **Output:** "ubvaw"
    **Explanation:** There are 24 solutions for this problem. Only "v" and "w" are invalid modifications as the strings will consist of consecutive repeating characters in "ubvvw" and "ubvww".
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consist of lowercase English letters and `'?'`.

---

## ☕ Java Solutions

### 💡 Approach 1: 💻✅BEATS 100%⌛⚡[C++/Java/Py3/JS]🍨| EASY n CLEAN EXPLANATION⭕💌 — [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1.java`](./Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem requires replacing each `'?'` in the given string with a lowercase English letter such that no two adjacent characters are the same. Since there are only 26 possible letters, we can greedily replace `'?'` with the smallest possible letter that does not match its adjacent characters.

**Approach**

1. Traverse the string character by character.
2. If a character is `'?'`, determine the possible letters that do not match its left and right adjacent characters.
3. Select the smallest valid letter (`'a'`, `'b'`, or `'c'` should be enough).
4. Replace `'?'` with this letter and continue.
5. Return the modified string.

**Steps**

- Iterate through the string.
- If `s[i]` is `'?'`:
  - Find `s[i-1]` (left character) if it exists.
  - Find `s[i+1]` (right character) if it exists.
  - Choose a replacement character (`'a'`, `'b'`, or `'c'`) that is not the same as `left` or `right`.
  - Assign this character to `s[i]`.
- Continue until all `'?'` are replaced.

**Complexity**

- **Time Complexity**: `O(n)`, as we traverse the string once.
- **Space Complexity**: `O(1)`, as we modify the string in place.

_Explanation source: [original post](https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/solutions/6557994/)_

```java
import java.util.*;

public class Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1 {
    public String modifyString(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] == '?') {
                char left = (i > 0) ? arr[i - 1] : ' ';
                char right = (i + 1 < n) ? arr[i + 1] : ' ';

                if (left != 'a' && right != 'a') arr[i] = 'a';
                else if (left != 'b' && right != 'b') arr[i] = 'b';
                else arr[i] = 'c';
            }
        }
        return new String(arr);
    }
}
```

### 💡 Approach 2: Easy code for solve this problem — [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2.java`](./Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/solutions/7572746/)_

```java
import java.util.*;

public class Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2 {
    public String modifyString(String s) {
        char arr[]=s.toCharArray();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            char ch1=arr[i];
            if(ch1=='?'){
                for(char ch='a';ch<='z';ch++){
                  char prev=(i>0)?arr[i-1]:0;
                  char next=(i<arr.length-1)?arr[i+1]:0;
                    if(ch!=prev && ch!=next){
                        arr[i]=ch;
                        break;
                    }
               }
            }
        }
        return new String(arr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1576_replace_all_s_to_avoid_consecutive_repeating_characters/java/Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach1Test.java)
- [`Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1576_replace_all_s_to_avoid_consecutive_repeating_characters/java/Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
