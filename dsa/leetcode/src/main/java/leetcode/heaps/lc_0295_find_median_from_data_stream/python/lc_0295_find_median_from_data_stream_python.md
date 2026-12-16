[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #295 — Find Median from Data Stream (Python)

## 📖 Problem Statement

The **median** is the middle value in an ordered integer list. If the size of the list is even, there is no middle value, and the median is the mean of the two middle values.

  * For example, for `arr = [2,3,4]`, the median is `3`.
  * For example, for `arr = [2,3]`, the median is `(2 + 3) / 2 = 2.5`.



Implement the MedianFinder class:

  * `MedianFinder()` initializes the `MedianFinder` object.
  * `void addNum(int num)` adds the integer `num` from the data stream to the data structure.
  * `double findMedian()` returns the median of all elements so far. Answers within `10^-5` of the actual answer will be accepted.



**Example 1:**
    
    
    **Input**
    ["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
    [[], [1], [2], [], [3], []]
    **Output**
    [null, null, null, 1.5, null, 2.0]
    
    **Explanation**
    MedianFinder medianFinder = new MedianFinder();
    medianFinder.addNum(1);    // arr = [1]
    medianFinder.addNum(2);    // arr = [1, 2]
    medianFinder.findMedian(); // return 1.5 (i.e., (1 + 2) / 2)
    medianFinder.addNum(3);    // arr[1, 2, 3]
    medianFinder.findMedian(); // return 2.0
    

**Constraints:**

  * `-10^5 <= num <= 10^5`
  * There will be at least one element in the data structure before calling `findMedian`.
  * At most `5 * 10^4` calls will be made to `addNum` and `findMedian`.



**Follow up:**

  * If all integer numbers from the stream are in the range `[0, 100]`, how would you optimize your solution?
  * If `99%` of all integer numbers from the stream are in the range `[0, 100]`, how would you optimize your solution?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0295_FindMedianFromDataStream_Approach1_test.py`](../../../../../../test/python/heaps/lc_0295_find_median_from_data_stream/Solution0295_FindMedianFromDataStream_Approach1_test.py) · [`Solution0295_FindMedianFromDataStream_Approach2_test.py`](../../../../../../test/python/heaps/lc_0295_find_median_from_data_stream/Solution0295_FindMedianFromDataStream_Approach2_test.py)

### 🐍 Python 1: Hard made Super Easy| Heap - Efficient Solution| C++| Java| Python — [`Solution0295_FindMedianFromDataStream_Approach1.py`](./Solution0295_FindMedianFromDataStream_Approach1.py)

#### 📝 Explanation

**Intuition**

To efficiently find the median in a stream of numbers, we need a data structure that allows:
- Quick access to the **middle elements**, and
- Efficient **insertion** of new numbers.

A perfect approach is to use **two heaps**:
- A **max-heap** (`lowerHalf`) to store the smaller half of numbers.
- A **min-heap** (`upperHalf`) to store the larger half of numbers.

This ensures:
- All elements in `lowerHalf` are ≤ elements in `upperHalf`.
- The size difference between the heaps is at most 1.

This allows us to compute the median in **O(1)** time.

---

**Approach**

1. Use two heaps:
   - `lowerHalf`: max-heap (stores smaller half)
   - `upperHalf`: min-heap (stores larger half)
2. When inserting a new number:
   - If it's smaller than or equal to the top of `lowerHalf`, push it into `lowerHalf`.
   - Otherwise, push it into `upperHalf`.
3. **Rebalance** the heaps so that:
   - `|size(lowerHalf) - size(upperHalf)| <= 1`
4. To find the median:
   - If both heaps have the same size → median = average of tops.
   - Otherwise → median = top of the larger heap.

---

**Complexity**

- **Time complexity:**
  - `O(log n)` for `addNum` (due to heap insertion)
  - `O(1)` for `findMedian`
- **Space complexity:**
  - `O(n)` to store the numbers in heaps

---

**🟦 C++ Solution**

**please UPVOTE if it Helped!**

_Explanation source: [original post](https://leetcode.com/problems/find-median-from-data-stream/solutions/7306390/)_

```python
import heapq

class MedianFinder:
    def __init__(self):
        self.lowerHalf = []  # max-heap (store negatives)
        self.upperHalf = []  # min-heap

    def addNum(self, num: int) -> None:
        heapq.heappush(self.lowerHalf, -num)

        # Balance largest of lowerHalf into upperHalf
        heapq.heappush(self.upperHalf, -heapq.heappop(self.lowerHalf))

        # Maintain size property
        if len(self.upperHalf) > len(self.lowerHalf):
            heapq.heappush(self.lowerHalf, -heapq.heappop(self.upperHalf))

    def findMedian(self) -> float:
        if len(self.lowerHalf) > len(self.upperHalf):
            return -self.lowerHalf[0]
        return (-self.lowerHalf[0] + self.upperHalf[0]) / 2.0
```

### 🐍 Python 2: NeetCode Python — [`Solution0295_FindMedianFromDataStream_Approach2.py`](./Solution0295_FindMedianFromDataStream_Approach2.py)

```python
class MedianFinder:
    def __init__(self):
        """
        initialize your data structure here.
        """
        # two heaps, large, small, minheap, maxheap
        # heaps should be equal size
        self.small, self.large = [], []  # maxHeap, minHeap (python default)

    def addNum(self, num: int) -> None:
        if self.large and num > self.large[0]:
            heapq.heappush(self.large, num)
        else:
            heapq.heappush(self.small, -1 * num)

        if len(self.small) > len(self.large) + 1:
            val = -1 * heapq.heappop(self.small)
            heapq.heappush(self.large, val)
        if len(self.large) > len(self.small) + 1:
            val = heapq.heappop(self.large)
            heapq.heappush(self.small, -1 * val)

    def findMedian(self) -> float:
        if len(self.small) > len(self.large):
            return -1 * self.small[0]
        elif len(self.large) > len(self.small):
            return self.large[0]
        return (-1 * self.small[0] + self.large[0]) / 2.0
```
