[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2396 — Strictly Palindromic Number (Python)

## 📖 Problem Statement

An integer `n` is **strictly palindromic** if, for **every** base `b` between `2` and `n - 2` (**inclusive**), the string representation of the integer `n` in base `b` is **palindromic**.

Given an integer `n`, return `true` _if_`n` _is**strictly palindromic** and _`false` _otherwise_.

A string is **palindromic** if it reads the same forward and backward.

**Example 1:**
    
    
    **Input:** n = 9
    **Output:** false
    **Explanation:** In base 2: 9 = 1001 (base 2), which is palindromic.
    In base 3: 9 = 100 (base 3), which is not palindromic.
    Therefore, 9 is not strictly palindromic so we return false.
    Note that in bases 4, 5, 6, and 7, n = 9 is also not palindromic.
    

**Example 2:**
    
    
    **Input:** n = 4
    **Output:** false
    **Explanation:** We only consider base 2: 4 = 100 (base 2), which is not palindromic.
    Therefore, we return false.
    
    

**Constraints:**

  * `4 <= n <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2396_StrictlyPalindromicNumber_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2396_strictly_palindromic_number/Solution2396_StrictlyPalindromicNumber_Approach1_test.py) · [`Solution2396_StrictlyPalindromicNumber_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2396_strictly_palindromic_number/Solution2396_StrictlyPalindromicNumber_Approach2_test.py)

### 🐍 Python 1: ✨ Clean & Simple | 💡 Easy Explanation | 📝 One Liner | 🚀 Beats 100% | 👶 Beginner Friendly — [`Solution2396_StrictlyPalindromicNumber_Approach1.py`](./Solution2396_StrictlyPalindromicNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to determine if a number n is palindromic when represented in every base from 2 to n-2. A strictly palindromic number must read the same forwards and backwards in all these base representations. We need to convert n to each base and check if the resulting string is a palindrome.

**Approach**

We'll use base conversion with palindrome validation:
1. **Base iteration**: Check every base from 2 to n-2 (as required by definition)
2. **Base conversion**: For each base, convert n using repeated division and modulo operations
3. **String construction**: Build the base representation by prepending remainders
4. **Palindrome check**: Compare the string with its reverse using slicing
5. **Early termination**: Return false immediately if any base representation is not palindromic
6. **Complete validation**: Return true only if all bases produce palindromes

This approach systematically validates the palindrome property across all required bases.

**Complexity**

- Time complexity: $$O(n \times \log n)$$
  We check O(n) bases, and each base conversion takes O(log n) time for digit extraction.

- Space complexity: $$O(\log n)$$
  We store the string representation of n in each base, which has at most log n digits.

**Code (My Approach)**

**Code (One-Liner)**

The problem asks if a number `n` is strictly palindromic in **every** base from 2 to `n-2`. However, it is mathematically proven that **no number greater than or equal to 4** can satisfy this condition because in base `n-2`, the representation of `n` is always "12", which is not a palindrome. Thus, the solution simply returns `False` for all `n >= 4`.

_Explanation source: [original post](https://leetcode.com/problems/strictly-palindromic-number/solutions/7170965/)_

```python
class Solution2396_StrictlyPalindromicNumber_Approach1(object):
    def isStrictlyPalindromic(self, n):
        for i in range(2, n - 1):
            temp = n
            digits = ''
            while temp > 0:
                rem = temp % i
                digits = str(rem) + digits
                temp = temp // i
            if digits != digits[::-1]:
                return False
        return True
```

### 🐍 Python 2: Introducing a New Language: CommonSense++  — [`Solution2396_StrictlyPalindromicNumber_Approach2.py`](./Solution2396_StrictlyPalindromicNumber_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- “Palindromic in every base from 2 to n−2”?
- Sounds like something that only exists in fairy tales... or trick questions.
- My instincts immediately threw a **RED** **flag**, a yellow flag, AND a blue shell

**Approach**

<!-- Describe your approach to solving the problem. -->
This isn't just code—this is enlightenment.

You see, I could have written loops, checked base conversions, tested palindromicity, burned some CPU cycles...
But then I thought: “Wait, is there a trap here? Something sneaky?!”
And it turns out—yes. A delicious, juicy trick.

For a number to be strictly palindromic, it needs to be palindromic in every base from 2 to n−2.
But here's the kicker: no number (≥4) can satisfy this.
👨‍🏫 Proof by common sense:
If you ask someone to be perfect in every base — they're gonna fail somewhere.
We're humans. Numbers are worse. 🤷‍♂️
It's been proven. Done. Finito. 🎓

So instead of bending over backwards doing unnecessary math, I pulled out the big guns: **Common sense**.

Hence, I return `False`.  😎
And remember: sometimes, the real solution is to not try too hard. 😉
**Complexity**

Language: GutFeeling 1.0 / Common Sense™ (compiled in Brain v1.0)
Runtime: Faster than overthinking
Time Complexity & Space Complexity: Who cares, it’s `False` anyway

**🥴 Alternative approaches**

Convert to every base ✔️
Check palindromes ✔️
Waste 20 minutes ✔️
Realize it’ll always be False ❗
**Summary**

I didn’t just think outside the box.
I recycled the box and walked away.

If anyone finds a number that passes the condition, call the math police. 🚔

_Explanation source: [original post](https://leetcode.com/problems/strictly-palindromic-number/solutions/6989742/)_

```python
class Solution2396_StrictlyPalindromicNumber_Approach2:
    def isStrictlyPalindromic(self, n: int) -> bool:
        return False
```
