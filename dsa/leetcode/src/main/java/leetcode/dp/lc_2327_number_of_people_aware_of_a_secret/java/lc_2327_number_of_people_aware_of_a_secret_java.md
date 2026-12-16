<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2327 — Number of People Aware of a Secret

### *Dynamic Programming · Dynamic Programming, Queue, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2327** | 🟡 Medium | Dynamic Programming, Queue, Simulation | [`Solution2327_NumberOfPeopleAwareOfASecret_Approach1.java`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach1.java) · [`Solution2327_NumberOfPeopleAwareOfASecret_Approach2.java`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach2.java) · [`Solution2327_NumberOfPeopleAwareOfASecret_Approach3.java`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-people-aware-of-a-secret/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On day `1`, one person discovers a secret.

You are given an integer `delay`, which means that each person will **share** the secret with a new person **every day** , starting from `delay` days after discovering the secret. You are also given an integer `forget`, which means that each person will **forget** the secret `forget` days after discovering it. A person **cannot** share the secret on the same day they forgot it, or on any day afterwards.

Given an integer `n`, return _the number of people who know the secret at the end of day_`n`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 6, delay = 2, forget = 4
    **Output:** 5
    **Explanation:**
    Day 1: Suppose the first person is named A. (1 person)
    Day 2: A is the only person who knows the secret. (1 person)
    Day 3: A shares the secret with a new person, B. (2 people)
    Day 4: A shares the secret with a new person, C. (3 people)
    Day 5: A forgets the secret, and B shares the secret with a new person, D. (3 people)
    Day 6: B shares the secret with E, and C shares the secret with F. (5 people)
    

**Example 2:**
    
    
    **Input:** n = 4, delay = 1, forget = 3
    **Output:** 6
    **Explanation:**
    Day 1: The first person is named A. (1 person)
    Day 2: A shares the secret with B. (2 people)
    Day 3: A and B share the secret with 2 new people, C and D. (4 people)
    Day 4: A forgets the secret. B, C, and D share the secret with 3 new people. (6 people)
    

**Constraints:**

  * `2 <= n <= 1000`
  * `1 <= delay < forget <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2327_NumberOfPeopleAwareOfASecret_Approach1.java`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach1.java)

```java
import java.util.*;

public class Solution2327_NumberOfPeopleAwareOfASecret_Approach1 {

    private static final int MOD = 1000000007;

    public int peopleAwareOfSecret(int n, int delay, int forget) {
        Deque<int[]> know = new LinkedList<>();
        Deque<int[]> share = new LinkedList<>();
        know.add(new int[] { 1, 1 });
        int knowCnt = 1;
        int shareCnt = 0;

        for (int i = 2; i <= n; i++) {
            if (!know.isEmpty() && know.peekFirst()[0] == i - delay) {
                int[] first = know.pollFirst();
                knowCnt = (knowCnt - first[1] + MOD) % MOD;
                shareCnt = (shareCnt + first[1]) % MOD;
                share.add(first);
            }
            if (!share.isEmpty() && share.peekFirst()[0] == i - forget) {
                int[] first = share.pollFirst();
                shareCnt = (shareCnt - first[1] + MOD) % MOD;
            }
            if (!share.isEmpty()) {
                knowCnt = (knowCnt + shareCnt) % MOD;
                know.add(new int[] { i, shareCnt });
            }
        }
        return (knowCnt + shareCnt) % MOD;
    }
}
```

### 💡 Approach 2: Beats 100% 🚀 | 0ms ⚡ | Stepwise Explanation → Sliding Window + DP 📊 — [`Solution2327_NumberOfPeopleAwareOfASecret_Approach2.java`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach2.java)

#### 📝 Explanation

**Note**

In this write-up, we optimize our approach **step by step**. Each step builds on the previous one and simplifies or speeds up the solution. Visualizations (flowcharts, heatmaps, and plots) are integrated into each step to clarify the process.

---

**Contents**

* [Intuition](#intuition)
* [Approach](#approach)
* [Complexity Analysis](#complexity-analysis)
* [Code](#code)

---

**Intuition**

Think of this problem like a **population process**:

* Each person has an *age* (how many days they’ve known the secret).
* Every day:

  * Each person ages by one.
  * If their age ≥ `delay`, they can share the secret with exactly one new person.
  * If their age = `forget`, they forget the secret and are removed.

So, at the end of day `n`, our task is to count how many are still “alive” (still know the secret).

This framing sets us up for progressively better solutions.

---

**Approach**

**Step 0 : Naive per-person simulation**

We could literally store each person as an object with an `age` and update everyone day by day. This works for small cases, but it becomes infeasible as the population grows.

**Visualization:** Flowchart of the naive process

**Explanation:**

* Start with one person (age=0).
* Each day, increment all ages.
* If age ≥ `delay`, spawn a new person.
* If age = `forget`, remove the person.
* At the end of day `n`, count survivors.

**Problem:** Too slow, each day you must loop over everyone. Population can explode → exponential time.

---

**Step 1 : Buckets (cohort simulation)**

Instead of tracking every person individually, we can group them by their **age** into buckets:

* `b[a]` = number of people with age `a`.
* Each day:

  * Compute `new = sum(b[delay..forget-1])`.
  * Shift everyone one day older (age++), drop those at age = `forget-1`.
  * Set `b[0] = new`.

**Visualizations:**

1. Flowchart highlighting the change (bucket replacement)

2. Heatmap showing how cohorts move across ages

**Explanation:**

* The flowchart shows we replaced the per-person scan with bucket counts.
* The heatmap makes cohort movement visible: diagonals show groups ageing, disappearing at `forget`.

**Complexity:** O(n \* forget) time (because of the sum each day), O(forget) space.

---

**Step 2 : Sliding-window buckets <a name="step-2"></a>**

We can avoid the inner summation with a **running total of sharers**:

* Keep `sharers = sum(b[delay..forget-1])`.
* Each day:

  * `new = sharers`.
  * Remove `dropped = b[forget-1]`.
  * Rotate ages, set `b[0] = new`.
  * Update sharers in O(1).

**Visualizations:**

1. Flowchart highlighting the O(1) update

2. Bucket snapshot (Day 6 example)

**Explanation:**

* The flowchart shows the new O(1) update logic.
* The snapshot shows the bucket state on a given day, with the sharer window shaded and values of `new` and `dropped` annotated.

**Complexity:** O(n) time, O(forget) space.

---

**Step 3 : DP formulation <a name="step-3"></a>**

We can express the problem as a clean recurrence:

* Let `dp[i]` = number of people who learn the secret on day `i`.
* Base: `dp[1] = 1`.
* Recurrence:

* Maintain a sliding window sum to compute `dp[i]` in O(1).
* Answer = sum of last `forget` dp values.

**Visualization:** dp vs alive plot

**Explanation:**

* The diagram shows how `dp[i]` depends on a window of past dp values.
* The plot compares new learners (`dp`) against total alive (`alive`) to make the recurrence tangible.

**Complexity:** O(n) time, O(n) space (or O(forget) if rolling array).

---

**Complexity Analysis**

| Step   | Idea                   | Time Complexity               | Space Complexity  | Notes                                |
| ------ | ---------------------- | ----------------------------- | ----------------- | ------------------------------------ |
| Step 0 | Naive per-person       | Exponential (per-person loop) | O(total people)   | Impractical beyond tiny n            |
| Step 1 | Buckets                | O(n \* forget)                | O(forget)         | Replaces individuals with cohorts    |
| Step 2 | Sliding-window buckets | O(n)                          | O(forget)         | Best balance of clarity & efficiency |
| Step 3 | DP recurrence          | O(n)                          | O(n) or O(forget) | Clean math view, same efficiency     |

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-people-aware-of-a-secret/solutions/7170805/)_

```java
import java.util.*;

public class Solution2327_NumberOfPeopleAwareOfASecret_Approach2 {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        final int MOD = 1_000_000_007;
        if (n == 1) return 1;
        long[] dp = new long[n + 1];
        dp[1] = 1;
        long window = 0;
        for (int i = 2; i <= n; i++) {
            int enter = i - delay;
            int exit  = i - forget;
            if (enter >= 1) window = (window + dp[enter]) % MOD;
            if (exit  >= 1) window = (window - dp[exit] + MOD) % MOD;
            dp[i] = window;
        }
        long ans = 0;
        int start = Math.max(1, n - forget + 1);
        for (int i = start; i <= n; i++) ans = (ans + dp[i]) % MOD;
        return (int)ans;
    }
}
```

### 💡 Approach 3: Properly Explained Intuitive Approach✅✅ || DP || C++ || Java || Python — [`Solution2327_NumberOfPeopleAwareOfASecret_Approach3.java`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks for the number of people who know a secret on a specific day, considering a delay before they can share and a fixed time after which they forget. This structure suggests a day-by-day simulation, which is a classic dynamic programming problem.

My first thought is to track the state for each day. The key metric to calculate for any given day `i` is the number of **new people who learn the secret**. Let's say we store this value in `dp[i]`. The number of people learning the secret on day `i` must be equal to the number of people who are actively **sharing** it on that day.

The core of the problem then becomes calculating the number of active sharers on day `i`. A person who learns the secret on day `d` can start sharing on day `d + delay` and will forget (and stop sharing) on day `d + forget`.

Therefore, the count of active sharers on day `i` can be calculated from the count on day `i-1`. We add the people who just became eligible to share (i.e., learned the secret `delay` days ago) and subtract the people who just forgot the secret (i.e., learned it `forget` days ago). This gives us a recurrence relation.

Once we have calculated `dp[i]` for all days up to `n`, the final answer is the sum of people who learned the secret on a day `j` and have not yet forgotten it by day `n`.

**Approach**

I will use a dynamic programming array, `dp`, of size `n+1`, where `dp[i]` represents the number of new people who discover the secret on day `i`.

1.  **Initialization**:
    * One person learns the secret on day 1, so `dp[1] = 1`.
    * A variable `noOfPeopleWithSecret` is used to keep a running total of the number of people who are currently able to share the secret. Its name is slightly misleading; it tracks *sharers*, not the total number of people who know the secret.

2.  **DP Calculation**:
    * I'll iterate from day `i = 2` to `n`.
    * For each day `i`, I'll update the `noOfPeopleWithSecret` count based on the changes from the previous day.
        * **New Sharers**: People who learned the secret `delay` days ago (on day `i - delay`) can now start sharing. This count is `dp[i - delay]`.
        * **People Forgetting**: People who learned the secret `forget` days ago (on day `i - forget`) will forget it today and stop sharing. This count is `dp[i - forget]`.
        * The count of sharers is updated using the formula: `noOfPeopleWithSecret += (new_sharers - people_forgetting)`.
    * The number of new people learning the secret on day `i` is equal to the number of people currently sharing. So, we set `dp[i] = noOfPeopleWithSecret`.
    * All calculations are performed modulo $10^9 + 7$ to prevent integer overflow.

3.  **Final Summation**:
    * The problem asks for the total number of people who know the secret on day `n`.
    * A person who learned the secret on day `i` still knows it on day `n` if they haven't passed their `forget` day yet. This means `n < i + forget`, or `i > n - forget`.
    * Therefore, the final answer is the sum of `dp[i]` for all `i` from `n - forget + 1` to `n`.

**Complexity**

- Time complexity:
$$O(n)$$
The algorithm involves a single pass from day 2 to `n` to populate the `dp` array. The final summation loop runs at most `forget` times. Since `forget <= n`, the overall time complexity is linear.

- Space complexity:
$$O(n)$$
We use a `dp` vector of size `n+1` to store the results for each day, so the space required scales linearly with `n`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-people-aware-of-a-secret/solutions/7171129/)_

```java
import java.util.*;

public class Solution2327_NumberOfPeopleAwareOfASecret_Approach3 {
    int mod = (int)(1e9 + 7);

    public int peopleAwareOfSecret(int n, int delay, int forget) {
        long[] dp = new long[n + 1];  // dp[i] = number of people who learn the secret on day i
        dp[1] = 1;

        long noOfPeopleWithSecret = 0; // running count of people who can share

        for (int i = 2; i <= n; i++) {
            // People who learned 'delay' days ago start sharing today
            long noOfNewPeopleWithSecret = 0;
            if (i - delay >= 1)
                noOfNewPeopleWithSecret = dp[i - delay];

            // People who learned 'forget' days ago forget today
            long noOfPeopleForgetSecret = 0;
            if (i - forget >= 1)
                noOfPeopleForgetSecret = dp[i - forget];

            // Update active sharers
            noOfPeopleWithSecret = (noOfPeopleWithSecret + noOfNewPeopleWithSecret - noOfPeopleForgetSecret + mod) % mod;

            // The number of new people learning today equals the number of people sharing
            dp[i] = noOfPeopleWithSecret;
        }

        // Sum up those who still remember on day n
        long ans = 0;
        for (int i = n - forget + 1; i <= n; i++) {
            if (i >= 1) ans = (ans + dp[i]) % mod;
        }
        return (int) ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2327_NumberOfPeopleAwareOfASecret_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2327_number_of_people_aware_of_a_secret/java/Solution2327_NumberOfPeopleAwareOfASecret_Approach1Test.java)
- [`Solution2327_NumberOfPeopleAwareOfASecret_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2327_number_of_people_aware_of_a_secret/java/Solution2327_NumberOfPeopleAwareOfASecret_Approach2Test.java)
- [`Solution2327_NumberOfPeopleAwareOfASecret_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2327_number_of_people_aware_of_a_secret/java/Solution2327_NumberOfPeopleAwareOfASecret_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
