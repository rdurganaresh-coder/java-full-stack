[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #567 — Permutation in String (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0567_PermutationInString_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0567_permutation_in_string/Solution0567_PermutationInString_Approach1_test.py) · [`Solution0567_PermutationInString_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0567_permutation_in_string/Solution0567_PermutationInString_Approach2_test.py) · [`Solution0567_PermutationInString_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0567_permutation_in_string/Solution0567_PermutationInString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0567_PermutationInString_Approach1.py`](./Solution0567_PermutationInString_Approach1.py)

```python
class Solution0567_PermutationInString_Approach1:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        s2_len, s1_len = len(s2), len(s1)

        if s1_len > s2_len:
            return False

        s1_char_freq_arr = [0] * 26
        s2_window_char_freq_arr = [0] * 26

        for index in range(s1_len):
            s1_char_freq_arr[ord(s1[index]) - ord('a')] += 1
            s2_window_char_freq_arr[ord(s2[index]) - ord('a')] += 1

        if s1_char_freq_arr == s2_window_char_freq_arr:
            return True

        for index in range(s2_len - s1_len):
            s2_window_char_freq_arr[ord(s2[index]) - ord('a')] -= 1
            s2_window_char_freq_arr[ord(s2[index + s1_len]) - ord('a')] += 1

            if s1_char_freq_arr == s2_window_char_freq_arr:
                return True

        return False
```

### 🐍 Python 2: 【Video】Sliding Window + HashMap Solution — [`Solution0567_PermutationInString_Approach2.py`](./Solution0567_PermutationInString_Approach2.py)

#### 📝 Explanation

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

```python
class Solution0567_PermutationInString_Approach2:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        if len(s1) > len(s2):
            return False

        s1_count = {}
        s2_count = {}

        for i in range(len(s1)):
            s1_count[s1[i]] = 1 + s1_count.get(s1[i], 0)
            s2_count[s2[i]] = 1 + s2_count.get(s2[i], 0)

        if s1_count == s2_count:
            return True

        left = 0
        for right in range(len(s1), len(s2)):
            s2_count[s2[right]] = 1 + s2_count.get(s2[right], 0)
            s2_count[s2[left]] -= 1

            if s2_count[s2[left]] == 0:
                del s2_count[s2[left]]

            left += 1

            if s1_count == s2_count:
                return True

        return False
```

### 🐍 Python 3: NeetCode Python — [`Solution0567_PermutationInString_Approach3.py`](./Solution0567_PermutationInString_Approach3.py)

```python
class Solution0567_PermutationInString_Approach3:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        if len(s1) > len(s2):
            return False

        s1Count, s2Count = [0] * 26, [0] * 26
        for i in range(len(s1)):
            s1Count[ord(s1[i]) - ord("a")] += 1
            s2Count[ord(s2[i]) - ord("a")] += 1

        matches = 0
        for i in range(26):
            matches += 1 if s1Count[i] == s2Count[i] else 0

        l = 0
        for r in range(len(s1), len(s2)):
            if matches == 26:
                return True

            index = ord(s2[r]) - ord("a")
            s2Count[index] += 1
            if s1Count[index] == s2Count[index]:
                matches += 1
            elif s1Count[index] + 1 == s2Count[index]:
                matches -= 1

            index = ord(s2[l]) - ord("a")
            s2Count[index] -= 1
            if s1Count[index] == s2Count[index]:
                matches += 1
            elif s1Count[index] - 1 == s2Count[index]:
                matches -= 1
            l += 1
        return matches == 26
```
