[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1817 — Finding the Users Active Minutes (Python)

## 📖 Problem Statement

You are given the logs for users' actions on LeetCode, and an integer `k`. The logs are represented by a 2D integer array `logs` where each `logs[i] = [ID_i, time_i]` indicates that the user with `ID_i` performed an action at the minute `time_i`.

**Multiple users** can perform actions simultaneously, and a single user can perform **multiple actions** in the same minute.

The **user active minutes (UAM)** for a given user is defined as the **number of unique minutes** in which the user performed an action on LeetCode. A minute can only be counted once, even if multiple actions occur during it.

You are to calculate a **1-indexed** array `answer` of size `k` such that, for each `j` (`1 <= j <= k`), `answer[j]` is the **number of users** whose **UAM** equals `j`.

Return _the array_`answer` _as described above_.

**Example 1:**
    
    
    **Input:** logs = [[0,5],[1,2],[0,2],[0,5],[1,3]], k = 5
    **Output:** [0,2,0,0,0]
    **Explanation:**
    The user with ID=0 performed actions at minutes 5, 2, and 5 again. Hence, they have a UAM of 2 (minute 5 is only counted once).
    The user with ID=1 performed actions at minutes 2 and 3. Hence, they have a UAM of 2.
    Since both users have a UAM of 2, answer[2] is 2, and the remaining answer[j] values are 0.
    

**Example 2:**
    
    
    **Input:** logs = [[1,1],[2,2],[2,3]], k = 4
    **Output:** [1,1,0,0]
    **Explanation:**
    The user with ID=1 performed a single action at minute 1. Hence, they have a UAM of 1.
    The user with ID=2 performed actions at minutes 2 and 3. Hence, they have a UAM of 2.
    There is one user with a UAM of 1 and one with a UAM of 2.
    Hence, answer[1] = 1, answer[2] = 1, and the remaining values are 0.
    

**Constraints:**

  * `1 <= logs.length <= 10^4`
  * `0 <= ID_i <= 10^9`
  * `1 <= time_i <= 10^5`
  * `k` is in the range `[The maximum **UAM** for a user, 10^5]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1817_FindingTheUsersActiveMinutes_Approach1_test.py`](../../../../../../test/python/arrays/lc_1817_finding_the_users_active_minutes/Solution1817_FindingTheUsersActiveMinutes_Approach1_test.py) · [`Solution1817_FindingTheUsersActiveMinutes_Approach2_test.py`](../../../../../../test/python/arrays/lc_1817_finding_the_users_active_minutes/Solution1817_FindingTheUsersActiveMinutes_Approach2_test.py)

### 🐍 Python 1: Easy Hashset & Hashmap solution: O(n) Time & Space — [`Solution1817_FindingTheUsersActiveMinutes_Approach1.py`](./Solution1817_FindingTheUsersActiveMinutes_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires tracking unique action minutes for each user and then counting how many users have a specific number of unique minutes. Since a user can perform multiple actions at the same minute, using a set ensures that we only count unique minutes efficiently.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use a dictionary with sets (defaultdict(set)) to store each user’s unique active minutes.
    * This ensures that duplicate actions in the same minute are ignored automatically.

2. Iterate through the logs and populate the dictionary:
    * users_active_map[user_id].add(active_minute) stores only unique timestamps per user.

3. Create a result array of size k, initialized with zeros.

    * res[j] will store the number of users with exactly j + 1 unique minutes.

4. Count the occurrences:
    * Iterate through users_active_map.values(), and update the result list based on the size of each user’s set.
**Complexity**

**- Time complexity: O(n)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
* Processing logs: Each log entry is inserted into a set in O(1), so O(n) total.
* Iterating through users: At most O(n) users, so O(n).
=> Overall: O(n) + O(n) = O(n)

**- Space complexity:O(n)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* The dictionary stores at most O(n) unique (user → set of minutes) pairs.
* The result array has size O(k), which is at most O(n) in the worst case.
=> Overall: O(n)

_Explanation source: [original post](https://leetcode.com/problems/finding-the-users-active-minutes/solutions/6483426/)_

```python
class Solution1817_FindingTheUsersActiveMinutes_Approach1:
    def findingUsersActiveMinutes(self, logs: List[List[int]], k: int) -> List[int]:
        # Returns an array where array[i] has the number of users whose UAM equals that i
        # Array will always be returned with size k, from 1 to k
        if not logs:
            return [0] * k

        res = [0] * k
        # Approach: a dictionary with value of set
        # res = [0, 0, 0, 0, 0]
        # [[0, 5], [1, 2], [0, 2], [0, 5], [1,3]], k = 5
        # Hashmap of key (ID - [active minutes (unique)]) == (int - set)
        # => { 0: [2, 5], 1: [2, 3] }
        # Iterate this hashmap: res[len(hashmap[key])] += 1
        users_active_map = defaultdict(set)
        for user_id, active_minute in logs:
            users_active_map[user_id].add(active_minute)

        for user_id, minute_list in users_active_map.items():
            res[len(minute_list) - 1] += 1
        return res
```

### 🐍 Python 2: HashMap + HashSet | Easy Explanation | O(n) — [`Solution1817_FindingTheUsersActiveMinutes_Approach2.py`](./Solution1817_FindingTheUsersActiveMinutes_Approach2.py)

#### 📝 Explanation

**⇧⇧ UPVOTE IF THIS HELPED ⇧⇧**

**Intuition**

The **User Active Minutes (UAM)** of a user is the number of **unique minutes** during which they performed an action.

Since duplicate actions in the same minute should only be counted once, we need a data structure that stores only unique values. A **HashSet** is perfect for this.

We use:

- **HashMap** to group actions by user.
- **HashSet** to store each user's unique active minutes.

Finally, the size of each user's set gives their UAM, and we count how many users have each UAM.

**Approach**

1. Create a map where:
   - **Key** = User ID
   - **Value** = Set of unique active minutes.

2. Traverse the `logs` array.
   - Insert each minute into the corresponding user's set.
   - Duplicate minutes are ignored automatically by the set.

3. Create an answer array of size `k`.

4. For every user:
   - Compute `UAM = size of the user's set`.
   - Increment `answer[UAM - 1]`.

Since the answer array is 0-indexed, `answer[i]` represents the number of users whose UAM is `i + 1`.

**Example**

**Complexity Analysis**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$

where `n = logs.length`.

**Why This Works**

- Each user gets their own **HashSet**, which automatically removes duplicate minutes.
- The size of the set is exactly the user's **User Active Minutes (UAM)**.
- We count how many users have each UAM and store the result in the answer array.

This approach is simple, efficient, and runs in **O(n)** time.

_Explanation source: [original post](https://leetcode.com/problems/finding-the-users-active-minutes/solutions/8442737/)_

```python
from collections import defaultdict

class Solution1817_FindingTheUsersActiveMinutes_Approach2:
    def findingUsersActiveMinutes(self, logs: List[List[int]], k: int) -> List[int]:
        mp = defaultdict(set)

        for user, minute in logs:
            mp[user].add(minute)

        ans = [0] * k

        for minutes in mp.values():
            ans[len(minutes) - 1] += 1

        return ans
```
