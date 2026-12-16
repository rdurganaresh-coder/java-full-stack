[← Back to Dynamic Programming](../../README.md)

# 🧩 #2327 — Number of People Aware of a Secret (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2327_NumberOfPeopleAwareOfASecret_Approach1_test.py`](../../../../../../test/python/dp/lc_2327_number_of_people_aware_of_a_secret/Solution2327_NumberOfPeopleAwareOfASecret_Approach1_test.py) · [`Solution2327_NumberOfPeopleAwareOfASecret_Approach2_test.py`](../../../../../../test/python/dp/lc_2327_number_of_people_aware_of_a_secret/Solution2327_NumberOfPeopleAwareOfASecret_Approach2_test.py) · [`Solution2327_NumberOfPeopleAwareOfASecret_Approach3_test.py`](../../../../../../test/python/dp/lc_2327_number_of_people_aware_of_a_secret/Solution2327_NumberOfPeopleAwareOfASecret_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2327_NumberOfPeopleAwareOfASecret_Approach1.py`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach1.py)

```python
class Solution2327_NumberOfPeopleAwareOfASecret_Approach1:
    def peopleAwareOfSecret(self, n: int, delay: int, forget: int) -> int:
        know, share = deque([(1, 1)]), deque([])
        know_cnt, share_cnt = 1, 0
        for i in range(2, n + 1):
            if know and know[0][0] == i - delay:
                know_cnt -= know[0][1]
                share_cnt += know[0][1]
                share.append(know[0])
                know.popleft()
            if share and share[0][0] == i - forget:
                share_cnt -= share[0][1]
                share.popleft()
            if share:
                know_cnt += share_cnt
                know.append((i, share_cnt))
        return (know_cnt + share_cnt) % (10**9 + 7)
```

### 🐍 Python 2: Beats 100% 🚀 | 0ms ⚡ | Stepwise Explanation → Sliding Window + DP 📊 — [`Solution2327_NumberOfPeopleAwareOfASecret_Approach2.py`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach2.py)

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

```python
class Solution2327_NumberOfPeopleAwareOfASecret_Approach2:
    def peopleAwareOfSecret(self, n: int, delay: int, forget: int) -> int:
        MOD = 10**9 + 7
        if n == 1:
            return 1
        dp = [0] * (n + 1)
        dp[1] = 1
        window = 0
        for i in range(2, n + 1):
            enter = i - delay
            exit_ = i - forget
            if enter >= 1:
                window = (window + dp[enter]) % MOD
            if exit_ >= 1:
                window = (window - dp[exit_] + MOD) % MOD
            dp[i] = window
        start = max(1, n - forget + 1)
        ans = sum(dp[start: n+1]) % MOD
        return ans
```

### 🐍 Python 3: Properly Explained Intuitive Approach✅✅ || DP || C++ || Java || Python — [`Solution2327_NumberOfPeopleAwareOfASecret_Approach3.py`](./Solution2327_NumberOfPeopleAwareOfASecret_Approach3.py)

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

```python
class Solution2327_NumberOfPeopleAwareOfASecret_Approach3:
    def peopleAwareOfSecret(self, n: int, delay: int, forget: int) -> int:
        mod = 10**9 + 7
        dp = [0] * (n + 1)  # dp[i] = number of people who learn the secret on day i
        dp[1] = 1

        noOfPeopleWithSecret = 0  # running count of people who can share

        for i in range(2, n + 1):
            # People who learned 'delay' days ago start sharing today
            noOfNewPeopleWithSecret = dp[i - delay] if i - delay >= 1 else 0

            # People who learned 'forget' days ago forget today
            noOfPeopleForgetSecret = dp[i - forget] if i - forget >= 1 else 0

            # Update active sharers
            noOfPeopleWithSecret = (noOfPeopleWithSecret + noOfNewPeopleWithSecret - noOfPeopleForgetSecret + mod) % mod

            # The number of new people learning today equals the number of people sharing
            dp[i] = noOfPeopleWithSecret

        # Sum up those who still remember on day n
        ans = 0
        for i in range(n - forget + 1, n + 1):
            if i >= 1:
                ans = (ans + dp[i]) % mod

        return ans
```
