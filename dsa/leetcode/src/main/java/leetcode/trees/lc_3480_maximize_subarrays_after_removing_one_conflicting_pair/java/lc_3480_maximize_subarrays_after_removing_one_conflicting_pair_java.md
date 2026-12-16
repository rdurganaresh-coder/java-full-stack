<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3480 — Maximize Subarrays After Removing One Conflicting Pair

### *Trees & Tries · Array, Segment Tree, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3480** | 🔴 Hard | Array, Segment Tree, Enumeration, Prefix Sum | [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach1.java`](./Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach1.java) · [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2.java`](./Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2.java) · [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3.java`](./Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-subarrays-after-removing-one-conflicting-pair/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` which represents an array `nums` containing the numbers from 1 to `n` in order. Additionally, you are given a 2D array `conflictingPairs`, where `conflictingPairs[i] = [a, b]` indicates that `a` and `b` form a conflicting pair.

Remove **exactly** one element from `conflictingPairs`. Afterward, count the number of non-empty subarrays of `nums` which do not contain both `a` and `b` for any remaining conflicting pair `[a, b]`.

Return the **maximum** number of subarrays possible after removing **exactly** one conflicting pair.

**Example 1:**

**Input:** n = 4, conflictingPairs = [[2,3],[1,4]]

**Output:** 9

**Explanation:**

  * Remove `[2, 3]` from `conflictingPairs`. Now, `conflictingPairs = [[1, 4]]`.
  * There are 9 subarrays in `nums` where `[1, 4]` do not appear together. They are `[1]`, `[2]`, `[3]`, `[4]`, `[1, 2]`, `[2, 3]`, `[3, 4]`, `[1, 2, 3]` and `[2, 3, 4]`.
  * The maximum number of subarrays we can achieve after removing one element from `conflictingPairs` is 9.



**Example 2:**

**Input:** n = 5, conflictingPairs = [[1,2],[2,5],[3,5]]

**Output:** 12

**Explanation:**

  * Remove `[1, 2]` from `conflictingPairs`. Now, `conflictingPairs = [[2, 5], [3, 5]]`.
  * There are 12 subarrays in `nums` where `[2, 5]` and `[3, 5]` do not appear together.
  * The maximum number of subarrays we can achieve after removing one element from `conflictingPairs` is 12.



**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= conflictingPairs.length <= 2 * n`
  * `conflictingPairs[i].length == 2`
  * `1 <= conflictingPairs[i][j] <= n`
  * `conflictingPairs[i][0] != conflictingPairs[i][1]`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach1.java`](./Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach1.java)

```java
import java.util.*;

public class Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach1 {

    public long maxSubarrays(int n, int[][] conflictingPairs) {
        int[] bMin1 = new int[n + 1];
        int[] bMin2 = new int[n + 1];
        Arrays.fill(bMin1, Integer.MAX_VALUE);
        Arrays.fill(bMin2, Integer.MAX_VALUE);
        for (int[] pair : conflictingPairs) {
            int a = Math.min(pair[0], pair[1]);
            int b = Math.max(pair[0], pair[1]);
            if (bMin1[a] > b) {
                bMin2[a] = bMin1[a];
                bMin1[a] = b;
            } else if (bMin2[a] > b) {
                bMin2[a] = b;
            }
        }
        long res = 0;
        int ib1 = n;
        int b2 = Integer.MAX_VALUE;
        long[] delCount = new long[n + 1];
        for (int i = n; i >= 1; i--) {
            if (bMin1[ib1] > bMin1[i]) {
                b2 = Math.min(b2, bMin1[ib1]);
                ib1 = i;
            } else {
                b2 = Math.min(b2, bMin1[i]);
            }
            res += Math.min(bMin1[ib1], n + 1) - i;
            delCount[ib1] +=
                Math.min(Math.min(b2, bMin2[ib1]), n + 1) -
                Math.min(bMin1[ib1], n + 1);
        }
        long max = 0;
        for (long val : delCount) {
            max = Math.max(max, val);
        }
        return res + max;
    }
}
```

### 💡 Approach 2: Maximize Subarrays: A Single-Pass O(N) Solution [Python/C++/Java] — [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2.java`](./Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2.java)

#### 📝 Explanation

**Maximize Subarrays: A Single-Pass O(N) Solution [Python/C++/Java]**

*Solving this problem by checking every possibility would be far too slow. The trick is to find an efficient way to count the valid subarrays. The most elegant solution involves a single sweep through the array, from `1` to `n`. In this one pass, we can cleverly calculate both the baseline number of valid subarrays (with all conflicts present) and, simultaneously, the maximum *additional* subarrays we could gain by removing just one conflict. This avoids any need for repeated calculations. Let's see how it works!*

---

**If you are a beginner don't forget to check the [Beginner Explanation](https://leetcode.com/problems/maximize-subarrays-after-removing-one-conflicting-pair/solutions/7005546/beginner-friendly-explanation-an-intuitive-single-pass-solution-python-c-java/?envType=daily-question&envId=2025-07-26)**

---
**Intuition**

At its heart, this problem is about counting. Let's first simplify the goal: how do we even count "valid" subarrays for a fixed set of conflicts?

- A subarray is defined by its start and end. Instead of checking all $O(N^2)$ pairs, let's iterate through each possible **endpoint** `r` from `1` to `n` and, for each one, figure out how many valid **start points** exist.

- A subarray ending at `r` is `invalid` if it contains a conflicting pair `(u, v)` (where `u < v`). This happens if the subarray starts at or before `u` (`start <= u`) and ends at or after `v` (`end >= v`).

- For our subarray ending at `r`, this means any pair `(u,v)` where `v <= r` imposes a restriction. It forbids us from starting our subarray at any position `i <= u`.

- This leads to the core concept: the **Forbidden Start**. For any endpoint `r`, there is a single "most forbidden" start position, which is the largest `u` from any conflict `(u, v)` seen so far (where `v <= r`). Let's call this value `F(r)`.
- Any valid subarray ending at `r` *must* start after `F(r)`. The number of valid subarrays ending at `r` is therefore `r - F(r)`.

The total base score (with all conflicts) is simply the sum of `r - F(r)` for all `r` from `1` to `n`.

**The Leap to a Single Pass**

Now, how do we handle removing one pair? Instead of actually removing each pair and re-calculating, we can ask a different question during our single pass:

> "At my current endpoint `r`, what is my `F(r)`? And what *would it be* if the conflict causing `F(r)` was gone?"

To answer this, we must track not just the single most restrictive `u` (`top1`), but also the **second-most restrictive `u` (`top2`)** seen so far.

This is the central intuition:
1.  The `top1` value at step `r` is our `F(r)`. We use it to calculate the **base score** contribution: `r - top1`.
2.  The `top2` value is our backup. The difference, `top1 - top2`, represents the **instantaneous gain** at this specific step `r` if the `top1` conflict were removed. The number of valid starts would increase from `r - top1` to `r - top2`, a gain of exactly `top1 - top2`.

By iterating from `r = 1` to `n` and keeping track of `top1` and `top2`, we can add up the base contributions to get our final base score, and simultaneously add up the instantaneous gains for each potential conflict to find which one gives the best total bonus.

---

**Approach**

Our single-pass game plan is as follows:

1.  **Organize Conflicts:** First, group all conflicting `u` values by their endpoint `v`. An array of lists, `right`, is perfect, where `right[v]` stores all `u`'s for conflicts `(u, v)`.

2.  **Initialize:** We'll create three variables to manage our single sweep:
    * `ans`: An accumulator for the **base score**, starting at 0.
    * `left`: A two-element list `[top1, top2]`, initialized to `[0, 0]`. This tracks the two most restrictive `u` values seen so far. `left[0]` will serve as our running "Forbidden Start".
    * `bonus`: An array of size `n+1`, initialized to zeros. `bonus[u]` will accumulate the total score gain if the critical conflict involving `u` is the one we choose to remove.

3.  **Single Sweep:** We iterate with a variable `r` from `1` to `n`. In each iteration, we perform these three actions:
    * **Update State:** Check `right[r]` for any new conflicts ending at `r`. Use these to update the `left = [top1, top2]` tracker, ensuring it always holds the two largest `u` values encountered up to this point.
    * **Calculate Base Contribution:** The current `top1` (`left[0]`) is the most restrictive forbidden start. The number of valid subarrays ending at `r` is `r - left[0]`. We add this to our `ans`.
    * **Calculate Bonus Contribution:** The difference `left[0] - left[1]` is the gain we'd get for this specific step `r` if the `top1` conflict were removed. We add this gain to `bonus[left[0]]`, effectively crediting the conflict `u = left[0]` for this potential score increase.

4.  **Final Result:** After the loop, `ans` holds the total base score. The maximum value in the `bonus` array is the largest possible gain we can get. The final answer is **`ans + max(bonus)`**.

---

**Walkthrough with an Example**

Let's use `n = 5` and `conflictingPairs = [[1, 3], [2, 4], [1, 4]]`.

**1. Pre-computation (Building the `right` array)**

We start with an empty `right` array of lists, size `n+1`.
`right = [[], [], [], [], [], []]`

We process each pair `[a, b]` from the input:
1.  **Pair `[1, 3]`:** The larger number is `3`, the smaller is `1`. We add `1` to the list at index `3`.
    `right` is now `[[], [], [], [1], [], []]`
2.  **Pair `[2, 4]`:** The larger number is `4`, the smaller is `2`. We add `2` to the list at index `4`.
    `right` is now `[[], [], [], [1], [2], []]`
3.  **Pair `[1, 4]`:** The larger number is `4`, the smaller is `1`. We add `1` to the list at index `4`.
    `right` is now `[[], [], [], [1], [2, 1], []]`

Our final `right` array is: `right[3] = [1]` and `right[4] = [1, 2]`.

**2. Single Sweep:**
We initialize `ans = 0`, `left = [0, 0]`, and `bonus = [0, 0, 0, 0, 0, 0]`.
Let's trace the loop from `r = 1` to `5`.

| r | New `l`'s @ `r` | `left` (before) | `left` (after) | `ans += r - left[0]` | `bonus` Update |
|---|---|---|---|---|---|
| 1 | `[]` | `[0, 0]` | `[0, 0]` | `ans += 1 - 0 = 1` | `bonus[0] += 0-0` |
| 2 | `[]` | `[0, 0]` | `[0, 0]` | `ans += 2 - 0 = 2` | `bonus[0] += 0-0` |
| 3 | `[1]` | `[0, 0]` | `[1, 0]` | `ans += 3 - 1 = 2` | `bonus[1] += 1-0 = 1` |
| 4 | `[1, 2]` | `[1, 0]` | `[2, 1]` | `ans += 4 - 2 = 2` | `bonus[2] += 2-1 = 1` |
| 5 | `[]` | `[2, 1]` | `[2, 1]` | `ans += 5 - 2 = 3` | `bonus[2] += 2-1 = 1` |

**Explanation of a few steps:**
* **r = 3:** We find a new conflict `(1, 3)`. The `l` is `1`. Our `left` tracker was `[0, 0]`. Since `1 > 0`, `left` becomes `[1, 0]`. The `forbidden_start` is now `1`. The potential gain at this step is `1 - 0 = 1`, which we add to `bonus[1]`.
* **r = 4:** We find two new conflicts, `(1, 4)` and `(2, 4)`. Our `left` is `[1, 0]`. Processing `l=1` doesn't change it. Processing `l=2` makes `left` become `[2, 1]`. The `forbidden_start` is `2`. The potential gain is `2 - 1 = 1`, which we add to `bonus[2]`.
* **r = 5:** No new conflicts. The state `left=[2,1]` carries over. `forbidden_start` is still `2`. The potential gain is still `2-1=1`, which we again add to `bonus[2]`.

**3. Final Result:**
* The final base score is `ans = 1 + 2 + 2 + 2 + 3 = 10`.
* The final `bonus` array is `[0, 1, 2, 0, 0, 0]`.
* The maximum possible gain is `max(bonus) = 2`.
* The final answer is `ans + max(bonus) = 10 + 2 = 12`.

---

<details id="beginner-explanation"> <summary>
Beginner Friendly Explanation
</summary>

**Part 1: The Core Idea - The "Forbidden Start"**

First, let's solve a simpler problem: **How do we count all valid subarrays if we don't remove any conflicts?**

The most efficient way is to iterate from `r = 1` to `n`, where `r` is the **endpoint** of a subarray. At each `r`, we'll count how many valid subarrays end at that exact position. The grand total will be the sum of these counts.

A conflict like `(1, 3)` creates a rule: "Any subarray that ends at position 3 or later is forbidden from starting at position 1 or earlier."

As we iterate, we collect these rules. The **"Forbidden Start"** for any endpoint `r` is the *strictest* rule we've encountered so far. It's the largest `u` from any active conflict `(u, v)` where `v <= r`.

The number of valid subarrays ending at `r` is found with a simple formula:
**Count at step `r` = `r` - `Forbidden Start`**

**Tracing the Base Count Calculation**

Let's trace this with `n = 5`, `conflicts = [[1, 3], [2, 4], [1, 4]]`. Our goal is to find the base score.

* **`r = 1`:**
    * Active Conflicts: None.
    * Forbidden Start: **0**.
    * Count for this step: `1 - 0 = 1`. (`[1]`)
    * **Total Score so far: 1**

* **`r = 2`:**
    * Active Conflicts: None.
    * Forbidden Start: **0**.
    * Count for this step: `2 - 0 = 2`. (`[2]`, `[1, 2]`)
    * **Total Score so far: 1 + 2 = 3**

* **`r = 3`:**
    * Active Conflicts: `(1, 3)`. The rule is "don't start at or before 1".
    * Forbidden Start: **1**.
    * Count for this step: `3 - 1 = 2`. (`[2, 3]`, `[3]`)
    * **Total Score so far: 3 + 2 = 5**

* **`r = 4`:**
    * Active Conflicts: `(1, 3)`, `(1, 4)`, `(2, 4)`. The rules are "don't start <= 1" and "don't start <= 2".
    * Forbidden Start: The strictest rule is the largest `u`, so it's **2**.
    * Count for this step: `4 - 2 = 2`. (`[3, 4]`, `[4]`)
    * **Total Score so far: 5 + 2 = 7**

* **`r = 5`:**
    * Active Conflicts: Same as `r=4`.
    * Forbidden Start: The strictest rule is still from `(2, 4)`, so it remains **2**.
    * Count for this step: `5 - 2 = 3`. (`[3,4,5]`, `[4,5]`, `[5]`)
    * **Total Score so far: 7 + 3 = 10**

After the pass, the total base score is **10**. This is what the `ans` variable in the code calculates.

---

**Part 2: The Leap - Finding the Best "Bonus"**

Now for the main trick. We can find the best possible bonus at the same time. At each step, we ask:

> "If the rule that gave me my current 'Forbidden Start' was removed, what would my *new* 'Forbidden Start' be?"

To answer this, we must track the **top two** strictest rules.
* **`top1`**: The "Forbidden Start" we just used. It's the largest `u` from all active conflicts.
* **`top2`**: The **second-largest `u`**. This is our backup—the rule that would take over if the `top1` conflict was gone.

The **gain** we get at any single step `r` is the difference in the number of subarrays:
* Original count: `r - top1`
* Bonus count: `r - top2`
* **Gain at step `r`**: `(r - top2) - (r - top1)` = **`top1 - top2`**

The `bonus` array acts as a scoreboard. When we calculate a gain, we add it to the tally for the conflict that caused it.

**Tracing the Full Logic (Base + Bonus)**

Let's trace again, this time tracking `top1`, `top2`, and the `bonus` array.

* **`r = 3`:**
    * Active Conflicts: `(1, 3)`.
    * `top1 = 1`, `top2 = 0`.
    * Base Count: `ans += 3 - 1 = 2`. (`ans` is now 5).
    * Gain: `top1 - top2 = 1 - 0 = 1`.
    * Update Scoreboard: This gain is for removing the conflict starting at `u=1`. So, `bonus[1] += 1`.

* **`r = 4`:**
    * Active Conflicts give `u` values of `{1, 1, 2}`.
    * `top1 = 2`, `top2 = 1`.
    * Base Count: `ans += 4 - 2 = 2`. (`ans` is now 7).
    * Gain: `top1 - top2 = 2 - 1 = 1`.
    * Update Scoreboard: This gain is for removing the conflict starting at `u=2`. So, `bonus[2] += 1`.

* **`r = 5`:**
    * Active Conflicts are the same.
    * `top1 = 2`, `top2 = 1`.
    * Base Count: `ans += 5 - 2 = 3`. (`ans` is now 10).
    * Gain: `top1 - top2 = 2 - 1 = 1`.
    * Update Scoreboard: This gain is also for the conflict starting at `u=2`. So, `bonus[2] += 1`.

**Final Result**

* The final **Base Score (`ans`)** is **10**.
* The final **Bonus Scoreboard (`bonus`)** shows `bonus[1]=1` and `bonus[2]=2`.
* The **Maximum Bonus** we can get is `max(bonus) = 2`.
* The final answer is **`Base Score + Max Bonus`** = `10 + 2 = 12`.

</details>

---

**Complexity**

* **Time complexity:** $$O(N + P)$$
    * Where $N$ is the input integer and $P$ is the number of conflicting pairs.
    * Building the `right` array takes $O(P)$.
    * The main loop runs $N$ times. The inner loop that processes new conflicts at `r` runs a total of $P$ times across all outer loop iterations.
    * This gives a very efficient linear time complexity.

* **Space complexity:** $$O(N + P)$$
    * The `right` array requires $O(P)$ space to store the pairs and $O(N)$ for the list itself. The `bonus` array requires $O(N)$ space.

---
**1. Pre-computation**

- `right = [[] for _ in range(n + 1)]`
    - This line initializes a list of lists named `right`. The size is `n + 1` to comfortably handle the 1-based indexing of the problem's numbers. The purpose of this structure is to group conflicts by their endpoint; `right[v]` will store a list of all starting points `u` that form a pair `(u, v)`.

- `for a, b in conflictingPairs:`
    - This loop iterates through each `[a, b]` pair in the input `conflictingPairs`.

- `right[max(a, b)].append(min(a, b))`
    - For each pair, it identifies the larger number as the endpoint `v` and the smaller number as the start point `u`.
    - It then appends the start point `u` to the list at the corresponding endpoint's index, `right[v]`.

---
**2. Initialization**

- `ans = 0`
    - Initializes a variable `ans` to `0`. This variable will accumulate the total count of valid subarrays with all conflicts present (the base score).

- `left = [0, 0]`
    - Initializes a list `left` with two zeros. This list acts as a state tracker throughout the loop.
        - `left[0]` will always store the largest forbidden start (`top1`) seen so far.
        - `left[1]` will store the second-largest forbidden start (`top2`) seen so far.

- `bonus = [0] * (n + 1)`
    - Initializes a list `bonus` of size `n + 1` with all zeros. This array will act as a scoreboard. `bonus[u]` will accumulate the total potential gain in subarrays if the critical conflict starting at `u` were to be removed.

---
**3. The Single Pass**

- `for r in range(1, n + 1):`
    - This is the main loop that iterates through each possible subarray endpoint `r`, from `1` up to `n`.

- `for l in right[r]:`
    - Inside the main loop, this inner loop checks for any new conflicts that end at the current position `r`. It iterates through the list of starting points `l` that were pre-computed into `right[r]`.

- `if l > left[0]: ... elif l > left[1]: ...`
    - This block updates the `left` tracker with the new conflict start `l`.
    - If `l` is greater than the current `top1` (`left[0]`), `l` becomes the new `top1`, and the old `top1` is demoted to `top2`.
    - Otherwise, if `l` is greater than the current `top2` (`left[1]`), it becomes the new `top2`.

- `ans += r - left[0]`
    - This line calculates the number of valid subarrays ending at the current endpoint `r` and adds it to the base score `ans`. The number of valid starts is `r` minus the current forbidden start, which is `left[0]`.

- `if left[0] > 0: ... bonus[left[0]] += left[0] - left[1]`
    - This line calculates the potential gain for the current step `r`.
    - The gain is the difference between the top two forbidden starts (`left[0] - left[1]`).
    - This gain is added to the `bonus` scoreboard at the index corresponding to the start of the conflict that is currently most restrictive (`left[0]`). The `if left[0] > 0` check ensures this only happens when there is an active conflict.

---
**4. Final Result**

- `return ans + max(bonus)`
    - After the loop completes, `ans` holds the total base score.
    - `max(bonus)` finds the highest total gain from removing any single critical conflict.
    - The function returns the sum of the base score and the best possible gain, which is the maximum number of subarrays possible.

</details>

---
I hope this explanation made the solution clear! If it did, please consider upvoting this post to help other developers find it. Thank you and happy coding! 🚀

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarrays-after-removing-one-conflicting-pair/solutions/7005474/)_

```java
import java.util.*;

import java.util.ArrayList;
import java.util.List;

public class Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2 {
    public long maxSubarrays(int n, int[][] conflictingPairs) {
        List<Integer>[] right = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            right[i] = new ArrayList<>();
        }
        for (int[] pair : conflictingPairs) {
            right[Math.max(pair[0], pair[1])].add(Math.min(pair[0], pair[1]));
        }

        long ans = 0;
        long[] left = {0, 0}; // left[0] is top1, left[1] is top2
        long[] bonus = new long[n + 1];

        for (int r = 1; r <= n; r++) {
            for (int l_val : right[r]) {
                // Manually update top two values
                if (l_val > left[0]) {
                    left[1] = left[0];
                    left[0] = l_val;
                } else if (l_val > left[1]) {
                    left[1] = l_val;
                }
            }

            ans += r - left[0];
            
            if (left[0] > 0) {
                bonus[(int)left[0]] += left[0] - left[1];
            }
        }
        
        long maxBonus = 0;
        for (long b : bonus) {
            maxBonus = Math.max(maxBonus, b);
        }

        return ans + maxBonus;
    }
}
```

### 💡 Approach 3: Visual Solution || NOT COMPLICATED || GREEDY || Beginner-Friendly — [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3.java`](./Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3.java)

#### 📝 Explanation

For every conflict pair, let:
- $$\text{totalOccupied}$$ denote the number of subarrays it restricts,
- $$\text{gain}$$ represent the number of subarrays that could be recovered by removing that specific conflict pair.
- $$\text{maxGain}$$ be the highest $$\text{gain}$$ among all conflict pairs.

The final result is obtained by computing the total number of subarrays, subtracting the cumulative $$\text{totalOccupied}$$ from all conflict pairs, and then adding $$\text{maxGain}$$:

$$
\begin{aligned}
\text{finalResult} = \text{totalSubarrays} - \text{totalOccupied} + \text{maxGain}
\end{aligned}
$$

---

While implementation details may vary to optimize for time or space complexity, the core logic is consistent and can be represented graphically as shown here:

> $n = 10$, $conflict~pairs = [~[2,~4],~[3,~9]~]$

Each entry $(x, y)$ in the table represents a possible subarray starting at $x$ and ending at $y$.

Only cases where $y > x$ are valid, so one half of the table is grayed out.

---

For any conflict pair $(a, b)$, all subarrays with $x ≤ a$ and $y ≥ b$ will include it, and are thus considered occupied.

When removing a single conflict pair, only the entries that are occupied exclusively by that one pair will be released, and those contribute to the $gain$.

---
The $gain$ region is shown in yellow for removing $[2, 4]$, and in green for removing $[3, 9]$.

The red region cannot be utilized by removing just one conflict pair.

---

The $gain$ region is always bounded by the top two largest starting points among all conflict pairs, indicated by the green and blue arrows in the following graph.

Only the conflict pair with the highest starting point (green arrow) contributes to the $gain$; removing others like $(a_2, b_2)$ does not increase subarrays.

Essentially, find the white region, add the largest orange region, and that is the answer.

---

---

$\text{Time complexity:}~O(m\log m+m)$
$\text{Space complexity:}~O(1)$

---

> Credits to: @chiuhans111 for the images

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarrays-after-removing-one-conflicting-pair/solutions/7005605/)_

```java
import java.util.*;

public class Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3 {
    public long maxSubarrays(int n, int[][] conflictingPairs) {
        for (int[] pair : conflictingPairs) {
            if (pair[1] < pair[0]) {
                int temp = pair[0];
                pair[0] = pair[1];
                pair[1] = temp;
            }
        }

        Arrays.sort(conflictingPairs, Comparator.comparingInt(a -> a[1]));

        int m = conflictingPairs.length;
        int max1 = 0;
        int max2 = 0;
        long gain = 0;
        long maxGain = 0;
        long totalOccupied = 0;

        for (int i = 0; i < m; i++) {
            int start = conflictingPairs[i][0];
            int base = n + 1 - conflictingPairs[i][1];
            if (i < m - 1) {
                base = conflictingPairs[i + 1][1] - conflictingPairs[i][1];
            }

            if (start > max1) {
                max2 = max1;
                max1 = start;
                gain = 0;
            } else if (start > max2) {
                max2 = start;
            }

            gain += (long)(max1 - max2) * base;
            totalOccupied += (long)max1 * base;

            if (gain > maxGain) {
                maxGain = gain;
            }
        }

        long total = (long) n * (n + 1) / 2;
        return total - totalOccupied + maxGain;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3480_maximize_subarrays_after_removing_one_conflicting_pair/java/Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach1Test.java)
- [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3480_maximize_subarrays_after_removing_one_conflicting_pair/java/Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach2Test.java)
- [`Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3480_maximize_subarrays_after_removing_one_conflicting_pair/java/Solution3480_MaximizeSubarraysAfterRemovingOneConflictingPair_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
