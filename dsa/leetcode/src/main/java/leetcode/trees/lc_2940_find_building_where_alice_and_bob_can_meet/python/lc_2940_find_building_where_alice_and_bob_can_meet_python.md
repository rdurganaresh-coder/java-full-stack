[← Back to Trees & Tries](../../README.md)

# 🧩 #2940 — Find Building Where Alice and Bob Can Meet (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `heights` of positive integers, where `heights[i]` represents the height of the `i^th` building.

If a person is in building `i`, they can move to any other building `j` if and only if `i < j` and `heights[i] < heights[j]`.

You are also given another array `queries` where `queries[i] = [a_i, b_i]`. On the `i^th` query, Alice is in building `a_i` while Bob is in building `b_i`.

Return _an array_ `ans` _where_ `ans[i]` _is**the index of the leftmost building** where Alice and Bob can meet on the_ `i^th` _query_. _If Alice and Bob cannot move to a common building on query_ `i`, _set_ `ans[i]` _to_ `-1`.

**Example 1:**
    
    
    **Input:** heights = [6,4,8,5,2,7], queries = [[0,1],[0,3],[2,4],[3,4],[2,2]]
    **Output:** [2,5,-1,5,2]
    **Explanation:** In the first query, Alice and Bob can move to building 2 since heights[0] < heights[2] and heights[1] < heights[2]. 
    In the second query, Alice and Bob can move to building 5 since heights[0] < heights[5] and heights[3] < heights[5]. 
    In the third query, Alice cannot meet Bob since Alice cannot move to any other building.
    In the fourth query, Alice and Bob can move to building 5 since heights[3] < heights[5] and heights[4] < heights[5].
    In the fifth query, Alice and Bob are already in the same building.  
    For ans[i] != -1, It can be shown that ans[i] is the leftmost building where Alice and Bob can meet.
    For ans[i] == -1, It can be shown that there is no building where Alice and Bob can meet.
    

**Example 2:**
    
    
    **Input:** heights = [5,3,8,2,6,1,4,6], queries = [[0,7],[3,5],[5,2],[3,0],[1,6]]
    **Output:** [7,6,-1,4,6]
    **Explanation:** In the first query, Alice can directly move to Bob's building since heights[0] < heights[7].
    In the second query, Alice and Bob can move to building 6 since heights[3] < heights[6] and heights[5] < heights[6].
    In the third query, Alice cannot meet Bob since Bob cannot move to any other building.
    In the fourth query, Alice and Bob can move to building 4 since heights[3] < heights[4] and heights[0] < heights[4].
    In the fifth query, Alice can directly move to Bob's building since heights[1] < heights[6].
    For ans[i] != -1, It can be shown that ans[i] is the leftmost building where Alice and Bob can meet.
    For ans[i] == -1, It can be shown that there is no building where Alice and Bob can meet.
    
    

**Constraints:**

  * `1 <= heights.length <= 5 * 10^4`
  * `1 <= heights[i] <= 10^9`
  * `1 <= queries.length <= 5 * 10^4`
  * `queries[i] = [a_i, b_i]`
  * `0 <= a_i, b_i <= heights.length - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1_test.py`](../../../../../../test/python/trees/lc_2940_find_building_where_alice_and_bob_can_meet/Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1_test.py) · [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2_test.py`](../../../../../../test/python/trees/lc_2940_find_building_where_alice_and_bob_can_meet/Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2_test.py) · [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3_test.py`](../../../../../../test/python/trees/lc_2940_find_building_where_alice_and_bob_can_meet/Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1.py`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1.py)

```python
class Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1:
    def leftmostBuildingQueries(self, heights, queries):
        mono_stack = []
        result = [-1 for _ in range(len(queries))]
        new_queries = [[] for _ in range(len(heights))]
        for i in range(len(queries)):
            a = queries[i][0]
            b = queries[i][1]
            if a > b:
                a, b = b, a
            if heights[b] > heights[a] or a == b:
                result[i] = b
            else:
                new_queries[b].append((heights[a], i))

        for i in range(len(heights) - 1, -1, -1):
            mono_stack_size = len(mono_stack)
            for a, b in new_queries[i]:
                position = self.search(a, mono_stack)
                if position < mono_stack_size and position >= 0:
                    result[b] = mono_stack[position][1]
            while mono_stack and mono_stack[-1][0] <= heights[i]:
                mono_stack.pop()
            mono_stack.append((heights[i], i))
        return result

    def search(self, height, mono_stack):
        left = 0
        right = len(mono_stack) - 1
        ans = -1
        while left <= right:
            mid = (left + right) // 2
            if mono_stack[mid][0] > height:
                ans = max(ans, mid)
                left = mid + 1
            else:
                right = mid - 1
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2.py`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2.py)

```python
class Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2:
    def leftmostBuildingQueries(self, heights, queries):
        max_idx = []  # Min-heap to simulate priority queue
        results = [-1] * len(queries)
        store_queries = [[] for _ in heights]

        # Store the mappings for all queries in store_queries.
        for idx, query in enumerate(queries):
            a, b = query
            if a < b and heights[a] < heights[b]:
                results[idx] = b
            elif a > b and heights[a] > heights[b]:
                results[idx] = a
            elif a == b:
                results[idx] = a
            else:
                store_queries[max(a, b)].append(
                    (max(heights[a], heights[b]), idx)
                )

        for idx, height in enumerate(heights):
            # If the heap's smallest value is less than the current height, it is an answer to the query.
            while max_idx and max_idx[0][0] < height:
                _, q_idx = heapq.heappop(max_idx)
                results[q_idx] = idx
            # Push the queries with their maximum index as the current index into the heap.
            for element in store_queries[idx]:
                heapq.heappush(max_idx, element)

        return results
```

### 🐍 Python 3: Leftmost Building Queries | ✅Optimal Solution | C++ | Java | Python | JavaScript — [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3.py`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3.py)

#### 📝 Explanation

**⬆️Upvote if it helps ⬆️**

---

**Connect with me on Linkedin [Bijoy Sing]**

---

**Intuition**

- The problem requires us to find the leftmost building where Alice and Bob can meet, considering the constraints on building heights.

**Approach**

- Preprocess the queries and handle simple cases where Alice can directly move to Bob's building.
- For complex cases, use a deferred query list and a min-heap to process them efficiently as we traverse through the buildings.
- Let’s walk through an example to understand how the solution works step-by-step.

**Problem Recap**

You are given an array of buildings with their respective heights. For each query, you are given two buildings: Alice is at one building, and Bob is at the other. The task is to find the **leftmost building** where both Alice and Bob can move to. Alice can only move to a building on the right if its height is greater than hers, and similarly for Bob.

**Example**

**Heights of buildings**: `[6, 4, 8, 5, 2, 7]`

**Queries**: `[[0, 1], [0, 3], [2, 4], [3, 4], [2, 2]]`

**Step-by-Step Execution**

1. **Query 1**: `[0, 1]`
    - Alice is at building 0, Bob is at building 1.
    - `heights[0] = 6`, `heights[1] = 4`.
    - Alice can move right to building 2 since `heights[0] < heights[2] = 8`, and Bob can also move to building 2.
    - Therefore, the answer for this query is **2** because building 2 is the leftmost building both can reach.

2. **Query 2**: `[0, 3]`
    - Alice is at building 0, Bob is at building 3.
    - `heights[0] = 6`, `heights[3] = 5`.
    - Alice can move right to building 2 or building 5 (since `heights[0] < heights[2]` and `heights[0] < heights[5]`).
    - Bob can also move to building 5 since `heights[3] < heights[5] = 7`.
    - Therefore, the answer for this query is **5**.

3. **Query 3**: `[2, 4]`
    - Alice is at building 2, Bob is at building 4.
    - `heights[2] = 8`, `heights[4] = 2`.
    - Alice cannot move to any other building because there is no building with a height greater than 8 on the right.
    - Thus, **Alice cannot meet Bob**, and the answer for this query is **-1**.

4. **Query 4**: `[3, 4]`
    - Alice is at building 3, Bob is at building 4.
    - `heights[3] = 5`, `heights[4] = 2`.
    - Alice can move right to building 5 (`heights[3] < heights[5] = 7`), and Bob can also move right to building 5.
    - Therefore, the answer for this query is **5**.

5. **Query 5**: `[2, 2]`
    - Alice and Bob are at the same building (building 2).
    - Since they are already at the same place, they can meet without moving.
    - Therefore, the answer for this query is **2**.

**Final Result**

For the queries `[[0, 1], [0, 3], [2, 4], [3, 4], [2, 2]]`, the result is:

**Explanation of the Approach**

1. **Preprocessing Queries**: For each query, if Alice and Bob can already meet at their respective buildings (either because they are in the same building or the conditions are met), we immediately assign the result for that query. Otherwise, we defer the query for later processing using a list of deferred queries.

2. **Heap Usage**: We use a priority queue (min-heap) to store the queries that need to be processed. The queries are processed in order of height, ensuring that as we traverse through the buildings, we efficiently check the conditions for each query.

3. **Efficient Processing**: The heap helps us quickly find the leftmost building that both Alice and Bob can move to, making the solution more efficient than a brute-force approach.

This approach ensures that the solution works within the problem's constraints and handles large inputs efficiently.

**Complexity**

- Time complexity: $$O(n \log n + q \log n)$$
- Space complexity: $$O(n + q)$$

**If you have any questions or need further clarification, feel free to drop a comment! 😊**

_Explanation source: [original post](https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/solutions/6172580/)_

```python
class Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3:
    def leftmostBuildingQueries(self, heights, queries):
        n, q = len(heights), len(queries)
        result = [-1] * q
        deferred = [[] for _ in range(n)]
        pq = []

        for i in range(q):
            a, b = queries[i]
            if a > b:
                a, b = b, a
            if a == b or heights[a] < heights[b]:
                result[i] = b
            else:
                deferred[b].append((heights[a], i))

        for i in range(n):
            for query in deferred[i]:
                heapq.heappush(pq, query)
            while pq and pq[0][0] < heights[i]:
                result[pq[0][1]] = i
                heapq.heappop(pq)

        return result
```
