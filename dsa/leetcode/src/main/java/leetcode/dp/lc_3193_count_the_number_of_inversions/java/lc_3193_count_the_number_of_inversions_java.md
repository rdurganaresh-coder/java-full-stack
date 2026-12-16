<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3193 — Count the Number of Inversions

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3193** | 🔴 Hard | Array, Dynamic Programming | [`Solution3193_CountTheNumberOfInversions_Approach1.java`](./Solution3193_CountTheNumberOfInversions_Approach1.java) · [`Solution3193_CountTheNumberOfInversions_Approach2.java`](./Solution3193_CountTheNumberOfInversions_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-inversions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and a 2D array `requirements`, where `requirements[i] = [end_i, cnt_i]` represents the end index and the **inversion** count of each requirement.

A pair of indices `(i, j)` from an integer array `nums` is called an **inversion** if:

  * `i < j` and `nums[i] > nums[j]`



Return the number of permutations `perm` of `[0, 1, 2, ..., n - 1]` such that for **all** `requirements[i]`, `perm[0..end_i]` has exactly `cnt_i` inversions.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** n = 3, requirements = [[2,2],[0,0]]

**Output:** 2

**Explanation:**

The two permutations are:

  * `[2, 0, 1]`
    * Prefix `[2, 0, 1]` has inversions `(0, 1)` and `(0, 2)`.
    * Prefix `[2]` has 0 inversions.
  * `[1, 2, 0]`
    * Prefix `[1, 2, 0]` has inversions `(0, 2)` and `(1, 2)`.
    * Prefix `[1]` has 0 inversions.



**Example 2:**

**Input:** n = 3, requirements = [[2,2],[1,1],[0,0]]

**Output:** 1

**Explanation:**

The only satisfying permutation is `[2, 0, 1]`:

  * Prefix `[2, 0, 1]` has inversions `(0, 1)` and `(0, 2)`.
  * Prefix `[2, 0]` has an inversion `(0, 1)`.
  * Prefix `[2]` has 0 inversions.



**Example 3:**

**Input:** n = 2, requirements = [[0,0],[1,0]]

**Output:** 1

**Explanation:**

The only satisfying permutation is `[0, 1]`:

  * Prefix `[0]` has 0 inversions.
  * Prefix `[0, 1]` has no inversions.



**Constraints:**

  * `2 <= n <= 300`
  * `1 <= requirements.length <= n`
  * `requirements[i] = [end_i, cnt_i]`
  * `0 <= end_i <= n - 1`
  * `0 <= cnt_i <= 400`
  * The input is generated such that there is at least one `i` such that `end_i == n - 1`.
  * The input is generated such that all `end_i` are unique.

---

## ☕ Java Solutions

### 💡 Approach 1: DP on Inversion Count | Memoization | Prefix Constraints — [`Solution3193_CountTheNumberOfInversions_Approach1.java`](./Solution3193_CountTheNumberOfInversions_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The key observation is that the number of inversions in a permutation changes in a predictable way when we insert a new element into an existing permutation.

Suppose we already have a permutation of length \(n-1\) with \(k-i\) inversions. When we insert the largest element \(n-1\) into this permutation, it can contribute anywhere from \(0\) to \(n-1\) new inversions, depending on its position.

Therefore, to construct a permutation of length \(n\) with exactly \(k\) inversions, we can consider all possible contributions \(i\) of the newly inserted element. For each contribution, the remaining permutation must have exactly \(k-i\) inversions.

This gives us the recurrence:

However, the problem also provides requirements specifying the number of inversions in certain prefixes. Whenever a prefix length has a requirement, we must ensure that the inversion count matches that requirement. If it does not, that state is invalid and contributes zero.

Thus, we can define our DP state using two parameters: the current permutation length an and the required inversion count k. Using memoization, we avoid recalculating the same states and count all valid permutations modulo \(10^9+7\).

**Approach**

<!-- Describe your approach to solving the problem. -->
Store the prefix inversion requirements in a HashMap, where the prefix's ending index maps to its required inversion count.

Define helper(an, k) as the number of valid permutations of length an having exactly k inversions while satisfying all applicable requirements.

Base case: For a permutation of length 1, return 1 if the inversion count is 0; otherwise, return 0.

If the current prefix has a specified requirement and it differs from k, return 0.

If the state has already been calculated, return the memoized result.

Iterate over every possible number of new inversions contributed by inserting the largest element, from 0 to min(k, an - 1).

Recursively calculate the number of valid smaller permutations and accumulate the result modulo \(10^9+7\).

Initialize the DP table and start with the full permutation length and its required inversion count.

**Complexity**

Let \(K\) be the required inversion count for the entire permutation.
- Time complexity: \(O(nK^2)\) in the worst case, since there are \(O(nK)\) DP states and each state may iterate over up to \(K\) possible inversion contributions.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: \(O(nK)\) for the memoization table and \(O(n)\) for the recursion stack.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-inversions/solutions/8592466/)_

```java
import java.util.*;

public class Solution3193_CountTheNumberOfInversions_Approach1 {
    int[][] requirements;
    int n;
    Map<Integer, Integer> hm;
    int mod = (int)1e9 + 7;
    int dp[][];
    public int helper(int an, int k){
        //base
        if(an == 1 && k == 0) return 1;
        if(an == 1) {
            if(k > 0) return 0;
        }

        if(dp[an][k] != -1) return dp[an][k];


        if(hm.containsKey(an-1)){
            if(hm.get(an-1) != k) {
                return 0;
            }
        }

        int cnt = 0;
        for(int i = 0; i <= Math.min(k, an-1);i++){
            cnt = (cnt + helper(an-1, k-i)) % mod;
        }

        return dp[an][k] = cnt;
    }
    public int numberOfPermutations(int n, int[][] requirements) {
        this.n = n;
        this.requirements = requirements;
        hm = new HashMap<>();

        for(int req[] : requirements){
            int end = req[0];
            int cnt = req[1];

            hm.put(end , cnt);
        }
        dp = new int[n+1][hm.get(n-1)+1];
        for(int i = 0; i < n+1 ; i++){
            Arrays.fill(dp[i] , -1);
        }


        return helper(n, hm.get(n-1));
    }
}
```

### 💡 Approach 2: DP is Easy | Recursion → Memoization → Tabulation → Space Optimization (Java) — [`Solution3193_CountTheNumberOfInversions_Approach2.java`](./Solution3193_CountTheNumberOfInversions_Approach2.java)

#### 📝 Explanation

This problem is a classic **Inversion DP**.

The main challenge is deriving the correct recurrence. Once we understand how inversions change when constructing permutations, the DP becomes almost mechanical.

We'll derive the solution step by step:

1. Pure Recursion
2. Memoization
3. Bottom-Up Tabulation
4. Space Optimization

---

**Key Observation**

Suppose we already know all permutations of length `len - 1`

Now we want to construct permutations of length `len` by inserting the new largest element `len - 1` into the existing permutation.

Since it is the largest element, it never creates inversions with elements before it.

Instead, every element **after** it contributes exactly one inversion.

If we insert it

| Position                   | New Inversions |
| -------------------------- | -------------: |
| At the end                 |              0 |
| One position from the end  |              1 |
| Two positions from the end |              2 |
| ...                        |            ... |
| At the front               |        len − 1 |

Therefore, the insertion contributes anywhere from `0` to `len − 1` new inversions.

---

**DP State**

Let `f(len, inv)` represent

> Number of permutations of length `len` having exactly `inv` inversions.

---

**Transition**

Suppose inserting the largest element creates `add` new inversions.

Then the remaining permutation must already contain `inv - add` inversions.

Therefore, `f(len, inv) = Σ f(len-1, inv-add)` where `0 ≤ add ≤ min(inv, len-1)`

This is the fundamental recurrence.

---

**Prefix Requirements**

The problem additionally states that some prefixes must contain an exact number of inversions.

A prefix ending at index `i` has length `len = i + 1`

If a requirement exists, then only one inversion count is valid for that prefix.

So after computing a state, we simply reject it whenever `req[len-1] != -1` and `req[len-1] != inv`

This keeps the recurrence unchanged while eliminating invalid states.

---

**Approach 1: Pure Recursion**

**State**

Define `dfs(len, inv)` as

> Number of valid permutations of length `len` with exactly `inv` inversions while satisfying every prefix requirement.

---

**Base Case**

A permutation of length `0` is unique.

It has exactly `0` inversions. `f(0,0)=1`

All other inversion counts are impossible. `f(0,x)=0`

---

**Recursive Transition**

If the current prefix violates its inversion requirement, immediately return `0`

Otherwise, try every possible insertion position of the largest element.

Each insertion contributes `add` new inversions.

`answer = Σ dfs(len-1, inv-add)`

---

**Recursive Code**

---

**Time Complexity**

Each state branches into `len` possible insertion positions.

Without memoization, the same states are recomputed many times.

Overall complexity is exponential.

---

**Space Complexity**

Recursion depth is `O(N)`

---

**Why Recursion is Slow?**

The same state `dfs(len, inv)` is reached from many different recursive paths.

Since the answer for a state never changes, we repeatedly perform identical computations.

Dynamic Programming removes this redundancy.

---

**Approach 2: Memoization (Top-Down DP)**

**Idea**

The recursive state is fully determined by `(len, inv)`

Therefore, store `memo[len][inv]` to avoid recomputation.

Before computing a state, simply check whether it already exists.

---

**Memoization Code**

---

**Time Complexity**

There are `(N + 1) × 401` states.

Each state loops over at most `len` possible insertion positions.

Hence, `O(N² × 401)`

Since `401` is fixed by the constraints, this is effectively `O(N²)`

---

**Space Complexity**

Memo table: `O(N × 401)`

Recursion stack: `O(N)`

---

**Approach 3: Bottom-Up Tabulation**

Instead of solving recursively, we fill the DP table iteratively.

---

**DP Table Formation**

Let `dp[len][inv]` represent

> Number of valid permutations of length `len`
> containing exactly `inv` inversions.

Exactly the same state as memoization.

---

**Table Size**

`dp[n+1][401]`

Rows represent `len`
Columns represent `inv`

---

**Base Case**

There is exactly one empty permutation. `dp[0][0] = 1;`

Every other state remains `0`

---

**Why Fill Increasing Length?**

To compute `dp[len][inv]` we only need `dp[len-1][...]`

Therefore, every row depends solely on the previous row.

We iterate `len = 1 → n`

---

**Transition**

For every inversion count, try every insertion position.

`dp[len][inv] = Σ dp[len-1][inv-add]` where `0 ≤ add ≤ min(inv, len-1)`

If the current prefix has a required inversion count,

only that column is allowed.

All other columns remain `0`

---

**Tabulation Code**

---

**Time Complexity**

There are `N × 401` states.

Each state iterates over at most `len` possible insertion positions.

Therefore, `O(N² × 401)` or effectively `O(N²)` under the given constraints.

---

**Space Complexity**

`O(N × 401)`

---

**Approach 4: Space Optimization**

Notice that `dp[len][...]` only depends upon `dp[len-1][...]`

No earlier rows are ever used again.

Therefore, instead of storing the complete table, we only keep

* previous row
* current row

---

**Transition**

The recurrence remains identical.

`curr[inv] = Σ prev[inv-add]`

After finishing one length, `prev = curr;`

---

**Space Optimized Code**

---

**Time Complexity**

Exactly the same as tabulation. `O(N² × 401)`

---

**Space Complexity**

Only two rows are stored. `O(401)` which is effectively `O(1)` since `401` is a fixed constant.

---

**Understanding the DP**

Consider building permutations incrementally.

**Length = 1**

Only one permutation exists.

`[0]`

It contains `0` inversions.

---

**Length = 2**

Insert `1` into `[0]`

Two choices exist.
- `[0,1]` creates `0` new inversions.

- `[1,0]` creates `1` new inversion.

Thus,

---

**Length = 3**

Now insert `2` into every valid permutation of length two.

Each insertion can contribute `0` and `1` or `2` new inversions.

For example, `[0,1]` becomes

Exactly the recurrence `dp[len][inv] = Σ dp[len-1][inv-add]` captures all these possibilities.

Whenever a prefix requirement exists, only the inversion count matching that requirement is allowed.

All other DP states are discarded.

---

**Complexity Comparison**

| Approach        | Time            | Space                           |
| --------------- | --------------- | ------------------------------- |
| Recursion       | Exponential     | **O(N)**                        |
| Memoization     | **O(N² × 401)** | **O(N × 401)** + **O(N)** stack |
| Tabulation      | **O(N² × 401)** | **O(N × 401)**                  |
| Space Optimized | **O(N² × 401)** | **O(401)**                      |

---

**Key Takeaways**

* The problem is built on the classic **inversion-count DP** recurrence obtained by inserting the largest element into smaller permutations.
* The DP state is `(length, inversionCount)`, representing the number of valid permutations of a given length with an exact inversion count.
* Prefix constraints do not change the recurrence. They simply invalidate states whose inversion count doesn't match the required value for that prefix.
* Memoization eliminates repeated recursive computations, while tabulation computes states iteratively by increasing permutation length.
* Since each row depends only on the previous row, the DP can be optimized from `O(N × 401)` space to `O(401)` using rolling arrays.

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-inversions/solutions/8408862/)_

```java
import java.util.*;

public class Solution3193_CountTheNumberOfInversions_Approach2 {
    static final int MOD = 1_000_000_007;
    int[] req;

    int dfs(int len, int inv) {
        // impossible
        if (inv < 0) return 0;

        // base case
        if (len == 0) {
            return inv == 0 ? 1 : 0;
        }

        // if this prefix has a requirement, it must match
        if (req[len - 1] != -1 && req[len - 1] != inv) {
            return 0;
        }

        int ans = 0;

        for (int add = 0; add < len && add <= inv; add++) {
            ans = (ans + dfs(len - 1, inv - add)) % MOD;
        }

        return ans;
    }

    public int numberOfPermutations(int n, int[][] requirements) {
        req = new int[n];
        Arrays.fill(req, -1);

        for (int[] r : requirements) {
            req[r[0]] = r[1];
        }

        int ans = 0;
        for (int inv = 0; inv <= 400; inv++) {
            ans = (ans + dfs(n, inv)) % MOD;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3193_CountTheNumberOfInversions_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3193_count_the_number_of_inversions/java/Solution3193_CountTheNumberOfInversions_Approach1Test.java)
- [`Solution3193_CountTheNumberOfInversions_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3193_count_the_number_of_inversions/java/Solution3193_CountTheNumberOfInversions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
