[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3395 — Subsequences with a Unique Middle Mode I (Python)

## 📖 Problem Statement

Given an integer array `nums`, find the number of subsequences of size 5 of `nums` with a **unique middle mode**.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

A **mode** of a sequence of numbers is defined as the element that appears the **maximum** number of times in the sequence.

A sequence of numbers contains a**unique mode** if it has only one mode.

A sequence of numbers `seq` of size 5 contains a **unique middle mode** if the _middle element_ (`seq[2]`) is a **unique mode**.

**Example 1:**

**Input:** nums = [1,1,1,1,1,1]

**Output:** 6

**Explanation:**

`[1, 1, 1, 1, 1]` is the only subsequence of size 5 that can be formed, and it has a unique middle mode of 1. This subsequence can be formed in 6 different ways, so the output is 6. 

**Example 2:**

**Input:** nums = [1,2,2,3,3,4]

**Output:** 4

**Explanation:**

`[1, 2, 2, 3, 4]` and `[1, 2, 3, 3, 4]` each have a unique middle mode because the number at index 2 has the greatest frequency in the subsequence. `[1, 2, 2, 3, 3]` does not have a unique middle mode because 2 and 3 appear twice.

**Example 3:**

**Input:** nums = [0,1,2,3,4,5,6,7,8]

**Output:** 0

**Explanation:**

There is no subsequence of length 5 with a unique middle mode.

**Constraints:**

  * `5 <= nums.length <= 1000`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3395_subsequences_with_a_unique_middle_mode_i/Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1_test.py) · [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3395_subsequences_with_a_unique_middle_mode_i/Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2_test.py) · [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3395_subsequences_with_a_unique_middle_mode_i/Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3_test.py)

### 🐍 Python 1: [Python] O(N^2) Complement Counting — [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1.py`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1.py)

#### 📝 Explanation

Keep a count `pre` and `suf` of elements to the left and right of `A[i] = v`.  Let's say there are `left` elements to the left and `right` elements to the right.

Now $\binom{\text{left}}{2}\binom{\text{right}}{2} - \binom{\text{left} - \text{pre}[v]}{2}\binom{\text{right} - \text{suf}[v]}{2}$ counts all possible sequences with middle `A[i]` that have some repetition of `A[i]`.  What is overcounted?  If the frequency of `A[i]` is 3 or more, it must be the unique mode.  So the overcounted cases are only with frequencies `2,2,1` or `3,2`.

Note: Using a standard trick, you can convert this to O(N) complexity.  [See here for details.](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/solutions/6173441/python-o-n-complement-counting/)

_Explanation source: [original post](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/solutions/6173241/)_

```python
class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach1:
    def subsequencesWithMiddleMode(self, A: List[int]) -> int:
        MOD = 10**9 + 7
        N = len(A)
        ans = 0
        pre = Counter()
        suf = Counter(A)

        for i, v in enumerate(A):
            suf[v] -= 1

            left = i
            right = N - 1 - i
            ans += comb(left, 2) * comb(right, 2)
            ans -= comb(left - pre[v], 2) * comb(right - suf[v], 2)

            for x in pre | suf:
                if x == v:
                    continue

                # Subtract 221 cases: bb/a/ac, ac/a/bb, ab/a/bc, bc/a/ab
                ans -= comb(pre[x], 2) * suf[v] * (right - suf[v] - suf[x])
                ans -= comb(suf[x], 2) * pre[v] * (left - pre[v] - pre[x])
                ans -= pre[v] * pre[x] * suf[x] * (right - suf[v] - suf[x])
                ans -= suf[v] * suf[x] * pre[x] * (left - pre[v] - pre[x])

                # Subtract 32 cases: bb/a/ab, ab/a/bb
                ans -= comb(pre[x], 2) * suf[v] * suf[x]
                ans -= comb(suf[x], 2) * pre[v] * pre[x]

            pre[v] += 1

        return ans % MOD
```

### 🐍 Python 2: [Python] O(N) Complement Counting — [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2.py`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2.py)

#### 📝 Explanation

This solution follows the solution [here](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/solutions/6173241/python-o-n-2-complement-counting/).

In the critical part, where $P_x, S_x$ represent $\text{pre}[x]$, $\text{suf}[x]$, we are asked to compute for each `A[i] = v` the expression:
$$E = \sum_{x \neq v} \binom{P_x}{2} \cdot S_v \cdot (R - S_v) + \binom{S_x}{2} \cdot P_v \cdot (L - P_v) + P_v P_x S_x (R - S_v - S_x) + S_v P_x S_x (L - S_v - S_x)$$

We will maintain sums of these values: $P_x, P_x^2, S_x, S_x^2, P_xS_x,P_x^2S_x, P_xS_x^2$, so that we can subtract one term to calculate the sum $\sum_{x \neq v} ...$ that doesn't have a contribution of index `v`.  That means the expression $E$ can be written in terms of these (see the code for details).

_Explanation source: [original post](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/solutions/6173441/)_

```python
class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2:
    def subsequencesWithMiddleMode(self, A: List[int]) -> int:
        MOD = 10**9 + 7
        N = len(A)
        ans = 0
        pre = Counter()
        suf = Counter(A)

        # P = sum pre[x]^2
        # Q = sum suf[x]^2
        # U = sum pre[x] suf[x]
        # V = sum pre[x]^2 suf[x]
        # W = sum pre[x] suf[x]^2
        P = U = V = W = 0
        Q = sum(v * v for v in suf.values())

        for i, v in enumerate(A):
            # suf[v]--
            P -= pre[v] ** 2
            Q -= suf[v] ** 2
            U -= pre[v] * suf[v]
            V -= pre[v] ** 2 * suf[v]
            W -= pre[v] * suf[v] ** 2
            suf[v] -= 1
            P += pre[v] ** 2
            Q += suf[v] ** 2
            U += pre[v] * suf[v]
            V += pre[v] ** 2 * suf[v]
            W += pre[v] * suf[v] ** 2

            # Add freq(A[i]) >= 2 cases
            left = i
            right = N - 1 - i
            ans += comb(left, 2) * comb(right, 2)
            ans -= comb(left - pre[v], 2) * comb(right - suf[v], 2)

            # Subtract 221 and 32 cases:
            left1 = left - pre[v]
            right1 = right - suf[v]
            P1 = P - pre[v] ** 2
            Q1 = Q - suf[v] ** 2
            U1 = U - pre[v] * suf[v]
            V1 = V - pre[v] ** 2 * suf[v]
            W1 = W - pre[v] * suf[v] ** 2

            ans -= (P1 - left1) * suf[v] * (right1) // 2
            ans -= (Q1 - right1) * pre[v] * (left1) // 2
            ans -= U1 * (pre[v] * right - 2 * pre[v] * suf[v] + suf[v] * left)
            ans -= V1 * (-suf[v])
            ans -= W1 * (-pre[v])

            # pre[v]++
            P -= pre[v] ** 2
            Q -= suf[v] ** 2
            U -= pre[v] * suf[v]
            V -= pre[v] ** 2 * suf[v]
            W -= pre[v] * suf[v] ** 2
            pre[v] += 1
            P += pre[v] ** 2
            Q += suf[v] ** 2
            U += pre[v] * suf[v]
            V += pre[v] ** 2 * suf[v]
            W += pre[v] * suf[v] ** 2

        return ans % MOD
```

### 🐍 Python 3: [Python] O(n^2). Enumerate all the cases. — [`Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3.py`](./Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For a given center number `c`, and a given subsequence,
let's say `l` means how many numbers to the left of c are equal to number c. And similar for `r`

Then for the following cases, c **must** be the middle unique mode:

And for the following cases, c can be the middle unique mode, and may be not. We need to count carefully,

Then it's a math problem. Just count case by case.

---

E.g. For array `a=[3,3,1,7,3,9,2,7,1,4]`,
when c=a[4]=3, left=[3,3,1,7], right=[9,2,7,1,4]
there is two `3`s at left, and zero `3` at right.

the valid(possible) cases are:

For ①, the total number of combinations is (select two `3`s from left)×(select two numbers from right), it equals to C(2,2)×C(5,2).
For ②, the total number of combinations is (select one `3` from left)×(select one number `≠3` from left)×(select one number from right), **and remove cases that make other numbers appear twice or more**. It equals to [C(2,1)×C(2,1)]×C(5,1)-2.

**Complexity**

- Time complexity:
$$O(n^2)$$

**If you use Python, you need to be careful about the performance.
`dict` operations will be slow. Try to optimize them as much as possible, otherwise it will be easily TLE.....**

_Explanation source: [original post](https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/solutions/6171538/)_

```python
def f(x):
    return (x * (x - 1)) >> 1

class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach3:
    def subsequencesWithMiddleMode(self, a: List[int]) -> int:
        n = len(a)
        ans = 0
        ml = {}  # count the number left to a[i]
        mr = {}
        for j in range(0, 1):
            if a[j] not in ml:
                ml[a[j]] = 0
            ml[a[j]] += 1
        for j in range(2, n):
            if a[j] not in mr:
                mr[a[j]] = 0
            mr[a[j]] += 1
        for i in range(2, n - 2):
            c = a[i]  # center

            cnt_l = 0
            for j in range(0, i):
                if c == a[j]:
                    cnt_l += 1
            cnt_r = 0
            for j in range(i + 1, n):
                if c == a[j]:
                    cnt_r += 1

            l0 = 0  # number of cases that l=0
            if i - cnt_l >= 2:
                l0 = f(i - cnt_l)
            r0 = 0
            if n - i - 1 - cnt_r >= 2:
                r0 = f(n - i - 1 - cnt_r)
            l1 = cnt_l * (i - cnt_l)  # number of cases that l=1
            r1 = cnt_r * (n - i - 1 - cnt_r)
            l2 = 0  # number of cases that l=2
            if cnt_l >= 2:
                l2 = f(cnt_l)
            r2 = 0
            if cnt_r >= 2:
                r2 = f(cnt_r)
            # l0 r2
            # l1 r1
            # l1 r2
            # l2 r0
            # l2 r1
            # l2 r2

            ans += l0 * r2
            ans += l1 * r1
            ans += l1 * r2
            ans += l2 * r0
            ans += l2 * r1
            ans += l2 * r2

            # l0 r1
            # l1 r0

            if a[i - 1] not in ml:
                ml[a[i - 1]] = 0
            ml[a[i - 1]] += 1
            mr[c] -= 1
            if mr[c] == 0:
                del mr[c]

            ll = 0  # #cases of selecting 2 same numbers at left
            for j in ml:
                if j != c and ml[j] >= 2:
                    ll += f(ml[j])
            rr = 0
            for j in mr:
                if j != c and mr[j] >= 2:
                    rr += f(mr[j])

            for j in ml:
                if j == c:
                    continue
                if j not in mr:
                    ans += cnt_l * (f(n - i - 1 - cnt_r) - rr) * ml[j]
                else:
                    ans += cnt_l * (f(n - i - 1 - cnt_r - mr[j]) - rr + f(mr[j])) * ml[j]
            for j in mr:
                if j == c:
                    continue
                if j not in ml:
                    ans += cnt_r * (f(i - cnt_l) - ll) * mr[j]
                else:
                    ans += cnt_r * (f(i - cnt_l - ml[j]) - ll + f(ml[j])) * mr[j]

            ans %= 1000000007
        return ans
```
