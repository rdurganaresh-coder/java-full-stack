[← Back to Strings](../../README.md)

# 🧩 #2278 — Percentage of Letter in String (Python)

## 📖 Problem Statement

Given a string `s` and a character `letter`, return _the**percentage** of characters in _`s` _that equal_`letter` _**rounded down** to the nearest whole percent._

**Example 1:**
    
    
    **Input:** s = "foobar", letter = "o"
    **Output:** 33
    **Explanation:**
    The percentage of characters in s that equal the letter 'o' is 2 / 6 * 100% = 33% when rounded down, so we return 33.
    

**Example 2:**
    
    
    **Input:** s = "jjjj", letter = "k"
    **Output:** 0
    **Explanation:**
    The percentage of characters in s that equal the letter 'k' is 0%, so we return 0.

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters.
  * `letter` is a lowercase English letter.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2278_PercentageOfLetterInString_Approach1_test.py`](../../../../../../test/python/strings/lc_2278_percentage_of_letter_in_string/Solution2278_PercentageOfLetterInString_Approach1_test.py) · [`Solution2278_PercentageOfLetterInString_Approach2_test.py`](../../../../../../test/python/strings/lc_2278_percentage_of_letter_in_string/Solution2278_PercentageOfLetterInString_Approach2_test.py)

### 🐍 Python 1: Python 🔥 || Simple Counting 🧠 || One Pass 😊 || Beginner Friendly ⛳️ — [`Solution2278_PercentageOfLetterInString_Approach1.py`](./Solution2278_PercentageOfLetterInString_Approach1.py)

#### 📝 Explanation

**🔤 Percentage of Letter in String**

---

**💡 Intuition**

We need to find the **percentage of a specific letter** in a string.

Formula:

percentage = (count of letter **X** 100) / length of string

So the idea is simple:

* Count how many times `letter` appears in `s`
* Apply the percentage formula

---

**🚀 Approach**

1. Initialize a counter `count = 0`.
2. Traverse the string:

   * If the current character equals `letter`, increment `count`.
3. Compute percentage using:

4. Return the result.

Since the problem expects an integer result, Python automatically handles it.

---

**⏱️ Complexity**

* **Time Complexity:**

  O(n)

  (Single traversal of the string)

* **Space Complexity:**

  O(1)

  (Only one counter variable)

---

**🧠 Code (Python)**

---

**⭐ Even Cleaner Pythonic Version**

✔ Shorter code
✔ Built-in function
✔ Same time complexity

---

_Explanation source: [original post](https://leetcode.com/problems/percentage-of-letter-in-string/solutions/7625353/)_

```python
class Solution2278_PercentageOfLetterInString_Approach1(object):
    def percentageLetter(self, s, letter):
        count = 0

        for char in s:
            if char == letter:
                count += 1

        return (count * 100) / len(s)
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2278_PercentageOfLetterInString_Approach2.py`](./Solution2278_PercentageOfLetterInString_Approach2.py)

#### 📝 Explanation

**Intuition**

When I first looked at this problem, I realized we need to calculate what percentage of the string is made up of a specific letter. This boils down to counting occurrences and doing some simple math.

**Approach**

The solution is pretty straightforward:
1. Use Python's built-in `count()` method to find how many times the target letter appears in the string
2. Divide the count by the total length of the string to get the percentage as a decimal
3. Multiply by 100 to convert to a percentage
4. Use `int()` to truncate (round down) to get the integer part, since we want to discard any decimal portion

For example, with `s = "foobar"` and `letter = "o"`:
- Count of 'o': 2
- Length: 6
- Calculation: (2/6) * 100 = 33.333...
- Result: 33 (truncated)

**Complexity**

- Time complexity: $$O(n)$$ The `count()` method needs to scan through the entire string once to count occurrences, where `n` is the length of the string.

- Space complexity: $$O(1)$$ We only use a couple of variables to store the count and result. No additional data structures are needed.

_Explanation source: [original post](https://leetcode.com/problems/percentage-of-letter-in-string/solutions/7262167/)_

```python
class Solution2278_PercentageOfLetterInString_Approach2:
    def percentageLetter(self, s, letter):
        count = s.count(letter)
        return int((count / len(s)) * 100)
```
