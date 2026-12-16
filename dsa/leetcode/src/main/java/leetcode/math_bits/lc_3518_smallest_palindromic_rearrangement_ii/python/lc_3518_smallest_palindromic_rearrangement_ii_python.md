[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3518 — Smallest Palindromic Rearrangement II (Python)

## 📖 Problem Statement

You are given a **palindromic** string `s` and an integer `k`.

Return the **k-th** **lexicographically smallest** palindromic permutation of `s`. If there are fewer than `k` distinct palindromic permutations, return an empty string.

**Note:** Different rearrangements that yield the same palindromic string are considered identical and are counted once.

**Example 1:**

**Input:** s = "abba", k = 2

**Output:** "baab"

**Explanation:**

  * The two distinct palindromic rearrangements of `"abba"` are `"abba"` and `"baab"`.
  * Lexicographically, `"abba"` comes before `"baab"`. Since `k = 2`, the output is `"baab"`.



**Example 2:**

**Input:** s = "aa", k = 2

**Output:** ""

**Explanation:**

  * There is only one palindromic rearrangement: `"aa"`.
  * The output is an empty string since `k = 2` exceeds the number of possible rearrangements.



**Example 3:**

**Input:** s = "bacab", k = 1

**Output:** "abcba"

**Explanation:**

  * The two distinct palindromic rearrangements of `"bacab"` are `"abcba"` and `"bacab"`.
  * Lexicographically, `"abcba"` comes before `"bacab"`. Since `k = 1`, the output is `"abcba"`.



**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of lowercase English letters.
  * `s` is guaranteed to be palindromic.
  * `1 <= k <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3518_SmallestPalindromicRearrangementIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3518_smallest_palindromic_rearrangement_ii/Solution3518_SmallestPalindromicRearrangementIi_Approach1_test.py) · [`Solution3518_SmallestPalindromicRearrangementIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3518_smallest_palindromic_rearrangement_ii/Solution3518_SmallestPalindromicRearrangementIi_Approach2_test.py) · [`Solution3518_SmallestPalindromicRearrangementIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3518_smallest_palindromic_rearrangement_ii/Solution3518_SmallestPalindromicRearrangementIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3518_SmallestPalindromicRearrangementIi_Approach1.py`](./Solution3518_SmallestPalindromicRearrangementIi_Approach1.py)

```python
class Solution3518_SmallestPalindromicRearrangementIi_Approach1:
    def smallestPalindrome(self, s: str, k: int) -> str:
        def comb(n: int, m: int, k_limit: int) -> int:
            res = 1
            m = min(m, n - m)

            for i in range(1, m + 1):
                res = res * (n - i + 1) // i
                if res > k_limit:
                    return k_limit + 1
            return res

        partition = len(s) // 2
        bucket = [0] * 26

        for i in range(partition):
            bucket[ord(s[i]) - 97] += 1

        def permutations(rem: int) -> int:
            ways = 1
            for i in range(26):
                if bucket[i] == 0:
                    continue

                ways *= comb(rem, bucket[i], k)
                if ways > k:
                    break
                rem -= bucket[i]
            return ways

        if k > permutations(partition):
            return ""

        left_chars = []
        start_index = 1

        for pos in range(partition):
            for i in range(26):
                if bucket[i] == 0:
                    continue

                bucket[i] -= 1

                ways = permutations(partition - pos - 1)
                if start_index + ways > k:
                    left_chars.append(chr(i + 97))
                    break

                bucket[i] += 1
                start_index += ways

        if len(left_chars) < partition:
            return ""

        mid = s[partition] if len(s) % 2 != 0 else ""
        left_str = "".join(left_chars)
        right_str = left_str[::-1]

        return left_str + mid + right_str
```

### 🐍 Python 2: 10ms | Beats 91.30% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3518_SmallestPalindromicRearrangementIi_Approach2.py`](./Solution3518_SmallestPalindromicRearrangementIi_Approach2.py)

#### 📝 Explanation

---

**Approach**

1. Count the frequency of every character in the string.
2. Split the frequency into:

   * the left half counts
   * the middle character, if one character has an odd count
3. Compute how many unique permutations are possible using the left half.
4. If the total number of valid palindromes is smaller than `k`, return an empty string.
5. Build the first half one character at a time:

   * try letters from `'a'` to `'z'`
   * temporarily use one occurrence of that letter
   * count how many palindromes can still be formed
   * if the count is at least `k`, keep the letter
   * otherwise, skip it and reduce `k` by that count
6. Finally, form the complete palindrome as:

   * `first_half + middle + reverse(first_half)`

This is a clean greedy strategy with combinatorics.

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-palindromic-rearrangement-ii/solutions/8427450/)_

```python
class Solution3518_SmallestPalindromicRearrangementIi_Approach2:
    def smallestPalindrome(self, s: str, k: int) -> str:
        from collections import Counter
        import math

        freq = Counter(s)
        half = {}
        mid = ""
        m = 0

        for char in "abcdefghijklmnopqrstuvwxyz":
            if freq[char] > 0:
                if freq[char] % 2 != 0:
                    mid += char
                half[char] = freq[char] // 2
                m += half[char]

        def get_ways(f, target_k):
            ways = 1
            curr_len = 0
            for char in "abcdefghijklmnopqrstuvwxyz":
                count = f.get(char, 0)
                if count > 0:
                    curr_len += count
                    ways *= math.comb(curr_len, count)
                    if ways > target_k:
                        return target_k + 1
            return ways

        if get_ways(half, k) < k:
            return ""

        first_half = []
        for _ in range(m):
            for char in "abcdefghijklmnopqrstuvwxyz":
                if half.get(char, 0) > 0:
                    half[char] -= 1
                    ways = get_ways(half, k)

                    if ways >= k:
                        first_half.append(char)
                        break
                    else:
                        k -= ways
                        half[char] += 1

        first_str = "".join(first_half)
        return first_str + mid + first_str[::-1]
```

### 🐍 Python 3: Standard JEE problem | Solved using an example | Easy Approach — [`Solution3518_SmallestPalindromicRearrangementIi_Approach3.py`](./Solution3518_SmallestPalindromicRearrangementIi_Approach3.py)

#### 📝 Explanation

**Intuition**

This is an adaptation of a popular examination question known as dictionary rank with repetitions. The crux is that we try to fix a letter at a position and find the number of permutations we can get with the rest of the alphabets.

Let's take an example, "AABBBC"

- **Total Permutations**: For the string "AABBBC" (with 2 A's, 3 B's, and 1 C), the total number is $\frac{6!}{2! \times 3! \times 1!} = 60$.
- **Fixing the First Letter**:
  - **If first letter is A**:
    Remaining letters: A, B, B, B, C →
    Permutations = $\frac{5!}{1! \times 3! \times 1!} = 20$.

  - **If first letter is B**:
    Remaining letters: A, A, B, B, C →
    Permutations = $\frac{5!}{2! \times 2! \times 1!} = 30$.

  - **If first letter is C**:
    Remaining letters: A, A, B, B, B →
    Permutations = $\frac{5!}{2! \times 3!} = 10$.

- **Determining the First Letter by $k$**:
  - If $ k \leq 20 $: First letter is **A**.
  - If $20 < k \leq 50$: First letter is **B**.
  - If $ k > 50 $: First letter is **C**.

We'll use the same approach to fix each position one by one. We will fix the alphabets at the position one by one (starting from the smallest) and keep checking for sufficiency.

**Approach**

- Precomputation:
    - Calculate factorial values (fact[]) and their modular inverses (inv[]) up to a maximum value
    - These will be used for computing permutation counts efficiently
    - Using 10**9+7 and 998244353 as primes gave me wrong answer so I went with an 18 digit prime. You have to switch to uint128 in C++ to use this.

- perms() method:
    - Calculates the number of unique permutations for a frequency distribution
    - Uses the formula: total! / (freq₁! × freq₂! × ... × freqₙ!)
    - Handles modular arithmetic to prevent overflow

- Main algorithm:
    - Analyze only the first half of the string since palindromes are symmetric
    - Count the frequency of each letter in the first half
    - Verify if k is within range of possible permutations
    - For each position in the first half:
        - Try each possible character in alphabetical order
        - For each character, calculate remaining permutations possible
        - If k is within the current character's permutation count, choose it
        - Otherwise, subtract the count from k and try the next character
    - Handle the middle character if string length is odd
    - Complete the palindrome by mirroring the first half

**Complexity**

- Time complexity: O(n)
- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/smallest-palindromic-rearrangement-ii/solutions/6645698/)_

```python
class Solution3518_SmallestPalindromicRearrangementIi_Approach3:

    MOD, MAX = 109930813984377167, int(1e4)
    fact = [1] * (MAX + 1)
    for i in range(1, MAX + 1):
        fact[i] = (fact[i - 1] * i) % MOD
    inv = [1] * (MAX) + [pow(fact[MAX], MOD - 2, MOD)]
    for i in range(MAX, 0, -1):
        inv[i - 1] = (inv[i] * i) % MOD

    def perms(self, f):
        ret = self.fact[sum(f)]
        for i in f:
            ret = (ret * self.inv[i]) % self.MOD
        return ret

    def smallestPalindrome(self, s: str, k: int) -> str:
        n = len(s)
        x = s[: n // 2]
        f = [0] * 26
        for i in x:
            f[ord(i) - ord("a")] += 1
        if self.perms(f) < k:
            return ""
        ans = []
        for i in range(n // 2):
            for j in range(26):
                if f[j] != 0:
                    f[j] -= 1
                    c = self.perms(f)
                    if k <= c:
                        ans.append(chr(j + ord("a")))
                        break
                    k -= c
                    f[j] += 1
        mid = s[n // 2] if n % 2 else ""
        return "".join(ans) + mid + "".join(ans[::-1])
```
