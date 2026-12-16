[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1705 — Maximum Number of Eaten Apples (Python)

## 📖 Problem Statement

There is a special kind of apple tree that grows apples every day for `n` days. On the `i^th` day, the tree grows `apples[i]` apples that will rot after `days[i]` days, that is on day `i + days[i]` the apples will be rotten and cannot be eaten. On some days, the apple tree does not grow any apples, which are denoted by `apples[i] == 0` and `days[i] == 0`.

You decided to eat **at most** one apple a day (to keep the doctors away). Note that you can keep eating after the first `n` days.

Given two integer arrays `days` and `apples` of length `n`, return _the maximum number of apples you can eat._

**Example 1:**
    
    
    **Input:** apples = [1,2,3,5,2], days = [3,2,1,4,2]
    **Output:** 7
    **Explanation:** You can eat 7 apples:
    - On the first day, you eat an apple that grew on the first day.
    - On the second day, you eat an apple that grew on the second day.
    - On the third day, you eat an apple that grew on the second day. After this day, the apples that grew on the third day rot.
    - On the fourth to the seventh days, you eat apples that grew on the fourth day.
    

**Example 2:**
    
    
    **Input:** apples = [3,0,0,0,0,2], days = [3,0,0,0,0,2]
    **Output:** 5
    **Explanation:** You can eat 5 apples:
    - On the first to the third day you eat apples that grew on the first day.
    - Do nothing on the fouth and fifth days.
    - On the sixth and seventh days you eat apples that grew on the sixth day.
    

**Constraints:**

  * `n == apples.length == days.length`
  * `1 <= n <= 2 * 10^4`
  * `0 <= apples[i], days[i] <= 2 * 10^4`
  * `days[i] = 0` if and only if `apples[i] = 0`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1705_MaximumNumberOfEatenApples_Approach1_test.py`](../../../../../../test/python/heaps/lc_1705_maximum_number_of_eaten_apples/Solution1705_MaximumNumberOfEatenApples_Approach1_test.py) · [`Solution1705_MaximumNumberOfEatenApples_Approach2_test.py`](../../../../../../test/python/heaps/lc_1705_maximum_number_of_eaten_apples/Solution1705_MaximumNumberOfEatenApples_Approach2_test.py)

### 🐍 Python 1: Python3 | Optimal Greedy + Min Heap Solution🔥🔥🔥 — [`Solution1705_MaximumNumberOfEatenApples_Approach1.py`](./Solution1705_MaximumNumberOfEatenApples_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem using a greedy + min-heap approach.

We first build our necessary counters and our heap. Then we iterate if either there are more items in the heap, or there are still more days.

If our day is within the range `n` and the amount of apples is greater than 0, we can push in the tuple `(expiry date, amount of apples)` into the heap.

We then prune our heap by removing apples that has rotted. Then if our heap isn't empty, we pop out of the heap, increment res, and decrease `count`. If there are still more apples, we would push it back in with the new `count`. Regardless of what we do, we always move `day` forward.

In the end, `res` will contain the amount of apples we can eat, so we return `res`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-eaten-apples/solutions/8141425/)_

```python
class Solution1705_MaximumNumberOfEatenApples_Approach1:
    def eatenApples(self, apples: List[int], days: List[int]) -> int:
        heap = []
        n = len(apples)
        res = 0
        day = 0
        while heap or day < n:
            if day < n and apples[day] > 0:
                heapq.heappush(heap, (day + days[day], apples[day]))

            while heap and heap[0][0] <= day:
                heapq.heappop(heap)
            if heap:
                expire, count = heapq.heappop(heap)
                res += 1
                count -= 1
                if count > 0:
                    heapq.heappush(heap, (expire, count))
            day += 1

        return res
```

### 🐍 Python 2: Efficient and Scalable Approach | Beats 96% in Memory | — [`Solution1705_MaximumNumberOfEatenApples_Approach2.py`](./Solution1705_MaximumNumberOfEatenApples_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
To maximize apples eaten:

- Always eat the apple that expires the soonest—this avoids apples going bad uneaten.

- Use a min-heap (priority queue) keyed by expiration day to efficiently pick the earliest expiring apples.

**Detailed Algorithm**

1. Use a min-heap storing tuples (``expiration_day, count_of_apples``).

2. Iterate day ``i`` from ``0`` while either:

    - ``i`` is still within the growing period (``i < n``), or

    - the heap is not empty (remaining apples).

3. Add today's apples (if any) to the heap with expiration day ``i + days[i] - 1``.

4. Discard all apples that have already expired (``expiration_day < current day``).

5. Eat one apple from the heap's top (that with earliest expiration) if available. Decrease its count and reinsert it if apples remain and haven't expired yet.

6. Increment the apple-eaten counter and move to the next day.

This greedy approach ensures you eat apples before they rot, maximizing overall consumption

**Complexity**

| Metric | Complexity                           |
| ------ | ------------------------------------ |
| Time   | $$O(n log n)$$ – heap operations per day |
| Space  | $$O(n)$$ – heap size in worst case       |

``n`` can be up to 20,000, making this solution both efficient and scalable

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-eaten-apples/solutions/7015620/)_

```python
class Solution1705_MaximumNumberOfEatenApples_Approach2:
    def eatenApples(self, apples: List[int], days: List[int]) -> int:
        n = len(apples)
        heap : List[Tuple[int,int]] = []
        ans,day =0,0

        while day < n or heap:

            # If fresh apples appear today,add to heap
            if day < n and apples[day] > 0:
                expire = days[day] + day - 1
                heapq.heappush(heap,(expire, apples[day]))

            # Remove Rotten Apples
            while heap and heap[0][0] < day:
                heapq.heappop(heap)

            if heap:
                expire, cnt = heapq.heappop(heap)
                cnt -= 1
                ans += 1

                if cnt > 0 and expire > day:
                    heapq.heappush(heap,(expire,cnt))

            day += 1

        return ans
```
