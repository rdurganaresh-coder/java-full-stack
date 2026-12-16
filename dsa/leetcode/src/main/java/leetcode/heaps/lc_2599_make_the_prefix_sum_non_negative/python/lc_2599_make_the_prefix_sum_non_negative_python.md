[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2599 — Make the Prefix Sum Non-negative (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/make-the-prefix-sum-non-negative/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2599_MakeThePrefixSumNonNegative_test.py`](../../../../../../test/python/heaps/lc_2599_make_the_prefix_sum_non_negative/Solution2599_MakeThePrefixSumNonNegative_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2599_MakeThePrefixSumNonNegative.py`](./Solution2599_MakeThePrefixSumNonNegative.py)

```python
class Solution2599_MakeThePrefixSumNonNegative:
    def makePrefSumNonNegative(self, nums):
        operations = 0
        prefix_sum = 0
        pq = []

        for num in nums:
            # Push negative elements to the min heap.
            if num < 0:
                heapq.heappush(pq, num)

            prefix_sum += num
            # Pop the minimum element from the heap and subtract from the sum.
            if prefix_sum < 0:
                prefix_sum -= heapq.heappop(pq)
                # Increment the operations required.
                operations += 1

        return operations
```
