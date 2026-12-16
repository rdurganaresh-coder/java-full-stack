<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1817 — Finding the Users Active Minutes

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1817** | 🟡 Medium | Array, Hash Table | [`Solution1817_FindingTheUsersActiveMinutes.java`](./Solution1817_FindingTheUsersActiveMinutes.java) | [Open Problem](https://leetcode.com/problems/finding-the-users-active-minutes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: HashMap + HashSet | Easy Explanation | O(n) — [`Solution1817_FindingTheUsersActiveMinutes.java`](./Solution1817_FindingTheUsersActiveMinutes.java)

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

```java
import java.util.*;

public class Solution1817_FindingTheUsersActiveMinutes {
    public int[] findingUsersActiveMinutes(int[][] logs, int k) {
        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();

        for (int[] log : logs) {
            map.putIfAbsent(log[0], new HashSet<>());
            map.get(log[0]).add(log[1]);
        }

        int[] ans = new int[k];

        for (HashSet<Integer> set : map.values()) {
            ans[set.size() - 1]++;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1817_FindingTheUsersActiveMinutesTest.java`](../../../../../../test/java/leetcode/arrays/lc_1817_finding_the_users_active_minutes/java/Solution1817_FindingTheUsersActiveMinutesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
