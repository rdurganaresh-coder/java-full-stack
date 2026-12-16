[← Back to Stacks & Queues](../../README.md)

# 🧩 #769 — Max Chunks To Make Sorted (Python)

## 📖 Problem Statement

You are given an integer array `arr` of length `n` that represents a permutation of the integers in the range `[0, n - 1]`.

We split `arr` into some number of **chunks** (i.e., partitions), and individually sort each chunk. After concatenating them, the result should equal the sorted array.

Return _the largest number of chunks we can make to sort the array_.

**Example 1:**
    
    
    **Input:** arr = [4,3,2,1,0]
    **Output:** 1
    **Explanation:**
    Splitting into two or more chunks will not return the required result.
    For example, splitting into [4, 3], [2, 1, 0] will result in [3, 4, 0, 1, 2], which isn't sorted.
    

**Example 2:**
    
    
    **Input:** arr = [1,0,2,3,4]
    **Output:** 4
    **Explanation:**
    We can split into two chunks, such as [1, 0], [2, 3, 4].
    However, splitting into [1, 0], [2], [3], [4] is the highest number of chunks possible.
    

**Constraints:**

  * `n == arr.length`
  * `1 <= n <= 10`
  * `0 <= arr[i] < n`
  * All the elements of `arr` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0769_MaxChunksToMakeSorted_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0769_max_chunks_to_make_sorted/Solution0769_MaxChunksToMakeSorted_Approach1_test.py) · [`Solution0769_MaxChunksToMakeSorted_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0769_max_chunks_to_make_sorted/Solution0769_MaxChunksToMakeSorted_Approach2_test.py) · [`Solution0769_MaxChunksToMakeSorted_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0769_max_chunks_to_make_sorted/Solution0769_MaxChunksToMakeSorted_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0769_MaxChunksToMakeSorted_Approach1.py`](./Solution0769_MaxChunksToMakeSorted_Approach1.py)

```python
class Solution0769_MaxChunksToMakeSorted_Approach1:
    def maxChunksToSorted(self, arr):
        n = len(arr)
        prefix_max = arr[:]
        suffix_min = arr[:]

        # Fill the prefix_max array
        for i in range(1, n):
            prefix_max[i] = max(prefix_max[i - 1], prefix_max[i])

        # Fill the suffix_min array in reverse order
        for i in range(n - 2, -1, -1):
            suffix_min[i] = min(suffix_min[i + 1], suffix_min[i])

        chunks = 0
        for i in range(n):
            # A new chunk can be created
            if i == 0 or suffix_min[i] > prefix_max[i - 1]:
                chunks += 1

        return chunks
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0769_MaxChunksToMakeSorted_Approach2.py`](./Solution0769_MaxChunksToMakeSorted_Approach2.py)

```python
class Solution0769_MaxChunksToMakeSorted_Approach2:
    def maxChunksToSorted(self, arr: list[int]) -> int:
        n = len(arr)
        chunks = 0
        prefix_sum = 0
        sorted_prefix_sum = 0

        # Iterate over the array
        for i in range(n):
            # Update prefix sum of `arr`
            prefix_sum += arr[i]
            # Update prefix sum of the sorted array
            sorted_prefix_sum += i

            # If the two sums are equal, the two prefixes contain the same elements; a chunk can be formed
            if prefix_sum == sorted_prefix_sum:
                chunks += 1

        return chunks
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0769_MaxChunksToMakeSorted_Approach3.py`](./Solution0769_MaxChunksToMakeSorted_Approach3.py)

```python
class Solution0769_MaxChunksToMakeSorted_Approach3:
    def maxChunksToSorted(self, arr):
        n = len(arr)
        # Deque to store the maximum elements of each chunk
        stack = deque()

        for i in range(n):
            # Case 1: Current element is larger, starts a new chunk
            if not stack or arr[i] > stack[-1]:
                stack.append(arr[i])
            else:
                # Case 2: Merge chunks
                max_element = stack[-1]
                while stack and arr[i] < stack[-1]:
                    stack.pop()
                stack.append(max_element)

        return len(stack)
```
