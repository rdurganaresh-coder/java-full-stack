<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1851 — Minimum Interval to Include Each Query

### *Heaps & Priority Queues · Array, Binary Search, Sweep Line, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1851** | 🔴 Hard | Array, Binary Search, Sweep Line, Sorting, Heap (Priority Queue) | [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach1.java`](./Solution1851_MinimumIntervalToIncludeEachQuery_Approach1.java) · [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach2.java`](./Solution1851_MinimumIntervalToIncludeEachQuery_Approach2.java) · [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach3.java`](./Solution1851_MinimumIntervalToIncludeEachQuery_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-interval-to-include-each-query/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `intervals`, where `intervals[i] = [left_i, right_i]` describes the `i^th` interval starting at `left_i` and ending at `right_i` **(inclusive)**. The **size** of an interval is defined as the number of integers it contains, or more formally `right_i - left_i + 1`.

You are also given an integer array `queries`. The answer to the `j^th` query is the **size of the smallest interval** `i` such that `left_i <= queries[j] <= right_i`. If no such interval exists, the answer is `-1`.

Return _an array containing the answers to the queries_.

**Example 1:**
    
    
    **Input:** intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5]
    **Output:** [3,3,1,4]
    **Explanation:** The queries are processed as follows:
    - Query = 2: The interval [2,4] is the smallest interval containing 2. The answer is 4 - 2 + 1 = 3.
    - Query = 3: The interval [2,4] is the smallest interval containing 3. The answer is 4 - 2 + 1 = 3.
    - Query = 4: The interval [4,4] is the smallest interval containing 4. The answer is 4 - 4 + 1 = 1.
    - Query = 5: The interval [3,6] is the smallest interval containing 5. The answer is 6 - 3 + 1 = 4.
    

**Example 2:**
    
    
    **Input:** intervals = [[2,3],[2,5],[1,8],[20,25]], queries = [2,19,5,22]
    **Output:** [2,-1,4,6]
    **Explanation:** The queries are processed as follows:
    - Query = 2: The interval [2,3] is the smallest interval containing 2. The answer is 3 - 2 + 1 = 2.
    - Query = 19: None of the intervals contain 19. The answer is -1.
    - Query = 5: The interval [2,5] is the smallest interval containing 5. The answer is 5 - 2 + 1 = 4.
    - Query = 22: The interval [20,25] is the smallest interval containing 22. The answer is 25 - 20 + 1 = 6.
    

**Constraints:**

  * `1 <= intervals.length <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `intervals[i].length == 2`
  * `1 <= left_i <= right_i <= 10^7`
  * `1 <= queries[j] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊 — [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach1.java`](./Solution1851_MinimumIntervalToIncludeEachQuery_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

For each query q, we need the smallest interval [l, r] such that:

Instead of checking all intervals for every query ❌, we process everything in a sorted and incremental way.

---
**🔑 Key Idea**

> As queries increase, keep adding relevant intervals and always pick the smallest valid one using a min-heap.
---

**🚀 Approach**

Step 1: Sort Intervals by Start

👉 So we can add intervals in order as queries grow

---
Step 2: Sort Queries with Index
We store:

Then sort by query value.

👉 This lets us process queries from small → large while still returning answers in original order.

---
Step 3: Use Min Heap (Priority Queue)
Heap stores:

Sorted by:

👉 So top of heap = smallest interval

---
Step 4: Process Each Query
For each query q:

---

✅ Add valid intervals

👉 These are candidates that might cover q

---
❌ Remove invalid intervals

👉 These intervals cannot cover q

---
**🎯 Answer**

Now heap contains only:

So:

If heap empty → -1

---
**⚡ Why This Works**

* Intervals are added only once
* Invalid ones are removed once
* Heap always gives smallest valid interval

👉 Efficient + optimal

---
**⏱️ Complexity**

* Sorting:

* Heap operations:

    👉 Overall:

---
**🧠 One-Line Idea**

>Sweep queries from left to right, maintain all valid intervals in a min-heap, and always pick the smallest one.

---
**✨ Why This is Optimal**

* Avoids checking all intervals for each query ❌
* Uses heap to always get best answer in O(log n) ✅
* Each interval is:
    * added once
    * removed once

_Explanation source: [original post](https://leetcode.com/problems/minimum-interval-to-include-each-query/solutions/7700523/)_

```java
import java.util.*;

public class Solution1851_MinimumIntervalToIncludeEachQuery_Approach1 {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int lenInt = intervals.length;
        int lenQue = queries.length;

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int ind = 0;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        
        int[][] queInd = new int[lenQue][2];
        for(int i = 0; i < lenQue; i++){
            queInd[i][0] = queries[i];
            queInd[i][1] = i;
        }
        
        int[] ans = new int[lenQue];
        Arrays.sort(queInd, (a, b) -> a[0] - b[0]);
        for(int i = 0;i < lenQue;i++){
            
            int val = queInd[i][0];
            while(ind < lenInt && intervals[ind][0] <= val){
                pq.offer(new int[]{intervals[ind][0], intervals[ind][1], 
                    intervals[ind][1]-intervals[ind][0]+1 });
                ind++;
            }
            
            while(!pq.isEmpty() && pq.peek()[1] < val) pq.poll();
            
            ans[queInd[i][1]] = pq.isEmpty() ? -1 : pq.peek()[2];
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Minimum Interval to Include Each Query — Sorting + Two Pointers + Min Heap — [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach2.java`](./Solution1851_MinimumIntervalToIncludeEachQuery_Approach2.java)

#### 📝 Explanation

**Intuition**

For each query, we need to find the smallest interval that contains it.

An interval `[start, end]` contains a query `x` if:

Checking every interval for every query would take `O(n * m)`, which can be too slow.

To optimize this, we:

1. Sort intervals by their starting point.
2. Sort queries while keeping their original indices.
3. Process queries from smallest to largest.
4. Use a min-heap to store intervals whose `start <= query`, ordered by interval length.
5. Remove intervals whose `end < query`, because they cannot contain the current query.
6. The interval at the top of the heap is then the smallest valid interval for that query.

Because the queries are processed in sorted order, the interval pointer only moves forward and each interval is added to the heap at most once.

**Approach**

First, sort the intervals by their starting point:

For every query, store:

This allows us to process queries in sorted order while still putting the answers in their original positions.

Then sort `qInd` by the query value.

We use a min-heap:

Each heap element contains:

and the heap is ordered by `length`.

For every sorted query:

**1. Add possible intervals**

Add every interval whose starting point is less than or equal to the query:

These intervals are candidates because they have already started by the time we reach the query.

**2. Remove invalid intervals**

An interval cannot contain the query if its ending point is smaller than the query:

**3. Get the smallest valid interval**

Since the priority queue is ordered by interval length, its top element is the smallest valid interval:

The original index stored in `qInd[j][1]` ensures that the answer is placed at the correct position.

**Complexity**

* **Time complexity:** `O(n log n + m log m + (n + m) log n)`, which simplifies to **`O((n + m) log n + m log m)`**.

  * Sorting intervals: `O(n log n)`
  * Sorting queries: `O(m log m)`
  * Each interval is added to and removed from the heap at most once: `O(n log n)`
  * Each query performs at most heap operations: `O(m log n)`

* **Space complexity:** **`O(n + m)`**

  * Priority queue can contain up to `n` intervals.
  * `qInd` requires `O(m)`.
  * `ans` requires `O(m)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-interval-to-include-each-query/solutions/8538821/)_

```java
import java.util.*;

public class Solution1851_MinimumIntervalToIncludeEachQuery_Approach2 {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int m = queries.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> pq= new PriorityQueue<>((a,b)-> Integer.compare(a[2],b[2]));
        int[][] qInd= new int[m][2];
        for(int i=0; i<m; i++){
            qInd[i][0]=queries[i];
            qInd[i][1]=i;
        }
        Arrays.sort(qInd, (a, b) -> Integer.compare(a[0], b[0]));
        int[] ans= new int[m];
        Arrays.fill(ans, -1);
        int i=0;
        for(int j=0; j<m; j++){
            int val = qInd[j][0];
            while(i<n && intervals[i][0]<=val){
                pq.offer(new int[]{intervals[i][0], intervals[i][1], intervals[i][1]-intervals[i][0]+1});
                i++;
            }
            while(!pq.isEmpty() && pq.peek()[1]<val){
                pq.poll();
            }
            ans[qInd[j][1]]= pq.isEmpty()? -1: pq.peek()[2];
        }
        return ans;
    }
}
```

### 💡 Approach 3: Easy Approach and Easy to Understand 😊😊 — [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach3.java`](./Solution1851_MinimumIntervalToIncludeEachQuery_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

We want, for each query q, the smallest interval [l, r] such that:

Instead of checking every interval for every query (which is slow), your idea is:
>Process intervals in a smart order and assign answers to all valid queries at once.
---
**🔑 Key Observations**

1. Smaller intervals are always better
If multiple intervals cover a query:
👉 we want the one with minimum length
So:

---
2. Process intervals from smallest → largest
You sort intervals based on:

    Which is equivalent to sorting by:

    👉 So smallest intervals come first
    👉 First assignment = always optimal
---
3. Handle queries efficiently
    * Store queries in sorted order
    * Maintain only unanswered queries
    * Once a query gets an answer → remove it
---
**🚀 Approach**

Step 1: Sort intervals by size

So we guarantee:
> First valid interval assigned to a query = minimum answer
---
Step 2: Map queries to original indices
Because queries can repeat:

---
Step 3: Sort unique queries
We keep a sorted list:

---
Step 4: For each interval [l, r]
Use binary search to find:
* st → last index < l
* ed → first index > r

So valid queries lie in:

---
Step 5: Assign answers
For all queries in range:

Then:
👉 Remove these queries from list
(because they already got best possible answer)

---
Step 6: Early Stop
If no queries remain:

---
**⚡ Why This Works**

* Intervals processed in increasing size → guarantees optimal answer
* Binary search → fast range detection
* Removing queries → avoids redundant work
---
**⏱️ Complexity**

* Sorting intervals: O(n log n)
* Sorting queries: O(q log q)
* Binary search per interval: O(log q)
* Each query removed once

👉 Overall:

---
**🧠 One-Line Idea**

>Sort intervals by size and greedily assign answers to all queries they cover, removing queries once answered.

---
**✨ What Makes Your Approach Unique**

Most solutions use:
* Min Heap (Priority Queue)

But your approach:
* ❌ No heap
* ✅ Pure sorting + binary search + greedy

That’s elegant and interview-friendly.

_Explanation source: [original post](https://leetcode.com/problems/minimum-interval-to-include-each-query/solutions/7700434/)_

```java
import java.util.*;

public class Solution1851_MinimumIntervalToIncludeEachQuery_Approach3 {
    HashMap<Integer, List<Integer>> map;
    public int[] minInterval(int[][] intervals, int[] queries) {
        int lenInt = intervals.length;
        int lenQue = queries.length;

        Arrays.sort(intervals, (a, b) -> {
            return Integer.compare(
                    (a[1] - a[0]),
                    (b[1] - b[0])
            );
        });

        map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int i = 0;i < lenQue;i++){
            if(!map.containsKey(queries[i])){
                list.add(queries[i]);
                map.put(queries[i], new ArrayList<>());
            }
            map.get(queries[i]).add(i);
        }

        int[] ans = new int[lenQue];
        Arrays.fill(ans,-1);
        Collections.sort(list);
        for(int[] prd: intervals){
            int st = binaryS1(list, prd[0], 0, list.size()-1);
            int ed = binaryS2(list, prd[1], 0, list.size()-1);

            if(st+1 == ed) continue;
            int gp = prd[1] - prd[0]+1;
            makeCng(ans, list, gp, st, ed);
            if(list.isEmpty()) break;
        }

        return ans;
    }

    public void makeCng(int[] ans, List<Integer> lst, int gp, int st, int ed){

        int tmpSt = st+1;
        while(tmpSt < ed){
            int val = lst.get(tmpSt);
            for(int ele: map.get(val)){
                ans[ele] = gp;
            }
            tmpSt++;
        }

        ed--;
        while(ed > st){
            lst.remove(ed);
            ed--;
        }
    }

    public int binaryS1(List<Integer> list, int tar, int st, int ed){
        while(st <= ed){
            int mid = (st+ed)/2;

            if(list.get(mid) < tar) st = mid+1;
            else ed = mid-1;
        }

        return st-1;
    }

    public int binaryS2(List<Integer> list, int tar, int st, int ed){
        while(st <= ed){
            int mid = (st+ed)/2;
            if(list.get(mid) <= tar) st = mid+1;
            else ed = mid-1;
        }

        return st;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1851_minimum_interval_to_include_each_query/java/Solution1851_MinimumIntervalToIncludeEachQuery_Approach1Test.java)
- [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1851_minimum_interval_to_include_each_query/java/Solution1851_MinimumIntervalToIncludeEachQuery_Approach2Test.java)
- [`Solution1851_MinimumIntervalToIncludeEachQuery_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1851_minimum_interval_to_include_each_query/java/Solution1851_MinimumIntervalToIncludeEachQuery_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
