[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2102 — Sequentially Ordinal Rank Tracker (Python)

## 📖 Problem Statement

A scenic location is represented by its `name` and attractiveness `score`, where `name` is a **unique** string among all locations and `score` is an integer. Locations can be ranked from the best to the worst. The **higher** the score, the better the location. If the scores of two locations are equal, then the location with the **lexicographically smaller** name is better.

You are building a system that tracks the ranking of locations with the system initially starting with no locations. It supports:

  * **Adding** scenic locations, **one at a time**.
  * **Querying** the `i^th` **best** location of **all locations already added** , where `i` is the number of times the system has been queried (including the current query). 
    * For example, when the system is queried for the `4^th` time, it returns the `4^th` best location of all locations already added.



Note that the test data are generated so that **at any time** , the number of queries **does not exceed** the number of locations added to the system.

Implement the `SORTracker` class:

  * `SORTracker()` Initializes the tracker system.
  * `void add(string name, int score)` Adds a scenic location with `name` and `score` to the system.
  * `string get()` Queries and returns the `i^th` best location, where `i` is the number of times this method has been invoked (including this invocation).



**Example 1:**
    
    
    **Input**
    ["SORTracker", "add", "add", "get", "add", "get", "add", "get", "add", "get", "add", "get", "get"]
    [[], ["bradford", 2], ["branford", 3], [], ["alps", 2], [], ["orland", 2], [], ["orlando", 3], [], ["alpine", 2], [], []]
    **Output**
    [null, null, null, "branford", null, "alps", null, "bradford", null, "bradford", null, "bradford", "orland"]
    
    **Explanation**
    SORTracker tracker = new SORTracker(); // Initialize the tracker system.
    tracker.add("bradford", 2); // Add location with name="bradford" and score=2 to the system.
    tracker.add("branford", 3); // Add location with name="branford" and score=3 to the system.
    tracker.get();              // The sorted locations, from best to worst, are: branford, bradford.
                                // Note that branford precedes bradford due to its **higher score** (3 > 2).
                                // This is the 1^st time get() is called, so return the best location: "branford".
    tracker.add("alps", 2);     // Add location with name="alps" and score=2 to the system.
    tracker.get();              // Sorted locations: branford, alps, bradford.
                                // Note that alps precedes bradford even though they have the same score (2).
                                // This is because "alps" is **lexicographically smaller** than "bradford".
                                // Return the 2^nd best location "alps", as it is the 2^nd time get() is called.
    tracker.add("orland", 2);   // Add location with name="orland" and score=2 to the system.
    tracker.get();              // Sorted locations: branford, alps, bradford, orland.
                                // Return "bradford", as it is the 3^rd time get() is called.
    tracker.add("orlando", 3);  // Add location with name="orlando" and score=3 to the system.
    tracker.get();              // Sorted locations: branford, orlando, alps, bradford, orland.
                                // Return "bradford".
    tracker.add("alpine", 2);   // Add location with name="alpine" and score=2 to the system.
    tracker.get();              // Sorted locations: branford, orlando, alpine, alps, bradford, orland.
                                // Return "bradford".
    tracker.get();              // Sorted locations: branford, orlando, alpine, alps, bradford, orland.
                                // Return "orland".
    

**Constraints:**

  * `name` consists of lowercase English letters, and is unique among all locations.
  * `1 <= name.length <= 10`
  * `1 <= score <= 10^5`
  * At any time, the number of calls to `get` does not exceed the number of calls to `add`.
  * At most `4 * 10^4` calls **in total** will be made to `add` and `get`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2102_SequentiallyOrdinalRankTracker_Approach1_test.py`](../../../../../../test/python/heaps/lc_2102_sequentially_ordinal_rank_tracker/Solution2102_SequentiallyOrdinalRankTracker_Approach1_test.py) · [`Solution2102_SequentiallyOrdinalRankTracker_Approach2_test.py`](../../../../../../test/python/heaps/lc_2102_sequentially_ordinal_rank_tracker/Solution2102_SequentiallyOrdinalRankTracker_Approach2_test.py)

### 🐍 Python 1: Sequentially Ordinal Rank Tracker — Heap & Ordered Set Optimization for Dynamic Ranking. — [`Solution2102_SequentiallyOrdinalRankTracker_Approach1.py`](./Solution2102_SequentiallyOrdinalRankTracker_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/sequentially-ordinal-rank-tracker/solutions/8157162/)_

```python
from sortedcontainers import SortedList

class SORTracker:

    def __init__(self):
        self.cnt = 0 
        self.data = SortedList()

    def add(self, location: str, score: int) -> None:
        self.data.add((-score, location))

    def get(self) -> str:
        _, location = self.data[self.cnt]
        self.cnt+= 1
        return location
```

### 🐍 Python 2: Maintaining Dynamic Rankings with Two Heaps | Python — [`Solution2102_SequentiallyOrdinalRankTracker_Approach2.py`](./Solution2102_SequentiallyOrdinalRankTracker_Approach2.py)

#### 📝 Explanation

**Intuition**

We need to maintain the top `i` best locations, where `i` is the number of `get()` calls so far. Each `get()` must return the i-th best location overall, so we must always have the current top `i` locations readily available.

When a new location is added, if it belongs in the top `i`, it pushes out the worst of those top `i`, which must go back to the rest. To manage this efficiently, we use two heaps:

* **Min-heap** to store the current top `i` locations (with the *worst* among them at the top).
* **Max-heap** for all remaining locations (with the *best* among them at the top).

This setup lets us balance the two heaps to maintain the correct top `i` at all times.

---

**Approach**

* On `add()`, push to `minheap`, then rebalance by moving the worst from `minheap` to `maxheap` if needed.
* On `get()`, move the best from `maxheap` to `minheap` and return the top of `minheap`.

---

**Complexity**

* **Time:** O(log n) per `add()` and `get()`
* **Space:** O(n)

---

_Explanation source: [original post](https://leetcode.com/problems/sequentially-ordinal-rank-tracker/solutions/6917143/)_

```python
class MaxString:
    def __init__(self, s):
        self.s = s

    def __lt__(self, other):
        return self.s > other.s # reverse lex order for minheap


class SORTracker:
    def __init__(self):
        self.maxheap = [] # to get the next best location
        self.minheap = [] # to reinsert the worst top i location back into maxheap

    def add(self, name: str, score: int) -> None:
        _, name, score = heapq.heappushpop(self.minheap, ((score, MaxString(name)), name, score))
        heapq.heappush(self.maxheap, ((-score, name), name, score))

    def get(self) -> str:
        _, name, score = heapq.heappop(self.maxheap)
        heapq.heappush(self.minheap, ((score, MaxString(name)), name, score))
        return name
```
