<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3594 — Minimum Time to Transport All Individuals

### *Graphs & Shortest Path · Array, Bit Manipulation, Graph Theory, Heap (Priority Queue), Shortest Path, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3594** | 🔴 Hard | Array, Bit Manipulation, Graph Theory, Heap (Priority Queue), Shortest Path, Bitmask | [`Solution3594_MinimumTimeToTransportAllIndividuals_Approach1.java`](./Solution3594_MinimumTimeToTransportAllIndividuals_Approach1.java) · [`Solution3594_MinimumTimeToTransportAllIndividuals_Approach2.java`](./Solution3594_MinimumTimeToTransportAllIndividuals_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-transport-all-individuals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `n` individuals at a base camp who need to cross a river to reach a destination using a single boat. The boat can carry at most `k` people at a time. The trip is affected by environmental conditions that vary **cyclically** over `m` stages.

Each stage `j` has a speed multiplier `mul[j]`:

  * If `mul[j] > 1`, the trip slows down.
  * If `mul[j] < 1`, the trip speeds up.



Each individual `i` has a rowing strength represented by `time[i]`, the time (in minutes) it takes them to cross alone in neutral conditions.

**Rules:**

  * A group `g` departing at stage `j` takes time equal to the **maximum** `time[i]` among its members, multiplied by `mul[j]` minutes to reach the destination.
  * After the group crosses the river in time `d`, the stage advances by `floor(d) % m` steps.
  * If individuals are left behind, one person must return with the boat. Let `r` be the index of the returning person, the return takes `time[r] × mul[current_stage]`, defined as `return_time`, and the stage advances by `floor(return_time) % m`.



Return the **minimum** total time required to transport all individuals. If it is not possible to transport all individuals to the destination, return `-1`.

**Example 1:**

**Input:** n = 1, k = 1, m = 2, time = [5], mul = [1.0,1.3]

**Output:** 5.00000

**Explanation:**

  * Individual 0 departs from stage 0, so crossing time = `5 × 1.00 = 5.00` minutes.
  * All team members are now at the destination. Thus, the total time taken is `5.00` minutes.



**Example 2:**

**Input:** n = 3, k = 2, m = 3, time = [2,5,8], mul = [1.0,1.5,0.75]

**Output:** 14.50000

**Explanation:**

The optimal strategy is:

  * Send individuals 0 and 2 from the base camp to the destination from stage 0. The crossing time is `max(2, 8) × mul[0] = 8 × 1.00 = 8.00` minutes. The stage advances by `floor(8.00) % 3 = 2`, so the next stage is `(0 + 2) % 3 = 2`.
  * Individual 0 returns alone from the destination to the base camp from stage 2. The return time is `2 × mul[2] = 2 × 0.75 = 1.50` minutes. The stage advances by `floor(1.50) % 3 = 1`, so the next stage is `(2 + 1) % 3 = 0`.
  * Send individuals 0 and 1 from the base camp to the destination from stage 0. The crossing time is `max(2, 5) × mul[0] = 5 × 1.00 = 5.00` minutes. The stage advances by `floor(5.00) % 3 = 2`, so the final stage is `(0 + 2) % 3 = 2`.
  * All team members are now at the destination. The total time taken is `8.00 + 1.50 + 5.00 = 14.50` minutes.



**Example 3:**

**Input:** n = 2, k = 1, m = 2, time = [10,10], mul = [2.0,2.0]

**Output:** -1.00000

**Explanation:**

  * Since the boat can only carry one person at a time, it is impossible to transport both individuals as one must always return. Thus, the answer is `-1.00`.



**Constraints:**

  * `1 <= n == time.length <= 12`
  * `1 <= k <= 5`
  * `1 <= m <= 5`
  * `1 <= time[i] <= 100`
  * `m == mul.length`
  * `0.5 <= mul[i] <= 2.0`

---

## ☕ Java Solutions

### 💡 Approach 1: Full Explanation || Dijkstra || 90%beat || bitmask — [`Solution3594_MinimumTimeToTransportAllIndividuals_Approach1.java`](./Solution3594_MinimumTimeToTransportAllIndividuals_Approach1.java)

#### 📝 Explanation

**Intuition**

We are simulating a variant of the **bridge-crossing problem** with these added complexities:
- A maximum of `k` people can cross together.
- Crossing time depends on a `multiplier[stage]`.
- Time advances in **discrete stages**, each modifying the time cost.
- The **boat moves back and forth**, and each crossing changes the side and the stage.
- Objective is to **move everyone to the right side** with minimal total time.

To solve this optimally, we need to explore multiple permutations of grouping and crossing, making it a **state-space search problem**.

---

**Why Normal DP Fails**

Traditional DP (`dp[mask][stage][side]`) assumes once a state is computed, it's optimal. But in this problem:

**❌ Multiple Paths to Same State**

A state like `(mask, stage, side)` can be reached by **different sequences** of moves. The first one memoized might not be optimal, but top-down DP won't revisit it.

**❌ Floor(time) Affects Stage**

Stage is updated as:

Even tiny time differences may land in different stages, affecting future multipliers. So greedy traversal leads to wrong costs.

**🔁 Infinite Loop Risk**

Example:
- Send group → bring back → send another group
If both send and return take `floor(time)=0`, you **loop between same states** with no progress — DP keeps recomputing.

**✅ Why Dijkstra Works**

Dijkstra always expands the **lowest total time first**. Once a state is visited, it's skipped later — guaranteeing correctness and avoiding loops.

---

**Approach**

1. **Bitmask Encoding**:
   - Use a bitmask to represent the people currently on the **right side** (i.e., `mask`).
   - The boat side is tracked via `side` (0 = left, 1 = right).
   - The `stage` is updated based on total time so far.

2. **Preprocessing Groups**:
   - Precompute all valid groups of people (with up to `k` members).
   - For each group, store the max crossing time (since crossing together takes max time).

3. **State Representation**:
   - Each state is a `trio` struct of `(mask, stage, side, total_time)`.
   - Use a `visited[mask][stage][side]` 3D array to avoid reprocessing.

4. **Dijkstra's Algorithm**:
   - Start with everyone on the left (`mask = 0`, `stage = 0`, `side = 0`, time = 0).
   - Use a min-heap to expand the state with least time first.
   - At each step:
     - If the boat is on the left, try sending all valid groups.
     - If on the right, send back one person to minimize time.
   - Return the total time when all people are on the right (`mask == (1 << n) - 1`).

---

**Complexity**

- Time Complexity:
  $$O(2^n \cdot m \cdot 2) = O(2^n \cdot m)$$
  Since each state `(mask, stage, side)` is visited once and we process valid transitions using a priority queue.

- Space Complexity:
  $$O(2^n \cdot m \cdot 2)$$
  For `visited` state tracking.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-transport-all-individuals/solutions/6901857/)_

```java
import java.util.*;

public class Solution3594_MinimumTimeToTransportAllIndividuals_Approach1 {

    class State {
        int mask, stage, side;
        double cost;

        State(int mask, int stage, int side, double cost) {
            this.mask = mask;
            this.stage = stage;
            this.side = side;
            this.cost = cost;
        }
    }

    // Count number of set bits (people selected)
    int countBits(int x) {
        int count = 0;
        while (x > 0) {
            count += x & 1;
            x >>= 1;
        }
        return count;
    }

    // Get max time among selected people (those whose bit is set in val)
    int calcMaxTime(int[] time, int val) {
        int max = Integer.MIN_VALUE;
        int i = 0;
        while (val > 0) {
            if ((val & 1) == 1) max = Math.max(max, time[i]);
            val >>= 1;
            i++;
        }
        return max;
    }

    public double minTime(int n, int k, int m, int[] time, double[] mul) {
        int maxMask = 1 << n;

        // Edge case: impossible if only 1 person can go at a time and n > 1
        if (k == 1 && n > 1) return -1;

        // Visited[mask][stage][side] to mark if we have processed a state
        boolean[][][] visited = new boolean[maxMask][m][2];

        // Precompute all possible valid groups of people with at most k members
        List<int[]> validGroups = new ArrayList<>();
        for (int i = 1; i < maxMask; i++) {
            if (countBits(i) <= k) {
                validGroups.add(new int[]{i, calcMaxTime(time, i)});
            }
        }

        // Min-heap: (total_time_so_far, mask, stage, side)
        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingDouble(s -> s.cost));
        pq.offer(new State(0, 0, 0, 0.0));  // Start from empty camp (mask=0), stage 0, boat on camp side

        while (!pq.isEmpty()) {
            State curr = pq.poll();

            if (curr.mask == (1 << n) - 1) return curr.cost; // All people transferred

            if (visited[curr.mask][curr.stage][curr.side]) continue;
            visited[curr.mask][curr.stage][curr.side] = true;

            if (curr.side == 0) {
                // Boat is at camp → send group to other side
                for (int[] group : validGroups) {
                    int groupMask = group[0], maxTime = group[1];
                    if ((curr.mask & groupMask) != 0) continue; // group already transferred

                    double travelTime = maxTime * mul[curr.stage];
                    int newStage = (curr.stage + (int)Math.floor(travelTime)) % m;
                    int newMask = curr.mask | groupMask;

                    if (!visited[newMask][newStage][1]) {
                        pq.offer(new State(newMask, newStage, 1, curr.cost + travelTime));
                    }
                }
            } else {
                // Boat is at destination → send 1 person back
                for (int i = 0; i < n; i++) {
                    if ((curr.mask & (1 << i)) != 0) {
                        double travelTime = time[i] * mul[curr.stage];
                        int newStage = (curr.stage + (int)Math.floor(travelTime)) % m;
                        int newMask = curr.mask ^ (1 << i); // person returns

                        if (!visited[newMask][newStage][0]) {
                            pq.offer(new State(newMask, newStage, 0, curr.cost + travelTime));
                        }
                    }
                }
            }
        }

        return -1; // If we never reached the full mask
    }
}
```

### 💡 Approach 2: Minimize Task Time Using Bitmask + DFS + Memoization — [`Solution3594_MinimumTimeToTransportAllIndividuals_Approach2.java`](./Solution3594_MinimumTimeToTransportAllIndividuals_Approach2.java)

#### 📝 Explanation

Problem Intuition:

We are asked to minimize the total time required to complete a set of tasks, where:

    Tasks can be done in groups (up to size k) or individually in an "across" mode.

    The time taken depends on both the task durations and the dynamic multipliers based on the current stage.

    Constraints involve bitmasking, stage transitions, and handling special limits (like maximum number of single tasks).

Approach:

We use Bitmask Dynamic Programming with DFS (Depth-First Search) and memoization to efficiently explore all possible combinations of task selections and state transitions.
Key Concepts:

    Bitmasking:
    Efficiently tracks which tasks are completed using a bitmask. Each bit represents whether a task is done or not.

    Dynamic Programming (DP):
    The dp[mask][st][across][singles] array stores the minimum time needed for a specific combination of:

        mask: tasks remaining.

        st: current stage.

        across: mode indicator (0 = group mode, 1 = across mode).

        singles: number of single-task selections made so far.

    DFS Traversal:
    Recursively explores all valid groupings and task selections to compute the minimum time.

Detailed Step-by-Step Explanation:

    Base Case:

        If mask == 0 → All tasks are completed → Return 0 time.

        If singles > 3 → Exceeded allowed number of single selections → Return Double.MAX_VALUE to discard this path.

    Memoization Check:

        If the current state hasn’t been computed before (dp[mask][st][across][singles] == 0), we proceed to compute it.

    Group Mode (across == 0):

        Try all possible groups of remaining tasks (represented by bitmask i) with a size ≤ k.

        If the maximum time for this group hasn't been precomputed, calculate it.

        Calculate the time taken as mul[st] * maxTime[i].

        Move to the next stage based on floor(took).

        Recursively call dfs for the remaining tasks.

        Track the minimum time across all possible groupings.

    Across Mode (across == 1):

        Try adding back any unselected task.

        Calculate time similarly and proceed to the next state.

    Memoization Store:

        Save the result for the current state to avoid recomputation.

    Driver Function:

        If k == 1 && n > 1, it's impossible to finish → Return -1.

        Start DFS with the full task set (all bits set in fullMask).

Complexity:

    Time Complexity:
    Worst-case O(2ⁿ * m * 2 * 4) → Exponential due to bitmasking, but optimized via memoization.

    Space Complexity:
    O(2ⁿ * m * 2 * 4) → For the DP array.

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-transport-all-individuals/solutions/6874977/)_

```java
import java.util.*;

public class Solution3594_MinimumTimeToTransportAllIndividuals_Approach2 {
    private double[][][][] dp = new double[4096][5][2][4];
    private int[] maxTime = new int[4096];

    private double dfs(int mask, int st, int across, int singles, int k, int m, int[] time, double[] mul) {
        if (mask == 0)
            return 0;

        if (singles > 3)
            return Double.MAX_VALUE;

        if (dp[mask][st][across][singles] == 0) {
            double res = Double.MAX_VALUE;

            if (across == 0) {
                for (int i = 1; i <= mask; i++) {
                    if ((i & mask) == i && Integer.bitCount(i) <= k) {
                        if (maxTime[i] == 0) {
                            for (int j = 0; j < time.length; j++) {
                                if (((1 << j) & i) != 0) {
                                    maxTime[i] = Math.max(maxTime[i], time[j]);
                                }
                            }
                        }

                        double took = mul[st] * maxTime[i];
                        int nextSt = (st + (int) Math.floor(took)) % m;

                        res = Math.min(res, took + dfs(mask - i, nextSt, 1,
                                singles + (Integer.bitCount(i) == 1 ? 1 : 0), k, m, time, mul));
                    }
                }
            } else {
                for (int i = 0; i < time.length; i++) {
                    if (((1 << i) & mask) == 0) {
                        double took = mul[st] * time[i];
                        int nextSt = (st + (int) Math.floor(took)) % m;

                        res = Math.min(res, took + dfs(mask + (1 << i), nextSt, 0, singles, k, m, time, mul));
                    }
                }
            }

            dp[mask][st][across][singles] = res;
        }

        return dp[mask][st][across][singles];
    }

    public double minTime(int n, int k, int m, int[] time, double[] mul) {
        if (k == 1 && n > 1)
            return -1;

        int fullMask = (1 << n) - 1;
        return dfs(fullMask, 0, 0, 0, k, m, time, mul);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3594_MinimumTimeToTransportAllIndividuals_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3594_minimum_time_to_transport_all_individuals/java/Solution3594_MinimumTimeToTransportAllIndividuals_Approach1Test.java)
- [`Solution3594_MinimumTimeToTransportAllIndividuals_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3594_minimum_time_to_transport_all_individuals/java/Solution3594_MinimumTimeToTransportAllIndividuals_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
