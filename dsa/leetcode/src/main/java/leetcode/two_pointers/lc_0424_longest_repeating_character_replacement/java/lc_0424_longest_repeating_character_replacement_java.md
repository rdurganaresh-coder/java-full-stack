<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #424 — Longest Repeating Character Replacement

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#424** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution0424_LongestRepeatingCharacterReplacement_Approach1.java`](./Solution0424_LongestRepeatingCharacterReplacement_Approach1.java) · [`Solution0424_LongestRepeatingCharacterReplacement_Approach2.java`](./Solution0424_LongestRepeatingCharacterReplacement_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-repeating-character-replacement/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `k`. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most `k` times.

Return _the length of the longest substring containing the same letter you can get after performing the above operations_.

**Example 1:**
    
    
    **Input:** s = "ABAB", k = 2
    **Output:** 4
    **Explanation:** Replace the two 'A's with two 'B's or vice versa.
    

**Example 2:**
    
    
    **Input:** s = "AABABBA", k = 1
    **Output:** 4
    **Explanation:** Replace the one 'A' in the middle with 'B' and form "AABBBBA".
    The substring "BBBB" has the longest repeating letters, which is 4.
    There may exists other ways to achieve this answer too.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only uppercase English letters.
  * `0 <= k <= s.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy & Highly Optimized Approach✅| Sliding Window & 2 Pointer | JAVA/C++/Python/JS | O(n) Time & O(1 — [`Solution0424_LongestRepeatingCharacterReplacement_Approach1.java`](./Solution0424_LongestRepeatingCharacterReplacement_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

The idea is to use a **sliding window** to find the longest substring that can be converted into the same character using at most `k` replacements.

For every window `[left, right]`, we keep track of the frequency of each character using a `freq[26]` array.

The most frequent character is the one we should keep, and all other characters can be replaced with it.

So, the number of replacements needed is:

`window length - maximum frequency`

If this value is greater than `k`, the current window is invalid, so we move `left` forward to shrink the window.

For example:

`"AABAB"`

Frequencies are:

`A -> 3`
`B -> 2`

Window length = `5`

Maximum frequency = `3`

Therefore:

`5 - 3 = 2`

We need `2` replacements to make the entire window `"AAAAA"`.

If `k >= 2`, this window is valid.

**🚀 Approach**

1. Create an integer array `freq[26]` to store the frequency of each uppercase character.

2. Use two pointers:
   - `left` → start of the sliding window.
   - `right` → end of the sliding window.

3. Move `right` through the string one character at a time.

4. For every character:
   - Increase its frequency.
   - Update `maxFreq`, which stores the highest frequency of any character in the current/previous windows.

5. Calculate the number of replacements required:

   `window length - maxFreq`

   where:

   `window length = right - left + 1`

6. If replacements are greater than `k`, the window is invalid.
   Remove the character at `left` from the frequency array and move `left` forward.

7. Update `maxLen` with the current valid window length.

8. Return `maxLen`.

The important formula is:

`(right - left + 1) - maxFreq`

If:

`(right - left + 1) - maxFreq <= k`

then the current window can be converted into a string containing only one character.

If:

`(right - left + 1) - maxFreq > k`

then we need more than `k` replacements, so we shrink the window.

**⏱️ Complexity**

- Time complexity:
  $$O(n)$$

  The `right` pointer moves from left to right once, and the `left` pointer also moves forward at most `n` times. Therefore, the overall time complexity is `O(n)`.

- Space complexity:
  $$O(1)$$

  We use a fixed-size array `freq[26]`. Since there are only 26 uppercase English letters, the space used is constant.

**🧠 Key Takeaway**

The main trick is:

`Window Length - Maximum Frequency = Replacements Needed`

Keep expanding the window while the replacements needed are at most `k`.

When replacements become greater than `k`, move `left` forward until the window becomes valid again.

This gives us the longest valid substring in `O(n)` time.

_Explanation source: [original post](https://leetcode.com/problems/longest-repeating-character-replacement/solutions/8497114/)_

```java
import java.util.*;

public class Solution0424_LongestRepeatingCharacterReplacement_Approach1 {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int maxLen = 0, maxFreq = 0, left = 0, right = 0;

        while(right < n){
            char ch = s.charAt(right);
            freq[ch - 'A']++;
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            if((right - left + 1) - maxFreq > k){
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen , (right - left + 1));
            right++;
        }

        return maxLen;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0424_LongestRepeatingCharacterReplacement_Approach2.java`](./Solution0424_LongestRepeatingCharacterReplacement_Approach2.java)

```java
import java.util.*;

public class Solution0424_LongestRepeatingCharacterReplacement_Approach2 {

    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];
        int ans = 0;
        int max = 0;
        int i = 0;
        for (int j = 0; j < s.length(); j++) {
            arr[s.charAt(j) - 'A']++;
            max = Math.max(max, arr[s.charAt(j) - 'A']);
            if (j - i + 1 - max > k) {
                arr[s.charAt(i) - 'A']--;
                i++;
            }
            ans = Math.max(ans, j - i + 1);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0424_LongestRepeatingCharacterReplacement_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0424_longest_repeating_character_replacement/java/Solution0424_LongestRepeatingCharacterReplacement_Approach1Test.java)
- [`Solution0424_LongestRepeatingCharacterReplacement_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0424_longest_repeating_character_replacement/java/Solution0424_LongestRepeatingCharacterReplacement_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
