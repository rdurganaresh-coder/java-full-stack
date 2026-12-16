[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #231 — Power of Two (Python)

## 📖 Problem Statement

Given an integer `n`, return _`true` if it is a power of two. Otherwise, return `false`_.

An integer `n` is a power of two, if there exists an integer `x` such that `n == 2^x`.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** true
    **Explanation:** 2^0 = 1
    

**Example 2:**
    
    
    **Input:** n = 16
    **Output:** true
    **Explanation:** 2^4 = 16
    

**Example 3:**
    
    
    **Input:** n = 3
    **Output:** false
    

**Constraints:**

  * `-2^31 <= n <= 2^31 - 1`



**Follow up:** Could you solve it without loops/recursion?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0231_PowerOfTwo_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0231_power_of_two/Solution0231_PowerOfTwo_Approach1_test.py) · [`Solution0231_PowerOfTwo_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0231_power_of_two/Solution0231_PowerOfTwo_Approach2_test.py) · [`Solution0231_PowerOfTwo_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0231_power_of_two/Solution0231_PowerOfTwo_Approach3_test.py)

### 🐍 Python 1: One simple trick || Beats 100% — [`Solution0231_PowerOfTwo_Approach1.py`](./Solution0231_PowerOfTwo_Approach1.py)

#### 📝 Explanation

<details>
<summary><small>SEE ALSO: (log2, Recursion, count setBits)</small></summary>

<br>

$\text{- LOGARITHM OF 2:}$

* The base-$2$ logarithm, represents the exponent needed for $2^x = n$.
* If $n$ is a power of two, the result will be an integer.
* Checking $(\log_2 n) \% 1 = 0$ verifies that the result is an integer, confirming that $n$ is a power of two.

---
$\text{- RECURSION:}$

* The recursion divides the number by $2$ repeatedly until it reaches $1$.
* If the number becomes less than $1$ or is not divisible by $2$, it is not a power of two.
* The base case is when the number equals $1$, which confirms it is a power of two.

---

$\text{- COUNT SETBITS == 1:}$

* A power of two has exactly one bit set to $1$ in its binary representation
* Counting the number of $1$ bits and checking if it equals $1$ confirms the number is a power of two.
* If more than one $1$ bit exists, the number cannot be a power of two.

</details>

---
$\text{- BIT MANIPULATION:}$

---
In binary representation, powers of two have a distinctive property:

If $n$ is a power of two, it contain $exactly~one~bit$ set to $1$:

$$
\begin{aligned}
\color{lightgreen}1 &= 2^0 → \color{lightgreen}~~1_2 &&& \color{lightgreen}4 &= 2^2 → \color{lightgreen}~~100_2
 &&& \color{lightgreen}16 &= 2^4 → \color{lightgreen}~~10000_2

\\
\color{lightgreen}2 &= 2^1 → \color{lightgreen}10_2 &&& \color{lightgreen}8 &= 2^3 → \color{lightgreen}1000_2
 &&& \color{lightgreen}32 &= 2^5 → \color{lightgreen}100000_2

\end{aligned}
$$

then, if we perform $n - 1$, it will flip the $n$.

$$
\begin{aligned}
\color{lightgreen}3 &= 2^2 -1 → \color{lightgreen}~~011_2 &&& \color{lightgreen}15 &= 2^4-1 → \color{lightgreen}~~01111_2\\
\color{lightgreen}7 &= 2^3-1 → \color{lightgreen}0111_2 &&& \color{lightgreen}31 &= 2^5-1 → \color{lightgreen}011111_2

\end{aligned}
$$

This unique pattern allows us to detect powers of two efficiently using bitwise operations.

---
<div align=center>

ok, so let's discuss this important property to check if $n$ is a power of two:

$$
n~&~(n-1) \stackrel{?}= 0
$$

</div>

---

$\text{EXAMPLES:}$
<div align=center>

</div>

---
Additionally, we must check that $n > 0$ because:

* Powers of two are positive numbers.
* The method $n~\&~(n-1)$ would return zero for $n = 0$ (which is not a power of two).

---

* **Time Complexity:** $O(1)$
* **Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/power-of-two/solutions/7059233/)_

```python
class Solution0231_PowerOfTwo_Approach1:
    def isPowerOfTwo(self, n: int) -> bool:
        return n > 0 and (math.log2(n) % 1 == 0)
```

### 🐍 Python 2: 9 ways of 1-liner||0ms — [`Solution0231_PowerOfTwo_Approach2.py`](./Solution0231_PowerOfTwo_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
There are many ways of 1-line codes!
Both C++ & Python  codes.

Try [Leetcode 338. Counting Bits](https://leetcode.com/problems/counting-bits/solutions/3986169/easy-c-python-bit-manipulations-welcome-for-tricks/)
**Approach**

<!-- Describe your approach to solving the problem. -->
Assume that $n>0$ otherwise return false.
1. if N=$2^{30}$ is divisible by n $\implies$ $n=2^b$ for some $b$
2. Use __builtin_popcount
3. Use bitset::count
4. Use n&(n-1)==0
5. Since C++20, there are new functions which can solve this question. Just try countl_zero & countr_zero
6. Use log2
7. Use __builtin_clz
8. Use popcount
9. Use bit_ceil
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Some $O(1)$
At most $O(\log n)
$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code using N%n==0**

**Code using __builtin_popcount**

**Code using bitset**

**using n&(n-1)==0**

**C++ countl_zero & countr_zero**

**using log2**

**C++ log2 variant**

**Py3 bit_count|C++ popcount**

**C++ bit_ceil**

_Explanation source: [original post](https://leetcode.com/problems/power-of-two/solutions/7059312/)_

```python
class Solution0231_PowerOfTwo_Approach2:
    def isPowerOfTwo(self, n: int) -> bool:
        return n>0 and (1<<30)%n==0
```

### 🐍 Python 3: 🔥🚀 Simple trick💡Most Easiest 🧩 100% Runtime Beat 🚀| Power of Two Check | Bitwise Magic in O(1)⚡ — [`Solution0231_PowerOfTwo_Approach3.py`](./Solution0231_PowerOfTwo_Approach3.py)

#### 📝 Explanation

**💡 Intuition**

A number is a **power of two** if it can be written as:

1, 2, 4, 8, 16, 32, ...

In binary, these numbers look like:

1 -> 0001
2 -> 0010
4 -> 0100
8 -> 1000

Key idea:
- There is **exactly one `1` bit** in the binary form.
- Subtracting `1` flips that `1` to `0` and all lower bits to `1`.
- Performing `n & (n - 1)` will result in `0` **only for powers of two**.

---

**🛠 Approach**

1. If `n <= 0`, return `false` (zero and negatives are not powers of two).
2. Use the condition:

(n & (n - 1)) == 0

- This removes the only `1` bit in `n`.
- If the result is `0`, it means `n` had exactly one set bit.

---

**🧩 Examples**

| n   | Binary  | n-1  | Binary of n-1 | n & (n-1) | Result |
|-----|---------|------|---------------|-----------|--------|
| 1   | 0001    | 0    | 0000          | 0000      | ✅ true |
| 2   | 0010    | 1    | 0001          | 0000      | ✅ true |
| 3   | 0011    | 2    | 0010          | 0010      | ❌ false |
| 4   | 0100    | 3    | 0011          | 0000      | ✅ true |
| 6   | 0110    | 5    | 0101          | 0100      | ❌ false |
| 8   | 1000    | 7    | 0111          | 0000      | ✅ true |

---

**⏱ Complexity**

- **Time Complexity:** `O(1)` – Single bitwise operation.
- **Space Complexity:** `O(1)` – No extra memory used.

---

_Explanation source: [original post](https://leetcode.com/problems/power-of-two/solutions/7059404/)_

```python
class Solution0231_PowerOfTwo_Approach3:
    def isPowerOfTwo(self, n: int) -> bool:
        return n > 0 and (n & (n - 1)) == 0
```
