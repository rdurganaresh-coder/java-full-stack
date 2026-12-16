[← Back to Binary Search](../../README.md)

# 🧩 #1862 — Sum of Floored Pairs (Python)

## 📖 Problem Statement

Given an integer array `nums`, return the sum of `floor(nums[i] / nums[j])` for all pairs of indices `0 <= i, j < nums.length` in the array. Since the answer may be too large, return it **modulo** `10^9 + 7`.

The `floor()` function returns the integer part of the division.

**Example 1:**
    
    
    **Input:** nums = [2,5,9]
    **Output:** 10
    **Explanation:**
    floor(2 / 5) = floor(2 / 9) = floor(5 / 9) = 0
    floor(2 / 2) = floor(5 / 5) = floor(9 / 9) = 1
    floor(5 / 2) = 2
    floor(9 / 2) = 4
    floor(9 / 5) = 1
    We calculate the floor of the division for every pair of indices in the array then sum them up.
    

**Example 2:**
    
    
    **Input:** nums = [7,7,7,7,7,7,7]
    **Output:** 49
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1862_SumOfFlooredPairs_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1862_sum_of_floored_pairs/Solution1862_SumOfFlooredPairs_Approach1_test.py) · [`Solution1862_SumOfFlooredPairs_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1862_sum_of_floored_pairs/Solution1862_SumOfFlooredPairs_Approach2_test.py)

### 🐍 Python 1: Python3/C++ Fenwick Tree Solution  — [`Solution1862_SumOfFlooredPairs_Approach1.py`](./Solution1862_SumOfFlooredPairs_Approach1.py)

#### 📝 Explanation

**Approach**

For each possible $i<100000$, we have the fact that:
- numbers between $i*k$ and $i*(k+1)-1$ gives $k$ when divided by $i$
- numbers between $i*(k+1)$ and $i*(k+2)-1$ gives $k+1$ when divided  by $i$
- and so on

We can use this fact to find each interval $[left,right]$ in which all numbers give k when divided by i. To find how many numbers is presenet in the interval $[left,right]$, we can use fenwick tree.

**Complexity**

- Time complexity: $O(n*sqrt(n)*log(n))$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(n)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Python3**

**C++**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-floored-pairs/solutions/6381222/)_

```python
mod=10**9+7
class Solution1862_SumOfFlooredPairs_Approach1:
    def sumOfFlooredPairs(self, nums: List[int]) -> int:
        mx,res=max(nums),0
        tree=[0]*4*mx
        cnt=Counter(nums)

        def addVal(idx,val):
            idx+=1
            while idx<len(tree):
                tree[idx]+=val
                idx+=idx&(-idx)

        def getVal(idx):
            res,idx=0,idx+1
            while idx>0:
                res+=tree[idx]
                idx-=idx&(-idx)
            return res            

        for i in nums:
            addVal(i,1)

        for i in range(1,mx+1):
            freq=cnt[i]  
            if not freq:continue          
            for j in range(i,mx+1,i):                
                d=j//i                
                left,right=max(0,j),min(mx,j+i-1)                
                tot=getVal(right)-getVal(left-1)
                res+=freq*tot*d
                res%=mod

        return res
```

### 🐍 Python 2: 1862. Sum of Floored Pairs — [`Solution1862_SumOfFlooredPairs_Approach2.py`](./Solution1862_SumOfFlooredPairs_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/sum-of-floored-pairs/solutions/8556535/)_

```python
class Solution1862_SumOfFlooredPairs_Approach2:
    def sumOfFlooredPairs(self, nums):
        MOD = 10**9 + 7
        max_num = max(nums)

        freq = [0] * (max_num + 1)
        for x in nums:
            freq[x] += 1

        prefix = [0] * (max_num + 1)
        for i in range(1, max_num + 1):
            prefix[i] = prefix[i - 1] + freq[i]

        ans = 0

        for x in range(1, max_num + 1):
            if freq[x] == 0:
                continue

            k = 1
            while k * x <= max_num:
                left = k * x
                right = min((k + 1) * x - 1, max_num)
                count = prefix[right] - prefix[left - 1]

                ans += freq[x] * k * count
                k += 1

        return ans % MOD
```
