[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3386 — Button with Longest Push Time (Python)

## 📖 Problem Statement

You are given a 2D array `events` which represents a sequence of events where a child pushes a series of buttons on a keyboard.

Each `events[i] = [index_i, time_i]` indicates that the button at index `index_i` was pressed at time `time_i`.

  * The array is **sorted** in increasing order of `time`.
  * The time taken to press a button is the difference in time between consecutive button presses. The time for the first button is simply the time at which it was pressed.



Return the `index` of the button that took the **longest** time to push. If multiple buttons have the same longest time, return the button with the **smallest** `index`.

**Example 1:**

**Input:** events = [[1,2],[2,5],[3,9],[1,15]]

**Output:** 1

**Explanation:**

  * Button with index 1 is pressed at time 2.
  * Button with index 2 is pressed at time 5, so it took `5 - 2 = 3` units of time.
  * Button with index 3 is pressed at time 9, so it took `9 - 5 = 4` units of time.
  * Button with index 1 is pressed again at time 15, so it took `15 - 9 = 6` units of time.



**Example 2:**

**Input:** events = [[10,5],[1,7]]

**Output:** 10

**Explanation:**

  * Button with index 10 is pressed at time 5.
  * Button with index 1 is pressed at time 7, so it took `7 - 5 = 2` units of time.



**Constraints:**

  * `1 <= events.length <= 1000`
  * `events[i] == [index_i, time_i]`
  * `1 <= index_i, time_i <= 10^5`
  * The input is generated such that `events` is sorted in increasing order of `time_i`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3386_ButtonWithLongestPushTime_Approach1_test.py`](../../../../../../test/python/arrays/lc_3386_button_with_longest_push_time/Solution3386_ButtonWithLongestPushTime_Approach1_test.py) · [`Solution3386_ButtonWithLongestPushTime_Approach2_test.py`](../../../../../../test/python/arrays/lc_3386_button_with_longest_push_time/Solution3386_ButtonWithLongestPushTime_Approach2_test.py) · [`Solution3386_ButtonWithLongestPushTime_Approach3_test.py`](../../../../../../test/python/arrays/lc_3386_button_with_longest_push_time/Solution3386_ButtonWithLongestPushTime_Approach3_test.py)

### 🐍 Python 1: 3386. Button with Longest Push Time, Time complexity: O(N), Space complexity: O(1) — [`Solution3386_ButtonWithLongestPushTime_Approach1.py`](./Solution3386_ButtonWithLongestPushTime_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/button-with-longest-push-time/solutions/6179501/)_

```python
class Solution3386_ButtonWithLongestPushTime_Approach1:
    def buttonWithLongestTime(self, events):
        len_events = len(events)

        max_time_taken_to_push = None
        button_with_max_time_taken_to_push = None

        i = 0
        while (i < len_events):
            if (i > 0):
                time_taken_to_push = events[i][1] - events[i-1][1]
            else:
                time_taken_to_push = events[i][1]

            if (max_time_taken_to_push is None or time_taken_to_push >= max_time_taken_to_push):
                button_with_max_time_taken_to_push = min(button_with_max_time_taken_to_push, events[i][0]) if time_taken_to_push == max_time_taken_to_push and button_with_max_time_taken_to_push is not None else events[i][0]
                max_time_taken_to_push = time_taken_to_push
            i += 1

        return button_with_max_time_taken_to_push
```

### 🐍 Python 2: Go and Python3 EXPLAINED — [`Solution3386_ButtonWithLongestPushTime_Approach2.py`](./Solution3386_ButtonWithLongestPushTime_Approach2.py)

#### 📝 Explanation

Let's break down to the problem.
We have a list of events. For each event we have its index and time. Our task is to return an index with the highest value of time, and if there are many indexes with the highest value we need to return the one with the lowest value.

First we create our variable "res" where we will store the current best result.
And we need a variable "prev" that will store time from the previous event. Initially its zero, because there are no events happend.

For each iteration we have an index of the events (i) and its time(t). To get the duration of the event we subtrack "prev" from "t" and store it in the "curr_time".

Next. If the "curr_time" > res[1] (which is the longest time so far), then we update the "res". Or if the "curr_time" == res[1] and "i" < res[0] (which is the index of the longest time so far) we also update the "res".

After all done we just return the index from res[0].

**PLEASE UPVOTE IF IT WAS HELPFUL <3**

_Explanation source: [original post](https://leetcode.com/problems/button-with-longest-push-time/solutions/6166877/)_

```python
class Solution3386_ButtonWithLongestPushTime_Approach2:
    def buttonWithLongestTime(self, events: List[List[int]]) -> int:

        res = [0, 0]
        prev = 0

        for i, t in events:
            curr_time = t - prev
            if curr_time > res[1] or (curr_time == res[1] and i < res[0]):
                res = [i, curr_time]
            prev = t

        return res[0]
```

### 🐍 Python 3: Most Optimal || O(n) — [`Solution3386_ButtonWithLongestPushTime_Approach3.py`](./Solution3386_ButtonWithLongestPushTime_Approach3.py)

#### 📝 Explanation

**Intuition**

1️⃣ Each event has a button index and a press time.
2️⃣ The first button’s press time is directly given.
3️⃣ For subsequent events, the press duration is the difference between current and previous event times.
4️⃣ Track the maximum press duration seen so far.
5️⃣ If a new press duration is larger, update both duration and button index.
6️⃣ If equal, choose the smaller button index (tie-breaking rule).
7️⃣ Finally, return the button index with the longest press time.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Initialize idx = events[0][0], pressTime = events[0][1].
2️⃣ Loop through events starting from i = 1.
3️⃣ Compute tempPressTime = events[i][1] - events[i-1][1].
4️⃣ Compare with current pressTime:
   - If greater → update pressTime and idx.
   - If equal → update idx to the smaller index.
5️⃣ Continue until all events are processed.
6️⃣ Return idx as the button with longest press duration.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n) → single pass through events.

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1) → only a few variables used.

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/button-with-longest-push-time/solutions/8443255/)_

```python
class Solution3386_ButtonWithLongestPushTime_Approach3:
    def buttonWithLongestTime(self, events):
        idx = events[0][0]
        pressTime = events[0][1]
        for i in range(1, len(events)):
            tempPressTime = events[i][1] - events[i-1][1]
            tempIdx = events[i][0]
            if tempPressTime > pressTime:
                pressTime = tempPressTime
                idx = tempIdx
            elif tempPressTime == pressTime:
                idx = min(idx, tempIdx)
        return idx
```
