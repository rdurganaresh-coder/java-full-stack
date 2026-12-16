[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3362 — Zero Array Transformation III (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a 2D array `queries` where `queries[i] = [l_i, r_i]`.

Each `queries[i]` represents the following action on `nums`:

  * Decrement the value at each index in the range `[l_i, r_i]` in `nums` by **at most****** 1.
  * The amount by which the value is decremented can be chosen **independently** for each index.



A **Zero Array** is an array with all its elements equal to 0.

Return the **maximum** number of elements that can be removed from `queries`, such that `nums` can still be converted to a **zero array** using the _remaining_ queries. If it is not possible to convert `nums` to a **zero array** , return -1.

**Example 1:**

**Input:** nums = [2,0,2], queries = [[0,2],[0,2],[1,1]]

**Output:** 1

**Explanation:**

After removing `queries[2]`, `nums` can still be converted to a zero array.

  * Using `queries[0]`, decrement `nums[0]` and `nums[2]` by 1 and `nums[1]` by 0.
  * Using `queries[1]`, decrement `nums[0]` and `nums[2]` by 1 and `nums[1]` by 0.



**Example 2:**

**Input:** nums = [1,1,1,1], queries = [[1,3],[0,2],[1,3],[1,2]]

**Output:** 2

**Explanation:**

We can remove `queries[2]` and `queries[3]`.

**Example 3:**

**Input:** nums = [1,2,3,4], queries = [[0,3]]

**Output:** -1

**Explanation:**

`nums` cannot be converted to a zero array even after using all the queries.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= l_i <= r_i < nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3362_ZeroArrayTransformationIii_Approach1_test.py`](../../../../../../test/python/heaps/lc_3362_zero_array_transformation_iii/Solution3362_ZeroArrayTransformationIii_Approach1_test.py) · [`Solution3362_ZeroArrayTransformationIii_Approach2_test.py`](../../../../../../test/python/heaps/lc_3362_zero_array_transformation_iii/Solution3362_ZeroArrayTransformationIii_Approach2_test.py) · [`Solution3362_ZeroArrayTransformationIii_Approach3_test.py`](../../../../../../test/python/heaps/lc_3362_zero_array_transformation_iii/Solution3362_ZeroArrayTransformationIii_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3362_ZeroArrayTransformationIii_Approach1.py`](./Solution3362_ZeroArrayTransformationIii_Approach1.py)

```python
class Solution3362_ZeroArrayTransformationIii_Approach1:
    def maxRemoval(self, nums: List[int], queries: List[List[int]]) -> int:
        queries.sort(key=lambda x: x[0])
        heap = []
        deltaArray = [0] * (len(nums) + 1)
        operations = 0
        j = 0
        for i, num in enumerate(nums):
            operations += deltaArray[i]
            while j < len(queries) and queries[j][0] == i:
                heappush(heap, -queries[j][1])
                j += 1
            while operations < num and heap and -heap[0] >= i:
                operations += 1
                deltaArray[-heappop(heap) + 1] -= 1
            if operations < num:
                return -1
        return len(heap)
```

### 🐍 Python 2: Python Solution Explained! — [`Solution3362_ZeroArrayTransformationIii_Approach2.py`](./Solution3362_ZeroArrayTransformationIii_Approach2.py)

#### 📝 Explanation

**Intuition**

For this problem we need to cover each index `i` with at least `nums[i]` of the given intervals, but we want to pick as few intervals as possible so we can remove the rest. Greedily selecting, at each position, the interval that stretches farthest to the right minimizes total picks.

**Approach**

* Bucket all queries by their start index.
* Sweep *i* from `0` to `n-1`:

  1. Push every interval starting at *i* into a **max-heap** (by end) called `avail`
  2. Pop from the **min-heap** `active` any intervals whose end < `i` (since they no longer cover)
  3. Compute how many more intervals we `need = nums[i] - len(active)`
  4. For each needed interval:
     * Discard any in `avail` whose end < `i` (they can’t cover `i`).
     * If `avail` is empty → return −1.
     * Otherwise pop the farthest ending one from `avail`, push it into `active`, and increment our pick count.
* At the end, we have chosen the minimum necessary intervals giving us `answer = total_queries − chosen`.

**Complexity**

* Time: $O\bigl((n + q)\log q\bigr)$
* Space: $O(n + q)$

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iii/solutions/6768363/)_

```python
class Solution3362_ZeroArrayTransformationIii_Approach2:
    def maxRemoval(self, nums: List[int], queries: List[List[int]]) -> int:
        n, q = len(nums), len(queries)
        starts = [[] for _ in range(n)]
        for l, r in queries:
            starts[l].append(r)

        avail = []   # max‐heap of ends (store negatives)
        active = []  # min‐heap of ends
        chosen = 0
        for i in range(n):
            for r in starts[i]:
                heapq.heappush(avail, -r)

            while active and active[0] < i:
                heapq.heappop(active)

            need = nums[i] - len(active)
            for _ in range(need):
                while avail and -avail[0] < i:
                    heapq.heappop(avail)
                if not avail:
                    return -1
                r = -heapq.heappop(avail)
                heapq.heappush(active, r)
                chosen += 1
        return q - chosen
```

### 🐍 Python 3: 🧠 C++/Java/Python/JS | Beats 100% | Optimal Greedy + Heap | O(n + m log m) | Fully Explained — [`Solution3362_ZeroArrayTransformationIii_Approach3.py`](./Solution3362_ZeroArrayTransformationIii_Approach3.py)

#### 📝 Explanation

**✅ Problem Summary**

You're given:

* `nums[i]`: the number of removals needed at time `i`
* `queries[j] = [start, end]`: intervals where a single removal can be performed

You must **assign queries to time steps** such that each `nums[i]` requirement is met.
A query can only be used once, and must be used **within its time window**.

Return the **number of queries left unused**, or `-1` if it’s impossible.

---

**💡 Intuition**

We are essentially simulating a time-based task scheduler.

* At time `i`, we must have exactly `nums[i]` removals done.
* Each query `[start, end]` is like a worker who can operate between `start` and `end`.
* We want to **assign workers optimally**, such that all tasks are fulfilled.

To do this efficiently:

* Use a **prefix difference array** to simulate workloads over time.
* Use a **priority queue** (max-heap) to always assign the "latest-ending" queries available at time `i`.

---

**🔍 Step-by-Step Approach**

**Step 1: Sort queries by start time**

This allows us to process queries as they become "available" over time.

**Step 2: Use a max-heap**

At each time step `i`, we push all queries that start at `i` into a **max-heap based on their end time**.
This helps us greedily pick the query that lasts the longest (i.e., gives us more future flexibility).

**Step 3: Workload tracking with prefix difference array**

* Initialize `workload[]` of size `n + 1`
* Use it to efficiently track how many removals are already assigned to each time.

This allows O(1) updates and O(n) full processing using prefix sum logic.

**Step 4: Greedy assignment loop**

At time `i`:

* Ensure `workload[i] >= nums[i]`
* If not, pop queries from the heap and assign them (i.e., increment `workload[i]`, decrement `workload[end+1]`)
* If no valid queries remain and we still have work left, return `-1`.

**Step 5: Final answer**

After looping through all time steps, return the number of **unused queries** left in the heap.

---

**🧠 Why This Works**

* Sorting lets us process time in order.
* Max-heap ensures we **use the query that gives us most future options**.
* The difference array simulates workload assignment efficiently without O(n) per update.

---

**⏱️ Complexity**

* **Time Complexity:**

  * Sorting queries: `O(m log m)`
  * Iterating through time: `O(n)`
  * Each heap operation: `O(log m)`
  * Total: **`O(n + m log m)`**

* **Space Complexity:**

  * `O(n + m)` for workload and heap

---

**📊 Heap Step Simulation Example**

Let’s walk through an example:

---

**🧮 Initial Setup**

* Sort `queries` by start time ⇒ already sorted
* Heap (max-heap on end times): `available`
* `workload[]`: \[0, 0, 0, 0] (size = 4)

---

**🔁 Step-by-step Execution**

**⏱️ Time = 0**

* Required removals: `nums[0] = 1`
* Load queries starting at time 0:

  * Push `[0, 1]` → heap: \[1]
  * Push `[0, 2]` → heap: \[2, 1]

**Assigning:**

* workload\[0] = 0 < nums\[0]
* Pop 2 from heap → assign to time 0
* → `workload[0] += 1`, `workload[3] -= 1`
* Heap: \[1]
* workload: \[1, 0, 0, -1]

✅ Enough assigned at time 0.

---

**⏱️ Time = 1**

* Required: `nums[1] = 2`

* workload\[1] = 0 + workload\[0] = 1

* Load queries:

  * Push `[1, 2]` → heap: \[2, 1]

**Assigning:**

* workload\[1] = 1 < 2
* Pop 2 → assign → `workload[1] += 1`, `workload[3] -= 1`
* Heap: \[1]
* workload: \[1, 2, 0, -2]

✅ Enough assigned at time 1.

---

**⏱️ Time = 2**

* Required: `nums[2] = 1`
* workload\[2] = workload\[1] = 2

✅ Already enough.
Also, query `[2, 2]` gets pushed → heap: \[2, 1]

---

**🧾 Final Heap: \[2, 1]**

* These are unused queries (e.g., `[2,2]` and `[0,1]`)
* Return: `2`

---

**📌 Final State**

| Time | workload\[] | Prefix Sum (Active Work) |
| ---- | ----------- | ------------------------ |
| 0    | 1           | 1                        |
| 1    | 2           | 2                        |
| 2    | 0           | 2                        |
| 3    | -2          | -                        |

✅ All `nums[i]` requirements fulfilled
🟨 `2` queries left unused → **Answer = 2**

---

**✅ Final Code**

---

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iii/solutions/6768607/)_

```python
import heapq

class Solution3362_ZeroArrayTransformationIii_Approach3:
    def maxRemoval(self, nums, queries):
        n = len(nums)
        m = len(queries)
        workload = [0] * (n + 1)

        queries.sort()
        available = []  # Max heap via negatives
        q_index = 0

        for time in range(n):
            if time > 0:
                workload[time] += workload[time - 1]

            while q_index < m and queries[q_index][0] == time:
                heapq.heappush(available, -queries[q_index][1])
                q_index += 1

            while workload[time] < nums[time]:
                if not available or -available[0] < time:
                    return -1

                workload[time] += 1
                end_time = -heapq.heappop(available)
                if end_time + 1 < len(workload):
                    workload[end_time + 1] -= 1

        return len(available)
```
