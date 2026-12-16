<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3362 — Zero Array Transformation III

### *Heaps & Priority Queues · Array, Two Pointers, Greedy, Sorting, Heap (Priority Queue), Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3362** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting, Heap (Priority Queue), Prefix Sum | [`Solution3362_ZeroArrayTransformationIii_Approach1.java`](./Solution3362_ZeroArrayTransformationIii_Approach1.java) · [`Solution3362_ZeroArrayTransformationIii_Approach2.java`](./Solution3362_ZeroArrayTransformationIii_Approach2.java) · [`Solution3362_ZeroArrayTransformationIii_Approach3.java`](./Solution3362_ZeroArrayTransformationIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/zero-array-transformation-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a 2D array `queries` where `queries[i] = [l_i, r_i]`.

Each `queries[i]` represents the following action on `nums`:

  * Decrement the value at each index in the range `[l_i, r_i]` in `nums` by **at most****** 1.
  * The amount by which the value is decremented can be chosen **independently** for each index.



A **Zero Array** is an array with all its elements equal to 0.

Return the **maximum** number of elements that can be removed from `queries`, such that `nums` can still be converted to a **zero array** using the _remaining_ queries. If it is not possible to convert `nums` to a **zero array** , return -1.

**Example 1:**

**Input:** nums = [2,0,2], queries = [[0,2],[0,2],[1,1]]

**Output:** 1

**Explanation:**

After removing `queries[2]`, `nums` can still be converted to a zero array.

  * Using `queries[0]`, decrement `nums[0]` and `nums[2]` by 1 and `nums[1]` by 0.
  * Using `queries[1]`, decrement `nums[0]` and `nums[2]` by 1 and `nums[1]` by 0.



**Example 2:**

**Input:** nums = [1,1,1,1], queries = [[1,3],[0,2],[1,3],[1,2]]

**Output:** 2

**Explanation:**

We can remove `queries[2]` and `queries[3]`.

**Example 3:**

**Input:** nums = [1,2,3,4], queries = [[0,3]]

**Output:** -1

**Explanation:**

`nums` cannot be converted to a zero array even after using all the queries.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= l_i <= r_i < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3362_ZeroArrayTransformationIii_Approach1.java`](./Solution3362_ZeroArrayTransformationIii_Approach1.java)

```java
import java.util.*;

public class Solution3362_ZeroArrayTransformationIii_Approach1 {

    public int maxRemoval(int[] nums, int[][] queries) {
        Arrays.sort(queries, (a, b) -> a[0] - b[0]);
        PriorityQueue<Integer> heap = new PriorityQueue<>(
            Collections.reverseOrder()
        );
        int[] deltaArray = new int[nums.length + 1];
        int operations = 0;

        for (int i = 0, j = 0; i < nums.length; i++) {
            operations += deltaArray[i];
            while (j < queries.length && queries[j][0] == i) {
                heap.offer(queries[j][1]);
                j++;
            }
            while (
                operations < nums[i] && !heap.isEmpty() && heap.peek() >= i
            ) {
                operations += 1;
                deltaArray[heap.poll() + 1] -= 1;
            }
            if (operations < nums[i]) {
                return -1;
            }
        }
        return heap.size();
    }
}
```

### 💡 Approach 2: Priority Queues In-Depth |✅With Images |🧐 Idea Behind Solution [C++/Python/Java] — [`Solution3362_ZeroArrayTransformationIii_Approach2.java`](./Solution3362_ZeroArrayTransformationIii_Approach2.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- We're given an array `nums` and some `queries`
- For each query :
    - We've two numbers `l` & `r`
    - We can decrement the value of any set of numbers in the range `[l, r]` by atmost 1.
    - We can independently choose what elements we want to decrement in the range `[l, r]` for each query.
- We need to check the minimum number of queries in which we can convert all the numbers of the `nums` array into 0.
- And return the number of queries that are extra / the number of queries without using which we could still turn the complete array into 0's.
- **For example :** for `nums = [1,0,1]`, `queries = [[0,2],[0,1],[1,2]]`
- Here is how our setup looks like for the query

- So on executing the first query :

- As we can see that on deducing the numbers within the first query, we could turn the entire `nums` array into 0's.
- We **need not use** the **2nd** and **3rd** queries here as the **first query alone was enough** to convert the array into a zero array.
- Therefore the **final answer is 2** (2 extra queries).
---
**🚀 Using Priority Queue**

- For anyone who's unaware with the basics of heaps, kindly read this blog first : [All About Priority Queues](https://leetcode.com/discuss/post/6533263/all-about-priority-queues-or-heaps-by-sa-3pd3/)
- Let's go through the **7 step** approach here now.
**1️⃣ Step 1 → Sorting Queries & Initializing Heaps**

- We firstly sort the queries in **increasing order** as this will be later useful for maintaining the **ordering of the queries** when we add them into our heaps.
- We then initializa a max heap `available` and a min heap `assigned` :
    - `available` **:** It's used to store the queries that have the **latest deadlines first** and then queries with **tight deadlines** later. Its basically used to store queries in state : "**Use these queries now or their deadline will pass**"
    - `assigned` **:** It's used to store the queries we've committed to in the past. Its basically used to store queries in state : "**Their Time's Passing You Can't Use Them Now**".
- We use 2 variables in this approach.
    - `count` : To count the **minimum number of queries required** to turn the array into a zero array.
    - `time` : To track the **current time** that we're on while traversing through the `queries`.
---
**2️⃣ Step 2 → Traversing over `nums`**

- We now run a for loop on `nums` where at each `time` we need to remove exactly `nums[time]` items from the remaining queries.
---
**3️⃣ Step 3 → Removing Old Queries**

- For the queries present in `assigned` who's deadline has already passed, we now remove them as we failed to meet their deadline & they're **invalid** now.
---
**4️⃣ Step 4 → Adding New Available Queries**

- All the queries which have a `start time <= time`, we now push them into `available` as they're ready for us to use now.
---
**5️⃣ Step 5 → Greedily Assign Queries**

- We keep assigning the latest deadline tasks from `available` now until we've made atleast `nums[time]` removals or run out of options.
- Why `available.top() >= time` ?
Ans.) We make sure that the deadline of the query hasn't passed already.
- Why do we pick the max heap top?
- Picking the **largest ranging queries** first is the best option here as we need to cover the **maximum range in minimum number of queries**, while saving the queries with tighter deadlines for the end will be useful to include **uncovered shorter ranges**.
- We also keep incrementing `count` as we use queries along the way (to track minimum queries required).
---
**6️⃣ Step 6 → Checking if we can assign `nums[time]`**

- As I mentioned in step 2 earlier,
>- We now run a for loop on `nums` where at each `time` we need to remove exactly `nums[time]` items from the remaining queries.
- So we simply check here if assigning `nums[time]` tasks at `time` is even possible here?
- If not then we `return -1`.
---
**7️⃣ Step 7 → Final Result**

- We simply use the formula `Extra Queries = Total Queries - Minimum Queries Required`, here to count the **number of extra queries** present.
---
**🧐 How to Come Up With This Approach?**

- The **first** observation that we should make is reframing the question.
- We're asked for the extra queries, which would be quite tough to find if we directly start looking for the extra queries provided.
- But what if we think of it like, the **queries which are not included in the minimum number of queries** we need are basically extra queries aren't they?
- So now it becomes a simpler task for us to look for the **minimum number of queries required**.
- **Secondly**, as the queries with maximum range will cover most of the array, using them would be better than using other queries over the range, so sorting would be optimal here.
- What I mean basically is that using a query `[0, 4]` is much better than using `[[0,2], [1,2], [3,4]]`, as we do the same task or cover the same range of elements in much lesser queries.
- **Thirdly**, As we need to keep a track of what queries we can use or have used in the past based on the query deadlines in order, what if we use heaps?
- What would be a better way of **ordering your queries** in increasing / decreasing order than heaps.
- Using multiset works here as well but the approach I shifted my mind to was using min max heaps.
- Once we're clear with **finding minimum number of queries required** and **using heaps**, we just need to focus on query deadlines and check how we can find the minimum queries by computing over the **query deadlines**.
---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iii/solutions/6768535/)_

```java
import java.util.*;

public class Solution3362_ZeroArrayTransformationIii_Approach2 {
    public int maxRemoval(int[] nums, int[][] queries) {
        Arrays.sort(queries, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> available = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> assigned = new PriorityQueue<>();
        int count = 0;
        for (int time = 0, k = 0; time < nums.length; time++) {
            while (!assigned.isEmpty() && assigned.peek() < time)
                assigned.poll();
            while (k < queries.length && queries[k][0] <= time)
                available.add(queries[k++][1]);
            while (assigned.size() < nums[time]
                   && !available.isEmpty()
                   && available.peek() >= time) {
                assigned.add(available.poll());
                count++;
            }
            if (assigned.size() < nums[time])
                return -1;
        }
        return queries.length - count;
    }
}
```

### 💡 Approach 3: CPP / JAVA ||🫅Greedy ||👍100% beats ||😊easy to understand — [`Solution3362_ZeroArrayTransformationIii_Approach3.java`](./Solution3362_ZeroArrayTransformationIii_Approach3.java)

#### 📝 Explanation

**Intuition**

To determine the **maximum number of queries** that can be removed from a list of operations such that every element in the array `nums` becomes zero or less, we need to simulate decrementing the values with overlapping operations.

---
**Approach**

- Each query `[l, r]` means all elements from `nums[l]` to `nums[r]` can be decremented by 1.
- We simulate the application of the operations using a line sweep technique:
  - Track query start positions and add the end indices to a max-heap.
  - For each position `i`, count how many queries are active (affecting `nums[i]`).
  - If at any point, `nums[i]` > number of available decrements, then it’s impossible and return `-1`.
- The heap size at the end tells us how many queries were not used.

---
**Complexity**

- Time complexity: $$O(n \log q)$$ where \( n \) is the size of `nums` and \( q \) is the number of queries.
- Space complexity: $$O(n + q)$$

---

---

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-iii/solutions/6768557/)_

```java
import java.util.*;

public class Solution3362_ZeroArrayTransformationIii_Approach3 {
    public static int maxRemoval(int[] nums, int[][] queries) {
        int n = nums.length, q = queries.length;
        List<List<Integer>> qEnd = new ArrayList<>();
        for (int i = 0; i < n; i++) qEnd.add(new ArrayList<>());
        for (int[] query : queries) {
            qEnd.get(query[0]).add(query[1]);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int[] cntQ = new int[n + 1];
        int dec = 0;

        for (int i = 0; i < n; i++) {
            dec += cntQ[i];
            for (int end : qEnd.get(i)) {
                pq.offer(end);
            }

            int x = nums[i];
            while (x > dec && !pq.isEmpty() && pq.peek() >= i) {
                int k = pq.poll();
                cntQ[k + 1]--;
                dec++;
            }

            if (x > dec) return -1;
        }

        return pq.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3362_ZeroArrayTransformationIii_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3362_zero_array_transformation_iii/java/Solution3362_ZeroArrayTransformationIii_Approach1Test.java)
- [`Solution3362_ZeroArrayTransformationIii_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3362_zero_array_transformation_iii/java/Solution3362_ZeroArrayTransformationIii_Approach2Test.java)
- [`Solution3362_ZeroArrayTransformationIii_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3362_zero_array_transformation_iii/java/Solution3362_ZeroArrayTransformationIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
