[← Back to Dynamic Programming](../../README.md)

# 🧩 #647 — Palindromic Substrings (Python)

## 📖 Problem Statement

Given a string `s`, return _the number of**palindromic substrings** in it_.

A string is a **palindrome** when it reads the same backward as forward.

A **substring** is a contiguous sequence of characters within the string.

**Example 1:**
    
    
    **Input:** s = "abc"
    **Output:** 3
    **Explanation:** Three palindromic strings: "a", "b", "c".
    

**Example 2:**
    
    
    **Input:** s = "aaa"
    **Output:** 6
    **Explanation:** Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0647_PalindromicSubstrings_Approach1_test.py`](../../../../../../test/python/dp/lc_0647_palindromic_substrings/Solution0647_PalindromicSubstrings_Approach1_test.py) · [`Solution0647_PalindromicSubstrings_Approach2_test.py`](../../../../../../test/python/dp/lc_0647_palindromic_substrings/Solution0647_PalindromicSubstrings_Approach2_test.py) · [`Solution0647_PalindromicSubstrings_Approach3_test.py`](../../../../../../test/python/dp/lc_0647_palindromic_substrings/Solution0647_PalindromicSubstrings_Approach3_test.py)

### 🐍 Python 1: [Beats 96.85%🔥] | Easiest Explanation here🚀 | Java, C++, Python, JavaScript — [`Solution0647_PalindromicSubstrings_Approach1.py`](./Solution0647_PalindromicSubstrings_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the total number of palindromic substrings within a given string. A naive approach would be to check every possible substring, which takes  time.

The **Expand Around Center** technique is much more efficient. The core idea is that every palindrome has a center. By picking every possible center in the string and expanding outwards as long as the characters match, we can find all palindromes.

* **Odd-length palindromes** have a single character as the center (e.g., "aba", center is 'b').
* **Even-length palindromes** have the gap between two characters as the center (e.g., "abba", center is between 'b' and 'b').

---

**🚀 Approach**

1. **Iterate through Centers:** Loop through each index `i` from `0` to `n-1`.
2. **Odd Length Expansion:** Call the `expand` helper with `left = i` and `right = i`. This checks for palindromes like "a", "aba", "abcba".
3. **Even Length Expansion:** Call the `expand` helper with `left = i` and `right = i + 1`. This checks for palindromes like "aa", "abba", "abccba".
4. **Helper Function (`expand`):**
* While the `left` and `right` pointers are within bounds and the characters at these pointers match:
* Increment the `count` (we found a valid palindrome).
* Move `left` one step left and `right` one step right to check the next outer layer.

5. **Accumulate:** Sum all counts returned from the expansion calls.

**⚙️ Dry Run Illustration**

**Input:** `s = "aaa"`

* **i=0:** * Expand(0,0): "a" (match), Count=1.
* Expand(0,1): "aa" (match), Count=2.

* **i=1:**
* Expand(1,1): "a" (match), "aaa" (match), Count=4.
* Expand(1,2): "aa" (match), Count=5.

* **i=2:**
* Expand(2,2): "a" (match), Count=6.
* Expand(2,3): No match.
**Result:** `6`

---

**📈 Complexity**

* **Time complexity:**  — We have  possible centers, and for each, we expand at most  times.
* **Space complexity:**  — We only use a few integer variables for counting and pointers.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/palindromic-substrings/solutions/7565570/)_

```python
class Solution0647_PalindromicSubstrings_Approach1:
    def countSubstrings(self, s: str) -> int:
        count = 0

        def expand(left, right):
            res = 0
            while left >= 0 and right < len(s) and s[left] == s[right]:
                res += 1
                left -= 1
                right += 1
            return res

        for i in range(len(s)):
            count += expand(i, i)     # Odd
            count += expand(i, i + 1) # Even

        return count
```

### 🐍 Python 2: 【Video】There are two types of palindromes. — [`Solution0647_PalindromicSubstrings_Approach2.py`](./Solution0647_PalindromicSubstrings_Approach2.py)

#### 📝 Explanation

**Intuition**

There are two types of palindromes.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Let's use example 2.

This problem requires returning all the palindromic substrings. The condition for identifying a palindrome is simple: **the characters on the left and right must be the same. That's why we use two pointers.**

Let's say `left` and `right`.

For example, we are now middle of `a`.

When we choose one character, that is defenitely one of palindromes. Let's expand the palindrome.

Now

Then let's exapnd it again.

We are out of bounds. Let's stop. This is a basic idea to find palindromes. We will try the basic idea from all indices one by one.

Let's start from index `1`.

Let's start from index `2`.

Then finish starting from every position.

Now we found `4` palindromes.

But output is `6`. Why this happened?

---

⭐️ Points

**That's because there are two types: even-length palindromes and odd-length palindromes.** We only checked odd-length palindromes.

---

**How do you find even-length palindromes?**

**My idea is that left pointer starts from current index and right pointer starts from current index + 1.**

Next,

We found

All palindromes we found are

---

---

**Complexity**

Based on Python. Other languages might be different.

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1**

- `res` will store the **total count of palindromic substrings** found in the string.

---

**Step 2**

**🧠 Inner Helper Function: `count_palindrome`**

This function **expands around the center** to count palindromes.

**Parameters**

- `s`: the original string.
- `left`, `right`: indices from which to start checking for palindromes.

**How it works**

- It checks if `s[left] == s[right]` — if they match, it's a palindrome (or a part of one).
- It expands outward by decreasing `left` and increasing `right`.
- It keeps counting until it can no longer expand (either characters don't match or goes out of bounds).

✅ **This is the core logic** to detect all palindromes centered at given indices.

---

**Step 3**

- Loops through every character in the string `s`.
- At each character `i`, we check for **two types of palindromes**:

---

**Step 4**

🔹 **Odd-length palindromes (like "aba")**

- Centered at index `i`.
- We use the same index for both `left` and `right`.

Example: For `"racecar"`, `i = 3` → `s[3] == 'e'`, this checks for "e", then expands to "cec", then "racecar".

---

**Step 5**

🔹 **Even-length palindromes (like "aa")**

- Centered between index `i` and `i + 1`.
- Useful for detecting palindromes like `"abba"`, `"aa"`.

---

**Step 6**

- After looping through all possible centers, returns the total number of palindromic substrings.

---

Thank you for reading my post.

⭐️ Similar Question

_Explanation source: [original post](https://leetcode.com/problems/palindromic-substrings/solutions/6799088/)_

```python
class Solution0647_PalindromicSubstrings_Approach2:
    def countSubstrings(self, s: str) -> int:        
        res = 0

        def count_palindrome(s, left, right):
            count = 0
            while left >= 0 and right < len(s) and s[left] == s[right]:
                count += 1
                left -= 1
                right += 1

            return count

        for i in range(len(s)):
            res += count_palindrome(s, i, i)
            res += count_palindrome(s, i, i + 1)

        return res
```

### 🐍 Python 3: NeetCode Python — [`Solution0647_PalindromicSubstrings_Approach3.py`](./Solution0647_PalindromicSubstrings_Approach3.py)

```python
class Solution0647_PalindromicSubstrings_Approach3:
    def countSubstrings(self, s: str) -> int:
        res = 0

        for i in range(len(s)):
            res += self.countPali(s, i, i)
            res += self.countPali(s, i, i + 1)
        return res

    def countPali(self, s, l, r):
        res = 0
        while l >= 0 and r < len(s) and s[l] == s[r]:
            res += 1
            l -= 1
            r += 1
        return res
```
