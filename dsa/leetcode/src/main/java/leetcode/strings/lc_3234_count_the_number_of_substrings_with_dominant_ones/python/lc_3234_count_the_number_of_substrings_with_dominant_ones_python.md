[← Back to Strings](../../README.md)

# 🧩 #3234 — Count the Number of Substrings With Dominant Ones (Python)

## 📖 Problem Statement

You are given a binary string `s`.

Return the number of substrings with **dominant** ones.

A string has **dominant** ones if the number of ones in the string is **greater than or equal to** the **square** of the number of zeros in the string.

**Example 1:**

**Input:** s = "00011"

**Output:** 5

**Explanation:**

The substrings with dominant ones are shown in the table below.

i | j | s[i..j] | Number of Zeros | Number of Ones  
---|---|---|---|---  
3 | 3 | 1 | 0 | 1  
4 | 4 | 1 | 0 | 1  
2 | 3 | 01 | 1 | 1  
3 | 4 | 11 | 0 | 2  
2 | 4 | 011 | 1 | 2  
  
**Example 2:**

**Input:** s = "101101"

**Output:** 16

**Explanation:**

The substrings with **non-dominant** ones are shown in the table below.

Since there are 21 substrings total and 5 of them have non-dominant ones, it follows that there are 16 substrings with dominant ones.

i | j | s[i..j] | Number of Zeros | Number of Ones  
---|---|---|---|---  
1 | 1 | 0 | 1 | 0  
4 | 4 | 0 | 1 | 0  
1 | 4 | 0110 | 2 | 2  
0 | 4 | 10110 | 2 | 3  
1 | 5 | 01101 | 2 | 3  
  
**Constraints:**

  * `1 <= s.length <= 4 * 10^4`
  * `s` consists only of characters `'0'` and `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1_test.py`](../../../../../../test/python/strings/lc_3234_count_the_number_of_substrings_with_dominant_ones/Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1_test.py) · [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2_test.py`](../../../../../../test/python/strings/lc_3234_count_the_number_of_substrings_with_dominant_ones/Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2_test.py) · [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3_test.py`](../../../../../../test/python/strings/lc_3234_count_the_number_of_substrings_with_dominant_ones/Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1.py`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1.py)

```python
class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1:
    def numberOfSubstrings(self, s: str) -> int:
        n = len(s)
        pre = [-1] * (n + 1)
        for i in range(n):
            if i == 0 or s[i - 1] == "0":
                pre[i + 1] = i
            else:
                pre[i + 1] = pre[i]

        res = 0
        for i in range(1, n + 1):
            cnt0 = 1 if s[i - 1] == "0" else 0
            j = i
            while j > 0 and cnt0 * cnt0 <= n:
                cnt1 = (i - pre[j]) - cnt0
                if cnt0 * cnt0 <= cnt1:
                    res += min(j - pre[j], cnt1 - cnt0 * cnt0 + 1)
                j = pre[j]
                cnt0 += 1
        return res
```

### 🐍 Python 2: Prefix Sum + Sqrt Decomposition | [Python / C++ / Java] — [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2.py`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2.py)

#### 📝 Explanation

*How do you count substrings where*
$$ones≥(zeros)^2?$$
At first glance, the problem looks harmless.

A binary string.
A weird constraint.
A simple question:

**How many substrings satisfy it?**

But then reality hits you
`n` can be **40,000**.

Brute force?
Nope.
O(n²)?
Death.
Even fancy prefix-sum sweeps die quietly.

This blog walks you through the **optimized** and **clean** solution  the one that actually fits in Python, passes all constraints and feels satisfying to write.

**The Core Insight**

Let’s understand the inequality:
$$ones≥(zeros)^2$$

If a substring has:

* **0 zeros** → always valid
* **1 zero** → needs ≥1 ones
* **2 zeros** → needs ≥4 ones
* **3 zeros** → needs ≥9 ones
* **4 zeros** → needs ≥16 ones

Zeros grow linearly.
But the requirement grows *quadratically*.

This means:

> Substrings with many zeros are extremely rare.

That’s our way in.

**Split the Problem Smartly**

We break the world into two cases:

**Case 1: Substrings with 0 zeros**

Easy: just count lengths of consecutive 1-blocks.

If a block has length L:

Substrings = L(L+1)/2

Simple. Fast.

**Case 2: Substrings with z zeros, where z ≥ 1**

We observe:

* Only z up to √n matter.
* Beyond that, z² becomes too large to satisfy.

So we let:

$$B = √n≈200
$$

And for each number of zeros z ∈ [1..B],
for each block of z consecutive zeros:

* Determine valid L-range
* Determine valid R-range
* Use **two pointers** to slide and count endpoints efficiently

This eliminates the expensive O(n²) enumerations.

**The Final Algorithm (O(n √n))**

1. Precompute prefix sums of ones.
2. Collect zero indices.
3. Count pure-one substrings.
4. For each zero-block, for each z ≤ √n:

   * Determine allowable L-range
   * Determine allowable R-range
   * Maintain a pointer r that **only moves forward**
   * For each L, shift r until ones(L, r) ≥ z²
   * Add (Rmax – r + 1)

Everything is monotonic → **No TLE** in Python.

**Final Code**

**Why This Solution Wins**

* **No nested brute loops**
* **No repeated binary search for each L**
* **No extra logs**
* **Every pointer moves only forward**
* **Clean mathematics + efficient code**
* **Passes Python constraints comfortably**
* **Memory O(n)**

This is the exact type of solution top contestants submit.

**Final Thoughts**

This problem looks impossible at first.
But like most elegant problems, it unlocks once you see the shape of it:

* Zero groups
* Square growth
* √n boundary
* Monotonic pointers

Once these ideas click, the solution feels… beautiful.

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-substrings-with-dominant-ones/solutions/7349218/)_

```python
class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2:
    def numberOfSubstrings(self, s: str) -> int:
        n = len(s)

        pref = [0] * (n + 1)
        for i, ch in enumerate(s):
            pref[i+1] = pref[i] + (ch == '1')

        Z = [i for i, ch in enumerate(s) if ch == '0']
        m = len(Z)

        ans = 0

        i = 0
        while i < n:
            if s[i] == '0':
                i += 1
                continue
            j = i
            while j < n and s[j] == '1':
                j += 1
            L = j - i
            ans += L * (L + 1) // 2
            i = j

        B = isqrt(n) + 2

        def ones(l, r):
            return pref[r+1] - pref[l]

        for a in range(m):
            Lmin = 0 if a == 0 else Z[a-1] + 1
            Lmax = Z[a]
            if Lmin > Lmax:
                continue

            for z in range(1, B + 1):
                b = a + z - 1
                if b >= m:
                    break

                Rmin = Z[b]
                Rmax = Z[b + 1] - 1 if b + 1 < m else n - 1
                if Rmin > Rmax:
                    continue

                need = z * z
                r = Rmin

                for l in range(Lmin, Lmax + 1):
                    if pref[Rmax + 1] - pref[l] < need:
                        continue
                    while r <= Rmax and ones(l, r) < need:
                        r += 1
                    if r > Rmax:
                        break
                    ans += (Rmax - r + 1)

        return ans
```

### 🐍 Python 3: ⚡️Solution of the Day || 🎯99.92% Beats ||💤All in One Solution — [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3.py`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3.py)

#### 📝 Explanation

**Intuition**

The intuition behind this code seems to revolve around counting valid substrings by leveraging the counts of two types of characters (possibly `'0'` and `'1'`) in the string. The idea is to keep track of how the counts evolve as you move through the string, and then use that information to determine when substrings are valid.

The nested loop attempts to refine the count based on certain threshold conditions (like `num0 * num0 > counts[1]`), which may be aiming to enforce a balance or ratio between the counts of `'0'`s and `'1'`s. The result` ret `accumulates the number of valid substrings that meet these criteria.

However, without the problem's exact definition, the specific "validity" condition of a substring is unclear. It seems to involve some relationship between the counts of `'0'`s and `'1'`s.

**Approach**

The solution loops through the string s one character at a time:

1. Count Updates:
    - For each character `c` in the string, the `counts[c - '0']` is incremented. This keeps track of how many `'0'`s and `'1'`s have been seen so far.

1. Prefix Information Tracking:
    - If the character is `'0'`, the code updates the vector `c1`, storing the current count of '`1'`s at that point in the string. This is a bit like maintaining a prefix sum for the number of `'1'`s.

1. Main Logic to Count Valid Substrings:
    - After updating the counts, it attempts to compute valid substrings:

    - `ret += counts[1] - c1[counts[0]];` - This seems to add the number of valid substrings formed by the current state of the counts of `'1'`s and `'0'`s (the logic behind the valid substring condition isn't fully clear without the problem statement).

1. Nested Loop to Check Conditions:
- The inner loop iterates over values of `c0`, which corresponds to a backward look at earlier counts of '0's in the string. For each possible count of `'0'`s `(c0)`, it checks whether certain conditions hold true for valid substrings:

    - `num0 * num0 > counts[1]` - This condition likely tests if the number of `'0'`s is too large in comparison to the number of `'1'`s.

    - `hi` and `lo` seem to represent some range or difference in counts that are then used to update the result `ret`, based on whether they fall within a valid range as determined by the logic.

**Complexity**

- Time complexity:
**O(n²)** (because of the nested loop structure)

- Space complexity:
**O(n)** (due to the `c1` vector storing prefix information)

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-substrings-with-dominant-ones/solutions/7349494/)_

```python
import bisect

class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3(object):
    def numberOfSubstrings(self, s):
        """
        :type s: str
        :rtype: int
        """

        n=len(s)

        c1=[0]*(n+1)

        for i in range(1,n+1):
            c1[i]=c1[i-1] + (1 if s[i-1]=='1' else 0)

        total_ones=c1[-1]

        next_zero=[0]*n

        curr_zero_pos=n

        for i in range(n-1,-1,-1):
            next_zero[i]=curr_zero_pos
            if s[i]=='0':
                curr_zero_pos=i

        total=0

        for i in range(n):
            curr_zero_count= (1 if s[i]=='0' else 0)
            curr_zero_pos=i
            next_zero_pos=next_zero[i]

            for cz in range(201):

                if (total_ones-c1[i])<curr_zero_count**2:
                    break

                curr_valid_one_pos=bisect.bisect_left(
                    c1,
                    c1[i]+curr_zero_count**2,
                    curr_zero_pos+1,
                    next_zero_pos+1
                )

                total+=next_zero_pos+1-curr_valid_one_pos

                if next_zero_pos==n:
                    break
                curr_zero_pos=next_zero_pos
                next_zero_pos=next_zero[curr_zero_pos]
                curr_zero_count+=1


        return total
```
