<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1458 — Max Dot Product of Two Subsequences

### *Dynamic Programming · Array, Dynamic Programming, Longest Common Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1458** | 🔴 Hard | Array, Dynamic Programming, Longest Common Subsequence | [`Solution1458_MaxDotProductOfTwoSubsequences_Approach1.java`](./Solution1458_MaxDotProductOfTwoSubsequences_Approach1.java) · [`Solution1458_MaxDotProductOfTwoSubsequences_Approach2.java`](./Solution1458_MaxDotProductOfTwoSubsequences_Approach2.java) · [`Solution1458_MaxDotProductOfTwoSubsequences_Approach3.java`](./Solution1458_MaxDotProductOfTwoSubsequences_Approach3.java) | [Open Problem](https://leetcode.com/problems/max-dot-product-of-two-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two arrays `nums1` and `nums2`.

Return the maximum dot product between **non-empty** subsequences of nums1 and nums2 with the same length.

A subsequence of an array is a new array which is formed from the original array by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (ie, `[2,3,5]` is a subsequence of `[1,2,3,4,5]` while `[1,5,3]` is not).

**Example 1:**
    
    
    **Input:** nums1 = [2,1,-2,5], nums2 = [3,0,-6]
    **Output:** 18
    **Explanation:** Take subsequence [2,-2] from nums1 and subsequence [3,-6] from nums2.
    Their dot product is (2*3 + (-2)*(-6)) = 18.

**Example 2:**
    
    
    **Input:** nums1 = [3,-2], nums2 = [2,-6,7]
    **Output:** 21
    **Explanation:** Take subsequence [3] from nums1 and subsequence [7] from nums2.
    Their dot product is (3*7) = 21.

**Example 3:**
    
    
    **Input:** nums1 = [-1,-1], nums2 = [1,1]
    **Output:** -1
    **Explanation:** Take subsequence [-1] from nums1 and subsequence [1] from nums2.
    Their dot product is -1.

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 500`
  * `-1000 <= nums1[i], nums2[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Choice Taking — [`Solution1458_MaxDotProductOfTwoSubsequences_Approach1.java`](./Solution1458_MaxDotProductOfTwoSubsequences_Approach1.java)

#### 📝 Explanation

**LeetCode 1458 — Max Dot Product of Two Subsequences**

**🧠 Intuition**

Imagine you have **two rows of partners**, each standing in a fixed order:

- `nums1` on the left
- `nums2` on the right

Each person has a value. When you pair one person from `nums1` with one from `nums2`, you earn a ** score** equal to: `nums1[i] × nums2[j]`

Your goal is to form **two non-empty subsequences** (one from each list) such that the **sum of products of paired elements is maximized**.

---

**🔒 Rules / Constraints**

1. **Order Must Be Preserved (Subsequence Rule)**
   - If you pair `nums1[i]` with `nums2[j]`, the next pair must use indices strictly greater than `i` and `j`.
   - You cannot go backward in either list.

2. **At Least One Pair Is Mandatory**
   - You cannot choose an empty subsequence.
   - This is crucial when all numbers are negative — the answer may be a single pair.

3. **Skipping Is Allowed**
   - You may skip elements from either array if pairing them is not beneficial.

---

**🤔 Core Challenge**

The main difficulty is that:
- Adding more pairs does **not always** increase the score.
- Negative values can reduce the total sum.
- Sometimes the optimal answer is to **start and end** with a single pair.

So at every step, we must carefully choose between:
- pairing,
- skipping,
- or stopping.

---

**💡 Approach — Dynamic Programming (Memoization)**

We solve this using **Dynamic Programming with Memoization** to avoid recomputing overlapping subproblems.

---

**🔑 DP Definition**

Let: `dp(i, j)`

be the **maximum dot product** obtainable using subsequences from:
- `nums1[i:]`
- `nums2[j:]`

---

**🔄 Choices at State (i, j)**

At each position `(i, j)`, we have **four possible actions**:

**1️⃣ Pair and Continue**

Pair the current elements and continue with the remaining arrays:

`nums1[i] × nums2[j] + dp(i+1, j+1)`

This ensures we always select **at least one pair**, even when continuing would reduce the score.

---

**3️⃣ Skip Element from `nums1`**

Ignore `nums1[i]` and move forward:

`dp(i+1, j)`
---

**4️⃣ Skip Element from `nums2`**

Ignore `nums2[j]` and move forward:
`dp(i, j+1)`

---

**✅ State Transition**

We take the **maximum** of all four options:

`dp(i, j) = max(
nums1[i] × nums2[j] + dp(i+1, j+1),
nums1[i] × nums2[j],
dp(i+1, j),
dp(i, j+1)
)`

Each `(i, j)` result is stored in a memo table so it is computed **only once**.

---

**🧮 Complexity Analysis**

**⏱ Time Complexity**

- There are `N × M` unique `(i, j)` states.
- Each state is computed exactly once. `(OxN)`

---

**💾 Space Complexity**

- Memoization table stores results for each `(i, j)`.

---

**🎯 Key Takeaways**

- Handles **negative values** correctly
- Guarantees **non-empty subsequences**
- Efficient due to memoization
- Classic example of **DP on two sequences**
- Common pattern in medium–hard interview problems

---

**🚀 Final Thought**

If you understand this problem, you’ve learned a powerful DP technique:
**choosing between extending, restarting, or skipping while preserving order**.

This pattern appears frequently in advanced dynamic programming problems.

_Explanation source: [original post](https://leetcode.com/problems/max-dot-product-of-two-subsequences/solutions/7476666/)_

```java
import java.util.*;

public class Solution1458_MaxDotProductOfTwoSubsequences_Approach1 {
    int[] nums1, nums2;
    int[][] memo;
    int n, m;
    final int NEG_INF = (int) -1e9;

    int dp(int i, int j) {
        if (i == n || j == m)
            return NEG_INF;

        if (memo[i][j] != Integer.MIN_VALUE)
            return memo[i][j];

        int take = nums1[i] * nums2[j];

        int res = Math.max(
            Math.max(
                take + dp(i + 1, j + 1), // take both and continue
                take                    // take and end here
            ),
            Math.max(
                dp(i + 1, j),           // skip nums1[i]
                dp(i, j + 1)            // skip nums2[j]
            )
        );

        return memo[i][j] = res;
    }

    public int maxDotProduct(int[] a, int[] b) {
        nums1 = a;
        nums2 = b;
        n = nums1.length;
        m = nums2.length;

        memo = new int[n][m];
        for (int i = 0; i < n; i++)
            Arrays.fill(memo[i], Integer.MIN_VALUE);

        return dp(0, 0);
    }
}
```

### 💡 Approach 2: O(N×M) DP | Handle All Negative Cases | Max Dot Product | C++·Java·Python·JS·TS·C#·C.Go.Kotlin.Swift — [`Solution1458_MaxDotProductOfTwoSubsequences_Approach2.java`](./Solution1458_MaxDotProductOfTwoSubsequences_Approach2.java)

```java
import java.util.*;

public class Solution1458_MaxDotProductOfTwoSubsequences_Approach2 {
    public int maxDotProduct(int[] a, int[] b) {
        int n = a.length, m = b.length;
        int NEG = (int)-1e9;
        int[][] dp = new int[n+1][m+1];
        
        for(int i=0;i<=n;i++)
            for(int j=0;j<=m;j++)
                dp[i][j] = NEG;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                int take = a[i-1]*b[j-1] + Math.max(0, dp[i-1][j-1]);
                dp[i][j] = Math.max(take, Math.max(dp[i-1][j], dp[i][j-1]));
            }
        }
        return dp[n][m];
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1458_MaxDotProductOfTwoSubsequences_Approach3.java`](./Solution1458_MaxDotProductOfTwoSubsequences_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have two arrays of numbers and need to find the maximum possible dot product between their subsequences. A subsequence means we can delete some elements (but keep the order), and both subsequences must have the same length. The dot product is the sum of pairwise multiplications.

**Key Insight:** Instead of trying every possible combination (which would be exponential), we use dynamic programming to build the solution step by step. At each step, we decide whether to include the current pair of elements or skip them.

---

You can build the solution gradually by considering one pair of elements at a time.

The secret is to realize that the optimal answer for the first `i` elements of `nums1` and first `j` elements of `nums2` depends on four simple choices at each step:
- Take just the current pair and start fresh
- Take the current pair and add it to what we had before
- Skip the current element from `nums1`
- Skip the current element from `nums2`

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Best subsequences: `[2, -2]` from nums1 and `[3, -6]` from nums2
- Dot product: `2*3 + (-2)*(-6) = 6 + 12 = 18`
- **Answer:** 18

**💠 **Example 2**

**Analysis:**
- Even though both arrays have negative numbers, their product is positive: `(-1)*(-1) = 1`
- Best subsequences: `[-1, -1]` and `[1, 1]`
- Dot product: `(-1)*1 + (-1)*1 = -2`
- Actually wait, better to take just one pair: `[-1]` and `[1]` gives `-1`
- Even better: take the positive product of negatives: `[-1]` and `[1]` is `-1`, but `[-1, -1]` and `[1, 1]` is `-2` which is worse
- Actually the maximum is `-1` (just one pair)
- **Answer:** -1

**💠 **Example 3**

**Analysis:**
- Possible pairs: `3*2 = 6`, `(-2)*(-6) = 12`, `3*7 = 21`, `(-2)*7 = -14`
- Best combination: `[3]` and `[7]` gives `21`
- Or `[3, -2]` and `[2, -6]` gives `6 + 12 = 18`
- Maximum is `21`
- **Answer:** 21

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION</span>**

**What's happening here:**
- `n` and `m` store the lengths of both arrays
- `dp` is a 2D array with dimensions `(n+1) x (m+1)`
- We add `+1` to handle the case of zero elements (empty prefix)

**Simply put:** We're creating a table where `dp[i][j]` will store the maximum dot product we can get using the first `i` elements of `nums1` and first `j` elements of `nums2`

---

**<span style="color:#1E90FF">STEP 2: FILLING WITH INITIAL VALUES</span>**

**What's happening here:**
- We fill the entire table with a very small number (`Integer.MIN_VALUE / 2`)
- This represents "negative infinity" — the worst possible score
- We use `/ 2` to avoid overflow when adding negative numbers later

---

**<span style="color:#1E90FF">STEP 3: THE MAIN DYNAMIC PROGRAMMING LOOP</span>**

**Breaking it down:**

**Line 1-2:** We iterate through all pairs of positions `(i, j)` where `i` goes from 1 to `n` and `j` from 1 to `m`.
- `i` represents "using first i elements of nums1"
- `j` represents "using first j elements of nums2"
- Note: `nums1[i-1]` is the actual i-th element (since arrays are 0-indexed)

**Line 3:** `int product = nums1[i - 1] * nums2[j - 1];`
- Calculate the product of current elements
- Example: If `nums1[i-1] = -2` and `nums2[j-1] = -6`, then `product = 12`

**Line 5:** `int max = product;`
- **Option 1:** Start a new subsequence with just this pair
- This is always a valid option since we need non-empty subsequences

**Line 6:** `int candidate = product + dp[i - 1][j - 1];`
- **Option 2:** Take the current pair AND add it to the best we could do with the previous elements
- `dp[i-1][j-1]` is the maximum dot product using first `i-1` elements of nums1 and first `j-1` elements of nums2
- We're extending those subsequences with the current pair

**Line 7:** `if (candidate > max) max = candidate;`
- If Option 2 is better than Option 1, update our maximum

**Line 8:** `if (dp[i - 1][j] > max) max = dp[i - 1][j];`
- **Option 3:** Skip the current element of nums1
- Use the best result without including `nums1[i-1]`
- This corresponds to making subsequences from first `i-1` elements of nums1 and first `j` elements of nums2

**Line 9:** `if (dp[i][j - 1] > max) max = dp[i][j - 1];`
- **Option 4:** Skip the current element of nums2
- Use the best result without including `nums2[j-1]`
- This corresponds to making subsequences from first `i` elements of nums1 and first `j-1` elements of nums2

**Line 10:** `dp[i][j] = max;`
- Store the best of all four options for this position

---

**<span style="color:#1E90FF">STEP 4: RETURNING THE RESULT</span>**

**What's happening here:**
- After filling the entire table, `dp[n][m]` contains the maximum dot product for the full arrays
- This considers all possible subsequences of equal length from both arrays

---

**VISUAL EXAMPLE WITH TEST CASE**

Let's trace through `nums1 = [2, 1, -2, 5]` and `nums2 = [3, 0, -6]`:

**Initial table (simplified):**

**After processing (i=1, j=1):** `product = 2*3 = 6`
- Options: 6 (start new), -∞+6, -∞, -∞
- `dp[1][1] = 6`

**After processing (i=3, j=3):** `product = (-2)*(-6) = 12`
- `dp[2][2] = 6` (from earlier)
- Options: 12 (new), 6+12=18, `dp[2][3]=6`, `dp[3][2]=6`
- `dp[3][3] = 18` ← the maximum we're looking for!

**Final answer:** `dp[4][3] = 18`

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/max-dot-product-of-two-subsequences/solutions/7477489/)_

```java
import java.util.*;

public class Solution1458_MaxDotProductOfTwoSubsequences_Approach3 {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int n = nums1.length, m = nums2.length;
        
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE / 2);
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                int product = nums1[i - 1] * nums2[j - 1];
                
                int max = product;
                int candidate = product + dp[i - 1][j - 1];
                if (candidate > max) max = candidate;
                if (dp[i - 1][j] > max) max = dp[i - 1][j];
                if (dp[i][j - 1] > max) max = dp[i][j - 1];
                dp[i][j] = max;
            }
        }
        
        return dp[n][m];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1458_MaxDotProductOfTwoSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1458_max_dot_product_of_two_subsequences/java/Solution1458_MaxDotProductOfTwoSubsequences_Approach1Test.java)
- [`Solution1458_MaxDotProductOfTwoSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1458_max_dot_product_of_two_subsequences/java/Solution1458_MaxDotProductOfTwoSubsequences_Approach2Test.java)
- [`Solution1458_MaxDotProductOfTwoSubsequences_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1458_max_dot_product_of_two_subsequences/java/Solution1458_MaxDotProductOfTwoSubsequences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
