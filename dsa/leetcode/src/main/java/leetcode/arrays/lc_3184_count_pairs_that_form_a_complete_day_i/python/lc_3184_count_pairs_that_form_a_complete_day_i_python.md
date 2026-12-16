[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3184 — Count Pairs That Form a Complete Day I (Python)

## 📖 Problem Statement

Given an integer array `hours` representing times in **hours** , return an integer denoting the number of pairs `i`, `j` where `i < j` and `hours[i] + hours[j]` forms a **complete day**.

A **complete day** is defined as a time duration that is an **exact** **multiple** of 24 hours.

For example, 1 day is 24 hours, 2 days is 48 hours, 3 days is 72 hours, and so on.

**Example 1:**

**Input:** hours = [12,12,30,24,24]

**Output:** 2

**Explanation:**

The pairs of indices that form a complete day are `(0, 1)` and `(3, 4)`.

**Example 2:**

**Input:** hours = [72,48,24,3]

**Output:** 3

**Explanation:**

The pairs of indices that form a complete day are `(0, 1)`, `(0, 2)`, and `(1, 2)`.

**Constraints:**

  * `1 <= hours.length <= 100`
  * `1 <= hours[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3184_CountPairsThatFormACompleteDayI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3184_count_pairs_that_form_a_complete_day_i/Solution3184_CountPairsThatFormACompleteDayI_Approach1_test.py) · [`Solution3184_CountPairsThatFormACompleteDayI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3184_count_pairs_that_form_a_complete_day_i/Solution3184_CountPairsThatFormACompleteDayI_Approach2_test.py)

### 🐍 Python 1: Count Pairs That Form a Complete Day I. — [`Solution3184_CountPairsThatFormACompleteDayI_Approach1.py`](./Solution3184_CountPairsThatFormACompleteDayI_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-that-form-a-complete-day-i/solutions/8483718/)_

```python
class Solution3184_CountPairsThatFormACompleteDayI_Approach1:
    def countCompleteDayPairs(self, hours):

        ctr = Counter(map(lambda x: x %24, hours))

        count = sum(ctr[i] * ctr[24-i]
                                   for i in range(1, 12))

        return count + (ctr[12] * (ctr[12] - 1) + 
                                ctr[0] * (ctr[0] - 1))//2
```

### 🐍 Python 2: 😼 O(n) Complement Counting; Beginner Friendly; Beats 💯%; Brute Force, Combinatorics, Hashing — [`Solution3184_CountPairsThatFormACompleteDayI_Approach2.py`](./Solution3184_CountPairsThatFormACompleteDayI_Approach2.py)

#### 📝 Explanation

**Contents**

- [#1 Brute Force](#1-brute-force)
    - [Idea 1](#idea-1)
    - [Idea 2](#idea-2)
    - [Idea 3](#idea-3)
- [#2 Frequency Array + Combinatorics](#2-frequency-array--combinatorics)
    - [Idea 4](#idea-4)
- [#3 Single pass Complement Counting](#3-single-pass-complement-counting)

**1 Brute Force**

Just check every pair directly. Two hours form a complete day pair if their sum is divisible by 24.

- **Time Complexity:** O(n^2) -> 1ms (Beats 98.44%)
- **Space Complexity:** O(1) -> 44.11mb (Beats 54.57%)

**Idea 1**

Only `hours[i] % 24` matters for the divisibility check. The actual magnitude of `hours[i]` is irrelevant beyond its remainder, so instead of comparing raw values pairwise, we can bucket every value into one of 24 remainder groups and reason about counts.

**Idea 2**

If two values fall into different remainder groups `r` and `24 - r`, every element of one group pairs with every element of the other group, and none of these pairs get counted twice, since the two groups are disjoint. That means the count for that pair of groups is simply `freq[r] * freq[24 - r]`.

**Idea 3**

Remainders `0` and `12` are special, because their complement is themselves. Both elements of such a pair come from the same bucket, so `freq[c] * freq[c]` would be wrong: it would count `(i, i)` as a pair with itself, and count `(i, j)` and `(j, i)` separately. What we actually want is the number of ways to pick 2 distinct elements from that bucket, `nCr(freq[c], 2)`:

$$
nCr(n, 2) = \frac{n!}{2! \cdot (n-2)!}
$$

Since we only ever need `nCr(n, 2)`, the factorials cancel down to a closed form, so there is no need to actually compute a factorial:

$$
\frac{n!}{2 \cdot (n-2)!} = \frac{n \cdot (n-1)}{2}
$$

Visual reference for why "n choose 2" counts each pair exactly once:

**2 Frequency Array + Combinatorics**

- **Time Complexity:** O(n) -> 1ms (Beats 98.44%)
- **Space Complexity:** O(1) (fixed size 24 array)

**Idea 4**

Building the whole frequency table first and then reasoning about two separate cases (cross pairs and self pairs) works, but it can be folded into a single pass. For every value, first check how many *earlier* values already seen would complete it to a multiple of 24, add that to the result, then record the current value. This is the same pattern as the classic two sum problem, just with a fixed 24-value key space instead of an arbitrary hashmap.

The self-pairing case for remainders 0 and 12 resolves itself automatically here: `(24 - 0) % 24` wraps back around to `0`, so by the time a second value with remainder 0 is processed, the first one is already sitting in `freq`, and gets counted correctly without any special casing.

**3 Single Pass Complement Counting**

- **Time Complexity:** O(n) -> (0ms beats 100%)
- **Space Complexity:** O(1) (fixed size 24 array)

**IF YOU'VE READ SO FAR PLEASE UPVOTE**

_Please I need a job_

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-that-form-a-complete-day-i/solutions/8451139/)_

```python
class Solution3184_CountPairsThatFormACompleteDayI_Approach2:
    def countCompleteDayPairs(self, hours):
        # Intuition: check every pair directly for divisibility by 24
        n = len(hours)
        result = 0
        for i in range(n):
            for j in range(i + 1, n):
                if (hours[i] + hours[j]) % 24 == 0:
                    result += 1
        return result
```
