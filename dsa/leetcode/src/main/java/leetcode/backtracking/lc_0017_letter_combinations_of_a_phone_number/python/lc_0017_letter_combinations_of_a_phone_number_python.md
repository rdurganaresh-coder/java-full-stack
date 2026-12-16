[← Back to Backtracking](../../README.md)

# 🧩 #17 — Letter Combinations of a Phone Number (Python)

## 📖 Problem Statement

Given a string containing digits from `2-9` inclusive, return all possible letter combinations that the number could represent. Return the answer in **any order**.

A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not map to any letters.

![](../java/images/lc_0017_letter_combinations_of_a_phone_number_img1.png)

**Example 1:**
    
    
    **Input:** digits = "23"
    **Output:** ["ad","ae","af","bd","be","bf","cd","ce","cf"]
    

**Example 2:**
    
    
    **Input:** digits = "2"
    **Output:** ["a","b","c"]
    

**Constraints:**

  * `1 <= digits.length <= 4`
  * `digits[i]` is a digit in the range `['2', '9']`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0017_letter_combinations_of_a_phone_number/Solution0017_LetterCombinationsOfAPhoneNumber_Approach1_test.py) · [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0017_letter_combinations_of_a_phone_number/Solution0017_LetterCombinationsOfAPhoneNumber_Approach2_test.py)

### 🐍 Python 1: 【Video】Simple Solution — [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach1.py`](./Solution0017_LetterCombinationsOfAPhoneNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

Using backtracking to create all possible combinations

---

**Solution Video**

**Please subscribe to my channel from here.**

---

**Approach**

This is based on Python solution. Other might be differnt a bit.

1. Initialize an empty list `res` to store the generated combinations.

2. Check if the `digits` string is empty. If it is, return an empty list since there are no digits to process.

3. Create a dictionary `digit_to_letters` that maps each digit from '2' to '9' to the corresponding letters on a phone keypad.

4. Define a recursive function `backtrack(idx, comb)` that takes two parameters:
   - `idx`: The current index of the digit being processed in the `digits` string.
   - `comb`: The current combination being formed by appending letters.

5. Inside the `backtrack` function:
   - Check if `idx` is equal to the length of the `digits` string. If it is, it means a valid combination has been formed, so append the current `comb` to the `res` list.
   - If not, iterate through each letter corresponding to the digit at `digits[idx]` using the `digit_to_letters` dictionary.
   - For each letter, recursively call `backtrack` with `idx + 1` to process the next digit and `comb + letter` to add the current letter to the combination.

6. Initialize the `res` list.

7. Start the initial call to `backtrack` with `idx` set to 0 and an empty string as `comb`. This will start the process of generating combinations.

8. After the recursive calls have been made, return the `res` list containing all the generated combinations.

The algorithm works by iteratively exploring all possible combinations of letters that can be formed from the given input digits. It uses a recursive approach to generate combinations, building them one letter at a time. The base case for the recursion is when all digits have been processed, at which point a combination is complete and added to the `res` list. The backtracking nature of the algorithm ensures that all possible combinations are explored.

**Complexity**

- Time complexity: O(3^n) or O(4^n)
n is length of input string. Each digit has 3 or 4 letters. For example, if you get "23"(n) as input string, we will create 9 combinations which is O(3^2) = 9

- Space complexity: O(n)
n is length of input string. This is for recursive call stack.

---

⭐️ Related question #15 - 3Sum

video

_Explanation source: [original post](https://leetcode.com/problems/letter-combinations-of-a-phone-number/solutions/6743872/)_

```python
class Solution0017_LetterCombinationsOfAPhoneNumber_Approach1:
    def letterCombinations(self, digits: str) -> List[str]:
        if not digits:
            return []

        digit_to_letters = {
            '2': 'abc',
            '3': 'def',
            '4': 'ghi',
            '5': 'jkl',
            '6': 'mno',
            '7': 'pqrs',
            '8': 'tuv',
            '9': 'wxyz',
        }

        def backtrack(idx, comb):
            if idx == len(digits):
                res.append(comb[:])
                return

            for letter in digit_to_letters[digits[idx]]:
                backtrack(idx + 1, comb + letter)

        res = []
        backtrack(0, "")

        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach2.py`](./Solution0017_LetterCombinationsOfAPhoneNumber_Approach2.py)

```python
class Solution0017_LetterCombinationsOfAPhoneNumber_Approach2:
    def letterCombinations(self, digits: str) -> List[str]:
        res = []
        digitToChar = {
            "2": "abc",
            "3": "def",
            "4": "ghi",
            "5": "jkl",
            "6": "mno",
            "7": "qprs",
            "8": "tuv",
            "9": "wxyz",
        }

        def backtrack(i, curStr):
            if len(curStr) == len(digits):
                res.append(curStr)
                return
            for c in digitToChar[digits[i]]:
                backtrack(i + 1, curStr + c)

        if digits:
            backtrack(0, "")

        return res
```
