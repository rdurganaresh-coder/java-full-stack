<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #920 — Number of Music Playlists

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#920** | 🔴 Hard | Math, Dynamic Programming, Combinatorics | [`Solution0920_NumberOfMusicPlaylists_Approach1.java`](./Solution0920_NumberOfMusicPlaylists_Approach1.java) · [`Solution0920_NumberOfMusicPlaylists_Approach2.java`](./Solution0920_NumberOfMusicPlaylists_Approach2.java) · [`Solution0920_NumberOfMusicPlaylists_Approach3.java`](./Solution0920_NumberOfMusicPlaylists_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-music-playlists/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Your music player contains `n` different songs. You want to listen to `goal` songs (not necessarily different) during your trip. To avoid boredom, you will create a playlist so that:

  * Every song is played **at least once**.
  * A song can only be played again only if `k` other songs have been played.



Given `n`, `goal`, and `k`, return _the number of possible playlists that you can create_. Since the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 3, goal = 3, k = 1
    **Output:** 6
    **Explanation:** There are 6 possible playlists: [1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], and [3, 2, 1].
    

**Example 2:**
    
    
    **Input:** n = 2, goal = 3, k = 0
    **Output:** 6
    **Explanation:** There are 6 possible playlists: [1, 1, 2], [1, 2, 1], [2, 1, 1], [2, 2, 1], [2, 1, 2], and [1, 2, 2].
    

**Example 3:**
    
    
    **Input:** n = 2, goal = 3, k = 1
    **Output:** 2
    **Explanation:** There are 2 possible playlists: [1, 2, 1] and [2, 1, 2].
    

**Constraints:**

  * `0 <= k < n <= goal <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0920_NumberOfMusicPlaylists_Approach1.java`](./Solution0920_NumberOfMusicPlaylists_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The task is to create a music playlist with `n` different songs and a total of `goal` songs, where each song must be played at least once, and a song can only be played again if `k` other songs have been played. The challenge is to calculate the total number of possible playlists.

At first glance, this might seem daunting. However, by using dynamic programming, we can break the problem down into manageable parts. We start by recognizing that the number of playlists of length `i` with `j` unique songs depends on the number of playlists of length `i-1` with `j-1` and `j` unique songs. This leads us to a dynamic programming solution.

**Live Coding + Explenation**

**Approach**

1. **Understanding the Problem**: The problem involves creating a playlist with `n` different songs, such that each song is played at least once, and a song can only be played again if `k` other songs have been played. We are required to find the number of possible playlists that can be created.

2. **Identify the Approach**: We recognize this as a problem that can be solved using dynamic programming, a technique that breaks down a complex problem into simpler subproblems and avoids redundant computation by storing the results of these subproblems.

3. **Initialization**: We initialize a 2D dynamic programming table, `dp`, with two rows and `n+1` columns. Each cell `dp[i][j]` represents the number of playlists of length `i` with `j` unique songs.

   - **Why only two rows in our DP table?** You might be wondering why we\'re using `i%2` and `(i - 1)%2` in our `dp` table. This is a memory optimization technique called "rolling array" or "sliding window". Since our current state only depends on the previous state, we don\'t need to store all the states. We only need a 2-row `dp` table: one row for the current state `i` and one row for the previous state `i - 1`. By using `i%2`, we ensure that `i` is always mapped to either `0` or `1`, effectively keeping our `dp` table within 2 rows.

4. **Populating the DP Table**: We start populating the DP table from the first song to the goal. For each song, we consider two cases - adding a new song or adding an old song.

   - **Adding a New Song**: If we add a new song, it has to be one of the songs that have not yet been included in the playlist. Hence, the number of ways to do this is the number of ways to create a playlist of length `i - 1` with `j - 1` unique songs, times the number of new songs available, which is `n - (j - 1)`.

   - **Adding an Old Song**: If we add an old song, it has to be one of the songs that were not among the last `k` songs played. Hence, the number of ways to do this is the number of ways to create a playlist of length `i - 1` with `j` unique songs, times the number of old songs available, which is `j - k`.

5. **Modulo Operation**: Since the number of ways can be very large, we take the modulo of the count of ways by `10^9 + 7` after each step to prevent overflow.

6. **Return the Result**: Finally, the number of playlists that meet all conditions is represented by `dp[goal%2][n]`, and we return this as our answer.

**Complexity**

- Time complexity: $$O(n \\times \\text{{goal}})$$, as we need to calculate a result for each combination of playlist lengths and song quantities.
- Space complexity: $$O(n)$$, as we only maintain two rows of the `dp` table at any point in time, significantly optimizing our space usage.

**Performance**

| Language | Runtime (ms) | Beats (%) | Memory (MB) | Beats (%) |
|----------|--------------|-----------|-------------|-----------|
| Rust     | 0            | 100.00    | 2.1         | 100.00    |
| C++      | 0            | 100.00    | 6.5         | 58.11     |
| Go       | 1            | 50.00     | 2.0         | 100.00    |
| Java     | 5            | 82.42     | 39.2        | 97.80     |
| C#       | 19           | 100.00    | 27.1        | 100.00    |
| JavaScript| 50          | 100.00    | 44.6        | 100.00    |
| Python   | 55           | 83.46     | 16.3        | 90.98     |

_Explanation source: [original post](https://leetcode.com/problems/number-of-music-playlists/solutions/3869510/)_

```java
import java.util.*;

public class Solution0920_NumberOfMusicPlaylists_Approach1 {
    public int numMusicPlaylists(int n, int goal, int k) {
        int MOD = 1_000_000_007;

        // Initialize the DP table
        long[][] dp = new long[goal + 1][n + 1];
        dp[0][0] = 1;

        for (int i = 1; i <= goal; i++) {
            for (int j = 1; j <= Math.min(i, n); j++) {
                // The i-th song is a new song
                dp[i][j] = dp[i - 1][j - 1] * (n - j + 1) % MOD;
                // The i-th song is a song we have played before
                if (j > k) {
                    dp[i][j] = (dp[i][j] + dp[i - 1][j] * (j - k)) % MOD;
                }
            }
        }

        return (int) dp[goal][n];
    }

}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0920_NumberOfMusicPlaylists_Approach2.java`](./Solution0920_NumberOfMusicPlaylists_Approach2.java)

```java
import java.util.*;

public class Solution0920_NumberOfMusicPlaylists_Approach2 {
    private final int MOD = 1_000_000_007;
    private Long[][] dp;

    public int numMusicPlaylists(int n, int goal, int k) {
        dp = new Long[goal + 1][n + 1];
        for(Long[] row : dp) {
            Arrays.fill(row, -1L);
        }
        return (int) (numberOfPlaylists(goal, n, k, n));
    }

    private long numberOfPlaylists(int i, int j, int k, int n) {
        // Base cases
        if (i == 0 && j == 0) {
            return 1;
        }
        if (i == 0 || j == 0) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        // DP transition: add a new song or replay an old one
        dp[i][j] = (numberOfPlaylists(i - 1, j - 1, k, n) * (n - j + 1)) % MOD;
        if (j > k) {
            dp[i][j] += (numberOfPlaylists(i - 1, j, k, n) * (j - k)) % MOD;
            dp[i][j] %= MOD;
        }
        return dp[i][j];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0920_NumberOfMusicPlaylists_Approach3.java`](./Solution0920_NumberOfMusicPlaylists_Approach3.java)

```java
import java.util.*;

public class Solution0920_NumberOfMusicPlaylists_Approach3 {
    private static final long MOD = 1_000_000_007;

    // Pre-calculated factorials and inverse factorials
    private long[] factorial;
    private long[] invFactorial;

    // Main method: calculates number of playlists
    public int numMusicPlaylists(int n, int goal, int k) {
        // Pre-calculate factorials and inverse factorials
        precalculateFactorials(n);

        // Initialize variables for calculation
        int sign = 1;
        long answer = 0;

        // Loop from 'n' down to 'k'
        for (int i = n; i >= k; i--) {
            // Calculate temporary result for this iteration
            long temp = power(i - k, goal - k);
            temp = (temp * invFactorial[n - i]) % MOD;
            temp = (temp * invFactorial[i - k]) % MOD;

            // Add or subtract temporary result to/from answer
            answer = (answer + sign * temp + MOD) % MOD;

            // Flip sign for next iteration
            sign *= -1;
        }

        // Final result is n! * answer, all under modulo
        return (int) ((factorial[n] * answer) % MOD);
    }

    // Method to pre-calculate factorials and inverse factorials up to 'n'
    private void precalculateFactorials(int n) {
        factorial = new long[n + 1];
        invFactorial = new long[n + 1];
        factorial[0] = invFactorial[0] = 1;

        // Calculate factorials and inverse factorials for each number up to 'n'
        for (int i = 1; i <= n; i++) {
            factorial[i] = (factorial[i - 1] * i) % MOD;
            // Inverse factorial calculated using Fermat's Little Theorem
            invFactorial[i] = power(factorial[i], (int) (MOD - 2));
        }
    }

    // Method to calculate power of a number under modulo using binary exponentiation
    private long power(long base, int exponent) {
        long result = 1L;

        // Loop until exponent is not zero
        while (exponent > 0) {
            // If exponent is odd, multiply result with base
            if ((exponent & 1) == 1) {
                result = (result * base) % MOD;
            }
            // Divide the exponent by 2 and square the base
            exponent >>= 1;
            base = (base * base) % MOD;
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0920_NumberOfMusicPlaylists_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0920_number_of_music_playlists/java/Solution0920_NumberOfMusicPlaylists_Approach1Test.java)
- [`Solution0920_NumberOfMusicPlaylists_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0920_number_of_music_playlists/java/Solution0920_NumberOfMusicPlaylists_Approach2Test.java)
- [`Solution0920_NumberOfMusicPlaylists_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0920_number_of_music_playlists/java/Solution0920_NumberOfMusicPlaylists_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
