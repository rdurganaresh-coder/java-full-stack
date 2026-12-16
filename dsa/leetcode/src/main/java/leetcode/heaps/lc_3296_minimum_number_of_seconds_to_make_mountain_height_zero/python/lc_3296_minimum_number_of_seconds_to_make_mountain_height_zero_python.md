[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3296 — Minimum Number of Seconds to Make Mountain Height Zero (Python)

## 📖 Problem Statement

You are given an integer `mountainHeight` denoting the height of a mountain.

You are also given an integer array `workerTimes` representing the work time of workers in **seconds**.

Each worker may reduce the mountain's height by any **non-negative integer** amount. If worker `i` reduces the height by `x`, then:

  * reducing the first unit of height takes `workerTimes[i]` seconds,
  * reducing the second unit takes `workerTimes[i] * 2` seconds,
  * ...
  * reducing the `x`-th unit takes `workerTimes[i] * x` seconds.



The total time spent by worker `i` is the sum of the times required for all `x` units they reduce. As all workers operate simultaneously, the total time required is the **maximum** time spent by any worker.

Return an integer representing the **minimum** number of seconds required for the workers to make the height of the mountain 0.

**Example 1:**

**Input:** mountainHeight = 4, workerTimes = [2,1,1]

**Output:** 3

**Explanation:**

One way the height of the mountain can be reduced to 0 is:

  * Worker 0 reduces the height by 1, taking `workerTimes[0] = 2` seconds.
  * Worker 1 reduces the height by 2, taking `workerTimes[1] + workerTimes[1] * 2 = 3` seconds.
  * Worker 2 reduces the height by 1, taking `workerTimes[2] = 1` second.



Since they work simultaneously, the minimum time needed is `max(2, 3, 1) = 3` seconds.

**Example 2:**

**Input:** mountainHeight = 10, workerTimes = [3,2,2,4]

**Output:** 12

**Explanation:**

  * Worker 0 reduces the height by 2, taking `workerTimes[0] + workerTimes[0] * 2 = 9` seconds.
  * Worker 1 reduces the height by 3, taking `workerTimes[1] + workerTimes[1] * 2 + workerTimes[1] * 3 = 12` seconds.
  * Worker 2 reduces the height by 3, taking `workerTimes[2] + workerTimes[2] * 2 + workerTimes[2] * 3 = 12` seconds.
  * Worker 3 reduces the height by 2, taking `workerTimes[3] + workerTimes[3] * 2 = 12` seconds.



The number of seconds needed is `max(9, 12, 12, 12) = 12` seconds.

**Example 3:**

**Input:** mountainHeight = 5, workerTimes = [1]

**Output:** 15

**Explanation:**

There is only one worker in this example, so the answer is `workerTimes[0] + workerTimes[0] * 2 + workerTimes[0] * 3 + workerTimes[0] * 4 + workerTimes[0] * 5 = 15`.

**Constraints:**

  * `1 <= mountainHeight <= 10^5`
  * `1 <= workerTimes.length <= 10^4`
  * `1 <= workerTimes[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1_test.py`](../../../../../../test/python/heaps/lc_3296_minimum_number_of_seconds_to_make_mountain_height_zero/Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1_test.py) · [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2_test.py`](../../../../../../test/python/heaps/lc_3296_minimum_number_of_seconds_to_make_mountain_height_zero/Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2_test.py) · [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3_test.py`](../../../../../../test/python/heaps/lc_3296_minimum_number_of_seconds_to_make_mountain_height_zero/Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1.py`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1.py)

```python
class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1:
    def minNumberOfSeconds(
        self, mountainHeight: int, workerTimes: List[int]
    ) -> int:
        maxWorkerTimes = max(workerTimes)
        l, r, ans = (
            1,
            maxWorkerTimes * mountainHeight * (mountainHeight + 1) // 2,
            0,
        )
        eps = 1e-7

        while l <= r:
            mid = (l + r) // 2
            cnt = 0
            for t in workerTimes:
                work = mid // t
                # find the largest k such that 1+2+...+k <= work
                k = int((-1 + ((1 + work * 8) ** 0.5)) / 2 + eps)
                cnt += k
            if cnt >= mountainHeight:
                ans = mid
                r = mid - 1
            else:
                l = mid + 1

        return ans
```

### 🐍 Python 2: 🚀 2 Clean Approaches: Priority Queue (Easy) + Binary Search (Optimal) | C++ Java Python — [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2.py`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2.py)

#### 📝 Explanation

**🚀 2 Approaches: Priority Queue (Easy) + Binary Search (Optimal)**

This problem looks tricky at first, but once we understand the **time formula for a worker**, it becomes much easier.

---

**🧠 Key Observation**

For a worker with time `t`, reducing height `x` takes:

This is an arithmetic series:

Workers operate **simultaneously**, so the total time required is the **maximum finishing time among workers**.

We can solve this problem in **two ways**:

1️⃣ **Priority Queue Simulation (Greedy & Easy to Understand)**
2️⃣ **Binary Search on Time (Optimal Solution)**

---

**🟢 Approach 1 — Priority Queue Simulation (Easy)**

**💡 Intuition**

Instead of deciding how much height each worker reduces beforehand, we **simulate the work unit by unit**.

For each worker we track:

- their **next finishing time**
- how many units they have already reduced

**Algorithm**

1. Push the time for the **first unit** of every worker into a **min heap**.
2. Always pick the worker who **finishes the earliest**.
3. Assign them the next unit of height.
4. Update their **next finishing time** and push them back.

This greedy strategy always chooses the **earliest available worker**.

---

**⏱ Complexity**

**Time Complexity**

- `H = mountainHeight`
- `n = number of workers`

Each height unit requires one heap operation.

**Space Complexity**

---

**💻 Code (Priority Queue)**

---

**🔵 Approach 2 — Binary Search on Time (Optimal)**

**💡 Intuition**

Instead of simulating unit by unit, we **guess the minimum time `T`** needed.

For a worker with time `t`:

This tells us the **maximum height `x`** that worker can reduce within time `T`.

So for a given `T`:

1. Compute how much height **each worker can reduce**
2. Sum all heights
3. If total ≥ `mountainHeight`, then `T` is enough

This becomes a classic **Binary Search on Answer** problem.

---
**🔵 Approach — Binary Search (Optimal)**

Instead of simulating the work unit by unit, we **search for the minimum time required** using Binary Search.

---

**🔍 Step 1 — Binary Search on Time**

The answer (minimum seconds) lies in the range:

We perform **Binary Search on time**.

For a guessed time `mid`, we check:

> ❓ *If workers get `mid` seconds, can they reduce the entire mountain?*

---

**⚙️ Step 2 — Work Done by One Worker**

For a worker with time `t`, reducing `x` height takes:

This becomes:

If the worker is given `mid` seconds, we find the **maximum `x`** such that:

Rearranging:

So we compute:

This gives the **maximum height that this worker can reduce in `mid` seconds**.

---

**📊 Step 3 — Check Total Work**

For each worker:

1️⃣ Compute the maximum height they can reduce in `mid` seconds.
2️⃣ Add all reductions together.

If:

✅ The workers can finish the mountain in `mid` seconds.

Otherwise:

❌ `mid` seconds are **not enough**.

---

**🔁 Step 4 — Update Binary Search**

We continue shrinking the range until we find the **minimum valid time**.

---

**🎯 Final Idea**

Binary search is essentially asking:

> **“What is the smallest time `T` such that workers can finish the mountain?”**

Once we find that smallest valid `T`, that is our answer.

**⏱ Complexity**

**Time Complexity**

- `n = number of workers`
- `T = answer range`

Binary search runs about **~60 iterations**.

**Space Complexity**

---

**💻 Code (Binary Search)**

---

**🏁 Conclusion**

| Approach | Idea | Complexity |
|--------|------|------------|
Priority Queue | Simulate work unit by unit | `O(H log n)` |
Binary Search | Search minimum valid time | `O(n log T)` |

✅ **Priority Queue** → Easy to understand
✅ **Binary Search** → More optimal and scalable

---

⭐ If this explanation helped you, consider **upvoting**!

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/solutions/7644649/)_

```python
import heapq

class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2:
    def minNumberOfSeconds(self, h, t):
        pq = []

        for i in range(len(t)):
            heapq.heappush(pq, (t[i], i, 1))

        res = 0

        while h > 0:
            tm, idx, x = heapq.heappop(pq)

            res = tm
            h -= 1

            if h > 0:
                nx = x + 1
                nt = t[idx] * (nx * (nx + 1) // 2)
                heapq.heappush(pq, (nt, idx, nx))

        return res
```

### 🐍 Python 3: Python3 || some maths and a bisect_left  || T/S: 81% / 90% — [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3.py`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3.py)

#### 📝 Explanation

Here's the plan:

1. We define the function `work_done` to determine the work done in `days` days by all the workers.

2. Within this function, we define a lambda function to determine the work done in `days` days by an individual worker with a *workertime* of `x`. Here's how we determine this function:

3. We use `bisect_left` to determine the minimum number of days required to eliminate the mountain.
_____
Here's the code:

[https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/submissions/1946520401/](https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/submissions/1946520401/)
l
I could be wrong, but I think that time complexity is *O*(*N* log *M*) and space complexity is *O*(1), in which *N* ~ `len(workerTimes)` and *M* ~ `mountainHeight`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/solutions/5821270/)_

```python
class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3:
    def minNumberOfSeconds(self, mountainHeight: int,
                workerTimes: List[int], mx = 50_000_500_000) -> int:

        def work_done(days: int)-> int:                             # <- 1)
            work = lambda wt: int(sqrt(8 * days / wt + 1) - 1)//2   # <- 2)
            return sum(map(work,workerTimes))

        poss_days = range( mx * mountainHeight // len(workerTimes))

        return bisect_left(poss_days, 
                               mountainHeight, key = work_done)     # <- 3)
```
