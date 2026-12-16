<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1439 — Find the Kth Smallest Sum of a Matrix With Sorted Rows

### *Heaps & Priority Queues · Array, Binary Search, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1439** | 🔴 Hard | Array, Binary Search, Heap (Priority Queue), Matrix | [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1.java`](./Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1.java) · [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach2.java`](./Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach2.java) · [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach3.java`](./Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `mat` that has its rows sorted in non-decreasing order and an integer `k`.

You are allowed to choose **exactly one element** from each row to form an array.

Return _the_`k^th` _smallest array sum among all possible arrays_.

**Example 1:**
    
    
    **Input:** mat = [[1,3,11],[2,4,6]], k = 5
    **Output:** 7
    **Explanation:** Choosing one element from each row, the first k smallest sum are:
    [1,2], [1,4], [3,2], [3,4], [1,6]. Where the 5th sum is 7.
    

**Example 2:**
    
    
    **Input:** mat = [[1,3,11],[2,4,6]], k = 9
    **Output:** 17
    

**Example 3:**
    
    
    **Input:** mat = [[1,10,10],[1,4,5],[2,3,6]], k = 7
    **Output:** 9
    **Explanation:** Choosing one element from each row, the first k smallest sum are:
    [1,1,2], [1,1,3], [1,4,2], [1,4,3], [1,1,6], [1,5,2], [1,5,3]. Where the 7th sum is 9.  
    

**Constraints:**

  * `m == mat.length`
  * `n == mat.length[i]`
  * `1 <= m, n <= 40`
  * `1 <= mat[i][j] <= 5000`
  * `1 <= k <= min(200, n^m)`
  * `mat[i]` is a non-decreasing array.

---

## ☕ Java Solutions

### 💡 Approach 1: Max Heap of size k, Detailed Explanation, O(m * n * k * log(k)) — [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1.java`](./Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1.java)

#### 📝 Explanation

**Intuition**

The goal is to find the `k` smallest sums, where a sum is formed by picking one element from each of the `m` input rows.
Since `k` is relatively small (at most 200), we don't need to compute all possible sums, which could be massive.
Instead, we can efficiently find the smallest sums one by one.

The core idea is to maintain a running collection of the smallest sums found so far. We can use a max heap of size `k` for this.

**Algorithm**

The algorithm processes the matrix row by row, maintaining a heap that stores the `k` smallest sums found so far.

1. Initialization:
    - A max heap `maxHeap` is initialized and seeded with `0`. This `0` represents the starting sum before any rows are processed. The use of a max heap means that the largest element is always at the top.

    - The number of columns to consider from each row is capped at `k` because we only care about finding the `k` smallest sums. Any elements beyond the `k-th` smallest in a sorted row won't contribute to the overall `k` smallest sums.

2. Iterating Through Rows:
    - The code iterates through each row in the input matrix `mat`.

    - For each row, a new max heap `nextHeap` is created to store the new candidate sums.

    - It then combines the current smallest sums from `maxHeap` with the elements of the current row.

    - For every sum `prevSum` in `maxHeap` and every element `row[c]` in the current row, a new sum `prevSum + row[c]` is calculated.

    - These new sums are added to `nextHeap`.

    - To ensure `nextHeap` always contains at most `k` elements, if its size exceeds `k`, the largest element (the top of the max heap) is removed using `nextHeap.poll()`. This maintains a running collection of the `k` smallest sums.

3. Final Result:

    - After processing all rows, the `maxHeap` (which is now `nextHeap` from the last iteration) holds the `k` smallest possible sums. The `k-th` smallest sum is the largest element in this collection, which is at the top of the max heap.

    - The return value is `maxHeap.peak()`, which retrieves the largest element from the final max heap, giving you the `k-th` smallest sum.

This approach effectively prunes the search space by only considering sums that are smaller than the largest sum found so far, without having to generate all possible combinations.

**Complexity**

- Time: <code>O(m * n * k * log(k))</code>
- Space: <code>O(k)</code>

_Explanation source: [original post](https://leetcode.com/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/solutions/609812/)_

```java
import java.util.*;

public class Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1 {
    public int kthSmallest(int[][] mat, int k) {
        int C = Math.min(mat[0].length, k);
    
        var maxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());
        maxHeap.add(0);
        for (var row : mat) {
            // max heap for the i-th row
            var nextHeap = new PriorityQueue<Integer>(Collections.reverseOrder());
            for (int prevSum : maxHeap) {
                for (int c = 0; c < C; c++) {
                    nextHeap.add(prevSum + row[c]);
                    // keep next max heap size <= k
                    if (nextHeap.size() > k) {
                        nextHeap.poll();
                    }
                }
            }
            maxHeap = nextHeap;
        }
        return maxHeap.peek();
    }
}
```

### 💡 Approach 2: Easiest Java Solution!!! — [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach2.java`](./Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/solutions/8576756/)_

```java
import java.util.*;

public class Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach2 {
    public int kthSmallest(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;
        PriorityQueue<Integer> q = new PriorityQueue<>((a,b)->b-a);
        for(int i=0;i<n;i++)
           q.add(mat[0][i]);

        for(int i=1;i<m;i++)
        {
            PriorityQueue<Integer> nextQ = new PriorityQueue<>((a,b)->b-a);
            while(!q.isEmpty())
            {
                int num = q.poll();
                for(int j=0;j<n;j++)
                {
                    nextQ.add(num+mat[i][j]);
                    if(nextQ.size()>k)nextQ.poll();
                }
            }
            q=nextQ;
        }
        return q.peek();
    }
}
```

### 💡 Approach 3: Java [Heaps/PQ - 5] - Interview Prep[Bootcamp] — [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach3.java`](./Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks us to find the **kth smallest sum** that can be obtained by choosing exactly one element from every row of a given matrix.

The most straightforward idea is to generate every possible combination, calculate its sum, sort all the sums, and return the kth smallest one.

However, if the matrix contains `m` rows and `n` columns, the total number of possible combinations is:

$$n^m$$

Since both `m` and `n` can be as large as `40`, generating every possible combination is computationally infeasible.

Instead, we can use an important observation:

> We do not need to maintain every possible sum. After processing each row, maintaining only the smallest `k` partial sums is sufficient.

Suppose we have already processed some rows and obtained the following sorted partial sums:

If `k = 3`, we only need to retain:

Consider a discarded partial sum, such as `10`.

Whenever we add an element from the next row to `10`, we can also add that same element to each of the three smaller partial sums.

For example, if the next element is `4`:

There are already three sums smaller than `14`.

Therefore, the discarded partial sum cannot help us obtain a smaller kth sum.

This observation allows us to significantly reduce the number of combinations we need to consider.

We use an **array to maintain the smallest partial sums** and a **sorting algorithm to identify the smallest `k` sums** after processing each row.

The overall idea is:

Instead of generating an exponential number of combinations, we progressively eliminate unnecessary partial sums while preserving everything required to determine the final answer.

---

**Approach**

We solve this problem using **Row-by-Row Merging, Sorting, and Greedy Pruning**.

**Step 1: Initialize the Partial Sums Array**

Since we must choose exactly one element from each row, every element of the first row represents a valid initial partial sum.

We initialize an array called `sums` using the first row.

The first row is already sorted in non-decreasing order.

Therefore, we can directly copy its first `k` elements without performing any additional sorting.

However, the first row may contain fewer than `k` elements.

That is why we use:

For example:

If the first row contains more than `k` elements:

The remaining elements can safely be ignored.

> **Note**
>
> We cannot always initialize `sums` with exactly `k` valid elements because the first row may contain fewer than `k` elements.
>
> Using `Math.min()` ensures that we copy only the available elements without introducing unnecessary zero values.

---

**Step 2: Traverse the Remaining Rows**

The first row has already been processed during initialization.

Therefore, we start traversing the matrix from the second row.

During each iteration:

- `sums` contains the smallest available partial sums obtained from previously processed rows.
- `mat[i]` represents the current row.
- `size` represents the number of valid partial sums currently stored.

Our objective is to extend every existing partial sum by choosing exactly one element from the current row.

---

**Step 3: Create an Array for the New Partial Sums**

For every existing partial sum, we can choose any element from the current row.

Suppose:

Then the total number of new partial sums is:

$$size \times n$$

We create an array of exactly this length.

Here:

| Variable | Purpose |
|---|---|
| `sums` | Stores the smallest partial sums from previously processed rows. |
| `size` | Stores the number of valid elements in `sums`. |
| `next` | Stores all newly generated partial sums for the current row. |
| `idx` | Tracks the next available insertion position in `next`. |
| `i` | Represents the current row index. |
| `j` | Represents the current partial sum index. |
| `x` | Represents the current column index. |

Using primitive integer arrays avoids the overhead of object-based collections and allows us to store the generated sums efficiently.

---

**Step 4: Generate All New Partial Sums**

We use two nested loops.

The outer loop traverses every existing partial sum.

The inner loop traverses every element of the current row.

For each pair, we calculate:

$$New\ Partial\ Sum = Existing\ Partial\ Sum + Current\ Row\ Element$$

For example:

The generated combinations are:

| Existing Sum | Current Element | New Sum |
|---:|---:|---:|
| 1 | 2 | 3 |
| 1 | 4 | 5 |
| 1 | 6 | 7 |
| 3 | 2 | 5 |
| 3 | 4 | 7 |
| 3 | 6 | 9 |
| 11 | 2 | 13 |
| 11 | 4 | 15 |
| 11 | 6 | 17 |

After generating every combination:

Each generated sum represents a valid selection containing exactly one element from every processed row.

> **Note**
>
> The expression:
>
>
>
> first inserts the calculated sum at the current index and then increments `idx`.
>
> It is equivalent to:
>
>

---

**Step 5: Sort the Newly Generated Partial Sums**

Although the existing partial sums and the current row are individually sorted, the newly generated array is not necessarily globally sorted.

For example:

The newly generated sums are:

Notice that `7` appears before `5`.

Therefore, we must sort the entire `next` array.

After sorting:

Now, the smallest partial sums appear at the beginning of the array.

This allows us to efficiently retain only the required number of elements.

> **Note**
>
> Even though every row of the matrix is sorted, the combinations generated by the nested loops are not necessarily sorted.
>
> Each individual group of sums is sorted, but the concatenation of these groups may not be sorted.

---

**Step 6: Retain Only the Smallest `k` Partial Sums**

After sorting, we do not need to retain all the generated sums.

We only preserve the smallest `k` sums.

For example:

We retain:

The remaining elements are discarded:

If fewer than `k` combinations have been generated, we retain every available combination.

For example:

This ensures that no valid combination is lost when the number of available combinations is smaller than `k`.

**Why Is the Order Important?**

The following operations must happen in this order:

If we truncate the array before sorting, we may accidentally discard smaller sums that appear later in the array.

For example:

Truncating before sorting produces:

However, sorting before truncating produces:

The second result is correct because it contains the actual three smallest sums.

---

**Step 7: Repeat the Process for Every Remaining Row**

We repeat the same process until every row has been processed.

During each iteration:

The important advantage is that the `sums` array never contains more than `k` elements.

Since:

The maximum number of sums generated during any single iteration is:

$$k \times n \leq 200 \times 40 = 8000$$

Thus, instead of generating all possible combinations across the entire matrix, we generate at most `8000` new partial sums per remaining row.

---

**Step 8: Return the kth Smallest Sum**

After processing all rows, every element in the `sums` array represents a complete sum formed by selecting exactly one element from every row.

The array is sorted in non-decreasing order and contains the smallest `k` complete sums.

Since Java arrays use zero-based indexing, the kth smallest element is located at index `k - 1`.

For example:

---

**Why Does Discarding Larger Partial Sums Work?**

This is the most important observation behind the algorithm.

Suppose the sorted partial sums after processing some rows are:

$$s_1 \leq s_2 \leq s_3 \leq \cdots \leq s_k \leq s_{k+1} \leq \cdots$$

We retain only:

$$s_1, s_2, \ldots, s_k$$

Consider any discarded partial sum `p`.

Since the partial sums are sorted:

$$s_1 \leq s_2 \leq \cdots \leq s_k \leq p$$

Now, let `t` represent the sum obtained by selecting one element from every remaining row.

Adding the same value `t` to every partial sum gives:

$$s_1+t \leq s_2+t \leq \cdots \leq s_k+t \leq p+t$$

Therefore, for every complete combination formed using the discarded partial sum `p`, there are already at least `k` complete combinations formed using retained partial sums whose values are smaller than or equal to it.

Consequently, discarding `p` cannot change the value of the kth smallest complete sum.

This property holds regardless of how many rows remain unprocessed.

**Visual Representation**

Suppose the contribution from all remaining rows is `8`.

The discarded sums cannot improve the third smallest answer.

This is why we can safely prune larger partial sums after processing every row.

---

**Proof of Correctness**

We prove that after processing each row, the `sums` array contains the smallest `k` valid partial sums, or all valid partial sums if fewer than `k` exist.

We use mathematical induction.

**Base Case**

Before processing the remaining rows, `sums` is initialized using the first row.

Since the first row is already sorted, copying its first `min(k, n)` elements gives us the smallest available partial sums.

Therefore, the property holds after processing the first row.

**Inductive Hypothesis**

Assume that after processing the first `i` rows, `sums` contains the smallest `k` valid partial sums, or all partial sums if fewer than `k` exist.

**Inductive Step**

When processing the next row, the algorithm combines every retained partial sum with every element of that row.

For any previously discarded partial sum `p`, there are at least `k` retained partial sums satisfying:

$$s_j \leq p$$

For any element `a` from the current row:

$$s_j + a \leq p + a$$

Therefore, every new sum generated from a discarded partial sum is at least as large as `k` sums that can be generated from retained partial sums.

Hence, ignoring previously discarded partial sums does not affect the values of the smallest `k` newly generated sums.

The algorithm then sorts the generated sums and retains the first `k` elements, or all elements if fewer than `k` exist.

Therefore, the property also holds after processing the next row.

**Conclusion**

By mathematical induction, the property holds after processing every row of the matrix.

At the end, `sums` contains the smallest `k` complete sums in non-decreasing order.

Therefore:

correctly returns the kth smallest complete sum.

Hence, the algorithm is correct.

---

**Important Observations**

**1. Duplicate Sums Must Be Preserved**

Different combinations can produce the same sum.

For example:

Although both combinations produce the same sum, they represent two different valid selections.

Both must be counted separately.

For example:

The third smallest sum is:

If we remove duplicate values:

The third smallest value would incorrectly become `7`.

This is why we use arrays that preserve duplicate values instead of a data structure that automatically removes duplicates.

**2. The Number of Stored Partial Sums Never Exceeds `k`**

After every row:

Therefore:

$$size \leq k$$

This prevents the number of stored partial sums from growing exponentially.

**3. Sorting the First Row Again Is Unnecessary**

The problem guarantees that every row is sorted in non-decreasing order.

Therefore, we can directly copy the smallest elements from the first row.

**4. Integer Overflow Is Not Possible**

According to the constraints:

The maximum possible complete sum is:

$$40 \times 5000 = 200000$$

The maximum number of newly generated sums during any iteration is:

$$200 \times 40 = 8000$$

Both values are well within the range of Java's `int` data type.

Therefore, using `long` or `BigInteger` is unnecessary.

---

**Edge Cases**

**Case 1: Only One Row**

Initialization:

Since there are no remaining rows, the outer loop does not execute.

**Case 2: Only One Column**

There is only one possible combination.

The answer is:

**Case 3: `k = 1`**

Only the smallest partial sum is retained after processing each row.

The answer is:

**Case 4: Duplicate Elements**

Every possible combination produces the same sum.

Since duplicates are preserved, the fourth smallest sum is:

**Case 5: `k` Equals the Total Number of Combinations**

There are exactly nine possible combinations.

The ninth smallest sum is also the largest possible sum.

**Case 6: Initially Fewer Than `k` Partial Sums**

Initially:

After processing the second row:

After processing the third row, eight new partial sums are generated:

Only the smallest five are retained:

The answer is:

The algorithm correctly handles this situation using `Math.min()`.

---

**Dry Run**

**Input**

**Initially**

We initialize the `sums` array using the first row.

Calculate the number of elements to copy:

Therefore:

Current matrix state:

---

**Iteration 1: Processing Row `i = 1`**

Check the outer loop condition:

The current row is:

Current partial sums:

Create the `next` array:

Calculate the required length:

Current state:

All positions are initially zero because Java initializes integer arrays with default values of `0`.

These zeros are temporary placeholders that will be overwritten by valid sums.

---

**Iteration 1.1: `j = 0`**

Check the condition:

The current partial sum is:

We now combine `1` with every element of the current row.

**Inner Iteration 1.1.1: `x = 0`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[0]` and increment `idx`.

The generated combination is:

**Inner Iteration 1.1.2: `x = 1`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[1]` and increment `idx`.

The generated combination is:

**Inner Iteration 1.1.3: `x = 2`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[2]` and increment `idx`.

The generated combination is:

**Inner Loop Termination**

Increment `x` to `3`.

All elements of the current row have been combined with `sums[0]`.

Current state:

---

**Iteration 1.2: `j = 1`**

Check the condition:

Current partial sum:

The inner loop starts again with `x = 0`.

**Inner Iteration 1.2.1: `x = 0`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[3]` and increment `idx`.

The generated combination is:

Notice that `5` already exists in the array.

However, this is a different valid combination, so we preserve it.

**Inner Iteration 1.2.2: `x = 1`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[4]` and increment `idx`.

The generated combination is:

Again, the duplicate sum is preserved.

**Inner Iteration 1.2.3: `x = 2`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[5]` and increment `idx`.

The generated combination is:

**Inner Loop Termination**

Increment `x` to `3`.

All elements of the current row have been combined with `sums[1]`.

Current state:

---

**Iteration 1.3: `j = 2`**

Check the condition:

Current partial sum:

The inner loop starts again with `x = 0`.

**Inner Iteration 1.3.1: `x = 0`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[6]` and increment `idx`.

The generated combination is:

**Inner Iteration 1.3.2: `x = 1`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[7]` and increment `idx`.

The generated combination is:

**Inner Iteration 1.3.3: `x = 2`**

Check the condition:

Current element:

Calculate the new sum:

Insert at `next[8]` and increment `idx`.

The generated combination is:

**Inner Loop Termination**

Increment `x` to `3`.

All elements of the current row have been combined with `sums[2]`.

---

**Partial Sum Loop Termination**

Increment `j` to `3`.

Check the condition:

Every existing partial sum has now been combined with every element of the current row.

The complete generated array is:

**Summary of All Generated Combinations**

| `j` | `x` | `sums[j]` | `mat[i][x]` | Generated Sum | Insertion Index |
|---:|---:|---:|---:|---:|---:|
| 0 | 0 | 1 | 2 | 3 | 0 |
| 0 | 1 | 1 | 4 | 5 | 1 |
| 0 | 2 | 1 | 6 | 7 | 2 |
| 1 | 0 | 3 | 2 | 5 | 3 |
| 1 | 1 | 3 | 4 | 7 | 4 |
| 1 | 2 | 3 | 6 | 9 | 5 |
| 2 | 0 | 11 | 2 | 13 | 6 |
| 2 | 1 | 11 | 4 | 15 | 7 |
| 2 | 2 | 11 | 6 | 17 | 8 |

We can also visualize the combinations using the following table:

| `sums[j]` / `mat[i][x]` | 2 | 4 | 6 |
|---:|---:|---:|---:|
| **1** | 3 | 5 | 7 |
| **3** | 5 | 7 | 9 |
| **11** | 13 | 15 | 17 |

Every cell represents one valid complete sum.

---

**Sort the Generated Sums**

Execute:

Before sorting:

After sorting:

The sorted sums are now arranged from smallest to largest.

---

**Retain Only the Smallest `k` Sums**

Execute:

Calculate:

Now execute:

The sorted array is divided into two groups:

Updated state:

Only the five smallest sums are retained because `k = 5`.

The larger sums cannot affect the answer.

---

**Outer Loop Termination**

Increment `i` to `2`.

Check the condition:

There are no remaining rows.

Every row of the matrix has been processed.

Final state:

---

**Find the kth Smallest Sum**

Execute:

Calculate the index:

Access the required element:

Therefore:

**Verification**

The complete sorted list of all possible combinations is:

| Rank | Selected Elements | Sum |
|---:|---|---:|
| 1 | `[1, 2]` | 3 |
| 2 | `[1, 4]` | 5 |
| 3 | `[3, 2]` | 5 |
| 4 | `[3, 4]` | 7 |
| **5** | **`[1, 6]`** | **7** |
| 6 | `[3, 6]` | 9 |
| 7 | `[11, 2]` | 13 |
| 8 | `[11, 4]` | 15 |
| 9 | `[11, 6]` | 17 |

The fifth smallest sum is indeed `7`.

Combinations with equal sums can appear in any relative order without affecting the answer.

**Final Output**

---

**Dry Run (Example 2) *(Just for my reference)**

The following illustration shows the complete step-by-step execution for **Example 2**.

<p align="center">

</p>

---

**Complexity**

Let:

- `m` be the number of rows in the matrix.
- `n` be the number of columns in the matrix.
- `k` be the required rank of the smallest sum.

**Time Complexity**

**O(m × k × n × log(k × n))**

Let us analyze each operation separately.

**1. Initialization**

We copy at most `min(k, n)` elements from the first row.

Therefore, the initialization takes:

$$O(\min(k,n))$$

**2. Traversing the Remaining Rows**

The outer loop executes `m - 1` times.

Therefore, the number of row-processing iterations is:

$$O(m)$$

**3. Generating New Partial Sums**

The `sums` array contains at most `k` elements.

The current row contains `n` elements.

Therefore, the maximum number of new sums generated during a single row-processing iteration is:

$$k \times n$$

Each addition and insertion takes constant time.

Hence, generating the new partial sums takes:

$$O(kn)$$

**4. Sorting the Generated Sums**

The `next` array contains at most `k × n` elements.

Using the standard sorting complexity bound, sorting these elements takes:

$$O(kn\log(kn))$$

This is the dominant operation in each iteration.

**5. Copying the Smallest `k` Sums**

We copy at most `k` elements.

Therefore, this operation takes:

$$O(k)$$

**6. Returning the Result**

Accessing an array element using its index takes constant time.

$$O(1)$$

**Overall Time Complexity**

Combining the operations:

$$O(\min(k,n) + (m-1)(kn + kn\log(kn) + k) + 1)$$

For the degenerate case where `kn = 1`, processing each row takes constant time. A bound that explicitly covers this case and single-row inputs is:

$$O(\min(k,n) + (m-1)kn\log(kn+1))$$

The conventional simplified upper bound for non-degenerate inputs is:

$$\boxed{O(mkn\log(kn))}$$

**Why Is This Efficient?**

The maximum constraints are:

The algorithm generates at most:

partial sums during a single row-processing iteration.

Without pruning, the number of possible combinations could be:

$$40^{40}$$

By retaining only the smallest `k` partial sums after each row, we reduce the exponential search space to a manageable polynomial-time process.

---

**Space Complexity**

**O(m × n) + O(1) + O(k × n)**

That is:

**Input Space + Output Space + Auxiliary Space**

**1. Input Space — O(m × n)**

The input matrix contains `m` rows and `n` columns.

Therefore, the total space occupied by the input matrix is:

$$O(mn)$$

The algorithm does not create a separate copy of the entire matrix.

**2. Output Space — O(1)**

The algorithm returns a single integer.

Therefore, the space required to store the final output is:

$$O(1)$$

**3. Auxiliary Space — O(k × n)**

The algorithm uses two main arrays.

**The `sums` Array**

After every row-processing iteration, the array contains at most `k` elements.

Therefore, the space occupied by this array is:

$$O(k)$$

**The `next` Array**

Since `size` never exceeds `k` and every row contains `n` elements, the maximum length of the `next` array is:

$$k \times n$$

Therefore, the space occupied by this array is:

$$O(kn)$$

**Sorting and Temporary Storage**

Sorting may require additional internal storage depending on the Java implementation.

Any linear-sized sorting workspace remains within the same `O(kn)` auxiliary-space bound.

Temporary copies of the `sums` array also require at most `O(k)` additional space.

The remaining variables:

require only constant space.

Combining the additional space requirements:

$$O(k) + O(kn) + O(1)$$

Since `n >= 1`, the dominant term is:

$$\boxed{O(kn)}$$

**Overall Space Complexity**

Including the input, output, and auxiliary space:

$$\boxed{O(mn) + O(1) + O(kn)}$$

If we exclude the input and output space, as is commonly done when analyzing algorithmic space complexity, the auxiliary space complexity is:

$$\boxed{O(kn)}$$

The algorithm does not need to store all possible complete combinations simultaneously.

---

**Java Code**

---

**If you found this solution helpful...**

If this explanation was **clear, well-structured, and easy to follow**, please consider giving it a **Thumbs Up**. Your support motivates me to keep sharing detailed and beginner-friendly solutions with the community.

**Stay Connected**

<p align="center">

</p>

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-kth-smallest-sum-of-a-matrix-with-sorted-rows/solutions/8643272/)_

```java
import java.util.*;

public class Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach3 {
    public int kthSmallest(int[][] mat, int k) {
        int[] sums = Arrays.copyOf(mat[0], Math.min(k, mat[0].length));
        int size = sums.length;

        for (int i = 1; i < mat.length; i++) {
            int[] next = new int[size * mat[i].length];
            int idx = 0;

            for (int j = 0; j < size; j++) {
                for (int x = 0; x < mat[i].length; x++) {
                    next[idx++] = sums[j] + mat[i][x];
                }
            }

            Arrays.sort(next);
            size = Math.min(k, idx);
            sums = Arrays.copyOf(next, size);
        }

        return sums[k - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1439_find_the_kth_smallest_sum_of_a_matrix_with_sorted_rows/java/Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach1Test.java)
- [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1439_find_the_kth_smallest_sum_of_a_matrix_with_sorted_rows/java/Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach2Test.java)
- [`Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1439_find_the_kth_smallest_sum_of_a_matrix_with_sorted_rows/java/Solution1439_FindTheKthSmallestSumOfAMatrixWithSortedRows_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
