<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3296 — Minimum Number of Seconds to Make Mountain Height Zero

### *Heaps & Priority Queues · Array, Math, Binary Search, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3296** | 🟡 Medium | Array, Math, Binary Search, Greedy, Heap (Priority Queue) | [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1.java`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1.java) · [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2.java`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2.java) · [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3.java`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1.java`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1.java)

```java
import java.util.*;

public class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1 {

    private static final double EPS = 1e-7;

    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        int maxWorkerTimes = 0;
        for (int t : workerTimes) {
            maxWorkerTimes = Math.max(maxWorkerTimes, t);
        }

        long l = 1;
        long r =
            ((long) maxWorkerTimes * mountainHeight * (mountainHeight + 1)) / 2;
        long ans = 0;

        while (l <= r) {
            long mid = (l + r) / 2;
            long cnt = 0;
            for (int t : workerTimes) {
                long work = mid / t;
                // find the largest k such that 1+2+...+k <= work
                long k = (long) ((-1.0 + Math.sqrt(1 + work * 8)) / 2 + EPS);
                cnt += k;
            }

            if (cnt >= mountainHeight) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: 🚀 2 Clean Approaches: Priority Queue (Easy) + Binary Search (Optimal) | C++ Java Python — [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2.java`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2.java)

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

```java
import java.util.*;

public class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2 {
    public long minNumberOfSeconds(int h, int[] t) {

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        for(int i = 0; i < t.length; i++){
            pq.add(new long[]{t[i], i, 1});
        }

        long res = 0;

        while(h > 0){
            long[] cur = pq.poll();

            long tm = cur[0];
            int id = (int)cur[1];
            int x = (int)cur[2];

            res = tm;
            h--;

            if(h > 0){
                long nx = x + 1;
                long nt = (long)t[id] * (nx * (nx + 1) / 2);
                pq.add(new long[]{nt, id, nx});
            }
        }

        return res;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3.java`](./Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have a mountain of a given height and several workers. Each worker has a personal time multiplier (`workerTimes[i]`). If a worker lowers the mountain by `x` units, the time they spend is `workerTimes[i] + 2*workerTimes[i] + ... + x*workerTimes[i]` — that's an arithmetic series. All workers work simultaneously, so the total time to finish is the maximum of their individual times.

We need to distribute the height reduction among workers (each worker does some integer number of units) so that the maximum individual time is as small as possible.

**Key Insight:** Instead of guessing how many units each worker gets, we can directly search for the minimum possible `T` (time) such that it's possible to remove all height within `T` seconds. For a given `T`, we can calculate the maximum height each worker can remove in that time using a simple formula, sum them up, and compare with the required height.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- We guess `T = 3`:
  - Worker 0 (wt=2): can remove at most floor( (-1+√(1+8*3/2))/2 ) = 1 unit → takes 2 sec
  - Worker 1 (wt=1): can remove floor( (-1+√(1+8*3/1))/2 ) = 2 units → takes 3 sec
  - Worker 2 (wt=1): same, 2 units → takes 3 sec
- Total removed = 1+2+2 = 5 ≥ 4 → possible in 3 seconds.
- Trying `T = 2` would give less total → impossible.
- **Answer:** 3

**💠 **Example 2**

**Analysis:**
- Check `T = 12`:
  - Worker 0 (3): can remove 2 units → 9 sec
  - Worker 1 (2): can remove 3 units → 12 sec
  - Worker 2 (2): can remove 3 units → 12 sec
  - Worker 3 (4): can remove 2 units → 12 sec
- Total = 2+3+3+2 = 10 → possible.
- `T = 11` would give less total.
- **Answer:** 12

**💠 **Example 3**

**Analysis:**
- Only one worker, so the answer is simply the sum for 5 units: 1+2+3+4+5 = 15.
- **Answer:** 15

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SETTING UP BINARY SEARCH BOUNDARIES</span>**

**What's happening here:**
- `left = 1` — we can't do better than 1 second.
- We find the smallest worker time (`min_time`) because that worker would be the fastest in doing the whole mountain.
- `right` is an overestimate: the time the fastest worker would need to remove all height alone. This is a safe upper bound because adding more workers can only reduce the maximum time.
- `answer` will store the best (smallest) time found.

---

**<span style="color:#1E90FF">STEP 2: BINARY SEARCH OVER TIME</span>**

**What's happening here:**
- Classic binary search: while the interval is valid, pick the middle candidate.
- `can_achieve(mid, ...)` checks if it's feasible to remove all height within `mid` seconds.
- If possible, we move the right bound down to search for an even smaller time.
- If not, we move the left bound up.
- At the end, `answer` holds the minimum feasible time.

**Why binary search works:** The feasibility function is monotonic: if we can do it in `T` seconds, we can certainly do it in any larger time. So the condition "possible in ≤ T" is true for all T ≥ answer, false for all T < answer.

---

**<span style="color:#1E90FF">STEP 3: THE FEASIBILITY CHECK</span>**

**What's happening here:**
- We iterate over each worker and compute the maximum integer `x` they can handle within `time`.
- The formula comes directly from the arithmetic series sum: `wt * x*(x+1)/2 ≤ time`.
- Rearranged: `x² + x - 2*time/wt ≤ 0`. The positive root is `(-1 + √(1 + 8*time/wt)) / 2`.
- Because `x` must be integer, we take the floor.
- We accumulate the total height possible. If at any point it already meets or exceeds the required height, we can return true early.
- At the end, we check whether the sum covers the mountain.

**Why we use double and sqrt:** It's precise enough; the numbers fit within 64-bit, and the floor operation ensures we don't exceed the time limit. There's no need for a second binary search per worker because the quadratic formula gives the answer directly.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **in-memory db**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/solutions/7645107/)_

```java
import java.util.*;

public class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3 {
    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        long left = 1;  // → Minimum possible time (at least 1 second)
        
        int min_time = Integer.MAX_VALUE;
        for (int wt : workerTimes) {
            min_time = Math.min(min_time, wt);  // → Find the fastest worker
        }
        
        long right = (long)min_time * (long)mountainHeight * (mountainHeight + 1) / 2;
        // → Upper bound: if the fastest worker does everything alone
        // → sum = min_time * (1+2+...+mountainHeight) = min_time * mountainHeight*(mountainHeight+1)/2
        long answer = right;  // → Initially set answer to the upper bound
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3296_minimum_number_of_seconds_to_make_mountain_height_zero/java/Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach1Test.java)
- [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3296_minimum_number_of_seconds_to_make_mountain_height_zero/java/Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2Test.java)
- [`Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3296_minimum_number_of_seconds_to_make_mountain_height_zero/java/Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
