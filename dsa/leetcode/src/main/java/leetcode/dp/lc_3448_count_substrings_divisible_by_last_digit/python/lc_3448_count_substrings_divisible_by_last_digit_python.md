[← Back to Dynamic Programming](../../README.md)

# 🧩 #3448 — Count Substrings Divisible By Last Digit (Python)

## 📖 Problem Statement

You are given a string `s` consisting of digits.

Return the **number** of substrings of `s` **divisible** by their **non-zero** last digit.

**Note** : A substring may contain leading zeros.

**Example 1:**

**Input:** s = "12936"

**Output:** 11

**Explanation:**

Substrings `"29"`, `"129"`, `"293"` and `"2936"` are not divisible by their last digit. There are 15 substrings in total, so the answer is `15 - 4 = 11`.

**Example 2:**

**Input:** s = "5701283"

**Output:** 18

**Explanation:**

Substrings `"01"`, `"12"`, `"701"`, `"012"`, `"128"`, `"5701"`, `"7012"`, `"0128"`, `"57012"`, `"70128"`, `"570128"`, and `"701283"` are all divisible by their last digit. Additionally, all substrings that are just 1 non-zero digit are divisible by themselves. Since there are 6 such digits, the answer is `12 + 6 = 18`.

**Example 3:**

**Input:** s = "1010101010"

**Output:** 25

**Explanation:**

Only substrings that end with digit `'1'` are divisible by their last digit. There are 25 such substrings.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of digits only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach1_test.py`](../../../../../../test/python/dp/lc_3448_count_substrings_divisible_by_last_digit/Solution3448_CountSubstringsDivisibleByLastDigit_Approach1_test.py) · [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach2_test.py`](../../../../../../test/python/dp/lc_3448_count_substrings_divisible_by_last_digit/Solution3448_CountSubstringsDivisibleByLastDigit_Approach2_test.py) · [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach3_test.py`](../../../../../../test/python/dp/lc_3448_count_substrings_divisible_by_last_digit/Solution3448_CountSubstringsDivisibleByLastDigit_Approach3_test.py)

### 🐍 Python 1: keep remainder count, update as we go over the string — [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach1.py`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach1.py)

#### 📝 Explanation

**Intuition**

Consider a digit `d`. If a substring `s[i..j]` is divisible by `d`:
1. Since `s[0..j] - s[0..i-1]*10^(j-i+1) = s[i..j]`, we know `s[0..j]` and `s[0..i-1]*10^(j-i+1)` must have the same remainder when divided by `d`.
2. So at each position `j`, assume `s[0..j] % d = r`, we just need to know how many prefix of `s[0..j]`, when appended enough `0`s, has the same remainder `r`. This count is the number of substrings ending at `j` that's divisible by `d`.
3. Keep a counter of remainders, `rem_cnt`. Assume at position `j`, we know the remainder count for all the following remainders:

4. when moving to the next position `j+1`, recompute the counter with

5. this way we can keep rolling the `rem_cnt` when going through the array.
6. to compute `s[0..j] % d`, also keep a `prefix_rem`, initially set to `0`, and update `prefix_rem = prefix_rem*10 + int(s[j+1])` when moving from `j` to `j+1`.

So we just need to loop all digits from `1` to `9`, call the above process to sum-up the count of divisible substrings ending at the target digit, and we get our answer.

Note that calling the above algo for all digits is a bit slow (still can pass all test cases). To speedup, we can call the above only on digit `7`, and use other convenient division rules for other digits:
* 1, 2, and 5: any substring ending on these are valid
* 3, 6: sum of digits on the substring need to be divisible by 3
* 4: last 2 digits (and 4 by itself) divisble by 4
* 8: last 3 digits (and 8 by itself, and check last-2 digits by themselves as well) divisble by 4
* 9: sum of digits on the substring divisible by 9
**Complexity**

- Time complexity:
`O(n)`

- Space complexity:
`O(1)`. rem_dict at most has `8` key-value pairs.

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-divisible-by-last-digit/solutions/6397226/)_

```python
class Solution3448_CountSubstringsDivisibleByLastDigit_Approach1:
    def countSubstrings(self, s: str) -> int:
        n = len(s)
        def solve(d):
            rem_cnt = defaultdict(int)
            rem_cnt[0] = 1
            pref_rem = 0
            res = 0
            for i, c in enumerate(s):
                nrc = defaultdict(int)
                for rem, cnt in rem_cnt.items():
                    nrc[rem*10 % d] += cnt
                pref_rem = (pref_rem * 10 + int(c)) % d

                if int(c) == d:
                    res += nrc[pref_rem]

                rem_cnt = nrc
                rem_cnt[pref_rem] += 1

            return res
        res = 0
        for d in range(1, 10):
            res += solve(d)

        return res
```

### 🐍 Python 2: DP Formula Derivation and Intuition | Python — [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach2.py`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach2.py)

#### 📝 Explanation

**Intuition**

Before solving this problem. I would suggest solving these two questions, [974.](https://leetcode.com/problems/subarray-sums-divisible-by-k/description/) and [2950.](https://leetcode.com/problems/number-of-divisible-substrings/)

The main intuition of this problem comes from modulo (%) operator.

**Approach**

Let's talk about a brute force method to obtain the count of all substrings. There are $n(n-1)/2$ substrings are there. If we run an $n^2$ loop, we can obtain all substring boundaries. Then we can convert each substring to a number and then check if its divisible by the last digit. But there is a problem with this approach (other than the obvious $n^2$ complexity)

Due to the sheer size of the array, we will never be able to create the number from a substring. So, first we need to devise a way to compute the remainder of a large number without actually having that number.

**Remainder without 'm'**

Let's assume we have a number $n$ of $d$ digits. The last digit of the number is represented as $n[d]$. Now let's define another number $m = n\times10 + x$. If you notice, you will know $m$ will have $d+1$ digits.

Now, lets assume, we have access to $n\%r = R$ (bear with me here). Our challenge is to obtain $m\%r$ without ever needing to compute $m$.

From modulo operator property, we know that,

$$
m\%r = (n\times 10 + x)\% r\\
= ((n\times10)\%r + x\%r)\%r\\
= ((10\%r\times n\%r)\%r + x \%r)\%r\\
= ((10\%r \times R) \%r + x\%r)\%r\\
= ((10\times R)\%r + x\%r)\%r\\
=(10\times R + x)\%r
$$
This gives us, $m\%r = (10\times R+x)\%r$, which means to compute the remainder of a number $m$ with $r$ we don't need access to $m$ but the remainder of $n$ with $r$ where $n$ is the first $d$ digits of the $m$.

But now we ask, how do we get $R$?
You guessed it, we now say, we have access to $n[1...d-1]\%r$ and obtain $n\%r$ and to obtain $n[1...d-1]\%r$, we say we have access to $n[1...d-2]\%r$ and so on until the first digit of $n$ where we can actually compute $n[1]\%r$ directly.

In conclusion, to obtain modulo of a large number, we can start from the first digit, compute the modulo and then keep going till the last digit to obtain the final answer.

**Our problem**

The formula solves our problem of computing modulo of large numbers, but still our complexity is $n^2$. Can we do better that $O(n^2)$?

**An example**

Lets take an example, $s = ``123"$

We begin by first checking substring "1", we can easily evaluate the remainder of 1 with 1. Here, instead of just checking 1%1, we will check 1%r for all possible values of r which are r=1,2,3,4,5,6,7,8,9. This gives us an array of remainders where the index represents the divisor we used.
In case of 1, we will have:

where, remainders[i] = 1%(i+1).
Now, we will do the same thing of 2,

Now, let's ask ourselfs, what happens if I take the values in `remainders_of_1` as my $R$ (from formula) and compute $(10\times R + 2)\%r$ for all values of $r$?

We will get the module of "12" with all $r$s. Let's call that array `remainders_of_12`.

Now the magic happens, lets move to 3. Like before, we have,

What happens if I take all values from `remainders_of_2` as $R$ and compute our equation? Yes, we get `remainders_of_23`.
But wait, what happens if I do the same but with `remainders_of_12`?
Again, we get `remainders_of_123`.
So, basically, I don't need `remainders_of_1` anymore to obtain all substring remainders ending at '3'.

So far so good. We know, to compute all possible substring remainders ending at index `i` of $s$ is to basically take all remainders at index `i-1` and use them in our equation as $R$`i`.

That's all good, how do we now compute the answer we need?
Simple, we will iterate through all the remainder arrays, check at the `s[i]` index of the remainder array, if its 0 then we increment our counter.

The final counter value is our answer.
Below is an implementation of this idea,

Did we do any better than $O(n^2)$?
Unfortunately no. To compute remainder array for an index `i`, we need to take all remainders array of `i-1` which can be of order $n$. This means, for each index, we need to go through $n$ remainder arrays, leading us to a $O(n^2)$ complexity again.

So all that work was for nothing?
Fortunately, this is how we get our final optimized solution.

If you take a closer look at our algorithm, what we are basically doing is take all possible remainders of `i-1`, using it as $R$ and computing the remainder array for our current index `i`.
But what all possible values of $R$ exists? As each digit can only be 0-9, the remainders are also bounded, [0, 9). Also, if you take a look at all the remainder arrays, you will see we have a lot of repetitive remainders, like 0 two times, 3 six times. And for all those repetitive values, we will have the same answer from our equation.

If that is the case, why do I need to do repetitive work? I can simply save the count of all remainders and use them to compute my new remainders.

How you ask?
If i have remainder 3 four times in index `i-1`, I will have $(10\times3 + s[i])\%r$ four times in index `i`.
This means, if I have a counter array `dp` where `dp[i][m]` is an array of remainders that is obtainder when divided by `m` at index `i`, and `dp[i][m][r]` basically is the count of remainder `r` when divided by `m` at index `i`, then we have,

OR

This is how we land to the DP formulation given in the hints.
Below is a memory optimized implementation of the above approach. The time and space complexity is self explanatory.

Hope this helps.

**Complexity**

- Time complexity: O(10\*10\*n)

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-divisible-by-last-digit/solutions/6443673/)_

```python
class Solution3448_CountSubstringsDivisibleByLastDigit_Approach2:
    def countSubstrings(self, s: str) -> int:
        n = len(s)
        res = 0
        prevDp = [[0] * 10 for _ in range(10)]
        for i in range(n):
            curDp = [[0] * 10 for _ in range(10)]
            for m in range(1, 10):
                curDp[m][int(s[i]) % m] += 1
                for r in range(0, m):
                    curDp[m][(r * 10 + int(s[i])) % m] += prevDp[m][r]

            res += curDp[int(s[i])][0]
            prevDp = curDp

        return res
```

### 🐍 Python 3: Just Math -  Using frequency arrays - Beats 100% — [`Solution3448_CountSubstringsDivisibleByLastDigit_Approach3.py`](./Solution3448_CountSubstringsDivisibleByLastDigit_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-substrings-divisible-by-last-digit/solutions/6396395/)_

```python
class Solution3448_CountSubstringsDivisibleByLastDigit_Approach3:
    def countSubstrings(self, s: str) -> int:
        n = len(s)
        ans = 0

        f3 = [0] * 3
        f9 = [0] * 9
        f6 = [0] * 6
        f7 = [[0] * 7 for _ in range(6)]

        pref3, pref6, pref9, pref7 = 0, 0, 0, 0
        f3[0] = 1
        f6[0] = 1
        f9[0] = 1
        f7[0][0] = 1

        f = [1, 5, 4, 6, 2, 3]  
        for j in range(n):
            d = int(s[j])
            pref3 = (pref3 + d) % 3
            pref6 = (pref6 * 4 + d) % 6
            pref9 = (pref9 + d) % 9
            pref7 = (pref7 * 10 + d) % 7

            if d == 0:
                pass
            elif d in (1, 2, 5):
                ans += (j + 1)
            elif d == 3:
                ans += f3[pref3]
            elif d == 6:
                needed = pref6  
                for r in range(6):
                    if (4 * r) % 6 == needed:
                        ans += f6[r]
            elif d == 9:
                ans += f9[pref9]
            elif d == 7:
                for r in range(6):
                    t = (j + 1 - r) % 6  
                    needed = (pref7 * f[t]) % 7
                    ans += f7[r][needed]
            elif d == 4:
                contrib = 1
                if j >= 1:
                    if int(s[j - 1:j + 1]) % 4 == 0:
                        contrib += j
                ans += contrib
            elif d == 8:
                contrib = 1 
                if j >= 1:
                    if int(s[j - 1:j + 1]) % 8 == 0:
                        contrib += 1 
                if j >= 2:
                    if int(s[j - 2:j + 1]) % 8 == 0:
                        contrib += (j - 1)
                ans += contrib

            f3[pref3] += 1
            f6[pref6] += 1
            f9[pref9] += 1
            f7[(j + 1) % 6][pref7] += 1

        return ans
```
