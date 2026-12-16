[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2433 — Find The Original Array of Prefix Xor (Python)

## 📖 Problem Statement

You are given an **integer** array `pref` of size `n`. Find and return _the array_`arr` _of size_`n` _that satisfies_ :

  * `pref[i] = arr[0] ^ arr[1] ^ ... ^ arr[i]`.



Note that `^` denotes the **bitwise-xor** operation.

It can be proven that the answer is **unique**.

**Example 1:**
    
    
    **Input:** pref = [5,2,0,3,1]
    **Output:** [5,7,2,3,2]
    **Explanation:** From the array [5,7,2,3,2] we have the following:
    - pref[0] = 5.
    - pref[1] = 5 ^ 7 = 2.
    - pref[2] = 5 ^ 7 ^ 2 = 0.
    - pref[3] = 5 ^ 7 ^ 2 ^ 3 = 3.
    - pref[4] = 5 ^ 7 ^ 2 ^ 3 ^ 2 = 1.
    

**Example 2:**
    
    
    **Input:** pref = [13]
    **Output:** [13]
    **Explanation:** We have pref[0] = arr[0] = 13.
    

**Constraints:**

  * `1 <= pref.length <= 10^5`
  * `0 <= pref[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2433_FindTheOriginalArrayOfPrefixXor_test.py`](../../../../../../test/python/math_bits/lc_2433_find_the_original_array_of_prefix_xor/Solution2433_FindTheOriginalArrayOfPrefixXor_test.py)

### 🐍 Python 1: 😼 O(n) Time O(1) Space using XOR; Important Concept: Beginner Friendly — [`Solution2433_FindTheOriginalArrayOfPrefixXor.py`](./Solution2433_FindTheOriginalArrayOfPrefixXor.py)

#### 📝 Explanation

If XOR is new to you, check out my introduction first: [An Introduction to XOR](https://leetcode.com/problems/missing-number/solutions/8541930/on-time-o1-space-using-xor-or-gauss-sum-it2jx/?envType=problem-list-v2&envId=0eprpq4v). The two properties used here are $a \oplus a = 0$ and $a \oplus 0 = a$.

**1 Brute Force**

Hint 1 asks how to solve $x \oplus a = b$ for $x$. XOR both sides with $a$:

$$x \oplus a \oplus a = b \oplus a \quad \Rightarrow \quad x = a \oplus b$$

The two $a$ on the left cancel, so XOR is its own inverse.

By definition, `pref[i]` is the XOR of everything before `arr[i]`, XORed with `arr[i]`. So `arr[i]` is `pref[i]` XORed with the XOR of `arr[0..i-1]`. The simplest way is to recompute that XOR from scratch for every `i`.

- **Time Complexity:** $O(n^2)$
- **Space Complexity:** $O(1)$ extra, apart from the output

With $n$ up to $10^5$ this is about $5 \cdot 10^9$ operations and will TLE.

**Idea 1**

Look at what the inner loop computes: $arr[0] \oplus \dots \oplus arr[i - 1]$. That is exactly the definition of `pref[i - 1]`, which is already given to us. So the inner loop can go (Hint 2):

$$pref[i] = pref[i - 1] \oplus arr[i] \quad \Rightarrow \quad arr[i] = pref[i] \oplus pref[i - 1]$$

Only `arr[0]` has no predecessor, and there `arr[0] = pref[0]`.

Trace for Example 1 `[5,2,0,3,1]`:

| `i` | `pref[i]` | `pref[i - 1]` | `arr[i]` |
| :---: | :---: | :---: | :---: |
| $0$ | $5$ |  | $5$ |
| $1$ | $2$ | $5$ | $2 \oplus 5 = 7$ |
| $2$ | $0$ | $2$ | $0 \oplus 2 = 2$ |
| $3$ | $3$ | $0$ | $3 \oplus 0 = 3$ |
| $4$ | $1$ | $3$ | $1 \oplus 3 = 2$ |

**2 Prefix XOR**

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$ extra, apart from the output

**Idea 2**

Each `arr[i]` only needs `pref[i]` and `pref[i - 1]`. We can write the result straight into `pref` and skip the second array.

Going left to right would overwrite `pref[i - 1]` before step `i` reads it. Going right to left avoids this: when we update `pref[i]`, the value `pref[i - 1]` to its left is still untouched. `pref[0]` is already equal to `arr[0]`, so the loop stops at index $1$.

**3 In-place XOR**

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

_Note: This modifies the input array. That is fine on LeetCode, but in real code the caller might still need `pref`._

**Follow-up questions**

Wanna practice these concepts? Try one of these questions:
 - [136. Single Number](https://leetcode.com/problems/single-number?envType=problem-list-v2&envId=0eprpq4v)
 - [389. Find the Difference](https://leetcode.com/problems/find-the-difference?envType=problem-list-v2&envId=0eprpq4v)
 - [1720. Decode XORed Array](https://leetcode.com/problems/decode-xored-array?envType=problem-list-v2&envId=0eprpq4v)

Or check out my XOR practice list (feel free to recommend additions):
-> [XOR Practice Playlist](https://leetcode.com/problem-list/0eprpq4v/)

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/find-the-original-array-of-prefix-xor/solutions/8541941/)_

```python
class Solution2433_FindTheOriginalArrayOfPrefixXor:
    def findArray(self, pref):
        # Intuition: arr[i] = pref[i] ^ (arr[0] ^ ... ^ arr[i - 1])
        n = len(pref)
        arr = [0] * n
        for i in range(n):
            # XOR of arr[0..i-1]
            x = 0
            for j in range(i):
                x ^= arr[j]
            arr[i] = pref[i] ^ x
        return arr
```
