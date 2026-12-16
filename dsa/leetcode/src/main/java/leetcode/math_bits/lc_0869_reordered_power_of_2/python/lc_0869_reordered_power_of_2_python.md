[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #869 — Reordered Power of 2 (Python)

## 📖 Problem Statement

You are given an integer `n`. We reorder the digits in any order (including the original order) such that the leading digit is not zero.

Return `true` _if and only if we can do this so that the resulting number is a power of two_.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** true
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** false
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0869_ReorderedPowerOf2_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0869_reordered_power_of_2/Solution0869_ReorderedPowerOf2_Approach1_test.py) · [`Solution0869_ReorderedPowerOf2_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0869_reordered_power_of_2/Solution0869_ReorderedPowerOf2_Approach2_test.py) · [`Solution0869_ReorderedPowerOf2_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0869_reordered_power_of_2/Solution0869_ReorderedPowerOf2_Approach3_test.py)

### 🐍 Python 1: Clever trick || Digit Signature Matching || Prime Factorization Hashing — [`Solution0869_ReorderedPowerOf2_Approach1.py`](./Solution0869_ReorderedPowerOf2_Approach1.py)

#### 📝 Explanation

or simply:

---

The main idea here is pretty straightforward:
-  if we can rearrange digits of $n$ to get a power of $2$, then $n$ and that power of $2$ must have exactly the same digits (just in different order).

---
Instead of generating all possible permutations of $n$ (which would be expensive), we use a clever trick:

* Normalize by sorting the digits of each number into a string.
* If two numbers have the same digits, their sorted digit strings will be identical.

---
1. first, we convert $n$ into a sorted digit string. $(target~pattern)$
2. Go through all powers of $2$ and check if any of them have the same sorted digit pattern
3. Since $n ≤ 10^9$, we only need to check $2^0$ through $2^{30}$ (because $2^{30} > 10^9$)

---

Let's walk through some examples:
- $n = 46$: sorted digits = "46"
  - $2^6 = 64$: sorted digits = "46" → $\color{lightgreen}\text{Match! Return True}$

  ---

- $n = 522$: sorted digits = "225"
  - $2^5 = 32$: sorted digits = "23" → No match
  - $2^7 = 128:$ sorted digits = "128" → No match
  . . .
  - $2^9 = 512:$ sorted digits = "125" → No match
  . . .
  - $2^{12} = 4096:$ sorted digits = "0469" → No match
  - Keep checking...  → $\color{orange}\text{none match, so return False}$

  ---
- $n = 1$: sorted digits = "1"
  - $2^0 = 1$: sorted digits = "1" →  $\color{lightgreen}\text{Match! Return True}$

Essentially... we don't need to actually generate permutations, instead we just need to check if the "digit signature" matches any power of $2$.

---
$$\large\color{pink}\textbf{Prime Factorization Hashing}:$$

- This approach avoids $sorting$ altogether, and using only constant space.

- Similar to previous approach, we want to make a unique $signature$ for any integer’s digit composition.

- This time, we use a prime number mapping for digits $0–9$ to generate a unique multiplicative signature.

* then, we compare the digit signature of the input number with the signatures of all powers of two up to $2^{30}$ to check for digit reordering equivalence.

or simply:

---

$\color{lightgreen}\large\textbf{Complexity:}$
$$
\begin{aligned}
& &&\textbf{Sort and Match}&&& &\textbf{Precomputed}&&& &\textbf{PF Hashing}\\\\
&\textbf{Time}: && ~~O(\log n)&&& & O(1)&&& & O(1)
\end{aligned}
$$

_Explanation source: [original post](https://leetcode.com/problems/reordered-power-of-2/solutions/7062566/)_

```python
class Solution0869_ReorderedPowerOf2_Approach1:
    def reorderedPowerOf2(self, n: int) -> bool:
        def count_digits(x):
            return ''.join(sorted(str(x)))

        target = count_digits(n)

        for i in range(31):
            if count_digits(1 << i) == target:
                return True
        return False
```

### 🐍 Python 2: Solution of the day — [`Solution0869_ReorderedPowerOf2_Approach2.py`](./Solution0869_ReorderedPowerOf2_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/reordered-power-of-2/solutions/7063335/)_

```python
class Solution0869_ReorderedPowerOf2_Approach2:
    def reorderedPowerOf2(self, n: int) -> bool:
        def count_digits(num):
            # Counts the frequency of each digit in a number
            counts = [0] * 10
            if num == 0:  # Handle the case of 0 specifically if it could be an input (though constraints say n >= 1)
                counts[0] = 1
                return tuple(counts)

            while num > 0:
                counts[num % 10] += 1
                num //= 10
            return tuple(counts)

        n_counts = count_digits(n)

        # Iterate through powers of 2
        # 2^0 = 1, up to 2^29 (since 2^30 > 10^9)
        for i in range(30): 
            power_of_two = 1 << i  # This is equivalent to 2**i
            if count_digits(power_of_two) == n_counts:
                return True

        return False
```

### 🐍 Python 3: Simple O(1) Solution Without Backtracking Or Recursion 😃😎😎 — [`Solution0869_ReorderedPowerOf2_Approach3.py`](./Solution0869_ReorderedPowerOf2_Approach3.py)

#### 📝 Explanation

**Approach**

1. Precompute all powers of 2 up to $2^{29}$ It is enough beacuse 2 power 30 has 10 digits that is out of our constraints.
2. Convert `n` to a string and store its digit frequency.
3. Filter powers of 2 to only those with the same number of digits as `n` . Here same number of digits is mandatory because we cannot keep leading zeros according to the question description.
4. For each filtered power, count its digit frequency.
5. If any power’s frequency matches `n`’s frequency, return `True`.
6. If no match is found after all checks, return `False`.
7. Digit frequency comparison avoids generating all permutations.
8. Time complexity is small since powers of 2 are limited.

**Complexity**

- Time complexity:
O(1)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/reordered-power-of-2/solutions/7063208/)_

```python
class Solution0869_ReorderedPowerOf2_Approach3:
    # Please Read Approach for easier Understanding
    def reorderedPowerOf2(self, n: int) -> bool:
        powers=[]
        for i in range(30):
            powers.append(2**i)
        n=str(n)
        l=len(n)
        possible=[]
        real_count=defaultdict(int)
        check_count=defaultdict(int)
        for i in range(l):
            real_count[n[i]]+=1
        for power in powers:
            if len(str(power))==l:
                possible.append(power)
        for power in possible:
            check_count=defaultdict(int)
            power=str(power)
            for i in range(len(power)):
                check_count[power[i]]+=1
            if check_count==real_count:
                return True
        return False
```
