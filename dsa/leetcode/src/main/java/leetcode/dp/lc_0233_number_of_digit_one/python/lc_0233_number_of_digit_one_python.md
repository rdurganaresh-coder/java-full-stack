[← Back to Dynamic Programming](../../README.md)

# 🧩 #233 — Number of Digit One (Python)

## 📖 Problem Statement

Given an integer `n`, count _the total number of digit_`1` _appearing in all non-negative integers less than or equal to_ `n`.

**Example 1:**
    
    
    **Input:** n = 13
    **Output:** 6
    

**Example 2:**
    
    
    **Input:** n = 0
    **Output:** 0
    

**Constraints:**

  * `0 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0233_NumberOfDigitOne_Approach1_test.py`](../../../../../../test/python/dp/lc_0233_number_of_digit_one/Solution0233_NumberOfDigitOne_Approach1_test.py) · [`Solution0233_NumberOfDigitOne_Approach2_test.py`](../../../../../../test/python/dp/lc_0233_number_of_digit_one/Solution0233_NumberOfDigitOne_Approach2_test.py)

### 🐍 Python 1: [Java/Python3/C++]✅ EASY AND SHORT ✅ BEATS 100% ✅ detailed explanation and comments — [`Solution0233_NumberOfDigitOne_Approach1.py`](./Solution0233_NumberOfDigitOne_Approach1.py)

#### 📝 Explanation

**General thoughts**

Let's imagine all the numbers `1..n`.
Let's say, `n` has `x_n` digits.

**LOOK AT IT VERTICALLY, NOT ONLY HORIZONTALLY.**
It's not `n` multi-digit numbers.
It's also `x_n` separate sequences of 0-9 digits, each on length `n`.

Now, let's find a rules how often **1** occures:

Look at "most right digit sequence".
You can see that **the most right digit** becomes `1` every 10 numbers:

The **2-nd most right** digit `1` occures in 10 subsequent numbers every 100 numbers. In other words, it contains a subsequence of 1s (1-subsequence) of length 10 every 100 numbers:

The **3-rd most right** digit `1` occures in 100 subsecuent numbers every 1000 numbers. Or 1-subsequence has lenght 100 and repeats every 1000 numbers:

And so all other digits occur.

So we can derive that:
***i-th most right digit = `1` occures in $$10^i$$ consequent numbers every $$10^{i+1}$$ numbers***

*In other words, `i-th` digit-sequence contains a 1-subsequence of length $$10^i$$ every $$10^{i+1}$$ period.*

Next important point:
what if input number `n` "breaks down" some of 1-subsequences? Several "completed" 1-subsequences and possibly one more "not completed". It should be computed separately. For example, i=1, n=113:

We have one "completed" and one "not completed" 1-subsequence.

**Approach**

For each digit/position `i`, count how many **1** occur on this positions. In other words, how many 1s contains i-th sequence with length `n`.
2 special veriables:
`nextDigit` -  for maintaining $$10^{i+1}$$ from rule above.
`currentDigit` - for maintaining length of 1-subsequence. Can be easily dirived from `nextDigit`, but left in code for more clarity.

Each step i:
- calculate `div` and `mod`.
    - `div` - how many "full"/"completed" 1-subsequences are on `i`th position.
    - `mod` - for handling "not completed" 1-subsequences.

If `mod`>1 - last 1-subsequence is "completed"
If `mod`<1 - last 1-subsequence does not exist at all
If `mod` == 1 - last 1-subsequence is "not completed".

**Complexity**

**- Time complexity**

$$O(log_{10}(n))$$

we iterate only through digits of the input number `n`

**- Space complexity**

$$O(1)$$

we store just 5 integer variables

_Explanation source: [original post](https://leetcode.com/problems/number-of-digit-one/solutions/6747482/)_

```python
class Solution0233_NumberOfDigitOne_Approach1:
    def countDigitOne(self, n: int) -> int:
        next_digit = 10
        current_digit = 1
        global_sum = 0

        #iterate through every digit/sequence
        while n >= current_digit:
            #number of "completed" 1-subsequences
            div = n // next_digit
            #last mod numbers can possibly contain last 1-subsequence
            mod = n % next_digit
            global_sum += div * current_digit
            #if this last 1-subsequence exists, it might be "completed" or not
            if mod >= current_digit:
                #before this last 1-subsequence, we have (currentDigit-1) zeroes.
                #(currentDigit-1) means 9, 99, 999,...
                #(currentDigit*2-1) means 19, 199, 1999...
                global_sum += min(mod, current_digit * 2 - 1) - (current_digit - 1)
            next_digit *= 10
            current_digit *= 10

        return global_sum
```

### 🐍 Python 2: 233. Number of Digit One — [`Solution0233_NumberOfDigitOne_Approach2.py`](./Solution0233_NumberOfDigitOne_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The digit 1 can appear in any position (units, tens, hundreds, …). Instead of checking every number up to n (which is inefficient), we count how many times 1 appears in each digit position separately. By decomposing n into higher digits, current digit, and lower digits, we can calculate contributions of 1 at each position.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Iterate over digit positions (p = 1, 10, 100, …).
2. For each position:
    - Compute:
        - higher = n // (p * 10) → digits to the left
        - current = (n // p) % 10 → digit at position p
        - lower = n % p → digits to the right
    - Apply rules:
        - If current == 0: contribution = higher * p
        - If current == 1: contribution = higher * p + lower + 1
        - If current > 1: contribution = (higher + 1) * p
3. Sum contributions across all positions.
4. Return the total count.

This avoids brute force and works in logarithmic steps relative to n.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
  We only loop through digit positions, so the complexity is 𝑂(log⁡10(𝑛)) much faster than 𝑂(𝑛).
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
  We use only a few integer variables, so 𝑂(1)

_Explanation source: [original post](https://leetcode.com/problems/number-of-digit-one/solutions/8372737/)_

```python
class Solution0233_NumberOfDigitOne_Approach2:
    def countDigitOne(self, n: int) -> int:
        count = 0
        p = 1  # position (units, tens, hundreds...)
        while p <= n:
            higher = n // (p * 10)
            current = (n // p) % 10
            lower = n % p

            if current == 0:
                count += higher * p
            elif current == 1:
                count += higher * p + lower + 1
            else:
                count += (higher + 1) * p

            p *= 10
        return count
```
