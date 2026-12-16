<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1540 — Can Convert String in K Moves

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1540** | 🟡 Medium | Hash Table, String | [`Solution1540_CanConvertStringInKMoves_Approach1.java`](./Solution1540_CanConvertStringInKMoves_Approach1.java) · [`Solution1540_CanConvertStringInKMoves_Approach2.java`](./Solution1540_CanConvertStringInKMoves_Approach2.java) | [Open Problem](https://leetcode.com/problems/can-convert-string-in-k-moves/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `t`, your goal is to convert `s` into `t` in `k`**** moves or less.

During the `i^th` (`1 <= i <= k`) move you can:

  * Choose any index `j` (1-indexed) from `s`, such that `1 <= j <= s.length` and `j` has not been chosen in any previous move, and shift the character at that index `i` times.
  * Do nothing.



Shifting a character means replacing it by the next letter in the alphabet (wrapping around so that `'z'` becomes `'a'`). Shifting a character by `i` means applying the shift operations `i` times.

Remember that any index `j` can be picked at most once.

Return `true` if it's possible to convert `s` into `t` in no more than `k` moves, otherwise return `false`.

**Example 1:**
    
    
    **Input:** s = "input", t = "ouput", k = 9
    **Output:** true
    **Explanation:** In the 6th move, we shift 'i' 6 times to get 'o'. And in the 7th move we shift 'n' to get 'u'.
    

**Example 2:**
    
    
    **Input:** s = "abc", t = "bcd", k = 10
    **Output:** false
    **Explanation:** We need to shift each character in s one time to convert it into t. We can shift 'a' to 'b' during the 1st move. However, there is no way to shift the other characters in the remaining moves to obtain t from s.
    

**Example 3:**
    
    
    **Input:** s = "aab", t = "bbb", k = 27
    **Output:** true
    **Explanation:** In the 1st move, we shift the first 'a' 1 time to get 'b'. In the 27th move, we shift the second 'a' 27 times to get 'b'.
    

**Constraints:**

  * `1 <= s.length, t.length <= 10^5`
  * `0 <= k <= 10^9`
  * `s`, `t` contain only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Clean Solution using ArrayCount — [`Solution1540_CanConvertStringInKMoves_Approach1.java`](./Solution1540_CanConvertStringInKMoves_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Here we simply calculate the shift required for each character of s and and store it in an array of size 26. Then check if those many shift are possible or not within the given value of k.

character[i] = x implies that there are x characters in string s that need a shift of i to match the charcters in string t.
Now it is given in the question that each shift can be used only once.
So if two charcters need a shift of 1, only one of them will be allowed.
The next charcter will get a shift of 1 + 26 which makes the efective shift to be 1.
Eg: lets say s = "aa" and t = "cc"
Then character[2] = 2
So two characters need a net shift of 2. So the possible shifts are 2, 28, 54, .....
Since we need only two, so 2 and 28 are enough. Therefore our value of k should be atleast 28 .If not then return false immediately.
**Approach**

<!-- Describe your approach to solving the problem. -->
First, it checks if the length of two strings are not equal, it returns false
It calculates the number of shift required for each character to convert the first string to the second one.
Then it iterates over the number of shift required and for each shift, it checks if the number of shift * 26 + the current shift greater than k, if so it returns false.
If all the indexes can be shifted in k moves or less, it returns true.
**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/can-convert-string-in-k-moves/solutions/8598489/)_

```java
import java.util.*;

public class Solution1540_CanConvertStringInKMoves_Approach1 {
    public boolean canConvertString(String s, String t, int k) {
        // Edge case: if the length of the two strings are not equal, return false
        if (s.length() != t.length()) return false;
        int n = s.length();
        int[] diff = new int[n];
        for (int i = 0; i < n; i++) {
            diff[i] = (t.charAt(i) - s.charAt(i) + 26) % 26;
        }
        int[] count = new int[26];
        for (int i = 0; i < n; i++) {
            if (diff[i] == 0) continue;
            if (count[diff[i]] * 26 + diff[i] > k) return false;
            count[diff[i]]++;
        }
        return true;
    }
}
```

### 💡 Approach 2: Solution using java — [`Solution1540_CanConvertStringInKMoves_Approach2.java`](./Solution1540_CanConvertStringInKMoves_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/can-convert-string-in-k-moves/solutions/7332296/)_

```java
import java.util.*;

public class Solution1540_CanConvertStringInKMoves_Approach2 {
    public boolean canConvertString(String s, String t, int k) {
        if (s.length() != t.length()) {
            return false;
        }
        int nextDiff [] = new int[26];
        for (int i=0; i<s.length(); i++) {
            if (s.charAt(i) != t.charAt(i)) {
                int diff = (t.charAt(i) - s.charAt(i) + 26) % 26;
                if (diff == 0) {
                    continue;
                }
                int move = diff + 26 * nextDiff[diff];
                if (move > k) {
                    return false;
                }
                nextDiff[diff]++;
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1540_CanConvertStringInKMoves_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1540_can_convert_string_in_k_moves/java/Solution1540_CanConvertStringInKMoves_Approach1Test.java)
- [`Solution1540_CanConvertStringInKMoves_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1540_can_convert_string_in_k_moves/java/Solution1540_CanConvertStringInKMoves_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
