[← Back to Dynamic Programming](../../README.md)

# 🧩 #1755 — Closest Subsequence Sum (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `goal`.

You want to choose a subsequence of `nums` such that the sum of its elements is the closest possible to `goal`. That is, if the sum of the subsequence's elements is `sum`, then you want to **minimize the absolute difference** `abs(sum - goal)`.

Return _the**minimum** possible value of_ `abs(sum - goal)`.

Note that a subsequence of an array is an array formed by removing some elements **(possibly all or none)** of the original array.

**Example 1:**
    
    
    **Input:** nums = [5,-7,3,5], goal = 6
    **Output:** 0
    **Explanation:** Choose the whole array as a subsequence, with a sum of 6.
    This is equal to the goal, so the absolute difference is 0.
    

**Example 2:**
    
    
    **Input:** nums = [7,-9,15,-2], goal = -5
    **Output:** 1
    **Explanation:** Choose the subsequence [7,-9,-2], with a sum of -4.
    The absolute difference is abs(-4 - (-5)) = abs(1) = 1, which is the minimum.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], goal = -7
    **Output:** 7
    

**Constraints:**

  * `1 <= nums.length <= 40`
  * `-10^7 <= nums[i] <= 10^7`
  * `-10^9 <= goal <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1755_ClosestSubsequenceSum_Approach1_test.py`](../../../../../../test/python/dp/lc_1755_closest_subsequence_sum/Solution1755_ClosestSubsequenceSum_Approach1_test.py) · [`Solution1755_ClosestSubsequenceSum_Approach2_test.py`](../../../../../../test/python/dp/lc_1755_closest_subsequence_sum/Solution1755_ClosestSubsequenceSum_Approach2_test.py) · [`Solution1755_ClosestSubsequenceSum_Approach3_test.py`](../../../../../../test/python/dp/lc_1755_closest_subsequence_sum/Solution1755_ClosestSubsequenceSum_Approach3_test.py)

### 🐍 Python 1: 53ms and half the memory usage: Schroeppel-Shamir's algorithm — [`Solution1755_ClosestSubsequenceSum_Approach1.py`](./Solution1755_ClosestSubsequenceSum_Approach1.py)

#### 📝 Explanation

Go:

Python:

**Approach**

<!-- Describe your approach to solving the problem. -->

Take [Ye Gao's solution](https://leetcode.com/problems/closest-subsequence-sum/solutions/1053790/python3-divide-in-half-by-ye15-rh6y) as reference. It generates all combinations of sums for the two halves of the array. We can improve this by lazily generating the combinations using two lists, in other words, split the input array in four. We traverse the two quarters in a mergesort fashion, generating the combinations when required. Thus we replace the inner binary search with heap operations, which hold pointers to the two lists we created. Heap operations are slower than binary search, the win here is in being more memory friendly and speeding up the preprocessing step.

Some reference: [CodeForces](https://codeforces.com/blog/entry/155406)

**Complexity**

- Time complexity: $$O(n 2^{n/4})$$ for `sums()` and $$O(n 2^{n/2})$$ for the main loop. The original solution spends $$O(n 2^{n/2})$$ time in `sums()`, and since the main loop can return early, this has some advantage in some inputs.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(2^{n/4})$$. The largest test case stores $2^{16}$ unique combinations of sums in the normal approach. This approach generates $2^9$ combinations in the largest test case.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Tinkering**

For Go and C++ I found more success splitting the array in uneven parts: the parts that would receive the heap receive 1/8 of the numbers (at most 5 numbers, so sums size is at most $2^5$) and the numbers that would get lazily requested receive 3/8 each (at most 15 numbers, size $2^{15}$).
Then I replaced the heap with a dumb linear scan to update the smallest entry. This improved the time from 99ms to 53ms!!!

_Explanation source: [original post](https://leetcode.com/problems/closest-subsequence-sum/solutions/8608392/)_

```python
class Solution1755_ClosestSubsequenceSum_Approach1:
    def minAbsDifference(self, nums: list[int], goal: int) -> int:
        def sums(arr):
            s = {0}
            for x in arr:
                s |= {v + x for v in s}
            return sorted(s)

        def advance(heap, arr1, arr2):
            top = heap[0][0]
            while heap and heap[0][0] == top:
                _, i, j = heap[0]
                j += 1
                if j < len(arr2):
                    heapreplace(heap, (arr1[i] + arr2[j], i, j))
                else:
                    heappop(heap)

        A = sums(nums[::4])
        B = sums(nums[1::4])
        C = sums([-v for v in nums[2::4]])
        D = sums([-v for v in nums[3::4]])
        X = [(a + B[0], i, 0) for i, a in enumerate(A)]
        Y = [(c + D[0], i, 0) for i, c in enumerate(C)]
        best = abs(goal)

        while best and X and Y:
            diff = X[0][0] - Y[0][0] - goal
            if diff < 0:
                best = min(best, -diff)
                advance(X, A, B)
            else:
                best = min(best, diff)
                advance(Y, C, D)
        return best
```

### 🐍 Python 2:  🚀 Closest Subsequence Sum — Meet in the Middle || Python3 🐍 — [`Solution1755_ClosestSubsequenceSum_Approach2.py`](./Solution1755_ClosestSubsequenceSum_Approach2.py)

#### 📝 Explanation

**Intuition**

The goal is to find a subsequence whose sum is as close as possible to `goal`.

Trying every subsequence directly would take exponential time. Since the array can be split into two halves, we can generate all possible subset sums for each half separately.

Then, for every sum from the second half, we binary-search the first-half sums for the value closest to `goal - x`.

**Approach**

- Split `nums` into two halves.
- Generate all possible subset sums for each half using `fn`.
- Sort the subset sums of the first half.
- For every subset sum `x` from the second half:
  - We need a first-half sum close to `goal - x`.
  - Use `bisect_left` to find the closest candidate.
  - Check both the element at `k` and the element immediately before it.
- Keep the minimum absolute difference found.

**Complexity**

- Time complexity: $$O(2^{n/2} \log(2^{n/2}))$$
- Space complexity: $$O(2^{n/2})$$

_Explanation source: [original post](https://leetcode.com/problems/closest-subsequence-sum/solutions/8583046/)_

```python
class Solution1755_ClosestSubsequenceSum_Approach2:
    def minAbsDifference(self, nums: List[int], goal: int) -> int:

        def fn(nums):
            ans = {0}
            for x in nums: 
                ans |= {x + y for y in ans}
            return ans 

        nums0 = sorted(fn(nums[:len(nums)//2]))

        ans = inf
        for x in fn(nums[len(nums)//2:]): 
            k = bisect_left(nums0, goal - x)
            if k < len(nums0): ans = min(ans, nums0[k] + x - goal)
            if 0 < k: ans = min(ans, goal - x - nums0[k-1])
        return ans
```

### 🐍 Python 3: 🔴🔴MeetInTheMiddle on 🚀subsetSum-- 🇺🇸bitMasking🚀and lower⭐️,upperbound ..sorted binary search  — [`Solution1755_ClosestSubsequenceSum_Approach3.py`](./Solution1755_ClosestSubsequenceSum_Approach3.py)

```python
# codestorytiwhtmik has a good video on this concept and good playlist too

class Solution1755_ClosestSubsequenceSum_Approach3:
    def minAbsDifference(self, nums: List[int], goal: int) -> int:
        n = len(nums)
        # subsequence involves pick not pick so 2^n time complexity thing


        # this is a meet in the middle problem becase it requires kind of 2^n thing and n is 40 here
        # if we break it into 20,20 time complexity will be 2^20 +2^20
        # 2^20 is kindo fo 10^6 so works well i guewss
        #------------------------------------------------------

        n1 = n//2
        n2 = n-n1

        #------------------------------------------------------
        subsetSumsA = []
        for mask in range(1<<n1): #[0,1,2,,,,,(2^n1)-1]
            tot = 0 
            for i in range(n1):
                if (mask)&(1<<i):
                    tot+=nums[i]
            subsetSumsA.append(tot)
        #------------------------------------------------------
        subsetSumsB = []
        for mask in range(1<<n2): #[0,1,2,,,,,(2^n1)-1]
            tot = 0 
            for i in range(n2):
                if (mask)&(1<<i):
                    # tot+=nums[i]
                    tot+=nums[i+n1] # ⭐ second half
            subsetSumsB.append(tot)
        #------------------------------------------------------



        subsetSumsB.sort()

        mindiff = 10**14

        for sumA in subsetSumsA:
            need = (goal- sumA) # we nee
            #we need lower bound of need in arrayB ie arrrSubsetSumsB
            #becase lower bound or upperbound of need will be as close ot making need thus 

        # lower_bound 
            idx = bisect_left(subsetSumsB, need)  # finds the lower bound. 

            # Candidate: lower_bound
            if idx < len(subsetSumsB):
                sumB = subsetSumsB[idx] #right elemnt
                total = sumA + sumB

                mindiff = min(mindiff, abs(total - goal))

            # Candidate: previous element
            if idx > 0:
                total = sumA + subsetSumsB[idx - 1]  #left elemnt
                mindiff = min(mindiff, abs(total - goal))

        return mindiff

        #------------------------------------------------------
```
