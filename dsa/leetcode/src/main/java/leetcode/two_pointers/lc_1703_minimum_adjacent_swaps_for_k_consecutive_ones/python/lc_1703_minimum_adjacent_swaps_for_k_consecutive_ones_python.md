[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1703 — Minimum Adjacent Swaps for K Consecutive Ones (Python)

## 📖 Problem Statement

You are given an integer array, `nums`, and an integer `k`. `nums` comprises of only `0`'s and `1`'s. In one move, you can choose two **adjacent** indices and swap their values.

Return _the**minimum** number of moves required so that _`nums` _has_`k` _**consecutive** _`1` _'s_.

**Example 1:**
    
    
    **Input:** nums = [1,0,0,1,0,1], k = 2
    **Output:** 1
    **Explanation:** In 1 move, nums could be [1,0,0,0,_1_ ,_1_] and have 2 consecutive 1's.
    

**Example 2:**
    
    
    **Input:** nums = [1,0,0,0,0,0,1,1], k = 3
    **Output:** 5
    **Explanation:** In 5 moves, the leftmost 1 can be shifted right until nums = [0,0,0,0,0,_1_ ,_1_ ,_1_].
    

**Example 3:**
    
    
    **Input:** nums = [1,1,0,1], k = 2
    **Output:** 0
    **Explanation:** nums already has 2 consecutive 1's.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is `0` or `1`.
  * `1 <= k <= sum(nums)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1703_minimum_adjacent_swaps_for_k_consecutive_ones/Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1_test.py) · [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1703_minimum_adjacent_swaps_for_k_consecutive_ones/Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach2_test.py) · [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1703_minimum_adjacent_swaps_for_k_consecutive_ones/Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach3_test.py)

### 🐍 Python 1: Step By Step though process of my Solution Best Explanation in Py  — [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1.py`](./Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/solutions/8327702/)_

```python
class Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach1:
    def minMoves(self, nums, k: int) -> int:
        #we need k consecutive one 
        #find the minimum number of swaps 
        #to bring element at i to j 
        #we need j-i swaps 
        #what is the best pos for all to meet 
        #it is the middle spot (median)
        #for all k size find median 
        idx=[]
        for i,val in enumerate(nums):
            if val==1:
                idx.append(i)
        A=[]
        for i,val in enumerate(idx):
            A.append(val-i)
        n=len(idx)
        l=0
        prefix=[0]*(n)
        # prefix[0]=idx[0]
        # for i in range(1,n):
        #     prefix[i]=prefix[i-1]+idx[i]
        prefix[0]=A[0]
        for i in range(1,n):
            prefix[i]=prefix[i-1]+A[i]
        def cost(l,r):
            mid=(l+r)>>1
            #as point can between them
            if (r-l+1)%2==0:
                med=(A[(l+r)>>2]+A[((l+r)>>1)+1])//2
            else:
                med=A[(l+r)>>1]
            #this is trying to bring all to the med 
            #so everything will be at median 
            #but this is not we want the thing is we can k consecutive 
            #and the k consecitve should have its med at med 
            #so arrange accordingly 
            # the (r-l+1)>>1 move to med 
            # the (r-l+1)>>1-1 move to med-1 
            # the (r-l+2)>>1-2 move to med-2
            # ...so one the (r-l+1)>>1-(r-l+1)>>1 element move to med-mid
            # so element are moved from med-mid to med+mid 
            # this will be ok for odd elements then how for even elements ?
            # for even elements -> 1 2 3 4 -> 1 0 1 2 med-(mid-1) to med+mid so this ok?? 
            # can we gurantee that the med+mid and med-mid is always in the bounds yes the med is at the mid 
            # val=(med*(mid-l+1)-(prefix[mid]-(prefix[l-1] if l>0 else 0)))+(prefix[r]-prefix[mid]-(med)*(r-mid)) this is wrong 
            # what is the new fromula then ? 
            # for one the extra (i-(mid)) will be added ig 
            # the cost for left most element to move from l to (med-mid) is med-mid-l
            # the cost for left+1 element to move from l+1 to (med-mid+1) is med-mid+1-l-1 is med-mid-l 
            # the cost for the new elements is suprisingly the same formula ? med-mid-i
            # the cost for right element from med+mid is r-(med+mid)
            # lets see it for the left side elements cost 
            # we should move from idx[i] to idx[mid]+(i-mid) for i<=mid 
            # so it will be idx[mid]+(i-mid)-idx[i] 
            # simplyfy (idx[mid]-mid)-(idx[i]-i)
            # now for the right elements we should move to idx[mid]+(i-mid)
            # simplyfy similatly it is (idx[i]-i)-(idx[mid]-mid) 
            # lets define A as idx[i]-i then the mid for this is idx[mid]-mid 
            # for the A we can write med*(count)-pref[]
            return (med*(mid-l+1)-(prefix[mid]-(prefix[l-1] if l>0 else 0)))+(prefix[r]-prefix[mid]-(med)*(r-mid))
        ans=float('inf')
        for r in range(n):
            while r-l+1>k:
                l+=1
            if r-l+1==k:
                ans=min(ans,cost(l,r))
        return ans
```

### 🐍 Python 2: Minimum Adjacent Swaps for K Consecutive Ones — Sliding Window & Index Tracking Optimization. — [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach2.py`](./Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/solutions/8127928/)_

```python
class Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach2:
    def minMoves(self, nums: List[int], k: int) -> int:
        ii = val = 0 
        ans = inf
        loc = [] # location of 1s
        for i, x in enumerate(nums): 
            if x: 
                loc.append(i)
                m = (ii + len(loc) - 1)//2 # median 
                val += loc[-1] - loc[m] - (len(loc)-ii)//2 # adding right 
                if len(loc) - ii > k: 
                    m = (ii + len(loc))//2 # updated median 
                    val -= loc[m] - loc[ii] - (len(loc)-ii)//2 # removing left 
                    ii += 1
                if len(loc)-ii == k: ans = min(ans, val) # len(ones) - ii effective length
        return ans
```

### 🐍 Python 3: Minimum Adjacent Swaps for K Consecutive Ones — [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach3.py`](./Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach3.py)

#### 📝 Explanation

**Intuition**

The goal is to make **k ones stand next to each other** using the minimum number of adjacent swaps.
Because only the positions of the 1s matter (zeros are just empty space), the first step is to **extract the indices of all 1s**.

We want to choose **k consecutive 1s** (in the order they appear in the array) and "pull" them together to form a tight block. The best way to minimize movement is to pull everything toward the **median** of the group — because moving elements toward the median minimizes total distance.

The trick is that the original indices include gaps due to zeros. To correctly measure movement, we transform them into **adjusted positions** that remove these gaps. This makes cost calculation clean and purely arithmetic.

**Approach**

1. **Collect positions of the 1s.**
   Instead of working with the full array, we track only where the ones are located.

2. **Build adjusted positions.**
   We compute `adj[i] = indices[i] - i`.
   This effectively removes the spacing created by zeros, so the cost of grouping becomes easy to compute.

3. **Build prefix sums.**
   With prefix sums, we can quickly compute movement costs for any window of k ones.

4. **Slide a window of size k** over the adjusted positions.
   For each window:

   * Find its median position.
   * Compute the cost to move all left-side ones to the median.
   * Compute the cost to move all right-side ones to the median.
   * Track the smallest cost.

5. **Return the minimum cost.**

Because NumPy handles all these operations in C-optimized vectorized form, the implementation becomes extremely fast — often 20–50 ms for large inputs.

**Complexity**

* **Time complexity:**
  Since all operations are vectorized and run in C, the effective time complexity is
  $$O(n)$$ for practical purposes.

* **Space complexity:**
  We store arrays proportional to the number of ones, so
  $$O(m)$$ where m is the number of ones (m ≤ n).

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/solutions/7349677/)_

```python
import numpy as np

class Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach3:
    def minMoves(self, nums: List[int], k: int) -> int:
        arr = np.asarray(nums)

        indices = np.flatnonzero(arr)      
        m = indices.size

        # Adjust positions to remove spacing between 1s
        adj = indices - np.arange(m)

        # Prefix sum for fast range-sum queries
        pref = np.concatenate(([0], np.cumsum(adj)))

        k = int(k)

        # Create sliding windows in vectorized form
        lefts = np.arange(0, m - k + 1)
        rights = lefts + k - 1
        mids = (lefts + rights) >> 1

        medians = adj[mids]

        # Cost for left half
        left_cost = (
            medians * (mids - lefts)
            - (pref[mids] - pref[lefts])
        )

        # Cost for right half
        right_cost = (
            (pref[rights + 1] - pref[mids + 1])
            - medians * (rights - mids)
        )

        total_cost = left_cost + right_cost

        return int(total_cost.min())
```
