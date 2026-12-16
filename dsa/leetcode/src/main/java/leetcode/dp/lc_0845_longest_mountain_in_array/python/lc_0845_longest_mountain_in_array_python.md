[← Back to Dynamic Programming](../../README.md)

# 🧩 #845 — Longest Mountain in Array (Python)

## 📖 Problem Statement

You may recall that an array `arr` is a **mountain array** if and only if:

  * `arr.length >= 3`
  * There exists some index `i` (**0-indexed**) with `0 < i < arr.length - 1` such that: 
    * `arr[0] < arr[1] < ... < arr[i - 1] < arr[i]`
    * `arr[i] > arr[i + 1] > ... > arr[arr.length - 1]`



Given an integer array `arr`, return _the length of the longest subarray, which is a mountain_. Return `0` if there is no mountain subarray.

**Example 1:**
    
    
    **Input:** arr = [2,1,4,7,3,2,5]
    **Output:** 5
    **Explanation:** The largest mountain is [1,4,7,3,2] which has length 5.
    

**Example 2:**
    
    
    **Input:** arr = [2,2,2]
    **Output:** 0
    **Explanation:** There is no mountain.
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `0 <= arr[i] <= 10^4`



**Follow up:**

  * Can you solve it using only one pass?
  * Can you solve it in `O(1)` space?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0845_LongestMountainInArray_Approach1_test.py`](../../../../../../test/python/dp/lc_0845_longest_mountain_in_array/Solution0845_LongestMountainInArray_Approach1_test.py) · [`Solution0845_LongestMountainInArray_Approach2_test.py`](../../../../../../test/python/dp/lc_0845_longest_mountain_in_array/Solution0845_LongestMountainInArray_Approach2_test.py) · [`Solution0845_LongestMountainInArray_Approach3_test.py`](../../../../../../test/python/dp/lc_0845_longest_mountain_in_array/Solution0845_LongestMountainInArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0845_LongestMountainInArray_Approach1.py`](./Solution0845_LongestMountainInArray_Approach1.py)

```python
class Solution0845_LongestMountainInArray_Approach1(object):
    def longestMountain(self, A):
        N = len(A)
        ans = base = 0

        while base < N:
            end = base
            if end + 1 < N and A[end] < A[end + 1]: #if base is a left-boundary
                #set end to the peak of this potential mountain
                while end+1 < N and A[end] < A[end+1]:
                    end += 1

                if end + 1 < N and A[end] > A[end + 1]: #if end is really a peak..
                    #set 'end' to right-boundary of mountain
                    while end+1 < N and A[end] > A[end+1]:
                        end += 1
                    #record candidate answer
                    ans = max(ans, end - base + 1)

            base = max(end, base + 1)

        return ans
```

### 🐍 Python 2: Beats 100% | Peak Finding & Two Pointers | Java | C++ | Python — [`Solution0845_LongestMountainInArray_Approach2.py`](./Solution0845_LongestMountainInArray_Approach2.py)

#### 📝 Explanation

**Intuition**

To identify a "mountain" subarray, the most defining characteristic we can look for is its **peak**. A peak is an element that is strictly greater than both its left and right neighbors. Instead of checking every single possible subarray (which would be too slow), we can just scan the array to spot these peaks. Once we find one, we know a mountain exists there, and we just need to measure how far its left and right slopes extend downwards.

**Approach**

1. **Base Case:** A mountain requires at least 3 elements (going up, a peak, and going down). If the array length is less than 3, we can immediately return `0`.
2. **Scan for Peaks:** Iterate through the array starting from index `1` to `n - 2` (since the very first and very last elements cannot possibly be peaks). We look for a condition where `arr[i] > arr[i - 1]` AND `arr[i] > arr[i + 1]`.
3. **Measure the Slopes:** Whenever we hit a peak at index `i`, we initialize two pointers, `left = i - 1` and `right = i + 1`.
* We expand the `left` pointer backwards as long as the elements are strictly decreasing backwards (i.e., `arr[left] > arr[left - 1]`).
* We expand the `right` pointer forwards as long as the elements are strictly decreasing forwards (i.e., `arr[right] > arr[right + 1]`).

4. **Update Maximum:** The total length of this specific mountain is `right - left + 1`. We update our `maxLen` variable if this is the largest mountain we've seen so far.
5. **Crucial Optimization (Fast-Forward):** Once we've reached the bottom of the right slope (at pointer `right`), we can safely jump our main loop iterator `i` directly to `right`. This is because the downward right slope of the current mountain cannot possibly act as the upward left slope of the *next* mountain. This guarantees we don't do redundant checks.

**Complexity**

* Time complexity:
$O(n)$
Although there are `while` loops nested inside our main traversal, the fast-forward optimization (`i = right`) guarantees that each element in the array is visited at most a constant number of times. We traverse the array exactly once.
* Space complexity:
$O(1)$
We only use a few integer variables (`maxLen`, `left`, `right`) to track indices and lengths, which requires strictly constant extra space regardless of the input array size.

_Explanation source: [original post](https://leetcode.com/problems/longest-mountain-in-array/solutions/8234413/)_

```python
class Solution0845_LongestMountainInArray_Approach2:
    def longestMountain(self, arr: List[int]) -> int:
        n = len(arr)
        if n < 3:
            return 0

        max_len = 0
        i = 1

        # Using a while loop so we can manipulate 'i' to fast-forward
        while i < n - 1:
            # Identify a peak
            if arr[i] > arr[i - 1] and arr[i] > arr[i + 1]:
                left = i - 1
                right = i + 1

                # Expand down the left slope
                while left > 0 and arr[left] > arr[left - 1]:
                    left -= 1
                # Expand down the right slope
                while right < n - 1 and arr[right] > arr[right + 1]:
                    right += 1

                max_len = max(max_len, right - left + 1)

                # Fast-forward i to the end of the right slope
                i = right
            else:
                i += 1

        return max_len
```

### 🐍 Python 3: Python3 | Straight-forward explanation of DP and Two-pointer Greedy Solution 🔥🔥🔥 — [`Solution0845_LongestMountainInArray_Approach3.py`](./Solution0845_LongestMountainInArray_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I find this a very intuitive question to demonstrate the differences between DP and greedy.

A very straight-foward explanation of the DP logic is:
- Build all possible increasing sequences and decreasing sequences, then take the best of the two combined while they are valid.

A very straight-forward of the greedy on the other hand is much more elegant:
- Find an increasing sequence and make sure it has a follow-up decreasing sequence right after, and track the best.

Both are optimal, but with greedy, we get a much more simpler and lighter solution. DP becomes more of an overkill here as we really do not need every single possible up and down sequences.

Greedy is the optimal solution here as it is not only the simplest but it also runs at a lower cost of memory.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$  DP
$$O(1)$$  Greedy
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/longest-mountain-in-array/solutions/7511375/)_

```python
class Solution0845_LongestMountainInArray_Approach3:
    """My 1D Array DP Solution"""
    def longestMountain(self, arr: list[int]) -> int:
        n = len(arr)
        up = [1] * n
        down = [1] * n
        for i in range(1, n):
            if arr[i] > arr[i-1]:
                up[i] = up[i-1] + 1
        for i in range(n-2, -1, -1):
            if arr[i] > arr[i+1]:
                down[i] = down[i+1] + 1

        res = 0
        for i in range(n):
            if up[i] > 1 and down[i] > 1:
               res = max(res, up[i] + down[i] - 1)
        return res
```
