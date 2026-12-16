[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3536 — Maximum Product of Two Digits (Python)

## 📖 Problem Statement

You are given a positive integer `n`.

Return the **maximum** product of any two digits in `n`.

**Note:** You may use the **same** digit twice if it appears more than once in `n`.

**Example 1:**

**Input:** n = 31

**Output:** 3

**Explanation:**

  * The digits of `n` are `[3, 1]`.
  * The possible products of any two digits are: `3 * 1 = 3`.
  * The maximum product is 3.



**Example 2:**

**Input:** n = 22

**Output:** 4

**Explanation:**

  * The digits of `n` are `[2, 2]`.
  * The possible products of any two digits are: `2 * 2 = 4`.
  * The maximum product is 4.



**Example 3:**

**Input:** n = 124

**Output:** 8

**Explanation:**

  * The digits of `n` are `[1, 2, 4]`.
  * The possible products of any two digits are: `1 * 2 = 2`, `1 * 4 = 4`, `2 * 4 = 8`.
  * The maximum product is 8.



**Constraints:**

  * `10 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3536_MaximumProductOfTwoDigits_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3536_maximum_product_of_two_digits/Solution3536_MaximumProductOfTwoDigits_Approach1_test.py) · [`Solution3536_MaximumProductOfTwoDigits_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3536_maximum_product_of_two_digits/Solution3536_MaximumProductOfTwoDigits_Approach2_test.py) · [`Solution3536_MaximumProductOfTwoDigits_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3536_maximum_product_of_two_digits/Solution3536_MaximumProductOfTwoDigits_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3536_MaximumProductOfTwoDigits_Approach1.py`](./Solution3536_MaximumProductOfTwoDigits_Approach1.py)

```python
class Solution3536_MaximumProductOfTwoDigits_Approach1:
    def maxProduct(self, n: int) -> int:
        first, second = 0, 0
        while n > 0:
            x = n % 10
            if x > first:
                first, second = x, first
            elif x > second:
                second = x
            n //= 10
        return first * second
```

### 🐍 Python 2: Maximum Product of Two Digits | Bit Manipulation | Beats 100% — [`Solution3536_MaximumProductOfTwoDigits_Approach2.py`](./Solution3536_MaximumProductOfTwoDigits_Approach2.py)

#### 📝 Explanation

**Approach 1: Single-Pass Max Tracking**

We isolate the $digits$ while tracking the $two~largest$ values we find.
Then, we compute the $final~product$ using the top $two$ elements,

---

**Approach 2: Bit manipulation**

**Intuition**

We use a single $64-bit$ integer as a $frequency~table$ for the digits.

Each digit is assigned a $4-bit$ block, allowing us to store its frequency independently.

> Since a single digit frequency can be up to $9$, we need at least $4$ bits to store the data.

<div align=center>

</div>

---
**Digit Extraction**

For each extracted digit $d = n~\%~10$, we increase its counter by adding:

$$
\begin{aligned}
1 \ll (4\times d).
\end{aligned}
$$

---

**Example**

<div align=center>

</div>

---

**Maximum Product**

After extracting all digits, the highest set bit belongs to the largest digit that appears in the number.

We extract this digit using it's $bit~length$ or (bit_width),
<div align=center>

then dividing it with $4:$

</div>

---
We then remove one occurrence of that digit by subtracting $1 \ll (4\times d)$.
and repeat the same process to obtain the second largest digit.

<div align=center>

</div>

Finally, $return$ the product of these two digits.

$$
\begin{aligned}
ans &= max_1 \times max_2= 64
\end{aligned}
$$

---

**Alternatively, we can use a  2 "Hash Set" approach**

**Time Complexity:** $O(\log_{10} n)$
**Space Complexity:** $O(1)$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-two-digits/solutions/8418021/)_

```python
class Solution3536_MaximumProductOfTwoDigits_Approach2:
    def maxProduct(self, n: int) -> int:
        max1 = max2 = 0

        while n:
            d = n % 10
            if d >= max1:
                max2 = max1
                max1 = d
            elif d > max2:
                max2 = d
            n //= 10

        return max1 * max2
```

### 🐍 Python 3: Python3 ||  2 lines, nlargest || T/S: 99% / 99% — [`Solution3536_MaximumProductOfTwoDigits_Approach3.py`](./Solution3536_MaximumProductOfTwoDigits_Approach3.py)

#### 📝 Explanation

Rather than do a sort, we could iterate through the list and just keep track of the two greatest digits encountered. And rather than do the iteration, we could have *nlargest*() do that for us. So... let's do that.

[https://leetcode.com/problems/maximum-product-of-two-digits/submissions/1625347486/](https://leetcode.com/problems/maximum-product-of-two-digits/submissions/1625347486/)

I could be wrong, but I think that time complexity is *O*(log  *N*) and space complexity is *O*(log *N*), in which *N* ~ `n`. (Note the number of decimal digits in `n` ~ `log n`)

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-two-digits/solutions/6714317/)_

```python
class Solution3536_MaximumProductOfTwoDigits_Approach3:
    def maxProduct(self, n: int) -> int:

       digit1, digit2 = nlargest(2, list(map(int, str(n))))

       return digit1 * digit2
```
