[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #982 — Triples with Bitwise AND Equal To Zero (Python)

## 📖 Problem Statement

Given an integer array nums, return _the number of**AND triples**_.

An **AND triple** is a triple of indices `(i, j, k)` such that:

  * `0 <= i < nums.length`
  * `0 <= j < nums.length`
  * `0 <= k < nums.length`
  * `nums[i] & nums[j] & nums[k] == 0`, where `&` represents the bitwise-AND operator.



**Example 1:**
    
    
    **Input:** nums = [2,1,3]
    **Output:** 12
    **Explanation:** We could choose the following i, j, k triples:
    (i=0, j=0, k=1) : 2 & 2 & 1
    (i=0, j=1, k=0) : 2 & 1 & 2
    (i=0, j=1, k=1) : 2 & 1 & 1
    (i=0, j=1, k=2) : 2 & 1 & 3
    (i=0, j=2, k=1) : 2 & 3 & 1
    (i=1, j=0, k=0) : 1 & 2 & 2
    (i=1, j=0, k=1) : 1 & 2 & 1
    (i=1, j=0, k=2) : 1 & 2 & 3
    (i=1, j=1, k=0) : 1 & 1 & 2
    (i=1, j=2, k=0) : 1 & 3 & 2
    (i=2, j=0, k=1) : 3 & 2 & 1
    (i=2, j=1, k=0) : 3 & 1 & 2
    

**Example 2:**
    
    
    **Input:** nums = [0,0,0]
    **Output:** 27
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] < 2^16`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0982_TriplesWithBitwiseAndEqualToZero_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0982_triples_with_bitwise_and_equal_to_zero/Solution0982_TriplesWithBitwiseAndEqualToZero_Approach1_test.py) · [`Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0982_triples_with_bitwise_and_equal_to_zero/Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2_test.py) · [`Solution0982_TriplesWithBitwiseAndEqualToZero_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0982_triples_with_bitwise_and_equal_to_zero/Solution0982_TriplesWithBitwiseAndEqualToZero_Approach3_test.py)

### 🐍 Python 1: simple precomputation  — [`Solution0982_TriplesWithBitwiseAndEqualToZero_Approach1.py`](./Solution0982_TriplesWithBitwiseAndEqualToZero_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/triples-with-bitwise-and-equal-to-zero/solutions/8513898/)_

```python
class Solution0982_TriplesWithBitwiseAndEqualToZero_Approach1:
    def countTriplets(self, nums: List[int]) -> int:
        #find the triplets with bitwise and == 0 
        #should solve in O(n**2)

        #as stephen said we should keep the thinking towards the intuiton rather than the algo 

        #why we should we do it in O(N**2)

        #precompute the O(N**2) pairs ?? 


        #only 2**16 numbers so 2**16 and pairs are there 

        pairs=defaultdict(int)
        n=len(nums)
        for i in range(n):
            for j in range(n):
                pairs[(nums[i]&nums[j])]+=1
        cnt=0
        for i in range(n):
            for val in pairs:
                if (nums[i]&val)==0:
                    cnt+=pairs[val]
        return cnt
```

### 🐍 Python 2: python3 — [`Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2.py`](./Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2.py)

```python
class Solution0982_TriplesWithBitwiseAndEqualToZero_Approach2:
    def countTriplets(self, nums: List[int]) -> int:
        # brute force: nope

        # better: make a vector with the ways to make all 2**16 possible AND values,
        # in O(n**2). Then for each number, iterate through all 2**16 AND values and
        # sum up all entries where counts[a] | a&n == 0
        #   Speed up: use the brilliant "masked decrement."
        #      let y = ~n & ((1<<16)-1), i.e. 1s everywhere n has zeros. The most ones possible.
        #      then do y = (y-1) & ~n until y is 0. Each subtracts one from the LSB of ~n.
        #      It basically counts down from 11111...11_2 down to 0000...000_2, but where the 1s
        #      are where they are in ~n. It's brilliant. This cuts down on the number of combinations
        #      significantly.

        # The galaxy brain solution: a modified Walsh-Hadamard transformation.

        def transform(c: list[int], forward: bool) -> None:
            """
            Applies the linear transformation T to c in-place.

            T has the property T*(c $ d) == T*c : T*d where
               c and d are vectors of counts
               c $ d is the answer: (c$d)[a] is the number of index pairs
                   (i, j) where i is in c, j is in d, and i & j == a

            T is recursively defined:

            T_2 = [1 1]
                  [0 1]

            T_{2N} = T_N x T_2; where x is the direct product
                   = [T_N  T_N]
                     [ 0   T_N]

            @param forward: if True, applies T to c in place.
                            if False, applies inverse(T) to c in place.
            """

            # exploits the recursive definition of 
            # T_{2N} = [T_N*firstN + T_N*nextN; T_N*nextN]
            # to compute it with divide-and-conquer. Conceptually it's
            # recursive, but in this case it simplifies to an
            # iterative algorithm since T_4 depends on pairs,
            # T_8 depends on groups of 4, and so on.

            h = 1 # half current group size
            sign = +1 if forward else -1
            while h < len(c):
                for s in range(0, len(c), 2*h): # start of each group
                    for i in range(s, s+h):
                        c[i] += sign*c[i+h]

                h *= 2

        most = max(nums)
        if most == 0:
            return len(nums)**3

        bits = ceil(log2(most)) + 1

        N = (1 << bits) # number of possible & results (must be a power of 2)
        ALL = N-1 # bit mask

        c = [0] * N # counts of each value
        for n in nums:
            c[n] += 1

        transform(c, forward=True)
        for i in range(N):
            c[i] **= 3
        transform(c, forward=False)

        return c[0]
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution0982_TriplesWithBitwiseAndEqualToZero_Approach3.py`](./Solution0982_TriplesWithBitwiseAndEqualToZero_Approach3.py)

```python
from collections import Counter

class Solution0982_TriplesWithBitwiseAndEqualToZero_Approach3:
    def countTriplets(self, nums: list[int]) -> int:
        counts = Counter()
        for a in nums:
            for b in nums:
                counts[a & b] += 1
        res = 0
        for x in nums:
            for k, v in counts.items():
                if x & k == 0:
                    res += v
        return res
```
