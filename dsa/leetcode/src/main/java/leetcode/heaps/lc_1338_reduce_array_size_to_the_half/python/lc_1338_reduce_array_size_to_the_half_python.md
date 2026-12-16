[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1338 — Reduce Array Size to The Half (Python)

## 📖 Problem Statement

You are given an integer array `arr`. You can choose a set of integers and remove all the occurrences of these integers in the array.

Return _the minimum size of the set so that**at least** half of the integers of the array are removed_.

**Example 1:**
    
    
    **Input:** arr = [3,3,3,3,5,5,5,2,2,7]
    **Output:** 2
    **Explanation:** Choosing {3,7} will make the new array [5,5,5,2,2] which has size 5 (i.e equal to half of the size of the old array).
    Possible sets of size 2 are {3,5},{3,2},{5,2}.
    Choosing set {2,7} is not possible as it will make the new array [3,3,3,3,5,5,5] which has a size greater than half of the size of the old array.
    

**Example 2:**
    
    
    **Input:** arr = [7,7,7,7,7,7]
    **Output:** 1
    **Explanation:** The only possible set you can choose is {7}. This will make the new array empty.
    

**Constraints:**

  * `2 <= arr.length <= 10^5`
  * `arr.length` is even.
  * `1 <= arr[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1338_ReduceArraySizeToTheHalf_test.py`](../../../../../../test/python/heaps/lc_1338_reduce_array_size_to_the_half/Solution1338_ReduceArraySizeToTheHalf_test.py)

### 🐍 Python 1: Python3 | Detailed Max-Heap Solution🔥🔥 — [`Solution1338_ReduceArraySizeToTheHalf.py`](./Solution1338_ReduceArraySizeToTheHalf.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem using a max-heap. The reason I used a max-heap is because it automatically sorts all of it's elements in an decreasing order, meaning the larger ones are on top while smaller ones are on bottom.

When solving this problem, we implement some greedy logic. We know to keep the smallest amount of unique values we remove, we must remove the value with the highest frequencies first. This is why max-heap perfectly fits into this problem.

So we start by building our frequency dictionary, as that is how we tract frequencies. Then we push each frequencies into the heap, but notice how we push in negative frequencies. This is because python's `heapq` is a min-heap, so to use a max heap, we push in negative values.

Then we pop out of the heap, and we reduce our `target` by the frequency, and when it reaches 0 or below, we stop and returns the amount of unique elements which is stored in `res`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/reduce-array-size-to-the-half/solutions/8061881/)_

```python
class Solution1338_ReduceArraySizeToTheHalf:
    def minSetSize(self, arr: List[int]) -> int:
        heap = []
        target = len(arr) // 2
        freq = {}
        for num in arr:
            freq[num] = freq.get(num, 0) + 1

        for count in freq.values():
            heapq.heappush(heap, -count)

        res = 0
        while heap and target > 0:
            count = heapq.heappop(heap)
            res += 1
            target += count
        return res
```
