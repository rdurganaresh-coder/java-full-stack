[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3433 — Count Mentions Per User (Python)

## 📖 Problem Statement

You are given an integer `numberOfUsers` representing the total number of users and an array `events` of size `n x 3`.

Each `events[i]` can be either of the following two types:

  1. **Message Event:** `["MESSAGE", "timestamp_i", "mentions_string_i"]`
     * This event indicates that a set of users was mentioned in a message at `timestamp_i`.
     * The `mentions_string_i` string can contain one of the following tokens: 
       * `id<number>`: where `<number>` is an integer in range `[0,numberOfUsers - 1]`. There can be **multiple** ids separated by a single whitespace and may contain duplicates. This can mention even the offline users.
       * `ALL`: mentions **all** users.
       * `HERE`: mentions all **online** users.
  2. **Offline Event:** `["OFFLINE", "timestamp_i", "id_i"]`
     * This event indicates that the user `id_i` had become offline at `timestamp_i` for **60 time units**. The user will automatically be online again at time `timestamp_i + 60`.



Return an array `mentions` where `mentions[i]` represents the number of mentions the user with id `i` has across all `MESSAGE` events.

All users are initially online, and if a user goes offline or comes back online, their status change is processed _before_ handling any message event that occurs at the same timestamp.

**Note** that a user can be mentioned **multiple** times in a **single** message event, and each mention should be counted **separately**.

**Example 1:**

**Input:** numberOfUsers = 2, events = [["MESSAGE","10","id1 id0"],["OFFLINE","11","0"],["MESSAGE","71","HERE"]]

**Output:** [2,2]

**Explanation:**

Initially, all users are online.

At timestamp 10, `id1` and `id0` are mentioned. `mentions = [1,1]`

At timestamp 11, `id0` goes **offline.**

At timestamp 71, `id0` comes back **online** and `"HERE"` is mentioned. `mentions = [2,2]`

**Example 2:**

**Input:** numberOfUsers = 2, events = [["MESSAGE","10","id1 id0"],["OFFLINE","11","0"],["MESSAGE","12","ALL"]]

**Output:** [2,2]

**Explanation:**

Initially, all users are online.

At timestamp 10, `id1` and `id0` are mentioned. `mentions = [1,1]`

At timestamp 11, `id0` goes **offline.**

At timestamp 12, `"ALL"` is mentioned. This includes offline users, so both `id0` and `id1` are mentioned. `mentions = [2,2]`

**Example 3:**

**Input:** numberOfUsers = 2, events = [["OFFLINE","10","0"],["MESSAGE","12","HERE"]]

**Output:** [0,1]

**Explanation:**

Initially, all users are online.

At timestamp 10, `id0` goes **offline.**

At timestamp 12, `"HERE"` is mentioned. Because `id0` is still offline, they will not be mentioned. `mentions = [0,1]`

**Constraints:**

  * `1 <= numberOfUsers <= 100`
  * `1 <= events.length <= 100`
  * `events[i].length == 3`
  * `events[i][0]` will be one of `MESSAGE` or `OFFLINE`.
  * `1 <= int(events[i][1]) <= 10^5`
  * The number of `id<number>` mentions in any `"MESSAGE"` event is between `1` and `100`.
  * `0 <= <number> <= numberOfUsers - 1`
  * It is **guaranteed** that the user id referenced in the `OFFLINE` event is **online** at the time the event occurs.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3433_CountMentionsPerUser_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3433_count_mentions_per_user/Solution3433_CountMentionsPerUser_Approach1_test.py) · [`Solution3433_CountMentionsPerUser_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3433_count_mentions_per_user/Solution3433_CountMentionsPerUser_Approach2_test.py) · [`Solution3433_CountMentionsPerUser_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3433_count_mentions_per_user/Solution3433_CountMentionsPerUser_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3433_CountMentionsPerUser_Approach1.py`](./Solution3433_CountMentionsPerUser_Approach1.py)

```python
class Solution3433_CountMentionsPerUser_Approach1:
    def countMentions(
        self, numberOfUsers: int, events: List[List[str]]
    ) -> List[int]:
        events.sort(key=lambda e: (int(e[1]), e[0] == "MESSAGE"))
        count = [0] * numberOfUsers
        next_online_time = [0] * numberOfUsers
        for event in events:
            cur_time = int(event[1])
            if event[0] == "MESSAGE":
                if event[2] == "ALL":
                    for i in range(numberOfUsers):
                        count[i] += 1
                elif event[2] == "HERE":
                    for i, t in enumerate(next_online_time):
                        if t <= cur_time:
                            count[i] += 1
                else:
                    for idx in event[2].split():
                        count[int(idx[2:])] += 1
            else:
                next_online_time[int(event[2])] = cur_time + 60
        return count
```

### 🐍 Python 2: Simulation + Timestamp Ordering  | Python / C++ — [`Solution3433_CountMentionsPerUser_Approach2.py`](./Solution3433_CountMentionsPerUser_Approach2.py)

#### 📝 Explanation

**Problem Recap**

In this problem, we’re asked to simulate a messaging system where users can be mentioned in messages under different rules:

* `id<number>` → directly mentions that user
* `ALL` → mentions every user
* `HERE` → mentions only users who are online at that moment

A user may also go offline through an `OFFLINE` event, and they remain offline for **exactly 60 time units**.

If a message and an offline event share the same timestamp, the **offline event must be processed first**, following the problem’s rules.

Our goal is simple:

> Count how many times each user was mentioned across all messages.

Even if the input looks complex, the solution is surprisingly elegant once broken down.

**Key Insight: It's just a timeline simulation**

We don’t need fancy data structures.
We only need to keep track of:

**1. When each user will come back online**

If backOnlineAt[u] = T
→ user is offline until time T (inclusive)
→ online again when current time ≥ T

**2. Events sorted by timestamp**

Because:

* Same-timestamp offline events must happen **before** messages
* Other events naturally follow their order

**3. Parse message tokens cleanly**

Tokens may contain:

* Multiple `id<number>` values
* Multiple `ALL` or `HERE` tokens
* Duplicates
  All duplicates must be counted individually.

**Approach**

1. Sort events by `(timestamp, type)` → OFFLINE processed before MESSAGE at same timestamp.
2. Maintain:

   * `mentions[]` → the final answer
   * `back[]` → when each user comes online
3. Process events in order:

   * OFFLINE → set back[user] = time + 60
   * MESSAGE → parse tokens

     * `idX` → mention X
     * `ALL` → mention everyone
     * `HERE` → mention users with `time ≥ back[user]`

That’s it.

**Final Code**

**Complexity**

* Let `E` = number of events
* Let `K` = total number of tokens across all messages
* Time Complexity: **O(E log E + K + n⋅#ALL/HERE)**
* Space Complexity: **O(n)**

Plenty efficient for any realistic constraints.

**Conclusion**

Even though the problem description feels long, the solution is actually a timeline simulation.
Once we respect the order of events and parse the tokens carefully, everything falls into place.

_Explanation source: [original post](https://leetcode.com/problems/count-mentions-per-user/solutions/7407818/)_

```python
class Solution3433_CountMentionsPerUser_Approach2:
    def countMentions(self, n: int, events: List[List[str]]) -> List[int]:
        mentions = [0]*n
        back = [0]*n
        events.sort(key=lambda e: (int(e[1]), e[0]=="MESSAGE"))

        for typ, t, data in events:
            t = int(t)
            if typ == "OFFLINE":
                back[int(data)] = t + 60
                continue

            for tok in data.split():
                if tok == "ALL":
                    for u in range(n):
                        mentions[u] += 1
                elif tok == "HERE":
                    for u in range(n):
                        if t >= back[u]:
                            mentions[u] += 1
                else:  
                    mentions[int(tok[2:])] += 1

        return mentions
```

### 🐍 Python 3: 🌟 31ms | Beats 64.54% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3433_CountMentionsPerUser_Approach3.py`](./Solution3433_CountMentionsPerUser_Approach3.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach (step-by-step)**

1. Parse events and group them by timestamp (so we can process all actions at a timestamp together).
2. Keep arrays:

   * `mentions` (length = numberOfUsers) to accumulate counts.
   * `isOnline` (bool) to track online status. Initially all `true`.
   * `offlineUntil` (int) storing the time when a user automatically becomes online again (0 if online).
3. Iterate timestamps in increasing order:

   * First, bring back online any users with `offlineUntil <= current_timestamp`.
   * Then run all `OFFLINE` events at that timestamp: mark the user offline and set `offlineUntil = timestamp + 60`.
   * Then run all `MESSAGE` events at that timestamp:

     * Split the mentions string into tokens.
     * For each token:

       * `ALL`: increment all users (including offline).
       * `HERE`: increment only users where `isOnline == true`.
       * `idX`: parse X and increment that user's count.
4. At the end return `mentions`.

---

_Explanation source: [original post](https://leetcode.com/problems/count-mentions-per-user/solutions/7407916/)_

```python
from typing import List

class Solution3433_CountMentionsPerUser_Approach3:
    def countMentions(self, numberOfUsers: int, events: List[List[str]]) -> List[int]:
        by_time = {}
        for ev in events:
            t = int(ev[1])
            by_time.setdefault(t, []).append(ev)

        mentions = [0] * numberOfUsers
        is_online = [True] * numberOfUsers
        offline_until = [0] * numberOfUsers

        for t in sorted(by_time.keys()):
            evs = by_time[t]

            for i in range(numberOfUsers):
                if not is_online[i] and offline_until[i] <= t:
                    is_online[i] = True
                    offline_until[i] = 0

            for ev in evs:
                if ev[0] == "OFFLINE":
                    id_ = int(ev[2])
                    is_online[id_] = False
                    offline_until[id_] = t + 60

            for ev in evs:
                if ev[0] != "MESSAGE":
                    continue
                tokens = ev[2].split()
                for token in tokens:
                    if token == "ALL":
                        for i in range(numberOfUsers):
                            mentions[i] += 1
                    elif token == "HERE":
                        for i in range(numberOfUsers):
                            if is_online[i]:
                                mentions[i] += 1
                    elif token.startswith("id"):
                        id_ = int(token[2:])
                        if 0 <= id_ < numberOfUsers:
                            mentions[id_] += 1

        return mentions
```
