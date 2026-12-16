<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3312 — Sorted GCD Pair Queries

### *Binary Search · Array, Hash Table, Math, Binary Search, Combinatorics, Counting, Number Theory, Prefix Sum, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3312** | 🔴 Hard | Array, Hash Table, Math, Binary Search, Combinatorics, Counting, Number Theory, Prefix Sum, Euclidean Algorithm, Greatest Common Divisor | [`Solution3312_SortedGcdPairQueries_Approach1.java`](./Solution3312_SortedGcdPairQueries_Approach1.java) · [`Solution3312_SortedGcdPairQueries_Approach2.java`](./Solution3312_SortedGcdPairQueries_Approach2.java) · [`Solution3312_SortedGcdPairQueries_Approach3.java`](./Solution3312_SortedGcdPairQueries_Approach3.java) | [Open Problem](https://leetcode.com/problems/sorted-gcd-pair-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and an integer array `queries`.

Let `gcdPairs` denote an array obtained by calculating the GCD of all possible pairs `(nums[i], nums[j])`, where `0 <= i < j < n`, and then sorting these values in **ascending** order.

For each query `queries[i]`, you need to find the element at index `queries[i]` in `gcdPairs`.

Return an integer array `answer`, where `answer[i]` is the value at `gcdPairs[queries[i]]` for each query.

The term `gcd(a, b)` denotes the **greatest common divisor** of `a` and `b`.

**Example 1:**

**Input:** nums = [2,3,4], queries = [0,2,2]

**Output:** [1,2,2]

**Explanation:**

`gcdPairs = [gcd(nums[0], nums[1]), gcd(nums[0], nums[2]), gcd(nums[1], nums[2])] = [1, 2, 1]`.

After sorting in ascending order, `gcdPairs = [1, 1, 2]`.

So, the answer is `[gcdPairs[queries[0]], gcdPairs[queries[1]], gcdPairs[queries[2]]] = [1, 2, 2]`.

**Example 2:**

**Input:** nums = [4,4,2,1], queries = [5,3,1,0]

**Output:** [4,2,1,1]

**Explanation:**

`gcdPairs` sorted in ascending order is `[1, 1, 1, 2, 2, 4]`.

**Example 3:**

**Input:** nums = [2,2], queries = [0,0]

**Output:** [2,2]

**Explanation:**

`gcdPairs = [2]`.

**Constraints:**

  * `2 <= n == nums.length <= 10^5`
  * `1 <= nums[i] <= 5 * 10^4`
  * `1 <= queries.length <= 10^5`
  * `0 <= queries[i] < n * (n - 1) / 2`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3312_SortedGcdPairQueries_Approach1.java`](./Solution3312_SortedGcdPairQueries_Approach1.java)

```java
import java.util.*;

public class Solution3312_SortedGcdPairQueries_Approach1 {

    public int[] gcdValues(int[] nums, long[] queries) {
        int m = 0;
        for (int num : nums) {
            m = Math.max(m, num);
        }
        long[] cnt = new long[m + 1];
        for (int num : nums) {
            cnt[num]++;
        }
        for (int i = 1; i <= m; i++) {
            for (int j = i * 2; j <= m; j += i) {
                cnt[i] += cnt[j];
            }
        }
        for (int i = 1; i <= m; i++) {
            cnt[i] = (cnt[i] * (cnt[i] - 1)) / 2;
        }
        for (int i = m; i >= 1; i--) {
            for (int j = i * 2; j <= m; j += i) {
                cnt[i] -= cnt[j];
            }
        }
        for (int i = 1; i <= m; i++) {
            cnt[i] += cnt[i - 1];
        }
        int[] ans = new int[queries.length];
        for (int k = 0; k < queries.length; k++) {
            long q = queries[k] + 1;
            int left = 1,
                right = m;
            while (left < right) {
                int mid = (left + right) / 2;
                if (cnt[mid] >= q) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            ans[k] = left;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Simple Explanation | Compute GCD Counts | Inclusion-Exclusion | PrefixSum | Binary Search — [`Solution3312_SortedGcdPairQueries_Approach2.java`](./Solution3312_SortedGcdPairQueries_Approach2.java)

#### 📝 Explanation

---
**Intuition**

The constraints are too large to enumerate all $O(n^2)$ pairs.

However, the maximum possible value of $nums[i]$ is small enough to work with directly.

- So, instead of $enumating$ every pair, we can utilize the $frequency$ of each value.

- This will allow us to $count$ the number of $pairs$ based on their values rather than their indices.

---

Let's use this $array$ as an example:

$$
\begin{aligned}
A=[9,2,3,4,5,6,4,8,8,6].
\end{aligned}
$$

First, we convert this into a $frequency~array$.

<div align=center>

</div>

---

**Frequency of Multiples**

Here's a clever trick:

- We find the $multiples$ of every array $value$.
> Represented by the index $i$ of the Frequency array.
- Then, we add up its $corresponding~frequencies$.

---

<div align=center>

</div>

---

**Number of Pairs**

Using $mFreq$ array, we can $count$ the number of possible $pairs$ whose $GCD$ is at least $i$:

> Since every element is divisible by $i$, every pair formed from them is guaranteed to have a $GCD$ of at least $i$.

Using $combinatorics$, the $total$ number of possible $pairs$ is simply:

$$
\begin{aligned}
pairs=\frac{n(n-1)}{2}
\end{aligned}
$$

> where $n$ is the number of elements divisible by $i$.

---
However, the computed number of $pairs$ may be $larger$ than the actual count:

- Some of these pairs may have a $GCD$ greater than $i$.
- Since they are also divisible by $i$, they are $included$ in this count as well.

---

**Actual GCD Count | Inclusion-Exclusion**

To obtain or $include$ only the $pairs$ whose $GCD$ is exactly $i$:
- We $exclude$ the $overlapping~pairs$ contributed by the multiples of $i$.

<div align=center>

</div>

---

**Binary Search on Prefix Sum**

For the last step, we convert the $GCD$ array into a $prefix~sum$:

<div align=center>

</div>

The $prefix~sum$ tells us how many pairs have a $GCD$ less than or equal to each value.

Finally, for each $query$, we use a lower-bound $binary~search$ on the $prefix~sum$ array to find the corresponding $GCD$ value.

---
**Code with Explicit Arrays | Easy to Follow**

---
**Time Complexity:** $O(N + M \log M + Q \log M)$
**Space Complexity:** $O(M+Q)$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/sorted-gcd-pair-queries/solutions/8402129/)_

```java
import java.util.*;

public class Solution3312_SortedGcdPairQueries_Approach2 {
    public int[] gcdValues(int[] A, long[] queries) {
        int max = Arrays.stream(A).max().getAsInt();

        int[] freq = new int[max + 1];
        long[] GCD = new long[max + 1];

        for (int a : A) freq[a]++;

        for (int i = max; i > 0; i--) {
            long sum = 0, extra = 0;
            for (int j = i; j <= max; j += i) {
                sum += freq[j];
                extra += GCD[j];
            }
            GCD[i] = sum * (sum - 1) / 2 - extra;
        }

        Arrays.parallelPrefix(GCD, Long::sum);
        int n = queries.length;

        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            long q = queries[i];
            int l = 0, h = max + 1;
            while (l < h) {
                int m = (l + h) >>> 1;
                if (GCD[m] <= q) l = m + 1;
                else h = m;
            }
            res[i] = l;
        }

        return res;
    }
}
```

### 💡 Approach 3: solution using divisor sieve + Inclusion-Exclusion + prefix sum + binary search | video solution avl — [`Solution3312_SortedGcdPairQueries_Approach3.java`](./Solution3312_SortedGcdPairQueries_Approach3.java)

#### 📝 Explanation

**Intuition**

**overall algorithm (steps/approach below)**

**steps**

1. so we need to form all the pairs then finnd the gcd of those and then sort the array and answer the queries.
- but here n <= 10^5, so forming all pairs is not possible. so we have to think some other way.
2. suppose if we somehow find the number of pairs for having gcd g (g can be any number from 1 to maxValue of nums array).
-

- then lets say our query is q = 11, then we can easily tell that at that index we have gcd=2
- so now our goal is to find the number of pairs having gcd = g for every possible value of g.
3. how to find that ??
- for that first we count numbers divisible by every value

- so divCnt[g] will give us the count of numbers that are divisible by g
- now the second thing is using, divCnt[] we will try to find number of pairs having gcd=g
-

4. so now we get exact[g] = number of pairs having gcd=g. next we use prefix sum and then binary search to answer the queries.

_Explanation source: [original post](https://leetcode.com/problems/sorted-gcd-pair-queries/solutions/8402283/)_

```java
import java.util.*;

public class Solution3312_SortedGcdPairQueries_Approach3 {
    public int[] gcdValues(int[] nums, long[] queries) {
        int maxVal = 0;
        for (int x : nums) maxVal = Math.max(maxVal, x);

        // frequency of each number
        long[] freq = new long[maxVal + 1];
        for (int x : nums) freq[x]++;

        // divCnt[g] = how many numbers are divisible by g
        long[] divCnt = new long[maxVal + 1];

        for (int g = 1; g <= maxVal; g++) {
            for (int x = g; x <= maxVal; x += g) {
                divCnt[g] += freq[x];
            }
        }

        // exact[g] = number of pairs whose gcd is exactly g
        long[] exact = new long[maxVal + 1];

        for (int g = maxVal; g >= 1; g--) {

            // choose any two numbers divisible by g
            exact[g] = divCnt[g] * (divCnt[g] - 1) / 2;

            // remove pairs whose gcd is a larger multiple of g
            for (int m = 2 * g; m <= maxVal; m += g) {
                exact[g] -= exact[m];
            }
        }

        // prefix[g] = number of pairs with gcd <= g
        long[] prefix = new long[maxVal + 1];

        for (int g = 1; g <= maxVal; g++) {
            prefix[g] = prefix[g - 1] + exact[g];
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            long target = queries[i] + 1;

            int left = 1, right = maxVal;

            // lower_bound(prefix, target)
            while (left < right) {
                int mid = left + (right - left) / 2;

                if (prefix[mid] >= target)
                    right = mid;
                else
                    left = mid + 1;
            }

            ans[i] = left;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3312_SortedGcdPairQueries_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3312_sorted_gcd_pair_queries/java/Solution3312_SortedGcdPairQueries_Approach1Test.java)
- [`Solution3312_SortedGcdPairQueries_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3312_sorted_gcd_pair_queries/java/Solution3312_SortedGcdPairQueries_Approach2Test.java)
- [`Solution3312_SortedGcdPairQueries_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3312_sorted_gcd_pair_queries/java/Solution3312_SortedGcdPairQueries_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
