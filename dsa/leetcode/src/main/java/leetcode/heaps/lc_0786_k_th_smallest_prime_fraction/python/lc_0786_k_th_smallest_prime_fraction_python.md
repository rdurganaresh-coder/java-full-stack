[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #786 — K-th Smallest Prime Fraction (Python)

## 📖 Problem Statement

You are given a sorted integer array `arr` containing `1` and **prime** numbers, where all the integers of `arr` are unique. You are also given an integer `k`.

For every `i` and `j` where `0 <= i < j < arr.length`, we consider the fraction `arr[i] / arr[j]`.

Return _the_ `k^th` _smallest fraction considered_. Return your answer as an array of integers of size `2`, where `answer[0] == arr[i]` and `answer[1] == arr[j]`.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,5], k = 3
    **Output:** [2,5]
    **Explanation:** The fractions to be considered in sorted order are:
    1/5, 1/3, 2/5, 1/2, 3/5, and 2/3.
    The third fraction is 2/5.
    

**Example 2:**
    
    
    **Input:** arr = [1,7], k = 1
    **Output:** [1,7]
    

**Constraints:**

  * `2 <= arr.length <= 1000`
  * `1 <= arr[i] <= 3 * 10^4`
  * `arr[0] == 1`
  * `arr[i]` is a **prime** number for `i > 0`.
  * All the numbers of `arr` are **unique** and sorted in **strictly increasing** order.
  * `1 <= k <= arr.length * (arr.length - 1) / 2`



**Follow up:** Can you solve the problem with better than `O(n^2)` complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0786_KThSmallestPrimeFraction_Approach1_test.py`](../../../../../../test/python/heaps/lc_0786_k_th_smallest_prime_fraction/Solution0786_KThSmallestPrimeFraction_Approach1_test.py) · [`Solution0786_KThSmallestPrimeFraction_Approach2_test.py`](../../../../../../test/python/heaps/lc_0786_k_th_smallest_prime_fraction/Solution0786_KThSmallestPrimeFraction_Approach2_test.py) · [`Solution0786_KThSmallestPrimeFraction_Approach3_test.py`](../../../../../../test/python/heaps/lc_0786_k_th_smallest_prime_fraction/Solution0786_KThSmallestPrimeFraction_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0786_KThSmallestPrimeFraction_Approach1.py`](./Solution0786_KThSmallestPrimeFraction_Approach1.py)

```python
class Solution0786_KThSmallestPrimeFraction_Approach1:
    def kthSmallestPrimeFraction(self, arr, k):
        n = len(arr)
        left, right = 0, 1.0

        # Binary search for finding the kth smallest prime fraction
        while left < right:
            # Calculate the middle value
            mid = (left + right) / 2
            # Initialize variables to keep track of maximum fraction and indices
            max_fraction = 0.0
            total_smaller_fractions = 0
            numerator_idx, denominator_idx = 0, 0
            j = 1

            # Iterate through the array to find fractions smaller than mid
            for i in range(n - 1):
                while j < n and arr[i] >= mid * arr[j]:
                    j += 1

                # Count smaller fractions
                total_smaller_fractions += (n - j)

                # If we have exhausted the array, break
                if j == n:
                    break

                # Calculate the fraction
                fraction = arr[i] / arr[j]

                # Update max_fraction and indices if necessary
                if fraction > max_fraction:
                    numerator_idx = i
                    denominator_idx = j
                    max_fraction = fraction

            # Check if we have found the kth smallest prime fraction
            if total_smaller_fractions == k:
                return [arr[numerator_idx], arr[denominator_idx]]
            elif total_smaller_fractions > k:
                right = mid  # Adjust the range for binary search
            else:
                left = mid  # Adjust the range for binary search

        return []  # Return empty list if kth smallest prime fraction not found
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0786_KThSmallestPrimeFraction_Approach2.py`](./Solution0786_KThSmallestPrimeFraction_Approach2.py)

```python
class Solution0786_KThSmallestPrimeFraction_Approach2:
    def kthSmallestPrimeFraction(self, arr, k):
        # Create a priority queue to store pairs of fractions
        pq = []

        # Custom comparator for priority queue
        def compare(a, b):
            return a[0] - b[0]

        # Push the fractions formed by dividing each element by
        # the largest element into the priority queue
        for i in range(len(arr) - 1):
            heapq.heappush(pq, ((arr[i] / arr[-1]), i, len(arr) - 1))

        # Iteratively remove the top element (smallest fraction) 
        # and replace it with the next smallest fraction
        for _ in range(k - 1):
            cur = heapq.heappop(pq)
            numerator_index = cur[1]
            denominator_index = cur[2] - 1
            if denominator_index > numerator_index:
                heapq.heappush(pq, (
                    (arr[numerator_index] / arr[denominator_index]), 
                    numerator_index, 
                    denominator_index
                ))

        # Retrieve the kth smallest fraction from 
        # the top of the priority queue
        result = heapq.heappop(pq)
        return [arr[result[1]], arr[result[2]]]
```

### 🐍 Python 3: ✅ One Line Solution — [`Solution0786_KThSmallestPrimeFraction_Approach3.py`](./Solution0786_KThSmallestPrimeFraction_Approach3.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training)

**Code #1 - Using product**

Time complexity: $$O(n^2*log(k))$$. Space complexity: $$O(k)$$.

**Code #2 - Considering Only i < j Pairs**

Time complexity: $$O(n^2*log(k))$$. Space complexity: $$O(k)$$.

**Code #3.1 - Regular Solution**

Time complexity: $$O(k*log(k))$$. Space complexity: $$O(k)$$.

**Code #3.2 - Regular Solution - Improved**

Time complexity: $$O(n+k*log(n))$$. Space complexity: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/k-th-smallest-prime-fraction/solutions/5139295/)_

```python
class Solution0786_KThSmallestPrimeFraction_Approach3:
    def kthSmallestPrimeFraction(self, a: List[int], k: int) -> List[int]:
        return nsmallest(k,product(a,a),lambda q:q[0]/q[1])[-1]
```
