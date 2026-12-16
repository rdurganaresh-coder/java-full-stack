[← Back to Strings](../../README.md)

# 🧩 #2042 — Check if Numbers Are Ascending in a Sentence (Python)

## 📖 Problem Statement

A sentence is a list of **tokens** separated by a **single** space with no leading or trailing spaces. Every token is either a **positive number** consisting of digits `0-9` with no leading zeros, or a **word** consisting of lowercase English letters.

  * For example, `"a puppy has 2 eyes 4 legs"` is a sentence with seven tokens: `"2"` and `"4"` are numbers and the other tokens such as `"puppy"` are words.



Given a string `s` representing a sentence, you need to check if **all** the numbers in `s` are **strictly increasing** from left to right (i.e., other than the last number, **each** number is **strictly smaller** than the number on its **right** in `s`).

Return `true` _if so, or_`false` _otherwise_.

**Example 1:**

![example-1](../java/images/lc_2042_check_if_numbers_are_ascending_in_a_sentence_img1.png)
    
    
    **Input:** s = "1 box has 3 blue 4 red 6 green and 12 yellow marbles"
    **Output:** true
    **Explanation:** The numbers in s are: 1, 3, 4, 6, 12.
    They are strictly increasing from left to right: 1 < 3 < 4 < 6 < 12.
    

**Example 2:**
    
    
    **Input:** s = "hello world 5 x 5"
    **Output:** false
    **Explanation:** The numbers in s are: _**5**_ , **_5_**. They are not strictly increasing.
    

**Example 3:**

![example-3](../java/images/lc_2042_check_if_numbers_are_ascending_in_a_sentence_img2.png)
    
    
    **Input:** s = "sunset is at 7 51 pm overnight lows will be in the low 50 and 60 s"
    **Output:** false
    **Explanation:** The numbers in s are: 7, _**51**_ , _**50**_ , 60. They are not strictly increasing.
    

**Constraints:**

  * `3 <= s.length <= 200`
  * `s` consists of lowercase English letters, spaces, and digits from `0` to `9`, inclusive.
  * The number of tokens in `s` is between `2` and `100`, inclusive.
  * The tokens in `s` are separated by a single space.
  * There are at least **two** numbers in `s`.
  * Each number in `s` is a **positive** number **less** than `100`, with no leading zeros.
  * `s` contains no leading or trailing spaces.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1_test.py`](../../../../../../test/python/strings/lc_2042_check_if_numbers_are_ascending_in_a_sentence/Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1_test.py) · [`Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2_test.py`](../../../../../../test/python/strings/lc_2042_check_if_numbers_are_ascending_in_a_sentence/Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1.py`](./Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1.py)

#### 📝 Explanation

**Intuition**

When I first saw this problem, I thought about extracting all the numbers from the string and checking if they form a strictly increasing sequence. The key insight is that we need to track the previous number and compare each new number we find.

**Approach**

Here's how the solution works:
1. Split the string by spaces to get individual words/tokens
2. Initialize a counter `count` to -1 (since all numbers in the problem are positive, this ensures the first number will be greater)
3. Iterate through each token in the split string
4. For each token, check if it's a digit using `isdigit()`
5. If it's a number:
   - Check if it's equal to or less than the previous number - if so, return `False`
   - Otherwise, update `count` to this number
6. If we successfully check all numbers without finding a violation, return `True`

For example, with `s = "1 box has 3 blue 4 red 6 green"`:
- Numbers found: 1, 3, 4, 6
- Check: 1 < 3 < 4 < 6 ✓ (strictly increasing)

**Complexity**

- Time complexity: $$O(n)$$

  We iterate through the string once when splitting, then go through each token once. Both operations are linear in the length of the input string.

- Space complexity: $$O(n)$$

  We create a list from splitting the string, which stores all the tokens. In the worst case, this takes space proportional to the input size.

_Explanation source: [original post](https://leetcode.com/problems/check-if-numbers-are-ascending-in-a-sentence/solutions/7262082/)_

```python
class Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1:
    def areNumbersAscending(self, s):
        s = s.split(" ")
        count = -1
        for i in s:
            if i.isdigit():
                if count == int(i):
                    return False
                elif count > int(i):
                    return False
                else:
                    count = int(i)
        return True
```

### 🐍 Python 2: [Python3] Easy solution (regex) — [`Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2.py`](./Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2.py)

#### 📝 Explanation

Looking for numbers, comparing the result with the sorted one and checking for duplicates:

_Explanation source: [original post](https://leetcode.com/problems/check-if-numbers-are-ascending-in-a-sentence/solutions/1525901/)_

```python
class Solution2042_CheckIfNumbersAreAscendingInASentence_Approach2:
    def areNumbersAscending(self, s: str) -> bool:
        nums = re.findall('\d+', s)
        nums = [int(num) for num in nums]

        return nums == sorted(set(nums))
```
