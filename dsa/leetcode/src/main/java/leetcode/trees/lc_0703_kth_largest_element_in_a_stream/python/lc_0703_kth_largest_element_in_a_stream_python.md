[← Back to Trees & Tries](../../README.md)

# 🧩 #703 — Kth Largest Element in a Stream (Python)

## 📖 Problem Statement

You are part of a university admissions office and need to keep track of the `kth` highest test score from applicants in real-time. This helps to determine cut-off marks for interviews and admissions dynamically as new applicants submit their scores.

You are tasked to implement a class which, for a given integer `k`, maintains a stream of test scores and continuously returns the `k`th highest test score **after** a new score has been submitted. More specifically, we are looking for the `k`th highest score in the sorted list of all scores.

Implement the `KthLargest` class:

  * `KthLargest(int k, int[] nums)` Initializes the object with the integer `k` and the stream of test scores `nums`.
  * `int add(int val)` Adds a new test score `val` to the stream and returns the element representing the `k^th` largest element in the pool of test scores so far.



**Example 1:**

**Input:**  
["KthLargest", "add", "add", "add", "add", "add"]  
[[3, [4, 5, 8, 2]], [3], [5], [10], [9], [4]]

**Output:** [null, 4, 5, 5, 8, 8]

**Explanation:**

KthLargest kthLargest = new KthLargest(3, [4, 5, 8, 2]);  
kthLargest.add(3); // return 4  
kthLargest.add(5); // return 5  
kthLargest.add(10); // return 5  
kthLargest.add(9); // return 8  
kthLargest.add(4); // return 8

**Example 2:**

**Input:**  
["KthLargest", "add", "add", "add", "add"]  
[[4, [7, 7, 7, 7, 8, 3]], [2], [10], [9], [9]]

**Output:** [null, 7, 7, 7, 8]

**Explanation:**

KthLargest kthLargest = new KthLargest(4, [7, 7, 7, 7, 8, 3]);  
kthLargest.add(2); // return 7  
kthLargest.add(10); // return 7  
kthLargest.add(9); // return 7  
kthLargest.add(9); // return 8

**Constraints:**

  * `0 <= nums.length <= 10^4`
  * `1 <= k <= nums.length + 1`
  * `-10^4 <= nums[i] <= 10^4`
  * `-10^4 <= val <= 10^4`
  * At most `10^4` calls will be made to `add`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0703_KthLargestElementInAStream_Approach1_test.py`](../../../../../../test/python/trees/lc_0703_kth_largest_element_in_a_stream/Solution0703_KthLargestElementInAStream_Approach1_test.py) · [`Solution0703_KthLargestElementInAStream_Approach2_test.py`](../../../../../../test/python/trees/lc_0703_kth_largest_element_in_a_stream/Solution0703_KthLargestElementInAStream_Approach2_test.py) · [`Solution0703_KthLargestElementInAStream_Approach3_test.py`](../../../../../../test/python/trees/lc_0703_kth_largest_element_in_a_stream/Solution0703_KthLargestElementInAStream_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0703_KthLargestElementInAStream_Approach1.py`](./Solution0703_KthLargestElementInAStream_Approach1.py)

```python
class KthLargest:

    def __init__(self, k: int, nums: List[int]):
        self.k = k
        self.stream = nums
        self.stream.sort()

    def add(self, val: int) -> int:
        index = self.getIndex(val)
        # Add val to correct position
        self.stream.insert(index, val)
        return self.stream[-self.k]

    def getIndex(self, val: int) -> int:
        left, right = 0, len(self.stream) - 1
        while left <= right:
            mid = (left + right) // 2
            mid_element = self.stream[mid]
            if mid_element == val:
                return mid
            # Go to left half
            elif mid_element > val:
                right = mid - 1
            # Go to right half
            else:
                left = mid + 1
        return left
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0703_KthLargestElementInAStream_Approach2.py`](./Solution0703_KthLargestElementInAStream_Approach2.py)

```python
class KthLargest:
    def __init__(self, k: int, nums: List[int]):
        self.min_heap = []
        self.k = k

        for num in nums:
            self.add(num)

    def add(self, val: int) -> int:
        # Add to our min_heap if we haven't processed k elements yet
        # or if val is greater than the top element (the k-th largest)
        if len(self.min_heap) < self.k or self.min_heap[0] < val:
            heapq.heappush(self.min_heap, val)
            if len(self.min_heap) > self.k:
                heapq.heappop(self.min_heap)
        return self.min_heap[0]
```

### 🐍 Python 3: NeetCode Python — [`Solution0703_KthLargestElementInAStream_Approach3.py`](./Solution0703_KthLargestElementInAStream_Approach3.py)

```python
class KthLargest:
    def __init__(self, k: int, nums: List[int]):
        # minHeap w/ K largest integers
        self.minHeap, self.k = nums, k
        heapq.heapify(self.minHeap)
        while len(self.minHeap) > k:
            heapq.heappop(self.minHeap)

    def add(self, val: int) -> int:
        heapq.heappush(self.minHeap, val)
        if len(self.minHeap) > self.k:
            heapq.heappop(self.minHeap)
        return self.minHeap[0]
```
