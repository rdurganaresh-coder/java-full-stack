<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3462 — Maximum Sum With at Most K Elements

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3462** | 🟡 Medium | Array, Greedy, Sorting, Heap (Priority Queue), Matrix | [`Solution3462_MaximumSumWithAtMostKElements_Approach1.java`](./Solution3462_MaximumSumWithAtMostKElements_Approach1.java) · [`Solution3462_MaximumSumWithAtMostKElements_Approach2.java`](./Solution3462_MaximumSumWithAtMostKElements_Approach2.java) · [`Solution3462_MaximumSumWithAtMostKElements_Approach3.java`](./Solution3462_MaximumSumWithAtMostKElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer matrix `grid` of size `n x m`, an integer array `limits` of length `n`, and an integer `k`. The task is to find the **maximum sum** of **at most** `k` elements from the matrix `grid` such that:

  * The number of elements taken from the `i^th` row of `grid` does not exceed `limits[i]`.




Return the **maximum sum**.

**Example 1:**

**Input:** grid = [[1,2],[3,4]], limits = [1,2], k = 2

**Output:** 7

**Explanation:**

  * From the second row, we can take at most 2 elements. The elements taken are 4 and 3.
  * The maximum possible sum of at most 2 selected elements is `4 + 3 = 7`.



**Example 2:**

**Input:** grid = [[5,3,7],[8,2,6]], limits = [2,2], k = 3

**Output:** 21

**Explanation:**

  * From the first row, we can take at most 2 elements. The element taken is 7.
  * From the second row, we can take at most 2 elements. The elements taken are 8 and 6.
  * The maximum possible sum of at most 3 selected elements is `7 + 8 + 6 = 21`.



**Constraints:**

  * `n == grid.length == limits.length`
  * `m == grid[i].length`
  * `1 <= n, m <= 500`
  * `0 <= grid[i][j] <= 10^5`
  * `0 <= limits[i] <= m`
  * `0 <= k <= min(n * m, sum(limits))`

---

## ☕ Java Solutions

### 💡 Approach 1: ✔️ Easiest Solution & Beginner Friendly ✔️ | 🌟 O(N * M * Log(N)) 🌟 | 🔥 MaxHeap + Greedy 🔥 — [`Solution3462_MaximumSumWithAtMostKElements_Approach1.java`](./Solution3462_MaximumSumWithAtMostKElements_Approach1.java)

#### 📝 Explanation

**Intuition**

The function finds the **maximum possible sum** by selecting elements from the `grid`, while respecting **row-wise** constraints `limits` and a total selection limit `k`. It uses a **max heap** `priority queue` to always pick the **largest available element first**, ensuring an optimal selection **strategy**. To enforce **constraints**, it tracks how many elements have already been taken from each **row**. This **greedy** approach efficiently maximizes the sum within the **given restrictions**.

**Approach**

`Step 1` **Initialize Variables**
- `n` and `m` store `grid` dimensions.
- A `maxHeap` stores elements in **descending** order.
- `caught[]` tracks the number of selected elements per `row`.
- `sum` stores the final result.

`Step 2` **Push Grid Elements to the Heap**
- Iterate through the `grid` and insert each value into the `maxHeap` along with its row `index`.

`Step 3` **Extract Elements Until k Runs Out**
- Poll the **largest element** from the `heap`.
- If the row's limit isn't **exceeded**, add the value to `sum`, update the -
`row's count`, and decrement `k`.

`Step 4` **Return sum as the final answer.**

**Complexity**

- Time complexity : $$O(n * m * log(n))$$
- Space complexity : $$O(n * m)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/solutions/6457499/)_

```java
import java.util.*;

public class Solution3462_MaximumSumWithAtMostKElements_Approach1
{
    public long maxSum(int[][] grid, int[] limits, int k)
    {
        int n = grid.length, m = grid[0].length;
        long sum = 0;

        // Step 1: Use a max heap to store elements in descending order
        PriorityQueue<int[]> result = new PriorityQueue<>((a, b) -> b[0] - a[0]);

        // Step 2: Push all grid elements into the heap with their row indices
        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < m; j++)
            {
                result.add(new int[]{grid[i][j], i});
            }
        }

        // Step 3: Track elements taken from each row
        int[] caught = new int[n]; 

        // Step 4: Extract the largest element from the heap while respecting constraints
        while (k > 0 && !result.isEmpty())
        {
            int[] limited = result.poll();
            int value = limited[0], row = limited[1];

            if (caught[row] < limits[row])
            {
                sum += value;
                caught[row]++;
                k--;
            }
        }

        return sum;
    }
}
```

### 💡 Approach 2: Simple solution using priority queue — [`Solution3462_MaximumSumWithAtMostKElements_Approach2.java`](./Solution3462_MaximumSumWithAtMostKElements_Approach2.java)

#### 📝 Explanation

**Approach**

Store elements in priority queue and get limits[i] elements and store it in global queue.

Sum first k elements of the result queue.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/solutions/6457309/)_

```java
import java.util.*;

public class Solution3462_MaximumSumWithAtMostKElements_Approach2 {
    public long maxSum(int[][] grid, int[] limits, int k) {
        if(grid.length == 0) return 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> temp;
        for(int i = 0; i< grid.length; i++) {
            temp = new PriorityQueue<>(Collections.reverseOrder());
            for(int j = 0; j < grid[i].length; j++) {
                temp.add(grid[i][j]);
            }
            int cnt = 0;
            while(!temp.isEmpty() && cnt < limits[i]) {
                pq.add(temp.poll());
                cnt+=1;
            } 
        }
        long result = 0, count = 0;
        while(!pq.isEmpty() && count < k) {
            result+=pq.poll();
            count+=1;
        }
        return result;
    }
}
```

### 💡 Approach 3: ✅ ⟣ Java Solution ⟢ — [`Solution3462_MaximumSumWithAtMostKElements_Approach3.java`](./Solution3462_MaximumSumWithAtMostKElements_Approach3.java)

```java
import java.util.*;

public class Solution3462_MaximumSumWithAtMostKElements_Approach3 {
    public long maxSum(int[][] grid, int[] limits, int k) {
        PriorityQueue<Integer> main = new PriorityQueue(Collections.reverseOrder()), rowWise = new PriorityQueue(Collections.reverseOrder());
        
        int n = grid.length, m = grid[0].length;
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) rowWise.add(grid[i][j]);
            
            int limit = limits[i];
            while(limit-- > 0) main.add(rowWise.remove());

            rowWise.clear();
        }
        
        long ans = 0;
        while(k-- > 0) ans += main.remove();
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3462_MaximumSumWithAtMostKElements_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3462_maximum_sum_with_at_most_k_elements/java/Solution3462_MaximumSumWithAtMostKElements_Approach1Test.java)
- [`Solution3462_MaximumSumWithAtMostKElements_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3462_maximum_sum_with_at_most_k_elements/java/Solution3462_MaximumSumWithAtMostKElements_Approach2Test.java)
- [`Solution3462_MaximumSumWithAtMostKElements_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3462_maximum_sum_with_at_most_k_elements/java/Solution3462_MaximumSumWithAtMostKElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
