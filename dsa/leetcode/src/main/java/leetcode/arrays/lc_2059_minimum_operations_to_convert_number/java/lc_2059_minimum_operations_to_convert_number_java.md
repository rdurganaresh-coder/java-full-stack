<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2059 — Minimum Operations to Convert Number

### *Arrays, Hashing & Greedy · Array, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2059** | 🟡 Medium | Array, Breadth-First Search | [`Solution2059_MinimumOperationsToConvertNumber_Approach1.java`](./Solution2059_MinimumOperationsToConvertNumber_Approach1.java) · [`Solution2059_MinimumOperationsToConvertNumber_Approach2.java`](./Solution2059_MinimumOperationsToConvertNumber_Approach2.java) · [`Solution2059_MinimumOperationsToConvertNumber_Approach3.java`](./Solution2059_MinimumOperationsToConvertNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-convert-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` containing **distinct** numbers, an integer `start`, and an integer `goal`. There is an integer `x` that is initially set to `start`, and you want to perform operations on `x` such that it is converted to `goal`. You can perform the following operation repeatedly on the number `x`:

If `0 <= x <= 1000`, then for any index `i` in the array (`0 <= i < nums.length`), you can set `x` to any of the following:

  * `x + nums[i]`
  * `x - nums[i]`
  * `x ^ nums[i]` (bitwise-XOR)



Note that you can use each `nums[i]` any number of times in any order. Operations that set `x` to be out of the range `0 <= x <= 1000` are valid, but no more operations can be done afterward.

Return _the**minimum** number of operations needed to convert _`x = start` _into_`goal` _, and_`-1` _if it is not possible_.

**Example 1:**
    
    
    **Input:** nums = [2,4,12], start = 2, goal = 12
    **Output:** 2
    **Explanation:** We can go from 2 → 14 → 12 with the following 2 operations.
    - 2 + 12 = 14
    - 14 - 2 = 12
    

**Example 2:**
    
    
    **Input:** nums = [3,5,7], start = 0, goal = -4
    **Output:** 2
    **Explanation:** We can go from 0 → 3 → -4 with the following 2 operations. 
    - 0 + 3 = 3
    - 3 - 7 = -4
    Note that the last operation sets x out of the range 0 <= x <= 1000, which is valid.
    

**Example 3:**
    
    
    **Input:** nums = [2,8,16], start = 0, goal = 1
    **Output:** -1
    **Explanation:** There is no way to convert 0 into 1.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-10^9 <= nums[i], goal <= 10^9`
  * `0 <= start <= 1000`
  * `start != goal`
  * All the integers in `nums` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum Operations to Convert Number | BFS | Linked list — [`Solution2059_MinimumOperationsToConvertNumber_Approach1.java`](./Solution2059_MinimumOperationsToConvertNumber_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-convert-number/solutions/8536671/)_

```java
import java.util.*;

public class Solution2059_MinimumOperationsToConvertNumber_Approach1 {
    private class ListNode {
        private int val;
        private ListNode next;

        public ListNode() {}
        public ListNode(int val) {this.val = val;}
    } 

    private int[] nums;
    private int m;

    public int minimumOperations(int[] nums, int start, int goal) {
        this.nums = nums;
        this.m = nums.length;

        Set<Integer> set = new HashSet<>();

        ListNode head1 = new ListNode(start);
        set.add(start);

        int k = 1;

        while (head1 != null) {
            ListNode cur1 = head1;

            ListNode head2 = new ListNode(-1);
            ListNode cur2 = head2;

            while (cur1 != null) {
                int cv = cur1.val;

                ListNode pres = create(cv);

                while (pres != null) {
                    int pv = pres.val;

                    if (pv == goal) return k;

                    if (!set.contains(pv)) {
                        set.add(pv);

                        if ((pv >= 0) && (pv <= 1000)) {
                            cur2.next = new ListNode(pv);
                            cur2 = cur2.next;
                        }
                    }

                    pres = pres.next;
                } 

                cur1 = cur1.next;
            } 

            head1 = head2.next;
            k++;
        }

        return -1;
    } 

    public ListNode create(int src) {
        ListNode root = new ListNode(-1);
        ListNode cur = root;

        for (int f : nums) {
            cur.next = new ListNode(src + f);
            cur = cur.next;

            cur.next = new ListNode(src - f);
            cur = cur.next;

            cur.next = new ListNode(src ^ f);
            cur = cur.next;
        } 

        return root.next;
    }
}
```

### 💡 Approach 2: soln — [`Solution2059_MinimumOperationsToConvertNumber_Approach2.java`](./Solution2059_MinimumOperationsToConvertNumber_Approach2.java)

#### 📝 Explanation

Here is the complete **8-Step Masterclass Breakdown** for **[LeetCode 2059: Minimum Operations to Convert Number](https://leetcode.com/problems/minimum-operations-to-convert-number/)**.

---

**8-Step Masterclass Breakdown: LC 2059 - Minimum Operations to Convert Number**

**Step 1: Problem Clarification & Constraint Analysis**

* **Plain English Summary:** Starting with an integer $x = \text{start}$, perform operations ($x + \text{nums}[i]$, $x - \text{nums}[i]$, or $x \oplus \text{nums}[i]$) using any element from `nums`. If $x$ stays in the range $0 \le x \le 1000$, you can continue applying operations. If $x$ falls outside this range, that specific operation is allowed, but no further operations can be performed on $x$. Find the minimum number of operations to reach `goal`, or return `-1` if impossible.
* **Constraint Insights ($1 \le \text{nums.length} \le 1000$, $0 \le \text{start} \le 1000$, $-10^9 \le \text{goal} \le 10^9$):**
* The valid state space where operations can continue is strictly bounded: $0 \le x \le 1000$ (only **1001 states**).
* Finding the **minimum number of operations** in an unweighted state-transition graph directly signals **Breadth-First Search (BFS)**.
* Time Complexity expected: $O(\text{States} \times \vert{}\text{nums}\vert{}) = O(1000 \times N) \approx 10^6$ operations, which easily runs in $\approx 10 \text{ ms}$.

---

**Step 2: Test Case Breakdown & Cross-Problem Comparison**

**Test Cases**

* **Standard Reachable Case (`nums = [2, 4, 12], start = 2, goal = 12`):**
* Step 1: $2 + 12 = 14$ ($0 \le 14 \le 1000$ is true).
* Step 2: $14 - 2 = 12 = \text{goal}$. Total steps = $\mathbf{2}$.

* **Reaching Goal Outside $[0, 1000]$ (`nums = [3, 5, 7], start = 0, goal = -4`):**
* Step 1: $0 + 3 = 3$.
* Step 2: $3 - 7 = -4 = \text{goal}$ (Valid termination step). Total steps = $\mathbf{2}$.

* **Unreachable Case (`nums = [2, 8, 16], start = 0, goal = 1`):**
* Operations can only yield even numbers starting from $0$. Goal $1$ is unreachable. Output: $\mathbf{-1}$.

**Cross-Problem Comparison**

* **vs. [LeetCode 1654: Minimum Jumps to Reach Home](https://leetcode.com/problems/minimum-jumps-to-reach-home/):**
* Both use BFS on numeric states. LC 2059 has an explicit hard cap ($0 \le x \le 1000$) where transitions originate, making state tracking much simpler.

---

**Step 3: Level 0 — Naive / Brute Force Approach (Human Intuition)**

The naive approach explores all possible operation sequences recursively using Unbounded DFS / Backtracking without proper visited-state tracking.

---

**Step 4: Bottleneck Analysis ("WHY is Naive slow?")**

* **DFS Does Not Guarantee Shortest Path:** DFS explores deep paths first, wasting time evaluating longer transformation sequences before shorter ones.
* **Redundant Operations:** Since there are only 1001 valid intermediate states ($0 \le x \le 1000$), re-visiting the same number with a higher step count creates massive duplicate branches.
* **Out-of-Bounds Queue Contamination:** Pushing out-of-bounds nodes ($x < 0$ or $x > 1000$) into a queue/recursion stack for processing causes execution timeouts. Out-of-bounds numbers can **only** be terminal goal checks; no further operations can be applied from them.

---

**Step 5: Multi-Level Progressive Optimization Strategy**

1. **Level 0 (Unbounded DFS $O(3^N)$):** Explores all branches recursively; fails with StackOverflow or TLE.
2. **Level 1 (Standard BFS with Queue and Visited Array $O(\text{States} \times N)$):**
* Model each number in $[0, 1000]$ as a graph node with edges corresponding to $+$, $-$, and $\oplus$ for each $num \in \text{nums}$.
* Use a `Queue<Integer>` for level-by-level traversal and a `boolean[] visited = new boolean[1001]` array to process each state at most once.

---

**Step 6: Progressive Java Implementations & Dry Run Traces**

**Level 1 Optimization: Standard BFS ($O(\text{States} \times N)$ Time, $O(\text{States})$ Space)**

**Dry Run Trace Table (`nums = [2, 4]`, `start = 0`, `goal = 6`)**

| Level (`steps`) | Current Node `curr` | Operation Tested | Next State | Action Taken | Queue State |
| --- | --- | --- | --- | --- | --- |
| `0` | `0` | `0 + 2` | `2` | Valid, mark visited | `[2]` |
| `0` | `0` | `0 - 2` | `-2` | Not goal, out of bounds $\implies$ ignore | `[2]` |
| `0` | `0` | `0 ^ 2` | `2` | Already visited $\implies$ ignore | `[2]` |
| `0` | `0` | `0 + 4` | `4` | Valid, mark visited | `[2, 4]` |
| `0` | `0` | `0 - 4` | `-4` | Not goal, out of bounds $\implies$ ignore | `[2, 4]` |
| `0` | `0` | `0 ^ 4` | `4` | Already visited $\implies$ ignore | `[2, 4]` |
| `1` | `2` | `2 + 4` | `6` | **Matches `goal`!** Return `steps + 1` | **Returns `2**` |

---

**Step 7: "When to Apply" Pattern Trigger**

> **Pattern Trigger:** When asked for the **minimum steps/operations** to transform a number within a **bounded state space**, model transitions as an unweighted graph and use **Breadth-First Search (BFS)** with a fixed-size `visited` array.

---

**Step 8: Interviewer Follow-Up Questions, Edge Traps & Conceptual FAQs**

**1. Why do we check `next == goal` immediately inside the loop instead of when polling from the queue?**

* **Answer:** Early target checking avoids pushing the goal node onto the queue and saves processing an entire additional level of BFS, reducing memory usage and runtime.

**2. Why must we strictly avoid pushing out-of-bounds states ($< 0$ or $> 1000$) into the queue?**

* **Answer:** The problem states: *"Operations that set x out of range are valid, but no more operations can be done afterward."* If out-of-bounds states are queued, popping them and trying to run transitions breaks the problem constraints and inflates queue operations, leading to Time Limit Exceeded (TLE).

**3. What if $0 \le x \le 10^6$ instead of $1000$?**

* **Answer:** A `boolean[] visited = new boolean[1000001]` array still fits comfortably in memory ($\approx 1\text{ MB}$). If states become sparse or negative bounds are allowed, swap the boolean array for a `Set<Integer> visited`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-convert-number/solutions/8512595/)_

```java
import java.util.*;

public class Solution2059_MinimumOperationsToConvertNumber_Approach2 {
    // Level 0: Pure Recursive DFS (Will Stack Overflow / TLE)
    // Time Complexity: O(3^N) Exponential | Space Complexity: O(Depth)
    class SolutionLevel0 {
        private int minSteps = Integer.MAX_VALUE;
    
        public int minimumOperations(int[] nums, int start, int goal) {
            dfs(start, nums, goal, 0, new boolean[1001]);
            return minSteps == Integer.MAX_VALUE ? -1 : minSteps;
        }
    
        private void dfs(int x, int[] nums, int goal, int steps, boolean[] visited) {
            if (x == goal) {
                minSteps = Math.min(minSteps, steps);
                return;
            }
            if (x < 0 || x > 1000 || visited[x] || steps >= minSteps) {
                return;
            }
    
            visited[x] = true;
            for (int num : nums) {
                dfs(x + num, nums, goal, steps + 1, visited);
                dfs(x - num, nums, goal, steps + 1, visited);
                dfs(x ^ num, nums, goal, steps + 1, visited);
            }
            visited[x] = false;
        }
    }
}
```

### 💡 Approach 3: Minimum operations to convert number — [`Solution2059_MinimumOperationsToConvertNumber_Approach3.java`](./Solution2059_MinimumOperationsToConvertNumber_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-convert-number/solutions/8493761/)_

```java
import java.util.*;

import java.util.LinkedList;
import java.util.Queue;

public class Solution2059_MinimumOperationsToConvertNumber_Approach3 {
    public int minimumOperations(int[] nums, int start, int goal) {
        Queue<Integer> queue = new LinkedList<>();
        // Visited array bounded by the 0 to 1000 constraint
        boolean[] visited = new boolean[1001];
        
        queue.offer(start);
        visited[start] = true;
        
        int operations = 0;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            
            // Process all states at the current "level" of operations
            for (int i = 0; i < size; i++) {
                int x = queue.poll();
                
                // Try all numbers in nums with all 3 operations
                for (int num : nums) {
                    int[] nextStates = {x + num, x - num, x ^ num};
                    
                    for (int nx : nextStates) {
                        // If we hit the goal, return immediately
                        if (nx == goal) {
                            return operations + 1;
                        }
                        
                        // If the new state is within the valid operational range and unvisited
                        if (nx >= 0 && nx <= 1000 && !visited[nx]) {
                            visited[nx] = true;
                            queue.offer(nx);
                        }
                    }
                }
            }
            // Increment operation count after processing a full level
            operations++;
        }
        
        // If the queue empties and we haven't reached the goal
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2059_MinimumOperationsToConvertNumber_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2059_minimum_operations_to_convert_number/java/Solution2059_MinimumOperationsToConvertNumber_Approach1Test.java)
- [`Solution2059_MinimumOperationsToConvertNumber_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2059_minimum_operations_to_convert_number/java/Solution2059_MinimumOperationsToConvertNumber_Approach2Test.java)
- [`Solution2059_MinimumOperationsToConvertNumber_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2059_minimum_operations_to_convert_number/java/Solution2059_MinimumOperationsToConvertNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
