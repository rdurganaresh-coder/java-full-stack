[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1488 — Avoid Flood in The City (Python)

## 📖 Problem Statement

Your country has 10^9 lakes. Initially, all the lakes are empty, but when it rains over the `n^th` lake, the `n^th` lake becomes full of water. If it rains over a lake that is **full of water** , there will be a **flood**. Your goal is to avoid floods in any lake.

Given an integer array `rains` where:

  * `rains[i] > 0` means there will be rains over the `rains[i]` lake.
  * `rains[i] == 0` means there are no rains this day and you **must** choose **one lake** this day and **dry it**.



Return _an array`ans`_ where:

  * `ans.length == rains.length`
  * `ans[i] == -1` if `rains[i] > 0`.
  * `ans[i]` is the lake you choose to dry in the `ith` day if `rains[i] == 0`.



If there are multiple valid answers return **any** of them. If it is impossible to avoid flood return **an empty array**.

Notice that if you chose to dry a full lake, it becomes empty, but if you chose to dry an empty lake, nothing changes.

**Example 1:**
    
    
    **Input:** rains = [1,2,3,4]
    **Output:** [-1,-1,-1,-1]
    **Explanation:** After the first day full lakes are [1]
    After the second day full lakes are [1,2]
    After the third day full lakes are [1,2,3]
    After the fourth day full lakes are [1,2,3,4]
    There's no day to dry any lake and there is no flood in any lake.
    

**Example 2:**
    
    
    **Input:** rains = [1,2,0,0,2,1]
    **Output:** [-1,-1,2,1,-1,-1]
    **Explanation:** After the first day full lakes are [1]
    After the second day full lakes are [1,2]
    After the third day, we dry lake 2. Full lakes are [1]
    After the fourth day, we dry lake 1. There is no full lakes.
    After the fifth day, full lakes are [2].
    After the sixth day, full lakes are [1,2].
    It is easy that this scenario is flood-free. [-1,-1,1,2,-1,-1] is another acceptable scenario.
    

**Example 3:**
    
    
    **Input:** rains = [1,2,0,1,2]
    **Output:** []
    **Explanation:** After the second day, full lakes are  [1,2]. We have to dry one lake in the third day.
    After that, it will rain over lakes [1,2]. It's easy to prove that no matter which lake you choose to dry in the 3rd day, the other one will flood.
    

**Constraints:**

  * `1 <= rains.length <= 10^5`
  * `0 <= rains[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1488_AvoidFloodInTheCity_Approach1_test.py`](../../../../../../test/python/heaps/lc_1488_avoid_flood_in_the_city/Solution1488_AvoidFloodInTheCity_Approach1_test.py) · [`Solution1488_AvoidFloodInTheCity_Approach2_test.py`](../../../../../../test/python/heaps/lc_1488_avoid_flood_in_the_city/Solution1488_AvoidFloodInTheCity_Approach2_test.py) · [`Solution1488_AvoidFloodInTheCity_Approach3_test.py`](../../../../../../test/python/heaps/lc_1488_avoid_flood_in_the_city/Solution1488_AvoidFloodInTheCity_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1488_AvoidFloodInTheCity_Approach1.py`](./Solution1488_AvoidFloodInTheCity_Approach1.py)

```python
from sortedcontainers import SortedList


class Solution1488_AvoidFloodInTheCity_Approach1:
    def avoidFlood(self, rains: List[int]) -> List[int]:
        ans = [1] * len(rains)
        st = SortedList()
        mp = {}
        for i, rain in enumerate(rains):
            if rain == 0:
                st.add(i)
            else:
                ans[i] = -1
                if rain in mp:
                    it = st.bisect(mp[rain])
                    if it == len(st):
                        return []
                    ans[st[it]] = rain
                    st.discard(st[it])
                mp[rain] = i
        return ans
```

### 🐍 Python 2: 100% - [Medium Problem with Easy Approach ] with 5 Languages | C++ | Python3 | Java | JS | TS  — [`Solution1488_AvoidFloodInTheCity_Approach2.py`](./Solution1488_AvoidFloodInTheCity_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem simulates rain over lakes, where each lake can flood if it rains again before being dried.
We must determine which lakes to dry on days without rain to prevent any floods.
A direct simulation works if we track:
- The **last day** each lake was filled.
- The **available dry days** (days where `rains[i] == 0`).

Whenever it rains on a lake that was already full, we must find a **dry day after the last rain** on that same lake to dry it first — otherwise, flooding occurs.

---

**Approach**

1. Use a hash map `last` to store the **last rainy day** of each lake.
2. Use a queue `q` (or list) to record indices of **available dry days**.
3. For each day:
   - If it rains (`rains[i] > 0`):
     - If that lake was already full (exists in `last`):
       - Find the **earliest dry day** after the last rain to dry that lake.
       - If no such dry day exists → return an empty list (flood unavoidable).
     - Update the lake’s last rain day.
     - Mark the current day as `-1` (since it rained).
   - If it doesn’t rain (`rains[i] == 0`):
     - Temporarily mark `1` in the result.
     - Add this day to `q` as an available dry day.
4. Return the constructed result.

---

**Complexity**

- **Time Complexity:** O(n²) in the worst case (searching through `q` for a suitable dry day).
- **Space Complexity:** O(n) for storing the dry days, last rain tracking, and result array.

_Explanation source: [original post](https://leetcode.com/problems/avoid-flood-in-the-city/solutions/7255755/)_

```python
class Solution1488_AvoidFloodInTheCity_Approach2:
    def avoidFlood(self, rains: List[int]) -> List[int]:
        last = {}
        q = deque()
        res = []
        for i, lake in enumerate(rains):
            if lake:
                if lake in last:
                    for j in q:
                        if j > last[lake]:
                            res[j] = lake
                            q.remove(j)
                            break
                    else:
                        return []
                res.append(-1)
                last[lake] = i
            else:
                res.append(1)
                q.append(i)
        return res
```

### 🐍 Python 3: Solution Of the day — [`Solution1488_AvoidFloodInTheCity_Approach3.py`](./Solution1488_AvoidFloodInTheCity_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/avoid-flood-in-the-city/solutions/7255041/)_

```python
from bisect import bisect_right
from sortedcontainers import SortedList

class Solution1488_AvoidFloodInTheCity_Approach3:
    def avoidFlood(self, rains: List[int]) -> List[int]:
        res, full, dry = [-1]*len(rains), {}, SortedList()
        for i, lake in enumerate(rains):
            if lake == 0:
                dry.add(i)
                res[i] = 1
            elif lake in full:
                j = dry.bisect_right(full[lake])
                if j == len(dry):
                    return []
                res[dry[j]] = lake
                dry.pop(j)
                full[lake] = i
            else:
                full[lake] = i
        return res
```
