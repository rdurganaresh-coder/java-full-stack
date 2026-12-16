<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1488 — Avoid Flood in The City

### *Heaps & Priority Queues · Array, Hash Table, Binary Search, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1488** | 🟡 Medium | Array, Hash Table, Binary Search, Greedy, Heap (Priority Queue) | [`Solution1488_AvoidFloodInTheCity_Approach1.java`](./Solution1488_AvoidFloodInTheCity_Approach1.java) · [`Solution1488_AvoidFloodInTheCity_Approach2.java`](./Solution1488_AvoidFloodInTheCity_Approach2.java) · [`Solution1488_AvoidFloodInTheCity_Approach3.java`](./Solution1488_AvoidFloodInTheCity_Approach3.java) | [Open Problem](https://leetcode.com/problems/avoid-flood-in-the-city/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1488_AvoidFloodInTheCity_Approach1.java`](./Solution1488_AvoidFloodInTheCity_Approach1.java)

```java
import java.util.*;

public class Solution1488_AvoidFloodInTheCity_Approach1 {

    public int[] avoidFlood(int[] rains) {
        int[] ans = new int[rains.length];
        Arrays.fill(ans, 1);
        TreeSet<Integer> st = new TreeSet<Integer>();
        Map<Integer, Integer> mp = new HashMap<Integer, Integer>();
        for (int i = 0; i < rains.length; ++i) {
            if (rains[i] == 0) {
                st.add(i);
            } else {
                ans[i] = -1;
                if (mp.containsKey(rains[i])) {
                    Integer it = st.ceiling(mp.get(rains[i]));
                    if (it == null) {
                        return new int[0];
                    }
                    ans[it] = rains[i];
                    st.remove(it);
                }
                mp.put(rains[i], i);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Rain, Rain, Go Away... or My Code Will Flood! 🌧️💻 — [`Solution1488_AvoidFloodInTheCity_Approach2.java`](./Solution1488_AvoidFloodInTheCity_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When it rains over a lake that’s already full, it causes a flood — so before raining again on that same lake, we must ensure it’s dried on one of the available dry days (rains[i] == 0).

We can think of this as:

Keeping track of which lakes are currently full.

Storing all dry days for future use.

Whenever a lake gets rain again, we must find a dry day that comes after its last rain to dry it in time.

To efficiently find such a dry day, we use a TreeSet (since it stores days in sorted order and allows fast search for the next available day).

**Approach**

<!-- Describe your approach to solving the problem. -->
Initialize data structures:

last_rain → a HashMap to store the last day a lake was filled.

dry_days → a TreeSet to store all the indices (days) where we can dry a lake.

ans → the result array to store what happens each day.

Iterate through each day:

If it’s a dry day (rains[i] == 0):

Add this day index to dry_days (can be used later).

Assign a default value (like 5) in ans[i] (any number works as placeholder).

If it’s a rainy day (rains[i] > 0):

Mark ans[i] = -1 since we can’t dry anything that day.

If this lake has already been filled earlier:

Use dry_days.higher(last_rain.get(lake)) to find the next available dry day after its last rain.

If no such day exists → flooding is unavoidable → return an empty array.

Otherwise, assign that dry day to dry this lake (ans[day] = lake) and remove that dry day from dry_days.

Update last_rain to record this lake’s most recent rain day.

Return ans — the final schedule of actions (dry or rain).

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n log n) — Each TreeSet operation (add, remove, higher) takes O(log n) and we perform it for each day.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n) — We use extra space for ans, last_rain, and dry_days.

**Appeal**

_Explanation source: [original post](https://leetcode.com/problems/avoid-flood-in-the-city/solutions/7255084/)_

```java
import java.util.*;

public class Solution1488_AvoidFloodInTheCity_Approach2 {
    public int[] avoidFlood(int[] rains) {
        int n= rains.length;
        int[] ans= new int[n];
        Map<Integer, Integer> last_rain= new HashMap<>();
        int def= 5;
        TreeSet<Integer> dry_days= new TreeSet<>();
        for(int i=0; i<n; i++){
            int lake= rains[i];
            if(lake==0){
                dry_days.add(i);
                ans[i]= def;
            }else{
                ans[i]= -1;
                if(last_rain.containsKey(lake)){
                    Integer day= dry_days.higher(last_rain.get(lake));
                    //next dry day of last_rain.get(lake)
                    //[2 , 3, 4, 5, 9, 10]
                    //6
                    if(day==null) return new int[0];
                    ans[day]= lake;
                    dry_days.remove(day);
                }
                last_rain.put(lake, i);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 100% - [Medium Problem with Easy Approach ] with 5 Languages | C++ | Python3 | Java | JS | TS  — [`Solution1488_AvoidFloodInTheCity_Approach3.java`](./Solution1488_AvoidFloodInTheCity_Approach3.java)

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

```java
import java.util.*;

public class Solution1488_AvoidFloodInTheCity_Approach3 {
    public int[] avoidFlood(int[] rains) {
        Map<Integer, Integer> last = new HashMap<>();
        Deque<Integer> q = new ArrayDeque<>();
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < rains.length; i++){
            int lake = rains[i];
            if (lake != 0){
                if (last.containsKey(lake)){
                    boolean found = false;
                    Iterator<Integer> it = q.iterator();
                    while (it.hasNext()){
                        int j = it.next();
                        if (j > last.get(lake)){
                            res.set(j, lake);
                            it.remove();
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        return new int[0];
                }
                res.add(-1);
                last.put(lake, i);
            } else {
                res.add(1);
                q.add(i);
            }
        }
        int[] ans = new int[res.size()];
        for (int i = 0; i < res.size(); i++){
            ans[i] = res.get(i);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1488_AvoidFloodInTheCity_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1488_avoid_flood_in_the_city/java/Solution1488_AvoidFloodInTheCity_Approach1Test.java)
- [`Solution1488_AvoidFloodInTheCity_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1488_avoid_flood_in_the_city/java/Solution1488_AvoidFloodInTheCity_Approach2Test.java)
- [`Solution1488_AvoidFloodInTheCity_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1488_avoid_flood_in_the_city/java/Solution1488_AvoidFloodInTheCity_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
