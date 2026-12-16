[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3587 — Minimum Adjacent Swaps to Alternate Parity (Python)

## 📖 Problem Statement

You are given an array `nums` of **distinct** integers.

In one operation, you can swap any two **adjacent** elements in the array.

An arrangement of the array is considered **valid** if the parity of adjacent elements **alternates** , meaning every pair of neighboring elements consists of one even and one odd number.

Return the **minimum** number of adjacent swaps required to transform `nums` into any valid arrangement.

If it is impossible to rearrange `nums` such that no two adjacent elements have the same parity, return `-1`.

**Example 1:**

**Input:** nums = [2,4,6,5,7]

**Output:** 3

**Explanation:**

Swapping 5 and 6, the array becomes `[2,4,5,6,7]`

Swapping 5 and 4, the array becomes `[2,5,4,6,7]`

Swapping 6 and 7, the array becomes `[2,5,4,7,6]`. The array is now a valid arrangement. Thus, the answer is 3.

**Example 2:**

**Input:** nums = [2,4,5,7]

**Output:** 1

**Explanation:**

By swapping 4 and 5, the array becomes `[2,5,4,7]`, which is a valid arrangement. Thus, the answer is 1.

**Example 3:**

**Input:** nums = [1,2,3]

**Output:** 0

**Explanation:**

The array is already a valid arrangement. Thus, no operations are needed.

**Example 4:**

**Input:** nums = [4,5,6,8]

**Output:** -1

**Explanation:**

No valid arrangement is possible. Thus, the answer is -1.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * All elements in `nums` are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1_test.py`](../../../../../../test/python/arrays/lc_3587_minimum_adjacent_swaps_to_alternate_parity/Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1_test.py) · [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2_test.py`](../../../../../../test/python/arrays/lc_3587_minimum_adjacent_swaps_to_alternate_parity/Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2_test.py) · [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3_test.py`](../../../../../../test/python/arrays/lc_3587_minimum_adjacent_swaps_to_alternate_parity/Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3_test.py)

### 🐍 Python 1: Python3 ||   Four cases     ||| T/S: 99% / 58% — [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.py`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.py)

#### 📝 Explanation

Here's the plan:

We address four cases based on the counts of *evens* and *odds*. We use the function `minSwaps` to compute the number of moves required from a list of indices of the *odds*.
1. The counts of *odds* and *evens* in list `nums` are equal. In this case, the initial odd could be assigned to either `nums[0]` or to `nums[1]`.

1. The count of *odds* is one greater than the count of *evens* . In this case, the initial odd is assigned to `nums[0]`.

1. The count of *odds* is one less than the count of *evens*. In this case, the initial odd is assigned to `nums[1]`.

1. The counts of *odds* and *evens* differ by greater than one. In this case, we return -1.

[https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/submissions/1671976090/](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/submissions/1671976090/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/solutions/6870157/)_

```python
class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1:
    def minSwaps(self, nums: List[int]) -> int:

        def countSwaps(start):
            return sum(map(abs,map(sub, ones,range(start,n,2))))


        ones = [i for i, num in enumerate(nums) if num%2 == 1]
        n, m = len(nums), 2 * len(ones)

        if m == n:                                          # 1)
            return min(countSwaps(0), countSwaps(1))

        if m == n + 1:                                      # 2)
            return countSwaps(0)

        if m == n - 1:                                      # 3)
            return countSwaps(1)

        return -1                                           # 4)
```

### 🐍 Python 2: Python | Greedy + Even/Odd Index Mapping | O(n) Time & Space — [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2.py`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2.py)

#### 📝 Explanation

**Intuition**

To alternate parity in an array (even-odd-even or odd-even-odd), each number must be placed at an index where its parity matches the pattern. Since we can only swap **adjacent elements**, the minimum number of moves is equivalent to the **total distance** elements need to move, divided by 2 (since each swap only moves by 1 index).

**Approach**

1. First, collect the indices of all even and all odd elements.
2. If the absolute difference between counts of even and odd numbers is more than 1, it's impossible to alternate → return `-1`.
3. Try two possible valid patterns:
   - Start with an even number at index 0.
   - Start with an odd number at index 0.
4. For each pattern, simulate placing evens and odds at the appropriate indices, summing the absolute distances.
5. Return the minimum number of adjacent swaps required (i.e., `total_distance // 2`).

**Complexity**

- Time complexity :  $$O(n)$$
We traverse the array once and perform a linear number of operations per possible pattern.

- Space complexity :  $$O(n)$$
We store the indices of even and odd numbers.

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/solutions/6874432/)_

```python
class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2:
    def minSwaps(self, nums: List[int]) -> int:
        even, odd = [], []
        for i, n in enumerate(nums):
            if n%2 == 0: even.append(i)
            else: odd.append(i)
        if abs(len(even)-len(odd)) > 1: return -1

        def swaps(start):
            swp = 0
            evn = even.copy()
            ods = odd.copy()
            for i in range(len(nums)):
                if start:
                    if i%2 == 0: swp += abs(i-evn.pop(0))
                    else: swp += abs(i-ods.pop(0))
                else:
                    if i%2 == 0: swp += abs(i-ods.pop(0))
                    else: swp += abs(i-evn.pop(0))
            return swp//2

        if len(even) == len(odd): return min(swaps(True), swaps(False))
        elif len(even) > len(odd): return swaps(True)
        else: return swaps(False)
```

### 🐍 Python 3: Minimum Adjacent Swaps Trick — [`Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3.py`](./Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3.py)

#### 📝 Explanation

**Minimum Adjacent Swaps Trick**

For adjacent swaps, the minimum swaps equals the sum of distances of misplaced elements.

Example:

nums = [2,4,6,5,7]
parity = E E E O O
target = E O E O E

Track indices of evens (or odds).

Example:

even positions now: 0 1 2
even positions target: 0 2 4

Cost:

|0-0| + |1-2| + |2-4| = 0 + 1 + 2 = 3

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/solutions/7645693/)_

```python
class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3:
    def minSwaps(self, nums: List[int]) -> int:
        n = len(nums)

        evens = [i for i,x in enumerate(nums) if x % 2 == 0]
        odds = [i for i,x in enumerate(nums) if x % 2 == 1]

        if abs(len(evens) - len(odds)) > 1:
            return -1

        def calc(start_even):
            swaps = 0
            idx = 0

            for i in range(n):
                if (i % 2 == 0) == start_even:
                    swaps += abs(evens[idx] - i)
                    idx += 1

            return swaps

        res = float('inf')

        if len(evens) >= len(odds):
            res = min(res,calc(True))
        if len(odds) >= len(evens):
            res = min(res,calc(False))

        return res
```
