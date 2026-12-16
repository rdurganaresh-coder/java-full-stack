[← Back to Binary Search](../../README.md)

# 🧩 #1847 — Closest Room (Python)

## 📖 Problem Statement

There is a hotel with `n` rooms. The rooms are represented by a 2D integer array `rooms` where `rooms[i] = [roomId_i, size_i]` denotes that there is a room with room number `roomId_i` and size equal to `size_i`. Each `roomId_i` is guaranteed to be **unique**.

You are also given `k` queries in a 2D array `queries` where `queries[j] = [preferred_j, minSize_j]`. The answer to the `j^th` query is the room number `id` of a room such that:

  * The room has a size of **at least** `minSize_j`, and
  * `abs(id - preferred_j)` is **minimized** , where `abs(x)` is the absolute value of `x`.



If there is a **tie** in the absolute difference, then use the room with the **smallest** such `id`. If there is **no such room** , the answer is `-1`.

Return _an array_`answer` _of length_`k` _where_`answer[j]`_contains the answer to the_`j^th` _query_.

**Example 1:**
    
    
    **Input:** rooms = [[2,2],[1,2],[3,2]], queries = [[3,1],[3,3],[5,2]]
    **Output:** [3,-1,3]
    **Explanation:** The answers to the queries are as follows:
    Query = [3,1]: Room number 3 is the closest as abs(3 - 3) = 0, and its size of 2 is at least 1. The answer is 3.
    Query = [3,3]: There are no rooms with a size of at least 3, so the answer is -1.
    Query = [5,2]: Room number 3 is the closest as abs(3 - 5) = 2, and its size of 2 is at least 2. The answer is 3.

**Example 2:**
    
    
    **Input:** rooms = [[1,4],[2,3],[3,5],[4,1],[5,2]], queries = [[2,3],[2,4],[2,5]]
    **Output:** [2,1,3]
    **Explanation:** The answers to the queries are as follows:
    Query = [2,3]: Room number 2 is the closest as abs(2 - 2) = 0, and its size of 3 is at least 3. The answer is 2.
    Query = [2,4]: Room numbers 1 and 3 both have sizes of at least 4. The answer is 1 since it is smaller.
    Query = [2,5]: Room number 3 is the only room with a size of at least 5. The answer is 3.

**Constraints:**

  * `n == rooms.length`
  * `1 <= n <= 10^5`
  * `k == queries.length`
  * `1 <= k <= 10^4`
  * `1 <= roomId_i, preferred_j <= 10^7`
  * `1 <= size_i, minSize_j <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1847_ClosestRoom_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1847_closest_room/Solution1847_ClosestRoom_Approach1_test.py) · [`Solution1847_ClosestRoom_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1847_closest_room/Solution1847_ClosestRoom_Approach2_test.py)

### 🐍 Python 1: [py3] process in sorted room size through conditional removals — [`Solution1847_ClosestRoom_Approach1.py`](./Solution1847_ClosestRoom_Approach1.py)

```python
INF = 10 ** 8
class Solution1847_ClosestRoom_Approach1:
    def closestRoom(self, rooms: List[List[int]], queries: List[List[int]]) -> List[int]:
        Q = len(queries)
        heap = []
        sorted_room_ids = SortedList()
        for room_id, room_sz in rooms:
            heappush(heap, (room_sz, room_id))
            sorted_room_ids.add((room_id, room_sz))
        sorted_queries = sorted((min_room_size, preferred_id, index) for index, (preferred_id, min_room_size) in enumerate(queries))
        queries_results = [0] * Q
        for min_room_size, preferred_id, index in sorted_queries:
            while heap and heap[0][0] < min_room_size:
                room_sz, room_id = heappop(heap)
                sorted_room_ids.remove((room_id, room_sz))
            ind = sorted_room_ids.bisect_left((preferred_id, -1))
            left = sorted_room_ids[ind - 1][0] if ind else INF
            right = sorted_room_ids[ind][0] if ind < len(sorted_room_ids) else INF
            result = left if abs(preferred_id - left) <= abs(preferred_id - right) else right
            queries_results[index] = result if result != INF else -1
        return queries_results
```

### 🐍 Python 2: Python (Simple SortedList) — [`Solution1847_ClosestRoom_Approach2.py`](./Solution1847_ClosestRoom_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/closest-room/solutions/7534503/)_

```python
class Solution1847_ClosestRoom_Approach2:
    def closestRoom(self, rooms, queries):
        n, q = len(rooms), len(queries)

        result = [-1]*q 

        m_queries = sorted([(m,p,i) for i,(p,m) in enumerate(queries)])[::-1]

        rooms.sort(key = lambda x: -x[1])

        res = SortedList()

        i = 0

        for j in range(q):
            while i < len(rooms) and rooms[i][1] >= m_queries[j][0]:
                res.add(rooms[i][0])
                i += 1

            idx = res.bisect_left(m_queries[j][1])

            if idx < len(res):
                result[m_queries[j][2]] = res[idx]
            elif idx > 0 and idx == len(res):
                result[m_queries[j][2]] = res[idx-1]

            if idx > 0 and idx != len(res) and abs(res[idx-1]-m_queries[j][1]) <= abs(res[idx]-m_queries[j][1]):
                result[m_queries[j][2]] = res[idx-1]

        return result
```
