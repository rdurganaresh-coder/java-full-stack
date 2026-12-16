[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1046 — Last Stone Weight (Python)

## 📖 Problem Statement

You are given an array of integers `stones` where `stones[i]` is the weight of the `i^th` stone.

We are playing a game with the stones. On each turn, we choose the **heaviest two stones** and smash them together. Suppose the heaviest two stones have weights `x` and `y` with `x <= y`. The result of this smash is:

  * If `x == y`, both stones are destroyed, and
  * If `x != y`, the stone of weight `x` is destroyed, and the stone of weight `y` has new weight `y - x`.



At the end of the game, there is **at most one** stone left.

Return _the weight of the last remaining stone_. If there are no stones left, return `0`.

**Example 1:**
    
    
    **Input:** stones = [2,7,4,1,8,1]
    **Output:** 1
    **Explanation:** 
    We combine 7 and 8 to get 1 so the array converts to [2,4,1,1,1] then,
    we combine 2 and 4 to get 2 so the array converts to [2,1,1,1] then,
    we combine 2 and 1 to get 1 so the array converts to [1,1,1] then,
    we combine 1 and 1 to get 0 so the array converts to [1] then that's the value of the last stone.
    

**Example 2:**
    
    
    **Input:** stones = [1]
    **Output:** 1
    

**Constraints:**

  * `1 <= stones.length <= 30`
  * `1 <= stones[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1046_LastStoneWeight_Approach1_test.py`](../../../../../../test/python/heaps/lc_1046_last_stone_weight/Solution1046_LastStoneWeight_Approach1_test.py) · [`Solution1046_LastStoneWeight_Approach2_test.py`](../../../../../../test/python/heaps/lc_1046_last_stone_weight/Solution1046_LastStoneWeight_Approach2_test.py)

### 🐍 Python 1: [Python] Beginner-friendly Optimisation Process with Explanation — [`Solution1046_LastStoneWeight_Approach1.py`](./Solution1046_LastStoneWeight_Approach1.py)

#### 📝 Explanation

**Introduction**

Given an array of stones `stones`, we repeatedly "smash" (i.e., compare) the two heaviest stones together until there is at most one stone left. If the two heaviest stones are of the same weight, both stones are "destroyed" (i.e., both weights become 0), otherwise, a stone with the absolute weight difference of both stones will remain.

Note that the order in which the stones are "smashed" needs to be followed strictly. Otherwise, we will not end up with the correct weight of the remaining stone, if any.

---

**Base Approach - Sort and Insert**

Since we are required to "smash" the two heaviest stones, we need to know which two stones are the heaviest, and for all iterations. As such, we will first have to sort the stones in order by weight in order to compare the two heaviest stones.

All that remains now is how we can insert the stone from the "smashing" of the two heaviest stones back into `stones`. The simplest method is to loop through `stones` and insert the stone in the correct index.

**TC: $O(n^2)$**, where $n$ is the length of `stones`, due to the nested inserts.
**SC: $O(1)$**, no additonal data structures are used.

---

**Slight Optimisation - Binary Search Insert**

An "optimisation" from the above method to find the index to insert the remaining stone is to binary search for the index to insert to instead of looping through `stones` manually. This involves Python's [bisect library](https://docs.python.org/3/library/bisect.html) which has a pre-written function to help us do just that.

Note that we only need to change one portion of the code; the remaining code logic is the same.

**TC: $O(n^2)$**. Even though binary searching for the index to insert to takes $O(\log n)$ time, the insert function alone takes $O(n)$ time because it needs to shift all the elements after the index to the right by 1. As such, the overall time complexity for `insort_left()` is $O(n)$.
**SC: $O(1)$**, as discussed above.

---

**Data Structure - Heap Implementation**

Unfortunately, due to the implementation of the list data structure, even the binary search optimisation cannot break free of the $O(n)$ insert. If only there was a data structure that could help us sort and insert automatically without having to rely on a heavier insert function...

Python has an in-built [heap library](https://docs.python.org/3/library/heapq.html) that is perfect for this task. Essentially, all we need to do is insert the elements, and the heap will settle the sorting order for us. Unfortunately, Python's heap library implements a min-heap instead of a max-heap, whereby popping will give us the lightest stone instead of the heaviest stone.

A standard (very common!) workaround is to **negate all the weight values of the stones**. This way, the heaviest stone has the most negative value, and hence becomes the smallest value in the heap. Then, all we have to do after obtaining the value from the heap is to un-negate the value to use it in our calculations.

**TC: $O(n \log n)$**; `heappush()` and `heappop()` both have $O(\log n)$ time complexity, and are both nested in the while loop. Note: `heapify()` runs in $O(n)$ time, hence the time complexity is not affected.
**SC: $O(1)$**; both the negation and the heapify are done in-place.

---

_Explanation source: [original post](https://leetcode.com/problems/last-stone-weight/solutions/1921241/)_

```python
class Solution1046_LastStoneWeight_Approach1:
    def lastStoneWeight(self, stones: List[int]) -> int:
        stones.sort()
        while stones:
            s1 = stones.pop()  # the heaviest stone
            if not stones:  # s1 is the remaining stone
                return s1
            s2 = stones.pop()  # the second-heaviest stone; s2 <= s1
            if s1 > s2:
                # we need to insert the remaining stone (s1-s2) into the list
                pass
            # else s1 == s2; both stones are destroyed
        return 0  # if no more stones remain
```

### 🐍 Python 2: NeetCode Python — [`Solution1046_LastStoneWeight_Approach2.py`](./Solution1046_LastStoneWeight_Approach2.py)

```python
class Solution1046_LastStoneWeight_Approach2:
    def lastStoneWeight(self, stones: List[int]) -> int:
        stones = [-s for s in stones]
        heapq.heapify(stones)

        while len(stones) > 1:
            first = heapq.heappop(stones)
            second = heapq.heappop(stones)
            if second > first:
                heapq.heappush(stones, first - second)

        stones.append(0)
        return abs(stones[0])

# There's a private _heapify_max method.
# https://github.com/python/cpython/blob/1170d5a292b46f754cd29c245a040f1602f70301/Lib/heapq.py#L198
class Solution1046_LastStoneWeight_Approach2(object):
    def lastStoneWeight(self, stones):
        heapq._heapify_max(stones)
        while len(stones) > 1:
            max_stone = heapq._heappop_max(stones)
            diff = max_stone - stones[0]
            if diff:
                heapq._heapreplace_max(stones, diff)
            else:
                heapq._heappop_max(stones)
        
        stones.append(0)
        return stones[0]
```
