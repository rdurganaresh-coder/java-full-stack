[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3306 — Count of Substrings Containing Every Vowel and K Consonants II (Python)

## 📖 Problem Statement

You are given a string `word` and a **non-negative** integer `k`.

Return the total number of substrings of `word` that contain every vowel (`'a'`, `'e'`, `'i'`, `'o'`, and `'u'`) **at least** once and **exactly** `k` consonants.

**Example 1:**

**Input:** word = "aeioqq", k = 1

**Output:** 0

**Explanation:**

There is no substring with every vowel.

**Example 2:**

**Input:** word = "aeiou", k = 0

**Output:** 1

**Explanation:**

The only substring with every vowel and zero consonants is `word[0..4]`, which is `"aeiou"`.

**Example 3:**

**Input:** word = "ieaouqqieaouqq", k = 1

**Output:** 3

**Explanation:**

The substrings with every vowel and one consonant are:

  * `word[0..5]`, which is `"ieaouq"`.
  * `word[6..11]`, which is `"qieaou"`.
  * `word[7..12]`, which is `"ieaouq"`.



**Constraints:**

  * `5 <= word.length <= 2 * 10^5`
  * `word` consists only of lowercase English letters.
  * `0 <= k <= word.length - 5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3306_count_of_substrings_containing_every_vowel_and_k_consonants_ii/Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1_test.py) · [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3306_count_of_substrings_containing_every_vowel_and_k_consonants_ii/Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2_test.py) · [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3306_count_of_substrings_containing_every_vowel_and_k_consonants_ii/Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1.py`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1.py)

```python
class Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1:
    def _isVowel(self, c: str) -> bool:
        return c == "a" or c == "e" or c == "i" or c == "o" or c == "u"

    def countOfSubstrings(self, word: str, k: int) -> int:
        num_valid_substrings = 0
        start = end = 0
        vowel_count = {}  # Dictionary to keep counts of vowels
        consonant_count = 0  # Count of consonants
        next_consonant = [0] * len(
            word
        )  # Array to compute index of next consonant for all indices
        next_consonant_index = len(word)

        for i in range(len(word) - 1, -1, -1):
            next_consonant[i] = next_consonant_index
            if not self._isVowel(word[i]):
                next_consonant_index = i

        while end < len(word):
            new_letter = word[end]
            if self._isVowel(new_letter):
                vowel_count[new_letter] = vowel_count.get(new_letter, 0) + 1
            else:
                consonant_count += 1

            while (
                consonant_count > k
            ):  # Shrink window if too many consonants are present
                start_letter = word[start]
                if self._isVowel(start_letter):
                    vowel_count[start_letter] -= 1
                    if vowel_count[start_letter] == 0:
                        del vowel_count[start_letter]
                else:
                    consonant_count -= 1
                start += 1

            while (
                start < len(word)
                and len(vowel_count) == 5
                and consonant_count == k
            ):  # Try to shrink if window is valid
                num_valid_substrings += next_consonant[end] - end
                start_letter = word[start]
                if self._isVowel(start_letter):
                    vowel_count[start_letter] -= 1
                    if vowel_count[start_letter] == 0:
                        del vowel_count[start_letter]
                else:
                    consonant_count -= 1
                start += 1

            end += 1

        return num_valid_substrings
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2.py`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2.py)

```python
class Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2:
    def _isVowel(self, c: str) -> bool:
        return c in ["a", "e", "i", "o", "u"]

    def _atLeastK(self, word: str, k: int) -> int:
        num_valid_substrings = 0
        start = 0
        end = 0
        # keep track of counts of vowels and consonants
        vowel_count = {}
        consonant_count = 0

        # start sliding window
        while end < len(word):
            # insert new letter
            new_letter = word[end]

            # update counts
            if self._isVowel(new_letter):
                vowel_count[new_letter] = vowel_count.get(new_letter, 0) + 1
            else:
                consonant_count += 1

            # shrink window while we have a valid substring
            while len(vowel_count) == 5 and consonant_count >= k:
                num_valid_substrings += len(word) - end
                start_letter = word[start]
                if self._isVowel(start_letter):
                    vowel_count[start_letter] = (
                        vowel_count.get(start_letter) - 1
                    )
                    if vowel_count.get(start_letter) == 0:
                        vowel_count.pop(start_letter)
                else:
                    consonant_count -= 1
                start += 1

            end += 1

        return num_valid_substrings

    def countOfSubstrings(self, word: str, k: int) -> int:
        return self._atLeastK(word, k) - self._atLeastK(word, k + 1)
```

### 🐍 Python 3: Beats 100% | Java, C++, C, Python3, C#, JS, TS | Optimized Approach — [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3.py`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3.py)

#### 📝 Explanation

---

**🚀 **Beats 100% | Sliding Window + Two Pointers | Optimized Approach**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given a string **word** and an integer **k**.
We need to count the number of substrings that:
✅ Contain **every vowel** at least once (`a, e, i, o, u`).
✅ Have **exactly k consonants**.

---

**🔍 Approach Explanation**

🔹 **Sliding Window + Two Pointers**: We expand the window until conditions are met, then shrink to find all valid substrings efficiently.
🔹 **Frequency Arrays**: Used to track vowels and consonants efficiently.
🔹 **Extra Consonants Handling**: We move `left` when consonants exceed `k`.
🔹 **Counting Extra Left**: To count all substrings ending at `right` efficiently.

---

**⏳ Complexity Analysis**

- **Time Complexity:** `O(N)`, where `N` is the length of `word`.
- **Space Complexity:** `O(1)`, since we use fixed extra space.

---

**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔴 C Solution**

---

**🟠 C# Solution**

---

**🟡 JavaScript Solution**

---

**🟣 TypeScript Solution**

---

**🔼 Please Upvote**

💡 **Let me know if you want further optimizations! 🚀🔥**

---

_Explanation source: [original post](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-ii/solutions/6519195/)_

```python
class Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3:
    def countOfSubstrings(self, word: str, k: int) -> int:
        frequencies = [{}, {}]
        for v in "aeiou":
            frequencies[0][v] = 1

        response, currentK, vowels, extraLeft, left = 0, 0, 0, 0, 0

        for right, rightChar in enumerate(word):
            if rightChar in frequencies[0]:
                frequencies[1][rightChar] = frequencies[1].get(rightChar, 0) + 1
                if frequencies[1][rightChar] == 1:
                    vowels += 1
            else:
                currentK += 1

            while currentK > k:
                leftChar = word[left]
                if leftChar in frequencies[0]:
                    frequencies[1][leftChar] -= 1
                    if frequencies[1][leftChar] == 0:
                        vowels -= 1
                else:
                    currentK -= 1
                left += 1
                extraLeft = 0

            while vowels == 5 and currentK == k and left < right and word[left] in frequencies[0] and frequencies[1][word[left]] > 1:
                extraLeft += 1
                frequencies[1][word[left]] -= 1
                left += 1

            if currentK == k and vowels == 5:
                response += (1 + extraLeft)

        return response
```
