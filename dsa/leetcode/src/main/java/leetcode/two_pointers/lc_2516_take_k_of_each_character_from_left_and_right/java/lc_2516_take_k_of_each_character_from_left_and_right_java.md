<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2516 — Take K of Each Character From Left and Right

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2516** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1.java`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1.java) · [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2.java`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2.java) · [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3.java`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3.java) | [Open Problem](https://leetcode.com/problems/take-k-of-each-character-from-left-and-right/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of the characters `'a'`, `'b'`, and `'c'` and a non-negative integer `k`. Each minute, you may take either the **leftmost** character of `s`, or the **rightmost** character of `s`.

Return _the**minimum** number of minutes needed for you to take **at least** _`k` _of each character, or return_`-1` _if it is not possible to take_`k` _of each character._

**Example 1:**
    
    
    **Input:** s = "aabaaaacaabc", k = 2
    **Output:** 8
    **Explanation:** 
    Take three characters from the left of s. You now have two 'a' characters, and one 'b' character.
    Take five characters from the right of s. You now have four 'a' characters, two 'b' characters, and two 'c' characters.
    A total of 3 + 5 = 8 minutes is needed.
    It can be proven that 8 is the minimum number of minutes needed.
    

**Example 2:**
    
    
    **Input:** s = "a", k = 1
    **Output:** -1
    **Explanation:** It is not possible to take one 'b' or 'c' so return -1.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only the letters `'a'`, `'b'`, and `'c'`.
  * `0 <= k <= s.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1.java`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1.java)

```java
import java.util.*;

public class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1 {

    int minMinutes = Integer.MAX_VALUE;

    public int takeCharacters(String s, int k) {
        if (k == 0) return 0;
        int[] count = new int[3];
        solve(s, k, 0, s.length() - 1, count, 0);
        return minMinutes == Integer.MAX_VALUE ? -1 : minMinutes;
    }

    private void solve(
        String s,
        int k,
        int left,
        int right,
        int[] count,
        int minutes
    ) {
        // Base case: check if we have k of each character
        if (count[0] >= k && count[1] >= k && count[2] >= k) {
            minMinutes = Math.min(minMinutes, minutes);
            return;
        }

        // If we can't take more characters
        if (left > right) return;

        // Take from left
        int[] leftCount = count.clone();
        leftCount[s.charAt(left) - 'a']++;
        solve(s, k, left + 1, right, leftCount, minutes + 1);

        // Take from right
        int[] rightCount = count.clone();
        rightCount[s.charAt(right) - 'a']++;
        solve(s, k, left, right - 1, rightCount, minutes + 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2.java`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2.java)

```java
import java.util.*;

public class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2 {

    public int takeCharacters(String s, int k) {
        int[] count = new int[3];
        int n = s.length();

        // Count total occurrences
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        // Check if we have enough characters
        for (int i = 0; i < 3; i++) {
            if (count[i] < k) return -1;
        }

        int[] window = new int[3];
        int left = 0, maxWindow = 0;

        // Find the longest window that leaves k of each character outside
        for (int right = 0; right < n; right++) {
            window[s.charAt(right) - 'a']++;

            // Shrink window if we take too many characters
            while (
                left <= right &&
                (count[0] - window[0] < k ||
                    count[1] - window[1] < k ||
                    count[2] - window[2] < k)
            ) {
                window[s.charAt(left) - 'a']--;
                left++;
            }

            maxWindow = Math.max(maxWindow, right - left + 1);
        }

        return n - maxWindow;
    }
}
```

### 💡 Approach 3: ✅Sliding Window Maximum  O(N), [C++ , Java, Python3] — [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3.java`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to take characters from the left side or right side of the string such that we collect at least k occurrences of 'a', 'b', and 'c'.

Instead of thinking about what to take, we can think about:

What is the largest middle part of the string we can leave untouched?

If we keep a large middle substring, then the number of characters removed from the left and right becomes minimum.

So our goal becomes:

- Find the largest valid middle window
- After removing this window, the remaining characters must still contain at least:

    - k 'a'
    - k 'b'
    - k 'c'
Why find the maximum window?

Because:

Larger middle window ⇒ fewer characters removed from ends ⇒ minimum minutes.

**Approach**

We use the Sliding Window technique.

Steps
1. Count total frequency of 'a', 'b', and 'c'.
2. If any character appears less than k times, return -1.
3. Use two pointers (left and right) to create a window.
4. Expand the window by moving right.
5. While the remaining string has fewer than k of any character:
    -  Shrink the window from the left.
6. Keep track of the maximum valid window size.
7. Final answer:

**Diagram**

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/take-k-of-each-character-from-left-and-right/solutions/2947988/)_

```java
import java.util.*;

public class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3 {
    public int takeCharacters(String s, int k) {

        // If no characters are required
        if (k == 0) {
            return 0;
        }

        int n = s.length();

        // Frequency of a, b, c
        int[] freq = new int[3];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Not enough characters available
        if (freq[0] < k || freq[1] < k || freq[2] < k) {
            return -1;
        }

        int left = 0;
        int maxWindowSize = 0;

        /*
            Find the largest middle window we can keep
            such that outside the window there are still
            at least k of each character.
        */

        for (int right = 0; right < n; right++) {

            freq[s.charAt(right) - 'a']--;

            while (freq[s.charAt(right) - 'a'] < k) {
                freq[s.charAt(left) - 'a']++;
                left++;
            }

            maxWindowSize = Math.max(maxWindowSize, right - left + 1);
        }

        return n - maxWindowSize;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2516_take_k_of_each_character_from_left_and_right/java/Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1Test.java)
- [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2516_take_k_of_each_character_from_left_and_right/java/Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2Test.java)
- [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2516_take_k_of_each_character_from_left_and_right/java/Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
