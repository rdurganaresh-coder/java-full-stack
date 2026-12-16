[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2336 — Smallest Number in Infinite Set (Python)

## 📖 Problem Statement

You have a set which contains all positive integers `[1, 2, 3, 4, 5, ...]`.

Implement the `SmallestInfiniteSet` class:

  * `SmallestInfiniteSet()` Initializes the **SmallestInfiniteSet** object to contain **all** positive integers.
  * `int popSmallest()` **Removes** and returns the smallest integer contained in the infinite set.
  * `void addBack(int num)` **Adds** a positive integer `num` back into the infinite set, if it is **not** already in the infinite set.



**Example 1:**
    
    
    **Input**
    ["SmallestInfiniteSet", "addBack", "popSmallest", "popSmallest", "popSmallest", "addBack", "popSmallest", "popSmallest", "popSmallest"]
    [[], [2], [], [], [], [1], [], [], []]
    **Output**
    [null, null, 1, 2, 3, null, 1, 4, 5]
    
    **Explanation**
    SmallestInfiniteSet smallestInfiniteSet = new SmallestInfiniteSet();
    smallestInfiniteSet.addBack(2);    // 2 is already in the set, so no change is made.
    smallestInfiniteSet.popSmallest(); // return 1, since 1 is the smallest number, and remove it from the set.
    smallestInfiniteSet.popSmallest(); // return 2, and remove it from the set.
    smallestInfiniteSet.popSmallest(); // return 3, and remove it from the set.
    smallestInfiniteSet.addBack(1);    // 1 is added back to the set.
    smallestInfiniteSet.popSmallest(); // return 1, since 1 was added back to the set and
                                       // is the smallest number, and remove it from the set.
    smallestInfiniteSet.popSmallest(); // return 4, and remove it from the set.
    smallestInfiniteSet.popSmallest(); // return 5, and remove it from the set.
    

**Constraints:**

  * `1 <= num <= 1000`
  * At most `1000` calls will be made **in total** to `popSmallest` and `addBack`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2336_SmallestNumberInInfiniteSet_test.py`](../../../../../../test/python/heaps/lc_2336_smallest_number_in_infinite_set/Solution2336_SmallestNumberInInfiniteSet_test.py)

### 🐍 Python 1: Heap thinking — [`Solution2336_SmallestNumberInInfiniteSet.py`](./Solution2336_SmallestNumberInInfiniteSet.py)

#### 📝 Explanation

**Intuition**

 ----------------------------
 We need a data structure that always returns the smallest missing positive integer.
 The infinite set starts as {1, 2, 3, ...}, but we can “add back” values that were
 previously removed. A min-heap can track numbers that were added back, and an integer
 pointer tracks the next smallest natural number not yet taken.

**Approach**

 ----------------------------
 - Maintain:
   (1) a min-heap "added" for all numbers added back
   (2) a pointer "curr" starting at 1 for the infinite sequence
   (3) a set "inHeap" to avoid duplicate inserts into the heap

 - popSmallest():
       If heap has elements, pop from the heap (smallest restored number).
       Otherwise return curr and increment curr.

 - addBack(num):
       Only insert num into heap if:
           - num < curr  (meaning it was previously popped)
           - num not already in the heap

 This ensures correctness and O(log n) operations.

**Complexity**

 ----------------------------
 Time:   O(log n) for both popSmallest() and addBack()
 Space:  O(n) for heap + set

_Explanation source: [original post](https://leetcode.com/problems/smallest-number-in-infinite-set/solutions/7777643/)_

```python
class SmallestInfiniteSet:

    def __init__(self):
        self.curr = 1
        self.added = []
        self.inHeap = set()

    def popSmallest(self) -> int:
        if self.added:
            val = heapq.heappop(self.added)
            self.inHeap.remove(val)
            return val
        val = self.curr
        self.curr += 1
        return val

    def addBack(self, num: int) -> None:
        if num < self.curr and num not in self.inHeap:
            heapq.heappush(self.added,num)
            self.inHeap.add(num)

# Your SmallestInfiniteSet object will be instantiated and called as such:
# obj = SmallestInfiniteSet()
# param_1 = obj.popSmallest()
# obj.addBack(num)
```
