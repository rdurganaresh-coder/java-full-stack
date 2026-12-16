[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1734 — Decode XORed Permutation (Python)

## 📖 Problem Statement

There is an integer array `perm` that is a permutation of the first `n` positive integers, where `n` is always **odd**.

It was encoded into another integer array `encoded` of length `n - 1`, such that `encoded[i] = perm[i] XOR perm[i + 1]`. For example, if `perm = [1,3,2]`, then `encoded = [2,1]`.

Given the `encoded` array, return _the original array_ `perm`. It is guaranteed that the answer exists and is unique.

**Example 1:**
    
    
    **Input:** encoded = [3,1]
    **Output:** [1,2,3]
    **Explanation:** If perm = [1,2,3], then encoded = [1 XOR 2,2 XOR 3] = [3,1]
    

**Example 2:**
    
    
    **Input:** encoded = [6,5,4,6]
    **Output:** [2,4,1,5,3]
    

**Constraints:**

  * `3 <= n < 10^5`
  * `n` is odd.
  * `encoded.length == n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1734_DecodeXoredPermutation_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1734_decode_xored_permutation/Solution1734_DecodeXoredPermutation_Approach1_test.py) · [`Solution1734_DecodeXoredPermutation_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1734_decode_xored_permutation/Solution1734_DecodeXoredPermutation_Approach2_test.py) · [`Solution1734_DecodeXoredPermutation_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1734_decode_xored_permutation/Solution1734_DecodeXoredPermutation_Approach3_test.py)

### 🐍 Python 1: 🍒 Psst, Senpai... XOR Knows the First Number! (๑>◡<๑)  — [`Solution1734_DecodeXoredPermutation_Approach1.py`](./Solution1734_DecodeXoredPermutation_Approach1.py)

#### 📝 Explanation

Umm... so our permutation is hidden inside a few XOR clues, but there's a neat little way to bring it back! (๑˃ᴗ˂)ﻭ

We know `encoded[i] = perm[i] ^ perm[i + 1]`, and `perm` contains every number from `1` to `n`, where `n` is odd. We only need to recover the **first element**; after that, the rest is easy.

**🍄 Key Observation**

- `full` = XOR of all integers from `1` to `n`.
- `tail` = XOR of `encoded[1]`, `encoded[3]`, `encoded[5]`, ...

The odd-indexed entries are disjoint pairs: `(perm[1] ^ perm[2])`, `(perm[3] ^ perm[4])`, and so on. Together, they contain every element **except `perm[0]`**.

Because equal numbers cancel under XOR (`x ^ x = 0`):

`perm[0] = full ^ tail`

That's our missing first number! Then reconstruct the rest using `perm[i + 1] = perm[i] ^ encoded[i]`.

**🏯 Approach**

1. Compute the original length `n = encoded.length + 1`.
2. Calculate `full` from `1..n` and `tail` from odd indices of `encoded`.
3. Set `perm[0] = full ^ tail`.
4. Decode each following element from the previous one. And we're done~!

**Example:** `encoded = [3, 1]`

`full = 1 ^ 2 ^ 3 = 0`, `tail = 1`, so `perm[0] = 1`. Continuing gives **`[1, 2, 3]`**.

**🍎 Complexity**

- **Time:** `O(n)` — a constant number of linear passes.
- **Space:** `O(n)` for the returned permutation, or `O(1)` auxiliary space.

**🍒 Code**

_Explanation source: [original post](https://leetcode.com/problems/decode-xored-permutation/solutions/8606584/)_

```python
class Solution1734_DecodeXoredPermutation_Approach1:
  def decode(self, encoded: List[int]) -> List[int]:
    n = len(encoded) + 1
    full = tail = 0

    for i in range(1, n + 1):
      full ^= i
    for i in range(1, n - 1, 2):
      tail ^= encoded[i]

    perm = [0] * n
    perm[0] = full ^ tail

    for i in range(n - 1):
      perm[i + 1] = perm[i] ^ encoded[i]

    return perm
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution1734_DecodeXoredPermutation_Approach2.py`](./Solution1734_DecodeXoredPermutation_Approach2.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1.1 - One Line**

Time complexity: $$O(n)$$. Space complexity: $$O(1)$$ - result is not counted.

**Code #1.2 - Unwrapped**

(Disclaimer 2: all code above is just a product of fantasy, it is not claimed to be perfect oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/decode-xored-permutation/solutions/5177815/)_

```python
class Solution1734_DecodeXoredPermutation_Approach2:
    def decode(self, e: List[int]) -> List[int]:
        return [*accumulate(e,xor,initial=reduce(xor,chain(e[1::2],range(len(e)+2))))]
```

### 🐍 Python 3: [Most Optimised Solution] - Decode XORed Permutation - Python - XOR Math — [`Solution1734_DecodeXoredPermutation_Approach3.py`](./Solution1734_DecodeXoredPermutation_Approach3.py)

#### 📝 Explanation

**Intuition**

The encoded array hides the permutation using XOR between adjacent elements. Brute forcing permutations is pointless and slow. The trick is realizing that XOR has cancellation properties and the permutation contains numbers from 1 to n exactly once. If we can find the first element of the permutation, the rest becomes a simple forward decode.

**Approach**

**Solution 1: Direct XOR Expansion (Naive)**

This idea decodes elements sequentially but still needs a way to determine the first element.

1. Assume perm[0] is known.

2. Use the relation: perm[i+1] = perm[i] ^ encoded[i].

3. Build the permutation forward.

The problem is not decoding, it is finding perm[0]. Without a smart way to compute it, this approach is incomplete.

**Solution 2: Optimized XOR Math (Optimal)**

This is the solution implemented in the code.

Key observations:

- perm is a permutation of numbers from 1 to n.

- XOR of numbers from 1 to n follows a fixed pattern based on n % 4.

- XORing encoded elements at odd indices cancels out most values and helps isolate perm[0].

Steps:

1. Compute total XOR of numbers from 1 to n using the n % 4 pattern.

2. XOR all encoded values at odd indices only.

3. XOR the two results to get perm[0].

4. Use the relation perm[i+1] = perm[i] ^ encoded[i] to build the rest of the permutation.

Small visualization:

encoded = [a^b, b^c, c^d]

odd index XOR = encoded[1] = b^c

total XOR = a^b^c^d

perm[0] = total XOR ^ odd index XOR = a

Why this works:

- XOR removes duplicates cleanly.

- Odd index selection avoids collapsing perm[0].

- No guessing involved.

This avoids brute force entirely and relies purely on math.

**Complexity**

**Solution 1: Naive Decoding**

Time Complexity: O(n)

Space Complexity: O(n)

Incomplete without a way to find perm[0].

**Solution 2: Optimized XOR Math**

Time Complexity: O(n)

Space Complexity: O(n)

Solution 2 is optimal. It is clean, deterministic, and leverages the structure of the problem instead of brute forcing.

_Explanation source: [original post](https://leetcode.com/problems/decode-xored-permutation/solutions/7486212/)_

```python
class Solution1734_DecodeXoredPermutation_Approach3:
    def decode(self, encoded: List[int]) -> List[int]:
        #Solution1
        n = len(encoded)+1
        perm = []
        total = 0
        for i in range(1, n+1):
            total ^= i
        #finding the perm[0]
        oddIndexTotal = 0
        for oddIndex in range(1, len(encoded), 2):
            oddIndexTotal ^=encoded[oddIndex]

        perm.append(total ^ oddIndexTotal)
        for j in range(len(encoded)):
            perm.append(perm[j] ^ encoded[j])
        return perm
```
