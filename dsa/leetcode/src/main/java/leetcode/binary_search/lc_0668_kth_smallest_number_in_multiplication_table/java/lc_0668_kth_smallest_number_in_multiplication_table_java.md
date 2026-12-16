<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #668 — Kth Smallest Number in Multiplication Table

### *Binary Search · Math, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#668** | 🔴 Hard | Math, Binary Search | [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach1.java`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach1.java) · [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach2.java`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach2.java) · [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach3.java`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach3.java) | [Open Problem](https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Nearly everyone has used the [Multiplication Table](https://en.wikipedia.org/wiki/Multiplication_table). The multiplication table of size `m x n` is an integer matrix `mat` where `mat[i][j] == i * j` (**1-indexed**).

Given three integers `m`, `n`, and `k`, return _the_`k^th` _smallest element in the_`m x n` _multiplication table_.

**Example 1:**

![](./images/lc_0668_kth_smallest_number_in_multiplication_table_img1.jpg)
    
    
    **Input:** m = 3, n = 3, k = 5
    **Output:** 3
    **Explanation:** The 5^th smallest number is 3.
    

**Example 2:**

![](./images/lc_0668_kth_smallest_number_in_multiplication_table_img2.jpg)
    
    
    **Input:** m = 2, n = 3, k = 6
    **Output:** 6
    **Explanation:** The 6^th smallest number is 6.
    

**Constraints:**

  * `1 <= m, n <= 3 * 10^4`
  * `1 <= k <= m * n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach1.java`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Introduction**

Given a `m x n` multiplication table, we need to find the <code>k<sup>th</sup></code> smallest number in that table, where `1 <= k <= m*n`. But first, let\'s consider a different point-of-view: **if we are given a number `num` where `1 <= num <= m*n`, how do we find the number of numbers in the table smaller than `num`?** As an example, consider the following table:

Say we want to find how many numbers are smaller than `12` in the table. We can break up the problem further and check the columns (or rows): how many numbers in each column is smaller than `12`? The more intuitive way is to **count the number of numbers that are strictly smaller than `12`.** For example:

Notice that, since we excluded `12` itself from the count, the final number that the total count points to will be the number just before `12`. I.e., since we obtain `15` from the total count of numbers less than `12`, we can assert that `12` is the <code>16<sup>th</sup></code> smallest number.

This will work, but it is quite slow (rough time complexity is O(mn) here). We can do better by **obtaining the expected number of numbers smaller than `12` in each column** (i.e. determine what `j` should be) by rounding down `12 / i`. Then, since there is only a maximum of `n` rows, we need to account for this upper limit.

The new time complexity is O(m), which will run much faster. One final optimisation is to do away with the strict checking and allow `12` itself to be included in the count:

This excludes all numbers that are strictly greater than `12`. Notice that `16 =/= 17`; we obtained two different indexes since there are duplicate `12`s. If `k = 16`, however, we would still need to return `12`. This suggests that we need to accomodate for duplicate numbers by allowing `counter >= k`, provided that the number we obtain in the <code>counter<sup>th</sup></code> index is equal to our target `num`.

---

**Binary Search**

How does binary search fit into all of this? Continuing from the POV we are using (determining how many numbers are smaller than a given `num`), we now want to know: how we can obtain this `num`? For that, we can use binary search to give us numbers to check through. How does this work?

- **`num` must be bounded; `1 <= num <= m*n`**. This is not to say that `num` must be in the table, rather, we can safely assume that the <code>k<sup>th</sup></code> smallest number must fall in `[1, m*n]` since `1 <= k <= m*n`.
- **We are able to derive exactly 2 cases:** either `counter >= k` is satisfied and `num` could be the correct number that we\'re looking for, or `counter >= k` is not satisfied and `num` is smaller than the target number. This dichotomous nature of the conditional checking of `num` forms the basis of binary search, as we can discard/disregard one half of the search space based on this condition.

But wait, if `num` doesn\'t need to be in the table, how can we be sure that the resultant `num` obtained is in the table? We could perform a check after the binary search, but thanks to the way that we computed `counter`, we don\'t have to. Consider the following example:

Let\'s start by defining some variables. First, denote the <code>k<sup>th</sup></code> smallest element in the table as `target`. We know from definition that `1 <= target <= m*n`. Next, denote the previous adjacent element in the table as `prev`, where `1 <= prev < target <= m*n`, and let\'s assume that it exists; i.e., `k > 1` (we can assert that `k = 1` is trivial, since `k = 1` always returns `1`). Finally, define `btwn` as all numbers such that `prev < btwn < target`, and note that `btwn` does not exist in the table.

We can therefore note 3 key observations:

1. The number of elements in the table that are smaller than `target` is given by <code>counter<sub>target</sub> >= k</code>. Note then that **<code>counter<sub>target</sub></code> is the closest we have that fulfils the criteria of `counter >= k`**, i.e. any smaller valid counter will result in <code>counter < k <= counter<sub>target</sub></code>.
2. **For each `btwn`, <code>counter<sub>btwn</sub> = counter<sub>prev</sub></code>**. This is because `btwn` is not found in the table, and <code>counter<sub>prev</sub></code> includes `prev` in the count.
3. Since `prev < target`, <code>counter<sub>prev</sub> < counter<sub>target</sub></code>. **Therefore, from observations 1 and 2, <code>counter<sub>prev</sub> = counter<sub>btwn</sub> < k <= counter<sub>target</sub></code>**.

From observation 3, it is clear that any number below `target` can be eliminated successfully by binary search since `counter < k`. From observation 1, we therefore conclude that `target` is the minimum possible number that satisfies `counter >= k`, and can therefore eliminate the upper search space if we obtain a number that is greater than `target`. **Both of these work together so that, in the end, the binary search limits the search space down to the final `target`**. Hence, this is why binary search is able to obtain a number from the table despite not having explicit checks for that condition.

So, now that we\'ve established that binary search works, our implementation can be as follows:

- Obtain a number from the middle of the search space `[1, m*n]`.
- Check if this number fulfils `counter >= k`.
  - If so, our targer number must lie in the lower half of the search space.
  - Otherwise, our target number must lie in the upper half of the search space.
- Shrink the search space accordingly, and iterate until our search space reduces to a single number.

---

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/solutions/1580533/)_

```java
import java.util.*;

public class Solution0668_KthSmallestNumberInMultiplicationTable_Approach1 {
    public int findKthNumber(int m, int n, int k) {
        int[] table = new int[m*n];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                table[(i - 1) * n + j - 1] = i * j;
            }
        }
        Arrays.sort(table);
        return table[k-1];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach2.java`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach2.java)

```java
import java.util.*;

public class Solution0668_KthSmallestNumberInMultiplicationTable_Approach2 {
    public int findKthNumber(int m, int n, int k) {
        PriorityQueue<Node> heap = new PriorityQueue<Node>(m,
            Comparator.<Node> comparingInt(node -> node.val));

        for (int i = 1; i <= m; i++) {
            heap.offer(new Node(i, i));
        }

        Node node = null;
        for (int i = 0; i < k; i++) {
            node = heap.poll();
            int nxt = node.val + node.root;
            if (nxt <= node.root * n) {
                heap.offer(new Node(nxt, node.root));
            }
        }
        return node.val;
    }
}

class Node {
    int val;
    int root;
    public Node(int v, int r) {
        val = v;
        root = r;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach3.java`](./Solution0668_KthSmallestNumberInMultiplicationTable_Approach3.java)

```java
import java.util.*;

public class Solution0668_KthSmallestNumberInMultiplicationTable_Approach3 {
    public boolean enough(int x, int m, int n, int k) {
        int count = 0;
        for (int i = 1; i <= m; i++) {
            count += Math.min(x / i, n);
        }
        return count >= k;
    }

    public int findKthNumber(int m, int n, int k) {
        int lo = 1, hi = m * n;
        while (lo < hi) {
            int mi = lo + (hi - lo) / 2;
            if (!enough(mi, m, n, k)) lo = mi + 1;
            else hi = mi;
        }
        return lo;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0668_kth_smallest_number_in_multiplication_table/java/Solution0668_KthSmallestNumberInMultiplicationTable_Approach1Test.java)
- [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0668_kth_smallest_number_in_multiplication_table/java/Solution0668_KthSmallestNumberInMultiplicationTable_Approach2Test.java)
- [`Solution0668_KthSmallestNumberInMultiplicationTable_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0668_kth_smallest_number_in_multiplication_table/java/Solution0668_KthSmallestNumberInMultiplicationTable_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
