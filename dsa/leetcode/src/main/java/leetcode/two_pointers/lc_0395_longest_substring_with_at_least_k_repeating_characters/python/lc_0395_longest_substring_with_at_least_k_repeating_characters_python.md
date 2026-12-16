[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #395 — Longest Substring with At Least K Repeating Characters (Python)

## 📖 Problem Statement

Given a string `s` and an integer `k`, return _the length of the longest substring of_ `s` _such that the frequency of each character in this substring is greater than or equal to_ `k`.

if no such substring exists, return 0.

**Example 1:**
    
    
    **Input:** s = "aaabb", k = 3
    **Output:** 3
    **Explanation:** The longest substring is "aaa", as 'a' is repeated 3 times.
    

**Example 2:**
    
    
    **Input:** s = "ababbc", k = 2
    **Output:** 5
    **Explanation:** The longest substring is "ababb", as 'a' is repeated 2 times and 'b' is repeated 3 times.
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of only lowercase English letters.
  * `1 <= k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_test.py`](../../../../../../test/python/two_pointers/lc_0395_longest_substring_with_at_least_k_repeating_characters/Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_test.py)

### 🐍 Python 1: 🔥The Smartest Sliding Window Trick Most People Miss |🧠O(N) Sliding Window Solution — [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters.py`](./Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters.py)

#### 📝 Explanation

**🔥 Intuition**

A valid substring must satisfy:

* Every character present in the substring appears **at least `k` times**.
* The number of distinct characters can vary.

The main challenge is that directly checking frequency constraints for every substring is expensive.

💡 Key Observation:

Any valid substring must have some fixed number of distinct characters.

Since the string contains only lowercase English letters, the number of unique characters can only range from:

So instead of searching for the answer directly, we iterate over:

and find the longest substring having:

* Exactly `maxUnique` distinct characters.
* Every distinct character appears at least `k` times.

This transforms the problem into a Sliding Window problem.

**Why Naive Sliding Window Fails**

Your first instinct might be: use a sliding window, track frequencies, shrink when the condition breaks. But there's a fundamental flaw — **you have no clean shrink trigger**.

In classic sliding window problems (e.g. "longest substring with at most 2 distinct chars"), you shrink when one condition is violated. Here, shrinking from the left might fix one character's count but ruin another's. There's no single moment where you *know* it's time to shrink.

> You need an extra constraint to make the window behave predictably.
**Why "Exactly maxUnique" Covers All Cases**

You might worry: what if the optimal answer has 3 distinct characters — do we still find it?

Yes. When `maxUnique = 3`, the sliding window finds the longest window with exactly 3 distinct characters where all appear ≥ k times. That is precisely the window we're looking for. Since we try every value of `maxUnique` from 1 to 26, **no valid window is ever missed**.

---

**🚀 Approach**

For every possible number of unique characters:

use a sliding window.
Maintain:

**`unique`**

Number of distinct characters currently inside the window.
**`cnt`**

Number of characters whose frequency is at least `k`.

**`freq[26]`**

Frequency array for the current window.

---

**Expanding Window**

When adding a character:

The second condition means this character has now reached frequency `k`.

---

**Shrinking Window**

If:

shrink from the left.

While removing:

The second condition means this character is no longer appearing at least `k` times.

---

**Valid Window**

A window is valid when:

meaning every unique character appears at least `k` times.
Since we're currently solving for exactly:

distinct characters:

gives a valid answer candidate.

---

**🔍 Dry Run**

**Input**

---

**maxUnique = 1**

Valid windows:

Best:

---

**maxUnique = 2**

Valid windows:

Best:

---

**maxUnique = 3**

Valid window:

Length:

Answer becomes:

---

**⭐ Learned something new? Don't forget to upvote!**

---

**⏱️ Complexity**

**Time Complexity**

26 is constant.

Therefore:

---

**Space Complexity**

Frequency array.

---

**💻 Code**

**🧠 Key Takeaways**

* Iterate over every possible number of unique characters.
* Sliding window maintains at most `maxUnique` distinct characters.
* `unique` tracks distinct characters in the window.
* `cnt` tracks characters whose frequency is at least `k`.
* A valid window satisfies:

meaning every character appears at least `k` times.

* Converting a frequency-based condition into a fixed-unique-character sliding window makes the problem manageable in linear time.

**📌 Visual Summary**

✅ Hashing + Sliding Window
✅ O(N) Time
✅ Interview Favorite Technique

---

**⭐ Learned something new? Don't forget to upvote!**

---

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/solutions/8306032/)_

```python
class Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters:
    def longestSubstring(self, s: str, k: int) -> int:

        longest_len = 0
        n = len(s)

        for target_unique_chars in range(1, 27):

            char_freq = [0] * 26

            unique_chars = 0
            chars_meeting_k_freq = 0

            left = 0
            right = 0

            while right < n:

                curr_idx = ord(s[right]) - ord('a')

                if char_freq[curr_idx] == 0:
                    unique_chars += 1

                if char_freq[curr_idx] == k - 1:
                    chars_meeting_k_freq += 1

                char_freq[curr_idx] += 1

                while unique_chars > target_unique_chars:

                    left_idx = ord(s[left]) - ord('a')

                    if char_freq[left_idx] == 1:
                        unique_chars -= 1

                    if char_freq[left_idx] == k:
                        chars_meeting_k_freq -= 1

                    char_freq[left_idx] -= 1
                    left += 1

                if (unique_chars == target_unique_chars and
                    chars_meeting_k_freq == unique_chars):

                    longest_len = max(longest_len, right - left + 1)

                right += 1

        return longest_len
```
