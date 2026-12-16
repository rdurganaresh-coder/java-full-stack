<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #837 — New 21 Game

### *Dynamic Programming · Math, Dynamic Programming, Sliding Window, Probability and Statistics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#837** | 🟡 Medium | Math, Dynamic Programming, Sliding Window, Probability and Statistics | [`Solution0837_New21Game_Approach1.java`](./Solution0837_New21Game_Approach1.java) · [`Solution0837_New21Game_Approach2.java`](./Solution0837_New21Game_Approach2.java) · [`Solution0837_New21Game_Approach3.java`](./Solution0837_New21Game_Approach3.java) | [Open Problem](https://leetcode.com/problems/new-21-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice plays the following game, loosely based on the card game **"21"**.

Alice starts with `0` points and draws numbers while she has less than `k` points. During each draw, she gains an integer number of points randomly from the range `[1, maxPts]`, where `maxPts` is an integer. Each draw is independent and the outcomes have equal probabilities.

Alice stops drawing numbers when she gets `k` **or more points**.

Return the probability that Alice has `n` or fewer points.

Answers within `10^-5` of the actual answer are considered accepted.

**Example 1:**
    
    
    **Input:** n = 10, k = 1, maxPts = 10
    **Output:** 1.00000
    **Explanation:** Alice gets a single card, then stops.
    

**Example 2:**
    
    
    **Input:** n = 6, k = 1, maxPts = 10
    **Output:** 0.60000
    **Explanation:** Alice gets a single card, then stops.
    In 6 out of 10 possibilities, she is at or below 6 points.
    

**Example 3:**
    
    
    **Input:** n = 21, k = 17, maxPts = 10
    **Output:** 0.73278
    

**Constraints:**

  * `0 <= k <= n <= 10^4`
  * `1 <= maxPts <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: New 21 Game | 100% Beat | Most Efficient | Java | C++ | Python | C | C# | Go | JavaScript | TyScript — [`Solution0837_New21Game_Approach1.java`](./Solution0837_New21Game_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem is about calculating the probability that Alice ends up with a score of at most N when she keeps drawing numbers between 1 and maxPts until her score reaches at least K. At first glance, this looks similar to dynamic programming on probabilities because the outcome of each draw depends on the results of previous draws. The key idea is that the probability of reaching a score i can be derived from the probabilities of reaching earlier scores within a sliding window of size maxPts.
- Instead of recalculating probabilities for each range repeatedly, we maintain a running sum of the last maxPts probabilities, which allows us to update efficiently. This way, we can build probabilities step by step and finally add up the ones that represent valid outcomes (scores between K and N).
**Approach**

<!-- Describe your approach to solving the problem. -->
- We use dynamic programming with a sliding window to efficiently calculate probabilities. Let dp[i] represent the probability of reaching exactly i points. Initially, dp[0] = 1 since Alice always starts with 0 points. For every next score i, its probability comes from all possible scores that could have led to it in one draw, i.e., dp[i] = (dp[i-1] + dp[i-2] + ... + dp[i-maxPts]) / maxPts. Directly computing this sum would be too slow, so we maintain a running total called windowSum, which keeps track of the last maxPts probabilities.

At each step:

- We compute prob = windowSum / maxPts as the probability for i.

- If i < K, Alice can still draw more, so we add this probability into windowSum.

- If i >= K, Alice stops drawing, so we add this probability to the final result.

- To maintain the window size, if i >= maxPts, we remove the oldest probability from windowSum.

By repeating this process up to N, we efficiently compute the result without recalculating large sums repeatedly.
**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(maxPts)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/new-21-game/solutions/7090539/)_

```java
import java.util.*;

public class Solution0837_New21Game_Approach1 {
    public double new21Game(int N, int K, int maxPts) {
        if (K == 0 || N >= K - 1 + maxPts) return 1.0;

        double[] dp = new double[maxPts]; 
        dp[0] = 1.0;
        double windowSum = 1.0, result = 0.0;

        for (int i = 1; i <= N; i++) {
            double prob = windowSum / maxPts;
            
            if (i < K) {
                windowSum += prob;
            } else {
                result += prob;
            }

            if (i >= maxPts) {
                windowSum -= dp[i % maxPts];
            }

            dp[i % maxPts] = prob;
        }

        return result;
    }
}
```

### 💡 Approach 2: DP with Sliding Window | Full detailed Explanation | O(n) | C++ | Py | Java — [`Solution0837_New21Game_Approach2.java`](./Solution0837_New21Game_Approach2.java)

#### 📝 Explanation

---

**🟢 Problem Restated**

1. Alice starts at `0`.
2. Each turn she draws uniformly from `[1..mx]`.
3. She must stop once her `points ≥ k`.
4. We want the probability her final score `≤ n`.

---

**⚡ Intuition**

This is like **climbing stairs with max step = mx**, but instead of counting ways, we distribute probability evenly. We maintain a sliding window to avoid recomputing sums, and collect probabilities once Alice stops (`i ≥ k`).

---

**🔑 Key DP Idea**

* Let `dp[i]` = probability of reaching exactly score `i`.
* To get `dp[i]`, Alice could have come from the last `mx` scores:

because each step is equally likely with probability `1/mx`.
This is basically the "climbing stairs" analogy but with averaging.

---

**⚙️ Sliding Window Optimization**

Naively, computing that sum would take O(mx) per step, which is too slow.
So we maintain a **sliding window sum `mxsum`**:
* `mxsum = dp[i-1] + dp[i-2] + … + dp[i-mx]`
* Then: `dp[i] = mxsum / mx`;

After computing `dp[i]`, we update `mxsum`:
* If `i < k` → Alice can still draw from `i`, so add `dp[i]` into `mxsum`.
* If `i ≥ k` → Alice stops here, so `dp[i]` doesn’t spread forward. Instead, it contributes to the final result `res`.

Finally, if `i - mx` >= 0, we must subtract `dp[i - mx]` from the window (since it falls out).

**🧐Special Cases**

* If `k == 0` → Alice never draws, probability = 1.
* If `n >= k + mx` → Alice can never exceed `n` (since even the max draw won’t push her past), so probability = 1.

---

**⌚Complexity**

- Time Complexity : O(N)
- Space Complexity : O(N) for `dp`, but can be optimized to O(mx) since only last `mx` values matter

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated😊😊**

_Explanation source: [original post](https://leetcode.com/problems/new-21-game/solutions/7090632/)_

```java
import java.util.*;

public class Solution0837_New21Game_Approach2 {
    public double new21Game(int n, int k, int maxPts) {
        if (k == 0 || n >= k + maxPts) return 1.0;

        double[] dp = new double[n + 1];
        dp[0] = 1.0;

        double windowSum = 1.0;
        double result = 0.0;

        for (int i = 1; i <= n; i++) {
            dp[i] = windowSum / maxPts;

            if (i < k) {
                windowSum += dp[i];
            } else {
                result += dp[i];
            }
            if (i - maxPts >= 0) {
                windowSum -= dp[i - maxPts];
            }
        }
        return result;
    }
}
```

### 💡 Approach 3: ✅ Simple Trick 💡🚀 | 100% Runtime Beat ⚡ | 🎲 New 21 Game | Sliding Window DP Magic ✨  — [`Solution0837_New21Game_Approach3.java`](./Solution0837_New21Game_Approach3.java)

#### 📝 Explanation

**🎯 Intuition**

This problem looks tricky at first because Alice is drawing random numbers and we want the probability of ending up with at most `N` points. But let’s break it down:

- Think of `dp[i]` as the probability that Alice ends up with exactly `i` points.
- We start with `dp[0] = 1` since Alice always starts at 0.

Now, how can Alice reach a score of `i`?
👉 She must have been somewhere between `i - maxPts` and `i - 1` before the last draw, and then drawn the right number to land exactly on `i`.

Formally:  dp[i] = (dp[i-1] + dp[i-2] + ... + dp[i-maxPts]) / maxPts
(because each number in [1..maxPts] is equally likely).

The issue is that summing up `maxPts` terms every time would be **O(N * maxPts)** → too slow for N = 10^4.

**⚡ Trick: Sliding Window**

Notice that when we move from `i` to `i+1`, the sum `(dp[i-1] + ... + dp[i-maxPts])` can be updated by:
- Adding the new dp that just entered the window.
- Removing the old dp that just left the window.

So instead of recomputing, we keep a running sum called `windowSum`.
- `dp[i] = windowSum / maxPts`.
- If Alice can still draw (`i < K`), add `dp[i]` into `windowSum` because future states can come from here.
- If Alice must stop (`i ≥ K`), we add `dp[i]` to the final probability.
- If the window gets too big (`i ≥ maxPts`), subtract the one that fell out.

This sliding window trick makes the solution **linear** instead of quadratic.

---

**🧩 Approach**

1. **Base cases**:
   - If `K == 0`: Alice never draws → probability is 1.
   - If `N >= K - 1 + maxPts`: even the maximum overshoot is still ≤ N → probability is 1.

2. **DP array + sliding window**:
   - Initialize `dp[0] = 1`.
   - Keep a `windowSum` = 1 (since dp[0] is inside the initial window).
   - For each score `i` from 1 to N:
     - `dp[i] = windowSum / maxPts`.
     - If `i < K`, add `dp[i]` into `windowSum`.
     - Else (i ≥ K), add `dp[i]` to final answer (Alice stops here).
     - If `i >= maxPts`, subtract `dp[i - maxPts]` from `windowSum`.

3. **Return probability** = sum of all stopping states `dp[K..N]`.

---

**⏱️ Complexity**

- **Time Complexity**: **O(N)**
  We compute dp[1..N] once, each in O(1) using the sliding window.
- **Space Complexity**: **O(N)**
  We keep an array of size `N+1` to store probabilities.
  (This can be optimized to O(1) by noticing we only need the sliding window, not the full dp array).

---

👉 In short:
We transformed a brute force probability calculation into a **clean DP with a sliding window**, making it efficient enough for large inputs.

**Code (100% Runtime Beats)**

----

**⚡ Bonus Method (Sliding Window DP)**

Instead of recalculating sums every time, keep a rolling `windowSum`.
- `dp[i] = windowSum / maxPts`.
- Slide the window as `i` grows.
👉 Same result, but only **O(N)** time.

**Code(This is brute-force and uses O(n))**

_Explanation source: [original post](https://leetcode.com/problems/new-21-game/solutions/7090554/)_

```java
import java.util.*;

public class Solution0837_New21Game_Approach3 {
    public double new21Game(int N, int K, int maxPts) {
        if (K == 0 || N >= K - 1 + maxPts) return 1.0;
        double[] dp = new double[N + 1];
        dp[0] = 1.0;
        double probability = 0.0, windowSum = 1.0;
        for (int i = 1; i <= N; i++) {
            dp[i] = windowSum / maxPts;
            if (i < K) windowSum += dp[i];
            else probability += dp[i];
            if (i >= maxPts) windowSum -= dp[i - maxPts];
        }
        return probability;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0837_New21Game_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0837_new_21_game/java/Solution0837_New21Game_Approach1Test.java)
- [`Solution0837_New21Game_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0837_new_21_game/java/Solution0837_New21Game_Approach2Test.java)
- [`Solution0837_New21Game_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0837_new_21_game/java/Solution0837_New21Game_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
