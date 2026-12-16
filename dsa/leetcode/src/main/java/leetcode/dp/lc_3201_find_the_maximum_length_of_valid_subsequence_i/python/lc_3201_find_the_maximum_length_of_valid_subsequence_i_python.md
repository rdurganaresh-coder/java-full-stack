[← Back to Dynamic Programming](../../README.md)

# 🧩 #3201 — Find the Maximum Length of Valid Subsequence I (Python)

## 📖 Problem Statement

You are given an integer array `nums`. 

A subsequence `sub` of `nums` with length `x` is called **valid** if it satisfies:

  * `(sub[0] + sub[1]) % 2 == (sub[1] + sub[2]) % 2 == ... == (sub[x - 2] + sub[x - 1]) % 2.`



Return the length of the **longest** **valid** subsequence of `nums`.

**Example 1:**

**Input:** nums = [1,2,3,4]

**Output:** 4

**Explanation:**

The longest valid subsequence is `[1, 2, 3, 4]`.

**Example 2:**

**Input:** nums = [1,2,1,1,2,1,2]

**Output:** 6

**Explanation:**

The longest valid subsequence is `[1, 2, 1, 2, 1, 2]`.

**Example 3:**

**Input:** nums = [1,3]

**Output:** 2

**Explanation:**

The longest valid subsequence is `[1, 3]`.

**Constraints:**

  * `2 <= nums.length <= 2 * 10^5`
  * `1 <= nums[i] <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1_test.py`](../../../../../../test/python/dp/lc_3201_find_the_maximum_length_of_valid_subsequence_i/Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1_test.py) · [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2_test.py`](../../../../../../test/python/dp/lc_3201_find_the_maximum_length_of_valid_subsequence_i/Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2_test.py) · [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3_test.py`](../../../../../../test/python/dp/lc_3201_find_the_maximum_length_of_valid_subsequence_i/Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1.py`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1.py)

```python
class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1:
    def maximumLength(self, nums: List[int]) -> int:
        res = 0
        for pattern in [[0, 0], [0, 1], [1, 0], [1, 1]]:
            cnt = 0
            for num in nums:
                if num % 2 == pattern[cnt % 2]:
                    cnt += 1
            res = max(res, cnt)
        return res
```

### 🐍 Python 2: 💥 Find the Max Length of Valid Subsequence I – Full Parity Domination 💻🧠 — [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2.py`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2.py)

#### 📝 Explanation

**📘 Problem Understanding (Detailed Theory)**

You're given an array of integers nums.
You need to find the longest subsequence such that the sum of every two adjacent elements has the same parity — either all sums are even or all sums are odd.

**🔑 Definitions**

Even + Even = Even ✅

Odd + Odd = Even ✅

Odd + Even = Odd ✅

Even + Odd = Odd ✅

So for the sums to be consistently even, the subsequence must consist of same parity elements.
For the sums to be consistently odd, the subsequence must be alternating even and odd elements.

**🧪 2 Valid Subsequence Types**

We must explore both strategies:

**1️⃣ Same-Parity Subsequence**

👉 Valid when all adjacent elements have same parity
✔️ All Even or All Odd
➡️ Just count the max number of same-parity elements

Example:
Input: [1, 2, 4, 6]
Valid Same-Parity Subseq: [2, 4, 6] → All even
All sums = even

**2️⃣ Alternating-Parity Subsequence**

👉 Valid when parity alternates, i.e., odd → even → odd...
✔️ All adjacent sums will be odd
➡️ We use dynamic programming here

Build longest sequence where:

Even follows odd, or

Odd follows even

Example:
Input: [1, 2, 1, 2]
Valid Alternating Subseq: [1, 2, 1, 2]
All sums = odd (1+2, 2+1, 1+2)

**💡 Intuition**

We are asked to find the longest subsequence such that the sum of every two consecutive elements has the same parity (either always even or always odd).

This naturally leads to two valid types of subsequences:

Same parity subsequence — All even or all odd numbers.

Alternating parity subsequence — Even, odd, even, odd... (or vice versa), ensuring that (a + b) % 2 is the same throughout.

**🔍 Approach**

Count all even and odd numbers in the array — this gives the max length for same parity subsequences.

Use dynamic tracking (greedy-like) for alternating subsequence:

Use two variables:

**even_dp**: max alternating sequence ending in even

**odd_dp**: max alternating sequence ending in odd

Traverse the array, for each number:

If it's even, update even_dp = max(even_dp, odd_dp + 1)

If it's odd, update odd_dp = max(odd_dp, even_dp + 1)

Return the maximum among:

- count of evens

- count of odds

- even_dp

- odd_dp

**🧮 Complexity**

Time Complexity: O(n)
(One pass for counting, another for building DP tracking)

Space Complexity: O(1)
(Only variables used, no extra data structures)

**🧠 Algorithm Flow**

Count even and odd elements in one pass

Build alternating parity subsequence using 2 DP variables:

even_dp → longest subsequence ending in even

odd_dp → longest subsequence ending in odd

Return the maximum of all 4 values

✅ Efficient

✅ Simple tracking

✅ Covers both "same parity" and "alternating parity" cases.

If this kitten can stand up for my code, maybe you can too 🧡

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/solutions/6964257/)_

```python
class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach2:
    def maximumLength(self, nums: List[int]) -> int:
        count_even = 0
        count_odd = 0
        for num in nums:
            if num % 2 == 0:
                count_even += 1
            else:
                count_odd += 1

        even_dp = 0
        odd_dp = 0
        for num in nums:
            if num % 2 == 0:
                even_dp = max(even_dp, odd_dp + 1)
            else:
                odd_dp = max(odd_dp, even_dp + 1)

        return max(count_even, count_odd, even_dp, odd_dp)
```

### 🐍 Python 3: even, odd or alternative||beats 100% — [`Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3.py`](./Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To find the longest valid subsequence such that `(sub[0] + sub[1]) % 2 == (sub[1] + sub[2]) % 2 == ... == (sub[x - 2] + sub[x - 1]) % 2`, it has 3 possible cases
- all evens
- all odds
- or alternative subsequence

C++ & Python, C codes are made
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the english subtitles if necessary]
1. let `n=|nums|`
2. if n==2, special case return 2
3. let `len[3]={!z, z, 1}` initially (where `z=nums[0]&1`) denote the lengths of the current longest lengths for all evens, all odds or alternative subsequence
4. Proceed the loop as follows

5. the answer is `max(len)`
6. Python code is made in the similar way
7. Add C code without array, but variables `odds  & alter`
**Why the greedy parity alternative sequence works?**

If considering the segments, ie. subarrays of consecutive numbers with the same parity.
The building of such alternative sequence is to choose any number in each segment. The begining of such sequence has always the same parity of `nums[0]`.The lengths of such sequences have always the same lengths. Greedy method works.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C++ 0ms**

**C code|0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/solutions/6964221/)_

```python
class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach3:
    def maximumLength(self, nums: List[int]) -> int:
        n=len(nums)
        if n==2: return 2
        z=nums[0]&1
        Len=[1-z, z, 1]
        for xx in nums[1:]:
            x=xx&1
            Len[x&1]+=1
            if x!=z:
                Len[2]+=1
                z=1-z
        return max(Len)
```
