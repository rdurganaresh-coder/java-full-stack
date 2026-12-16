[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2516 — Take K of Each Character From Left and Right (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2516_take_k_of_each_character_from_left_and_right/Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1_test.py) · [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2516_take_k_of_each_character_from_left_and_right/Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2_test.py) · [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2516_take_k_of_each_character_from_left_and_right/Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1.py`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1.py)

```python
class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach1:
    def __init__(self):
        self.min_minutes = float("inf")

    def takeCharacters(self, s: str, k: int) -> int:
        if k == 0:
            return 0
        count = [0, 0, 0]
        self._solve(s, k, 0, len(s) - 1, count, 0)
        return -1 if self.min_minutes == float("inf") else self.min_minutes

    def _solve(self, s, k, left, right, count, minutes):
        # Base case: check if we have k of each character
        if count[0] >= k and count[1] >= k and count[2] >= k:
            self.min_minutes = min(self.min_minutes, minutes)
            return
        # If we can't take more characters
        if left > right:
            return

        # Take from left
        left_count = count.copy()
        left_count[ord(s[left]) - ord("a")] += 1
        self._solve(s, k, left + 1, right, left_count, minutes + 1)

        # Take from right
        right_count = count.copy()
        right_count[ord(s[right]) - ord("a")] += 1
        self._solve(s, k, left, right - 1, right_count, minutes + 1)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2.py`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2.py)

```python
class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach2:
    def takeCharacters(self, s: str, k: int) -> int:
        count = [0] * 3
        n = len(s)

        # Count total occurrences
        for c in s:
            count[ord(c) - ord("a")] += 1

        # Check if we have enough characters
        for i in range(3):
            if count[i] < k:
                return -1

        window = [0] * 3
        left, max_window = 0, 0

        # Find the longest window that leaves k of each character outside
        for right in range(n):
            window[ord(s[right]) - ord("a")] += 1

            # Shrink window if we take too many characters
            while left <= right and (
                count[0] - window[0] < k
                or count[1] - window[1] < k
                or count[2] - window[2] < k
            ):
                window[ord(s[left]) - ord("a")] -= 1
                left += 1

            max_window = max(max_window, right - left + 1)

        return n - max_window
```

### 🐍 Python 3: ✅Sliding Window Maximum  O(N), [C++ , Java, Python3] — [`Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3.py`](./Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3.py)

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

```python
class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3:
    def takeCharacters(self, s: str, k: int) -> int:

        # If no characters are required
        if k == 0:
            return 0

        n = len(s)

        # Frequency of a, b, c
        freq = [0] * 3

        for ch in s:
            freq[ord(ch) - ord('a')] += 1

        # Not enough characters available
        if freq[0] < k or freq[1] < k or freq[2] < k:
            return -1

        left = 0
        max_window_size = 0

        """
        Find the largest valid middle window
        """

        for right in range(n):

            freq[ord(s[right]) - ord('a')] -= 1

            while freq[ord(s[right]) - ord('a')] < k:
                freq[ord(s[left]) - ord('a')] += 1
                left += 1

            max_window_size = max(
                max_window_size,
                right - left + 1
            )

        return n - max_window_size
```
