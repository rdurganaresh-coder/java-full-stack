[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3014 — Minimum Number of Pushes to Type Word I (Python)

## 📖 Problem Statement

You are given a string `word` containing **distinct** lowercase English letters.

Telephone keypads have keys mapped with **distinct** collections of lowercase English letters, which can be used to form words by pushing them. For example, the key `2` is mapped with `["a","b","c"]`, we need to push the key one time to type `"a"`, two times to type `"b"`, and three times to type `"c"` _._

It is allowed to remap the keys numbered `2` to `9` to **distinct** collections of letters. The keys can be remapped to **any** amount of letters, but each letter **must** be mapped to **exactly** one key. You need to find the **minimum** number of times the keys will be pushed to type the string `word`.

Return _the**minimum** number of pushes needed to type _`word` _after remapping the keys_.

An example mapping of letters to keys on a telephone keypad is given below. Note that `1`, `*`, `#`, and `0` do **not** map to any letters.

![](../java/images/lc_3014_minimum_number_of_pushes_to_type_word_i_img1.png)

**Example 1:**

![](../java/images/lc_3014_minimum_number_of_pushes_to_type_word_i_img2.png)
    
    
    **Input:** word = "abcde"
    **Output:** 5
    **Explanation:** The remapped keypad given in the image provides the minimum cost.
    "a" -> one push on key 2
    "b" -> one push on key 3
    "c" -> one push on key 4
    "d" -> one push on key 5
    "e" -> one push on key 6
    Total cost is 1 + 1 + 1 + 1 + 1 = 5.
    It can be shown that no other mapping can provide a lower cost.
    

**Example 2:**

![](../java/images/lc_3014_minimum_number_of_pushes_to_type_word_i_img3.png)
    
    
    **Input:** word = "xycdefghij"
    **Output:** 12
    **Explanation:** The remapped keypad given in the image provides the minimum cost.
    "x" -> one push on key 2
    "y" -> two pushes on key 2
    "c" -> one push on key 3
    "d" -> two pushes on key 3
    "e" -> one push on key 4
    "f" -> one push on key 5
    "g" -> one push on key 6
    "h" -> one push on key 7
    "i" -> one push on key 8
    "j" -> one push on key 9
    Total cost is 1 + 2 + 1 + 2 + 1 + 1 + 1 + 1 + 1 + 1 = 12.
    It can be shown that no other mapping can provide a lower cost.
    

**Constraints:**

  * `1 <= word.length <= 26`
  * `word` consists of lowercase English letters.
  * All letters in `word` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3014_minimum_number_of_pushes_to_type_word_i/Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1_test.py) · [`Solution3014_MinimumNumberOfPushesToTypeWordI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3014_minimum_number_of_pushes_to_type_word_i/Solution3014_MinimumNumberOfPushesToTypeWordI_Approach2_test.py) · [`Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3014_minimum_number_of_pushes_to_type_word_i/Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1.py`](./Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1.py)

```python
class Solution3014_MinimumNumberOfPushesToTypeWordI_Approach1:
    def minimumPushes(self, word: str) -> int:
        return sum(i // 8 + 1 for i in range(len(word)))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3014_MinimumNumberOfPushesToTypeWordI_Approach2.py`](./Solution3014_MinimumNumberOfPushesToTypeWordI_Approach2.py)

```python
class Solution3014_MinimumNumberOfPushesToTypeWordI_Approach2:
    def minimumPushes(self, word: str) -> int:
        n = len(word)
        m = (n - 1) // 8 + 1
        return m * (m - 1) * 4 + (n - (m - 1) * 8) * m
```

### 🐍 Python 3:  Bit Manipulation + Math || Greedy || Beats 100% — [`Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3.py`](./Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3.py)

#### 📝 Explanation

---

**Intuition**

Since every character in the word is $distinct$, each letter is typed exactly $once$.

To $minimize$ the total number of pushes:
- We assign the first $8$ letters to require $1$ push,
- The next $8$ letters to require $2$ pushes, and so on...

**Example**

<div align=center>

</div>

---
Therefore, we can partition the word into groups of $8$ letters, where the $k$-th group requires $k+1$ pushes per letter.

Let

$$
\begin{aligned}
q&=\left\lfloor\frac{n}{8}\right\rfloor ,\\
r&=n\bmod8
\end{aligned}
$$

> where $n$ is the length of the word.

---

The first $q$ complete groups contribute:

$$
\begin{aligned}
push&=8\underbrace{(1+2+3\cdots+q)}_{triangular~num}\\
&=8\times\frac{q(q+1)}{2}\\
&=4q(q+1),
\end{aligned}
$$
and the remaining $r$ letters contribute:

$$
\begin{aligned}
r(q+1).
\end{aligned}
$$

---
Thus, the answer is:

$$
\begin{aligned}
push&=4q(q+1)+r(q+1)\\

\end{aligned}
$$

Simplify by factoring out $q+1$:
$$
\begin{aligned}
push&=\boxed{(4q+r)(q+1)}.
\end{aligned}
$$

---
>Since 8 is a power of $2$ ($2^3$), we can use bitwise operations instead of standard math operators to calculate the quotient and remainder.

$$
\begin{aligned}
q&=\left\lfloor\frac{n}{8}\right\rfloor &&&&\longrightarrow& n \gg 3\\
r&=n\bmod8  &&&&\longrightarrow& n~\&~7
\end{aligned}
$$
>

**Time Complexity:** $O(1)$
**Space Complexity:** $O(1)$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-i/solutions/8429253/)_

```python
class Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3:
    def minimumPushes(self, A: str) -> int:
        q, r = divmod(len(A), 8)
        return ((q << 2) + r) * (q + 1)
```
