<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2940 — Find Building Where Alice and Bob Can Meet

### *Trees & Tries · Array, Binary Search, Stack, Binary Indexed Tree, Segment Tree, Heap (Priority Queue), Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2940** | 🔴 Hard | Array, Binary Search, Stack, Binary Indexed Tree, Segment Tree, Heap (Priority Queue), Monotonic Stack | [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1.java`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1.java) · [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2.java`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2.java) · [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3.java`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `heights` of positive integers, where `heights[i]` represents the height of the `i^th` building.

If a person is in building `i`, they can move to any other building `j` if and only if `i < j` and `heights[i] < heights[j]`.

You are also given another array `queries` where `queries[i] = [a_i, b_i]`. On the `i^th` query, Alice is in building `a_i` while Bob is in building `b_i`.

Return _an array_ `ans` _where_ `ans[i]` _is**the index of the leftmost building** where Alice and Bob can meet on the_ `i^th` _query_. _If Alice and Bob cannot move to a common building on query_ `i`, _set_ `ans[i]` _to_ `-1`.

**Example 1:**
    
    
    **Input:** heights = [6,4,8,5,2,7], queries = [[0,1],[0,3],[2,4],[3,4],[2,2]]
    **Output:** [2,5,-1,5,2]
    **Explanation:** In the first query, Alice and Bob can move to building 2 since heights[0] < heights[2] and heights[1] < heights[2]. 
    In the second query, Alice and Bob can move to building 5 since heights[0] < heights[5] and heights[3] < heights[5]. 
    In the third query, Alice cannot meet Bob since Alice cannot move to any other building.
    In the fourth query, Alice and Bob can move to building 5 since heights[3] < heights[5] and heights[4] < heights[5].
    In the fifth query, Alice and Bob are already in the same building.  
    For ans[i] != -1, It can be shown that ans[i] is the leftmost building where Alice and Bob can meet.
    For ans[i] == -1, It can be shown that there is no building where Alice and Bob can meet.
    

**Example 2:**
    
    
    **Input:** heights = [5,3,8,2,6,1,4,6], queries = [[0,7],[3,5],[5,2],[3,0],[1,6]]
    **Output:** [7,6,-1,4,6]
    **Explanation:** In the first query, Alice can directly move to Bob's building since heights[0] < heights[7].
    In the second query, Alice and Bob can move to building 6 since heights[3] < heights[6] and heights[5] < heights[6].
    In the third query, Alice cannot meet Bob since Bob cannot move to any other building.
    In the fourth query, Alice and Bob can move to building 4 since heights[3] < heights[4] and heights[0] < heights[4].
    In the fifth query, Alice can directly move to Bob's building since heights[1] < heights[6].
    For ans[i] != -1, It can be shown that ans[i] is the leftmost building where Alice and Bob can meet.
    For ans[i] == -1, It can be shown that there is no building where Alice and Bob can meet.
    
    

**Constraints:**

  * `1 <= heights.length <= 5 * 10^4`
  * `1 <= heights[i] <= 10^9`
  * `1 <= queries.length <= 5 * 10^4`
  * `queries[i] = [a_i, b_i]`
  * `0 <= a_i, b_i <= heights.length - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1.java`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1.java)

```java
import java.util.*;

public class Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1 {

    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        List<Pair<Integer, Integer>> monoStack = new ArrayList<>();
        int[] result = new int[queries.length];
        Arrays.fill(result, -1);
        List<List<Pair<Integer, Integer>>> newQueries = new ArrayList<>(
            heights.length
        );

        for (int i = 0; i < heights.length; i++) {
            newQueries.add(new ArrayList<>());
        }

        for (int i = 0; i < queries.length; i++) {
            int a = queries[i][0];
            int b = queries[i][1];
            if (a > b) {
                int temp = a;
                a = b;
                b = temp;
            }
            if (heights[b] > heights[a] || a == b) {
                result[i] = b;
            } else {
                newQueries.get(b).add(new Pair<>(heights[a], i));
            }
        }

        for (int i = heights.length - 1; i >= 0; i--) {
            int monoStackSize = monoStack.size();
            for (Pair<Integer, Integer> pair : newQueries.get(i)) {
                int position = search(pair.getKey(), monoStack);
                if (position < monoStackSize && position >= 0) {
                    result[pair.getValue()] = monoStack
                        .get(position)
                        .getValue();
                }
            }

            while (
                !monoStack.isEmpty() &&
                monoStack.get(monoStack.size() - 1).getKey() <= heights[i]
            ) {
                monoStack.remove(monoStack.size() - 1);
            }

            monoStack.add(new Pair<>(heights[i], i));
        }

        return result;
    }

    private int search(int height, List<Pair<Integer, Integer>> monoStack) {
        int left = 0;
        int right = monoStack.size() - 1;
        int ans = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (monoStack.get(mid).getKey() > height) {
                ans = Math.max(ans, mid);
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2.java`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2.java)

```java
import java.util.*;

public class Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2 {

    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        List<List<List<Integer>>> storeQueries = new ArrayList<>(
            heights.length
        );
        for (int i = 0; i < heights.length; i++) storeQueries.add(
            new ArrayList<>()
        );
        PriorityQueue<List<Integer>> maxIndex = new PriorityQueue<>(
            (a, b) -> a.get(0) - b.get(0)
        );
        int[] result = new int[queries.length];
        Arrays.fill(result, -1);

        //Store the mappings for all queries in storeQueries.
        for (int currQuery = 0; currQuery < queries.length; currQuery++) {
            int a = queries[currQuery][0], b = queries[currQuery][1];
            if (a < b && heights[a] < heights[b]) {
                result[currQuery] = b;
            } else if (a > b && heights[a] > heights[b]) {
                result[currQuery] = a;
            } else if (a == b) {
                result[currQuery] = a;
            } else {
                storeQueries
                    .get(Math.max(a, b))
                    .add(
                        Arrays.asList(
                            Math.max(heights[a], heights[b]),
                            currQuery
                        )
                    );
            }
        }

        //If the priority queue's minimum pair value is less than the current index of height, it is an answer to the query.
        for (int index = 0; index < heights.length; index++) {
            while (
                !maxIndex.isEmpty() && maxIndex.peek().get(0) < heights[index]
            ) {
                result[maxIndex.peek().get(1)] = index;
                maxIndex.poll();
            }
            // Push the with their maximum index as the current index in the priority queue.
            for (List<Integer> element : storeQueries.get(index)) {
                maxIndex.offer(element);
            }
        }
        return result;
    }
}
```

### 💡 Approach 3: Leftmost Building Queries | ✅Optimal Solution | C++ | Java | Python | JavaScript — [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3.java`](./Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3.java)

#### 📝 Explanation

**⬆️Upvote if it helps ⬆️**

---

**Connect with me on Linkedin [Bijoy Sing]**

---

**Intuition**

- The problem requires us to find the leftmost building where Alice and Bob can meet, considering the constraints on building heights.

**Approach**

- Preprocess the queries and handle simple cases where Alice can directly move to Bob's building.
- For complex cases, use a deferred query list and a min-heap to process them efficiently as we traverse through the buildings.
- Let’s walk through an example to understand how the solution works step-by-step.

**Problem Recap**

You are given an array of buildings with their respective heights. For each query, you are given two buildings: Alice is at one building, and Bob is at the other. The task is to find the **leftmost building** where both Alice and Bob can move to. Alice can only move to a building on the right if its height is greater than hers, and similarly for Bob.

**Example**

**Heights of buildings**: `[6, 4, 8, 5, 2, 7]`

**Queries**: `[[0, 1], [0, 3], [2, 4], [3, 4], [2, 2]]`

**Step-by-Step Execution**

1. **Query 1**: `[0, 1]`
    - Alice is at building 0, Bob is at building 1.
    - `heights[0] = 6`, `heights[1] = 4`.
    - Alice can move right to building 2 since `heights[0] < heights[2] = 8`, and Bob can also move to building 2.
    - Therefore, the answer for this query is **2** because building 2 is the leftmost building both can reach.

2. **Query 2**: `[0, 3]`
    - Alice is at building 0, Bob is at building 3.
    - `heights[0] = 6`, `heights[3] = 5`.
    - Alice can move right to building 2 or building 5 (since `heights[0] < heights[2]` and `heights[0] < heights[5]`).
    - Bob can also move to building 5 since `heights[3] < heights[5] = 7`.
    - Therefore, the answer for this query is **5**.

3. **Query 3**: `[2, 4]`
    - Alice is at building 2, Bob is at building 4.
    - `heights[2] = 8`, `heights[4] = 2`.
    - Alice cannot move to any other building because there is no building with a height greater than 8 on the right.
    - Thus, **Alice cannot meet Bob**, and the answer for this query is **-1**.

4. **Query 4**: `[3, 4]`
    - Alice is at building 3, Bob is at building 4.
    - `heights[3] = 5`, `heights[4] = 2`.
    - Alice can move right to building 5 (`heights[3] < heights[5] = 7`), and Bob can also move right to building 5.
    - Therefore, the answer for this query is **5**.

5. **Query 5**: `[2, 2]`
    - Alice and Bob are at the same building (building 2).
    - Since they are already at the same place, they can meet without moving.
    - Therefore, the answer for this query is **2**.

**Final Result**

For the queries `[[0, 1], [0, 3], [2, 4], [3, 4], [2, 2]]`, the result is:

**Explanation of the Approach**

1. **Preprocessing Queries**: For each query, if Alice and Bob can already meet at their respective buildings (either because they are in the same building or the conditions are met), we immediately assign the result for that query. Otherwise, we defer the query for later processing using a list of deferred queries.

2. **Heap Usage**: We use a priority queue (min-heap) to store the queries that need to be processed. The queries are processed in order of height, ensuring that as we traverse through the buildings, we efficiently check the conditions for each query.

3. **Efficient Processing**: The heap helps us quickly find the leftmost building that both Alice and Bob can move to, making the solution more efficient than a brute-force approach.

This approach ensures that the solution works within the problem's constraints and handles large inputs efficiently.

**Complexity**

- Time complexity: $$O(n \log n + q \log n)$$
- Space complexity: $$O(n + q)$$

**If you have any questions or need further clarification, feel free to drop a comment! 😊**

_Explanation source: [original post](https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/solutions/6172580/)_

```java
import java.util.*;

public class Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3 {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        int n = heights.length, q = queries.length;
        int[] result = new int[q];
        Arrays.fill(result, -1);
        List<List<int[]>> deferred = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            deferred.add(new ArrayList<>());
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        for (int i = 0; i < q; ++i) {
            int a = queries[i][0], b = queries[i][1];
            if (a > b) {
                int temp = a;
                a = b;
                b = temp;
            }
            if (a == b || heights[a] < heights[b]) result[i] = b;
            else deferred.get(b).add(new int[]{heights[a], i});
        }

        for (int i = 0; i < n; ++i) {
            for (int[] query : deferred.get(i)) pq.add(query);
            while (!pq.isEmpty() && pq.peek()[0] < heights[i]) {
                result[pq.poll()[1]] = i;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2940_find_building_where_alice_and_bob_can_meet/java/Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach1Test.java)
- [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2940_find_building_where_alice_and_bob_can_meet/java/Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2Test.java)
- [`Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2940_find_building_where_alice_and_bob_can_meet/java/Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
