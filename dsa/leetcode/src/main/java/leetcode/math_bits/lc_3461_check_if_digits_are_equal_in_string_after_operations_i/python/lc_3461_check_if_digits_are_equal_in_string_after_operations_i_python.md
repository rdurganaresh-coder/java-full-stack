[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3461 — Check If Digits Are Equal in String After Operations I (Python)

## 📖 Problem Statement

You are given a string `s` consisting of digits. Perform the following operation repeatedly until the string has **exactly** two digits:

  * For each pair of consecutive digits in `s`, starting from the first digit, calculate a new digit as the sum of the two digits **modulo** 10.
  * Replace `s` with the sequence of newly calculated digits, _maintaining the order_ in which they are computed.



Return `true` if the final two digits in `s` are the **same** ; otherwise, return `false`.

**Example 1:**

**Input:** s = "3902"

**Output:** true

**Explanation:**

  * Initially, `s = "3902"`
  * First operation: 
    * `(s[0] + s[1]) % 10 = (3 + 9) % 10 = 2`
    * `(s[1] + s[2]) % 10 = (9 + 0) % 10 = 9`
    * `(s[2] + s[3]) % 10 = (0 + 2) % 10 = 2`
    * `s` becomes `"292"`
  * Second operation: 
    * `(s[0] + s[1]) % 10 = (2 + 9) % 10 = 1`
    * `(s[1] + s[2]) % 10 = (9 + 2) % 10 = 1`
    * `s` becomes `"11"`
  * Since the digits in `"11"` are the same, the output is `true`.



**Example 2:**

**Input:** s = "34789"

**Output:** false

**Explanation:**

  * Initially, `s = "34789"`.
  * After the first operation, `s = "7157"`.
  * After the second operation, `s = "862"`.
  * After the third operation, `s = "48"`.
  * Since `'4' != '8'`, the output is `false`.



**Constraints:**

  * `3 <= s.length <= 100`
  * `s` consists of only digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3461_check_if_digits_are_equal_in_string_after_operations_i/Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1_test.py) · [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3461_check_if_digits_are_equal_in_string_after_operations_i/Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2_test.py) · [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3461_check_if_digits_are_equal_in_string_after_operations_i/Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1.py`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1.py)

```python
class Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1:
    def hasSameDigits(self, s: str) -> bool:
        n = len(s)
        s_list = list(s)
        for i in range(1, n - 1):
            for j in range(n - i):
                digit1 = ord(s_list[j]) - ord("0")
                digit2 = ord(s_list[j + 1]) - ord("0")
                s_list[j] = chr(((digit1 + digit2) % 10) + ord("0"))
        return s_list[0] == s_list[1]
```

### 🐍 Python 2: From brute force to O(n)! 3 illustrated solutions with gradual optimizations — [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2.py`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2.py)

#### 📝 Explanation

**Solution 1: Brute Force ($O(n^2)$ ~35ms)**

We can start easy by simulating the problem in a few simple steps:
1. Convert the string into an array of integers (optional but makes things more convenient and efficient)
2. as long as the number has more than 2 digits (`len(s)>2`), proceed to the reduction operation
3. the operation is done by iterating through the array and adding each digit with the next (modulo 10) to form the new digit
4. Repeat with the new number until only 2 digits remain, which will always happen since the operation reduces the length of the number by $1$ every time

Here's the code:

**Time  complexity:** $O(n^2)$
Indeed, the operation only reduces the array size by $1$ at each step, so we need to do $n - 2$ steps to reach a 2-digit array. And each operation iterates through the whole array, which is an $O(n)$ complexity at each step.

**Solution 2: Pascal's Triangle ($O(n^2)$ ~8ms)**

Ok, now instead of just translating the question into code, let's actually take a look at what's happening.
Trigger warning: there will be some math. I know, I know, a lot of people seem to think that using math in an algorithm is a cardinal sin, but that's the price to pay for an optimal $O(n)$ solution.

First thing to note: $((a\%10) + (b\%10))\%10 = (a+b)\%10$. So we can ignore the modulos while we do our operations and only take the `%10` of the final sum at the end. That'll take one thing off our minds.
Let's now consider a 6-digit number as an example, where we'll denote the digits by indices $[d_0,d_1,...,d_5]$:

Now, those of you who are familiar with the title of this section are probably starting to recognize a familiar pattern, but let's analyze what's going on.
Let's introduce some notation: we'll call $s_j$ the resulting array after operation $#j$ (see picture). We'll also call $d^j_i$ the $i$-th digit of array $s_j$.

By construction of our illustration above, we see that the recurrence relationship to get the digits of $s_{j+1}$ from $s_j$ is:
$d_i^{j+1} = d_i^{j} + d_{i+1}^j$
Now, let's look at a digit $d^j_i$. We see that we can of course always express it as a sum of the initial digits $d^0_i$ with some coefficients. Furthermore, we see that the coefficients for all the digits of a given $s_j$ are the same. For example, looking at the picture for $s_3$, we see that each digit is expressed as a sum of the original digits with coefficients `[1, 3, 3, 1]` (the only difference for each digit is just that the indexing of those original digits is shifting, but the coefficients are the same, see picture). That's because they were all constructed following the same pairwise sum pattern.

Those coefficicents are actually the **binomial coefficients**, let's see why.
Some more notations: the coefficents for a level $s_j$ will be called $c^j_k$. Don't panic, here's a picture to summarize those notations:

Looking at this picture, you should see that a given digit $d^j_i$ can then be expressed as:
$d^j_i = \sum_k c^j_kd^0_{i+k}$
and since:
$d_i^{j+1} = d_i^{j} + d_{i+1}^j$
we have:
$\sum_k c^{j+1}_kd^0_{i+k} = \sum_k c^j_kd^0_{i+k} + \sum_k c^j_kd^0_{i+k+1}$
$\sum_k c^{j+1}_kd^0_{i+k} = \sum_k c^j_kd^0_{i+k} + \sum_k c^j_{k-1}d^0_{i+k}$
$\sum_k c^{j+1}_kd^0_{i+k} = \sum_k (c^j_k + c^j_{k-1})d^0_{i+k}$
And therefore, by identification of the coefficients, we get the recurrence relationship for the coefficients:
$c^{j+1}_k = c^j_k + c^j_{k-1}$, $c^0_0=1$

Does that look familiar? If it does, that's perfectly normal, this is the recursive definition of the **binomial coefficients**!
$\binom{j+1}{k} = \binom{j}{k} + \binom{j}{k-1}, \binom{0}{0}=1$
Turns out that the coefficients we were looking for were just the binomial coefficents all along! These coefficients can famously be computed using Pascal's triangle, shown below. Sure enough, if you check out the triangle rows, you'll find back the coefficients from our first diagram!

In the end, the two final digits (called `left` and `right`) will simply be:
$left=(\sum_k\binom{n-2}{k}d^0_{k})\% 10$
$right=(\sum_k\binom{n-2}{k}d^0_{k+1}) \% 10$
where the $n-2$ comes from the fact that there are $n-2$ total steps

Well, python has a built-in function `comb` to calculate the binomial coefficients, so let's use that and see how it goes!

**Time  complexity:** $O(n^2)$
All this for that? Well, the `comb` function actually has a complexity of $O(n)$, since it requires the computation of factorials. So independently computing $n-2$ binomial coefficients is $O(n^2)$
But we can easily do better!

**Solution 3: Optimized binomial coefficients ($O(n)$ ~3ms, beats 100%)**

This final solution is almost the same as the previous one. It simply makes a key optimization. Instead of calculating all binomial coefficients independently, we just compute the first of them and use it to recursively calculate all the others in $O(1)$ each.

For that, we make use of the following recursive relationship for the binomial coefficients (we will not explain where it comes from although it's interesting, because I'm tired and you too):
$\binom{n}{k}=\binom{n}{k-1}*\frac{n-k+1}{k}$
That way, we know that $\binom{n-2}{0} = 1$. Then, with a simple multiplication, we get $\binom{n-2}{1}$, and we repeat this to get $\binom{n-2}{2}$, etc...

**Time  complexity:** $O(n)$
Finally! We managed to calculate every coefficient in $O(1)$, leading to a total $O(n)$ time complexity. Always feels good to beat the official editorial solution!

**Further optimizations?**

This can still be improved! The only problem left with our previous solution is that if the input number gets very large, we will have to compute ridiculously big binomial coefficients, which can cause memory issues, slow-down and overflow issues in languages where integers have a fixed bit limit
To bypass this, there is an obscure theorem about the remainder of binomial coefficients by prime numbers, which, combined with the chinese remainder theorem, can allow you to compute binomial coefficients modulo 10 efficiently. It is called [Lucas's theorem](https://en.wikipedia.org/wiki/Lucas%27s_theorem)
A Lucas-based algorithm will still be O(n), but the advantage is that you never have to compute enormous numbers even if the input number is very large.
Credit goes to eunice for this solution, and you can check it  out [here](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-i/solutions/7293657/o-n-time-with-douard-lucas-theorem-beats-100/)

Have a kitten 🐈

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-i/solutions/7293347/)_

```python
class Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2:
    def hasSameDigits(self, s: str) -> bool:
        digits = [int(digit) for digit in s]  # converting to int array for easy manipulation
        while len(digits) > 2:
            newS = []  # this variable will hold the resulting array after this step
            for pos in range(0,len(digits)-1):
                # iterating through the current digits for pairwise sum
                pairSum = digits[pos] + (digits[pos+1] if pos+1 < len(s) else 0)
                newS.append(pairSum % 10)  # adding digit to result
            digits = newS


        return digits[0] == digits[1]
```

### 🐍 Python 3: Solution with Pairwise Reduction — [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3.py`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
- Pairwise Reduction

**Complexity**

- Time complexity: $$O(n²)$$, where $$n$$ is the length of s
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$, where $$n$$ is the length of s
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-i/solutions/7293735/)_

```python
class Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3:
    def hasSameDigits(self, s: str) -> bool:
        s = list(s)
        length = len(s)
        while length > 2:
            for i in range(length - 1):
                s[i] = str((int(s[i]) + int(s[i+1])) % 10)
            length -= 1
        return s[0] == s[1]
```
