<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #76 — Minimum Window Substring

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#76** | 🔴 Hard | Hash Table, String, Sliding Window | [`Solution0076_MinimumWindowSubstring.java`](./Solution0076_MinimumWindowSubstring.java) | [Open Problem](https://leetcode.com/problems/minimum-window-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `t` of lengths `m` and `n` respectively, return _the**minimum window**_ **_substring_** _of_`s` _such that every character in_`t` _(**including duplicates**) is included in the window_. If there is no such substring, return _the empty string_`""`.

The testcases will be generated such that the answer is **unique**.

**Example 1:**
    
    
    **Input:** s = "ADOBECODEBANC", t = "ABC"
    **Output:** "BANC"
    **Explanation:** The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.
    

**Example 2:**
    
    
    **Input:** s = "a", t = "a"
    **Output:** "a"
    **Explanation:** The entire string s is the minimum window.
    

**Example 3:**
    
    
    **Input:** s = "a", t = "aa"
    **Output:** ""
    **Explanation:** Both 'a's from t must be included in the window.
    Since the largest window of s only has one 'a', return empty string.
    

**Constraints:**

  * `m == s.length`
  * `n == t.length`
  * `1 <= m, n <= 10^5`
  * `s` and `t` consist of uppercase and lowercase English letters.



**Follow up:** Could you find an algorithm that runs in `O(m + n)` time?

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0076_MinimumWindowSubstring.java`](./Solution0076_MinimumWindowSubstring.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Use a sliding window to find the smallest range that contains all characters in string t.

---

**Solution Video**

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

Thank you for your support!

---

**Approach**

1. **Problem Description**: The task is to find the smallest substring in `s` that contains all characters of string `T`.

2. **Approach**:
   - **Using HashMap**: A HashMap is used to keep track of the frequency of each character, allowing efficient management of character counts.
   - **Target Character Management**: Track the frequency of characters in `T` and calculate the minimum window size when all target characters are included in the window.
   - **Window Minimization**: Expand the window to include more characters and contract it to find the smallest valid window.

3. **Algorithm Details**:
   - **Remaining Target Characters**: Track the remaining count of characters from `T`. When all are zero, calculate the window size.
   - **Expanding and Contracting the Window**: Expand the window by adding characters and contract it by removing unnecessary characters.
   - **Updating Minimum Window**: Compute and update the smallest window size as needed.

If no valid window is found, return an empty string; otherwise, return the smallest valid window.

---

**Complexity**

- Time complexity: `O(S + T)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(S + T)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Edge Case Handling**

- If the length of `s` is smaller than the length of `t`, it\'s impossible for `s` to contain `t`. Therefore, return an empty string.

---

**Step 2: Initialize Data Structures**

- Create a `char_count` dictionary using `defaultdict(int)` to store the frequency of each character in `t`. Initialize all counts to `0` by default.
- Loop through each character in `t` and increment its count in `char_count`.

---

**Step 3: Initialize Variables**

- `target_chars_remaining` tracks how many characters from `t` are still needed in the current window. Initially, it\'s set to the length of `t`.
- `min_window` holds the start and end indices of the smallest window found. Initialize with `(0, float("inf"))`, indicating no valid window found yet.
- `start_index` is the beginning of the current window in `s`.

---

**Step 4: Expand Window**

- Iterate through `s` using `end_index` as the index and `ch` as the character.
- If `ch` is a required character (its count in `char_count` is positive), decrement `target_chars_remaining` because one more required character is included.
- Decrease the count of `ch` in `char_count` because it\'s now part of the window.

---

**Step 5: Contract Window**

- When `target_chars_remaining` is `0`, it means the current window contains all required characters.
- Start contracting the window from the left by moving `start_index` to the right:
  - Get the character at `start_index`.
  - If its count in `char_count` is `0`, exit the loop because it means this character is needed for a valid window.
  - Otherwise, increment its count and move `start_index` to the right to shrink the window.

---

**Step 6: Update Minimum Window**

- After contracting the window, check if the current window is smaller than the previously found minimum window.
- If so, update `min_window` to the new start and end indices.

---

**Step 7: Adjust for Validity**

- After finding a valid window and updating `min_window`, adjust the character count for the character being removed from the window (`s[start_index]`).
- Increment `target_chars_remaining` since a required character is no longer in the window.
- Move `start_index` to the right to continue searching for smaller windows.

---

**Step 8: Return Result**

- After iterating through `s`, check if a valid window was found.
- If `min_window[1]` is still `float("inf")`, no valid window was found, so return an empty string.
- Otherwise, return the smallest window substring from `s` using the indices stored in `min_window`.

---

**\u2B50\uFE0F Subscribe URL**

**\u2B50\uFE0F Twitter**

https://twitter.com/CodingNinjaAZ

**\u2B50\uFE0F Similar Question**

**239 - Sliding Window Maximum**

_Explanation source: [original post](https://leetcode.com/problems/minimum-window-substring/solutions/5756564/)_

```java
import java.util.*;

public class Solution0076_MinimumWindowSubstring {

    //sliding window
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char x : t.toCharArray()) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        int matched = 0;
        int start = 0;
        int minLen = s.length() + 1;
        int subStr = 0;
        for (int endWindow = 0; endWindow < s.length(); endWindow++) {
            char right = s.charAt(endWindow);
            if (map.containsKey(right)) {
                map.put(right, map.get(right) - 1);
                if (map.get(right) == 0) matched++;
            }

            while (matched == map.size()) {
                if (minLen > endWindow - start + 1) {
                    minLen = endWindow - start + 1;
                    subStr = start;
                }
                char deleted = s.charAt(start++);
                if (map.containsKey(deleted)) {
                    if (map.get(deleted) == 0) matched--;
                    map.put(deleted, map.get(deleted) + 1);
                }
            }
        }
        return minLen > s.length() ? "" : s.substring(subStr, subStr + minLen);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0076_MinimumWindowSubstringTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0076_minimum_window_substring/java/Solution0076_MinimumWindowSubstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
