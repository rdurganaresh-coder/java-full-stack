[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3584 — Maximum Product of First and Last Elements of a Subsequence (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `m`.

Return the **maximum** product of the first and last elements of any **subsequence** of `nums` of size `m`.

**Example 1:**

**Input:** nums = [-1,-9,2,3,-2,-3,1], m = 1

**Output:** 81

**Explanation:**

The subsequence `[-9]` has the largest product of the first and last elements: `-9 * -9 = 81`. Therefore, the answer is 81.

**Example 2:**

**Input:** nums = [1,3,-5,5,6,-4], m = 3

**Output:** 20

**Explanation:**

The subsequence `[-5, 6, -4]` has the largest product of the first and last elements.

**Example 3:**

**Input:** nums = [2,-1,2,-6,5,2,-5,7], m = 2

**Output:** 35

**Explanation:**

The subsequence `[5, 7]` has the largest product of the first and last elements.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^5 <= nums[i] <= 10^5`
  * `1 <= m <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence/Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1_test.py) · [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence/Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2_test.py) · [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence/Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3_test.py)

### 🐍 Python 1: 💀 Heap + Two Pointers — [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1.py`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1.py)

#### 📝 Explanation

**Intuition**

We want to get a maximum product between two numbers. Let's say we iterate from left to right and call the current value the left value.
- If the left value is positive, we want to get the maximum positive number on the right that is far enough.
- If the left value is negative, we want to get the maximum negative number on the right that is far enough.
- To find this right value in LogN time, we can use a **maxheap** datastructure, which tracks (value, index). If we see an index that is already passed the left value, we can toss it out and get a new max value from the heap.

**Approach**

Heap + Two Pointers

1. Transform the problem:
maximize `leftVal * rightVal`
Such that:
`rightIdx - leftIdx >= m - 1`
Rewritten as:
`rightIdx >= leftIdx + m - 1`

2. Have four heaps that store (rightVal, rightIdx):
Negative maxheap
Positive maxheap
Negative minheap
Positive minheap

3. Iterate for each leftVal in nums from left to right.
    - Use maxheap to get the right value that maximizes the product of leftVal \* rightVal
        - If leftVal is positive, use positive maxheap to get the highest positive value that we can use on the right (positive \* highestPositive to optimize product)
        - If leftVal is negative, use negative maxheap (negative \* highestNegative)
    - If those maxheaps run out, use minheap
        - If leftVal is positive, use negative minheap to get the lowest negative value since we don't have a positive right value (this will multiply to get the lowest negative product)
        - If leftVal is negative, use positive minheap
    - Keep track of highest positive/negative, lowest positive/negative and their repsective indices so that we can use them to on each iteration of leftVal. Update them as they expire
    - If we pop from heap an element with an index that is too small, we can't use it anymore, so keep popping from heap to find another one that works

**Complexity**

- Time complexity: O(NLogN)
N: Iterate on nums for left value
LogN: Heap operations

- Space complexity: O(N)
negMaxHeap, posMaxHeap, negMinHeap, posMinHeap

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/solutions/6844788/)_

```python
class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1:
    def maximumProduct(self, nums: List[int], m: int) -> int:
        # Set up heaps of (rightVal, rightIdx)
        negMaxHeap, posMaxHeap, negMinHeap, posMinHeap = [], [], [], []
        for idx, val in enumerate(nums):
            if val < 0:
                heapq.heappush(negMaxHeap, (val, idx)) # Highest negative numbers first
                heapq.heappush(negMinHeap, (-val, idx)) # Lowest negative numbers first
            else:
                heapq.heappush(posMaxHeap, (-val, idx)) # Highest positive numbers first
                heapq.heappush(posMinHeap, (val, idx)) # Lowest positive numbers first

        # Highest positive/negative, lowest positive/negative and their repsective indices
        highPos, highPosIdx = -inf, -1
        highNeg, highNegIdx = inf, -1
        lowPos, lowPosIdx = inf, -1
        lowNeg, lowNegIdx = -inf, -1

        maxProduct = -inf
        for leftIdx, leftVal in enumerate(nums):
            # Update highest positive
            if (highPos != None) and highPosIdx < leftIdx + m - 1:
                # Gap is less than m, need to find another highest positive
                while posMaxHeap and posMaxHeap[0][1] < leftIdx + m - 1:
                    heapq.heappop(posMaxHeap)

                if posMaxHeap:
                    # This one should work
                    highPos, highPosIdx = heapq.heappop(posMaxHeap)
                    highPos *= -1
                else:
                    highPos, highPosIdx = None, None

            # Update highest negative
            if (highNeg != None) and highNegIdx < leftIdx + m - 1:
                while negMaxHeap and negMaxHeap[0][1] < leftIdx + m - 1:
                    heapq.heappop(negMaxHeap)

                if negMaxHeap:
                    highNeg, highNegIdx = heapq.heappop(negMaxHeap)
                else:
                    highNeg, highNegIdx = None, None

            # Update lowest positive
            if (lowPos != None) and lowPosIdx < leftIdx + m - 1:
                while posMinHeap and posMinHeap[0][1] < leftIdx + m - 1:
                    heapq.heappop(posMinHeap)

                if posMinHeap:
                    lowPos, lowPosIdx = heapq.heappop(posMinHeap)
                else:
                    lowPos, lowPosIdx = None, None

            # Update lowest negative
            if (lowNeg != None) and lowNegIdx < leftIdx + m - 1:
                while negMinHeap and negMinHeap[0][1] < leftIdx + m - 1:
                    heapq.heappop(negMinHeap)

                if negMinHeap:
                    lowNeg, lowNegIdx = heapq.heappop(negMinHeap)
                    lowNeg *= -1
                else:
                    lowNeg, lowNegIdx = None, None

            # Get the max product for this leftVal
            product = -inf
            if leftVal < 0:
                if highNeg != None:
                    product = leftVal * highNeg
                else:
                    # Ran out of negatives, use lowest positive to minimize negative product
                    if lowPos != None:
                        product = leftVal * lowPos
            else: # leftVal >= 0
                if highPos != None:
                    product = leftVal * highPos
                else:
                    # Ran out of positives, use lowest negative to minimize negative product
                    if lowNeg != None:
                        product = leftVal * lowNeg
            maxProduct = max(maxProduct, product)

        return maxProduct
```

### 🐍 Python 2: 😳 Sliding window — [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2.py`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2.py)

#### 📝 Explanation

**Intuition**

The goal is to find a left value and right value where their positions are m-1 apart and yield the maximum product.
To get this, we can keep track of the maximum and minimum left values that are m-1 apart as we iterate from left to right.

**Approach**

Sliding window

1. Start iterating from nums[m-1] since the first left value has to be nums[0]

2. Then as we move forward, we're updating the max and min values after incorporating the new index that is now at least m-1 distance apart.

3. We can check for this new product by taking the max of:
    - current max
    - rightVal * maxLeft (for positive rightVal)
    - rightVal * minLeft (for negative leftVal)

**Complexity**

- Time complexity: O(N-m) where N=len(nums)
We're iterating from m-1 to N.

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/solutions/6851965/)_

```python
class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2:
    def maximumProduct(self, nums: List[int], m: int) -> int:
        N = len(nums)
        maxLeft = minLeft = nums[0]

        # Start off being at least m-1 distance apart (this gives subsequence of size m)
        max_product = -inf
        for idx in range(m-1, N):
            rightVal = nums[idx]

            # Check to see if there are new updates to maxLeft and minLeft
            maxLeft = max(maxLeft, nums[idx+1-m])
            minLeft = min(minLeft, nums[idx+1-m])

            # Check to see if there is a new max product
            max_product = max(max_product, rightVal * maxLeft, rightVal * minLeft)

        return max_product
```

### 🐍 Python 3: Python3 ||  prefix-suffix on max-min || T/S: 74% / 41 % — [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3.py`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3.py)

#### 📝 Explanation

Here's the plan:

1. We build prefix-*max* and suffix-*max* for for `nums`, then offset them by `m`., then find the greatest product at each index.

1. We repeat for *min*.
2. We return the greater of the two as the solution.

[https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/submissions/1665403357/](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/submissions/1665403357/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/solutions/6847998/)_

```python
class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3:
    def maximumProduct(self, nums: List[int], m: int) -> int:

        mxLeft = accumulate(nums, max)
        mxRght = list(accumulate(reversed(nums[m-1:]), max))[::-1]

        mnLeft = accumulate(nums, min)
        mnRght = list(accumulate(reversed(nums[m-1:]), min))[::-1]

        return max(max(map(mul, mxLeft, mxRght)),
                   max(map(mul, mnLeft, mnRght)))
```
