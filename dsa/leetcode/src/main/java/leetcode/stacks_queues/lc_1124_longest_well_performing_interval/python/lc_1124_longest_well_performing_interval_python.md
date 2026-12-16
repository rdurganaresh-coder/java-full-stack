[← Back to Stacks & Queues](../../README.md)

# 🧩 #1124 — Longest Well-Performing Interval (Python)

## 📖 Problem Statement

We are given `hours`, a list of the number of hours worked per day for a given employee.

A day is considered to be a _tiring day_ if and only if the number of hours worked is (strictly) greater than `8`.

A _well-performing interval_ is an interval of days for which the number of tiring days is strictly larger than the number of non-tiring days.

Return the length of the longest well-performing interval.

**Example 1:**
    
    
    **Input:** hours = [9,9,6,0,6,6,9]
    **Output:** 3
    **Explanation:** The longest well-performing interval is [9,9,6].
    

**Example 2:**
    
    
    **Input:** hours = [6,6,6]
    **Output:** 0
    

**Constraints:**

  * `1 <= hours.length <= 10^4`
  * `0 <= hours[i] <= 16`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1124_LongestWellPerformingInterval_test.py`](../../../../../../test/python/stacks_queues/lc_1124_longest_well_performing_interval/Solution1124_LongestWellPerformingInterval_test.py)

### 🐍 Python 1: Visual Explanation | O(N) | The Simple '+1/-1' Method — [`Solution1124_LongestWellPerformingInterval.py`](./Solution1124_LongestWellPerformingInterval.py)

#### 📝 Explanation

**1\. The Simple Translation**

First, forget about the number of hours. The problem only cares about one thing: **Is the day Tiring ($>8$ hours) or Not?**

Let's turn the input into a score:

  * **Tiring Day:** Score goes **Up (+1)**
  * **Lazy Day:** Score goes **Down (-1)**

We want to find the longest timeframe where the total score is **positive** (meaning we have at least one more $+1$ than $-1$s).

**2\. The Logic (The "hill" strategy)**

Imagine you are walking on a hill. You start at height 0. Every tiring day you step up, every lazy day you step down.

As you walk, you just need to follow two simple rules to find the answer:

**Rule A: Are we above sea level?**
If your current height is positive ($> 0$), it means you have more tiring days than lazy days overall.

  * **Result:** The *entire* walk from the start is valid\! This is obviously the longest possible solution so far.

**Rule B: Are we below sea level?**
If you are at height $-3$, you need to cut off a previous piece of the walk to make the remaining part positive.

  * To get a positive sum ending at $-3$, you need to subtract a chunk that ended at $-4$.
  * *Why -4?* Because taking away a chunk of $-4$ leaves you with $+1$ (since $-3 - (-4) = +1$).

So, if you are at $-3$, you just look back and ask: **"When was the first time I was at -4?"** The distance between then and now is your answer.

**3\. The Clean Solution**

We use a simple dictionary (Hash Map) to remember **the first time** we landed on a specific height.

**Why this works (The "Aha\!" moment)**

You might wonder: *If I'm at -3, why do I only check for -4? What if cutting off a chunk of -5 gives me a better score?*

Because you walk one step at a time (+1 or -1), you can't skip numbers. To get down to $-5$, you **must** have walked through $-4$ first.

  * Therefore, the first time you saw $-4$ is guaranteed to be **earlier** (giving you a longer interval) than the first time you saw $-5$.
  * You never need to check anything else. Just check `score - 1`.

_Explanation source: [original post](https://leetcode.com/problems/longest-well-performing-interval/solutions/7406493/)_

```python
class Solution1124_LongestWellPerformingInterval:
    def longestWPI(self, hours: List[int]) -> int:
        score = 0
        longest_interval = 0
        # We start at score 0 before considering any days (index -1)
        seen_at = {0: -1}

        for i, h in enumerate(hours):
            # 1. Update the score (Up or Down)
            score += 1 if h > 8 else -1

            # 2. Check the two rules
            if score > 0:
                # Rule A: We are positive! The whole thing counts.
                longest_interval = i + 1
            elif (score - 1) in seen_at:
                # Rule B: We are negative. 
                # Look for the earliest spot that was exactly 1 point lower.
                # Distance = Current Index - Index of that earlier spot
                longest_interval = max(longest_interval, i - seen_at[score - 1])

            # 3. Remember this score?
            # Only remember the FIRST time we see a score (to keep intervals long)
            if score not in seen_at:
                seen_at[score] = i

        return longest_interval
```
