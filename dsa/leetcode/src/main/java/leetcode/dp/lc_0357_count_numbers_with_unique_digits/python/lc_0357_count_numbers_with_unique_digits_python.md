[← Back to Dynamic Programming](../../README.md)

# 🧩 #357 — Count Numbers with Unique Digits (Python)

## 📖 Problem Statement

Given an integer `n`, return the count of all numbers with unique digits, `x`, where `0 <= x < 10^n`.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 91
    **Explanation:** The answer should be the total numbers in the range of 0 ≤ x < 100, excluding 11,22,33,44,55,66,77,88,99
    

**Example 2:**
    
    
    **Input:** n = 0
    **Output:** 1
    

**Constraints:**

  * `0 <= n <= 8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0357_CountNumbersWithUniqueDigits_test.py`](../../../../../../test/python/dp/lc_0357_count_numbers_with_unique_digits/Solution0357_CountNumbersWithUniqueDigits_test.py)

### 🐍 Python 1: Python3 | Dynamic Programming | Math | Backtracking | Memoization | 4 Solutions 🔥🔥🔥🔥 — [`Solution0357_CountNumbersWithUniqueDigits.py`](./Solution0357_CountNumbersWithUniqueDigits.py)

#### 📝 Explanation

**Solution 1: Pure Backtracking**

The logic of this solution is that we can build each number with strictly unique characters by constructing each character of a number at a time and we track used numbers.

Goin into the backtracking function, we return 0 once length has reached its maximum. We set up count to be 0, this will count how many numbers we can make. Then we iterate from `0-9`, this is because when we choose a character, it can only be from `0-9`. We can't have leading 0s, so we create a condition for that. We proceed only if the character hasn't been used yet. We do the usual backtracking algorithm here. We return count in the end.

We do 1 + the result for our backtracking function because we need to count 0

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n!)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

**_____________________________________________**

**Solution 2: Backtracking + Memoization**

The logic of this solution is the exact same as the previous backtracking solution. The only difference is we implement memoization, which changes a few things.

- Visited is no longer a list because it is inhashable, so we change it into a bitmask.
- Count gets stored into `memo` increase efficiency

Anything we did with `visited` in the previous solution is done differently here. Instead of the straightforward `.append` and `.pop()`, we do bitwise operations. Everything else stays the same.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n * 2 ^10)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

**_____________________________________________**

**Solution 3 + 4: Mathematical Solution**

We can use mathematical formulas to solve this question as well.

$$f(i) = f(i-1) * (10-(i-1))$$
$$f(1) = 9, f(2) = 9, f(3) = 8, f(4) = 7...$$
$$9 * 9 * 8*7...$$

Using this formula, we can easily make up the recursive function `dp`.

Base cases are when `i` is 0 and `i` is 1. Then we just return
$$f(i-1) * (10-(i-1))$$

We then loop over all the numbers from 0 to n inclusive, and accumulate the total, and return the total.

This is the same for the iterative solution, but we simply set up the base cases instead of checking them.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL.**

**I SPEND A LOT OF TIME ON THIS.**

_Explanation source: [original post](https://leetcode.com/problems/count-numbers-with-unique-digits/solutions/7379858/)_

```python
class Solution0357_CountNumbersWithUniqueDigits:
    """Pure Backtracking Solution"""

    def countNumbersWithUniqueDigits(self, n: int) -> int:
        if n == 0:
            return 1

        def backtrack(length, visited: list):
            if length == n:
                return 0

            count = 0
            for i in range(10):
                if i == 0 and len(visited) == 0:
                    continue
                if i not in visited:
                    visited.append(i)
                    count += 1
                    count += backtrack(length + 1, visited)
                    visited.pop()
            return count

        return 1 + backtrack(0, [])
```
