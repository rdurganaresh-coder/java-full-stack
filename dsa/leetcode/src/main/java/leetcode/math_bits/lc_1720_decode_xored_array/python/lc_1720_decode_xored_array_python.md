[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1720 — Decode XORed Array (Python)

## 📖 Problem Statement

There is a **hidden** integer array `arr` that consists of `n` non-negative integers.

It was encoded into another integer array `encoded` of length `n - 1`, such that `encoded[i] = arr[i] XOR arr[i + 1]`. For example, if `arr = [1,0,2,1]`, then `encoded = [1,2,3]`.

You are given the `encoded` array. You are also given an integer `first`, that is the first element of `arr`, i.e. `arr[0]`.

Return _the original array_ `arr`. It can be proved that the answer exists and is unique.

**Example 1:**
    
    
    **Input:** encoded = [1,2,3], first = 1
    **Output:** [1,0,2,1]
    **Explanation:** If arr = [1,0,2,1], then first = 1 and encoded = [1 XOR 0, 0 XOR 2, 2 XOR 1] = [1,2,3]
    

**Example 2:**
    
    
    **Input:** encoded = [6,2,7,3], first = 4
    **Output:** [4,2,0,7,4]
    

**Constraints:**

  * `2 <= n <= 10^4`
  * `encoded.length == n - 1`
  * `0 <= encoded[i] <= 10^5`
  * `0 <= first <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1720_DecodeXoredArray_test.py`](../../../../../../test/python/math_bits/lc_1720_decode_xored_array/Solution1720_DecodeXoredArray_test.py)

### 🐍 Python 1: 😼 O(n) Undo XOR with XOR; Important Concept: Beginner Friendly; — [`Solution1720_DecodeXoredArray.py`](./Solution1720_DecodeXoredArray.py)

#### 📝 Explanation

If XOR is new to you, check out my detailed explanation first: [XOR explained](https://leetcode.com/problems/missing-number/solutions/8541930/on-time-o1-space-using-xor-or-gauss-sum-it2jx/?envType=problem-list-v2&envId=0eprpq4v). This problem only needs two of its properties.

**Idea**

We know `arr[0]` and every `encoded[i]`. The goal is to get `arr[i + 1]` out of the equation

$$encoded[i] = arr[i] \oplus arr[i + 1]$$

With addition we would subtract `arr[i]` on both sides. XOR is its own inverse, so we XOR both sides with `arr[i]` instead:

$$arr[i] \oplus encoded[i] = arr[i] \oplus arr[i] \oplus arr[i + 1]$$

Using the two properties from the explanation:

- $a \oplus a = 0$, so $arr[i] \oplus arr[i]$ disappears
- $a \oplus 0 = a$, so only $arr[i + 1]$ is left

$$arr[i + 1] = encoded[i] \oplus arr[i]$$

Every element only depends on the one before it. Starting from `first`, we can decode the whole array from left to right.

Trace for Example 2, `encoded = [6,2,7,3]`, `first = 4`:

| `i` | `encoded[i - 1]` | `arr[i - 1]` | `arr[i]` |
| :---: | :---: | :---: | :---: |
| $0$ |  |  | $4$ |
| $1$ | $6$ | $4$ | $6 \oplus 4 = 2$ |
| $2$ | $2$ | $2$ | $2 \oplus 2 = 0$ |
| $3$ | $7$ | $0$ | $7 \oplus 0 = 7$ |
| $4$ | $3$ | $7$ | $3 \oplus 7 = 4$ |

The same first step bit by bit. Each result bit is $1$ exactly where the two input bits differ:

| Value | Bit 2 | Bit 1 | Bit 0 |
| --- | :---: | :---: | :---: |
| `encoded[0]` $= 6$ | $1$ | $1$ | $0$ |
| `arr[0]` $= 4$ | $1$ | $0$ | $0$ |
| **`arr[1]`** $= 2$ | $\mathbf{0}$ | $\mathbf{1}$ | $\mathbf{0}$ |

**1 Decoding with XOR**

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$ extra, apart from the output array

_Note: `n` here is `encoded.length`, so `arr` has one more element than `encoded`. The loop starts at $1$ because `arr[0]` is already known._

**Follow-up questions**

Wanna practice these concepts? Try one of these questions:
 - [136. Single Number](https://leetcode.com/problems/single-number?envType=problem-list-v2&envId=0eprpq4v)
 - [268. Missing Number](https://leetcode.com/problems/missing-number?envType=problem-list-v2&envId=0eprpq4v)
 - [389. Find the Difference](https://leetcode.com/problems/find-the-difference?envType=problem-list-v2&envId=0eprpq4v)

Or check out my XOR practice list (feel free to recommend additions):
-> [XOR Practice Playlist](https://leetcode.com/problem-list/0eprpq4v/)

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/decode-xored-array/solutions/8541934/)_

```python
class Solution1720_DecodeXoredArray:
    def decode(self, encoded, first):
        # Intuition: arr[i] = encoded[i - 1] ^ arr[i - 1], XOR undoes XOR
        n = len(encoded)
        arr = [0] * (n + 1)
        arr[0] = first
        for i in range(1, n + 1):
            arr[i] = encoded[i - 1] ^ arr[i - 1]
        return arr
```
