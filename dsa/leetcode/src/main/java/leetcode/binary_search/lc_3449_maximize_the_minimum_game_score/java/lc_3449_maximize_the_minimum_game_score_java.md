<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3449 — Maximize the Minimum Game Score

### *Binary Search · Array, Binary Search, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3449** | 🔴 Hard | Array, Binary Search, Greedy | [`Solution3449_MaximizeTheMinimumGameScore_Approach1.java`](./Solution3449_MaximizeTheMinimumGameScore_Approach1.java) · [`Solution3449_MaximizeTheMinimumGameScore_Approach2.java`](./Solution3449_MaximizeTheMinimumGameScore_Approach2.java) · [`Solution3449_MaximizeTheMinimumGameScore_Approach3.java`](./Solution3449_MaximizeTheMinimumGameScore_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-the-minimum-game-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `points` of size `n` and an integer `m`. There is another array `gameScore` of size `n`, where `gameScore[i]` represents the score achieved at the `i^th` game. Initially, `gameScore[i] == 0` for all `i`.

You start at index -1, which is outside the array (before the first position at index 0). You can make **at most** `m` moves. In each move, you can either:

  * Increase the index by 1 and add `points[i]` to `gameScore[i]`.
  * Decrease the index by 1 and add `points[i]` to `gameScore[i]`.



**Note** that the index must always remain within the bounds of the array after the first move.

Return the **maximum possible minimum** value in `gameScore` after **at most** `m` moves.

**Example 1:**

**Input:** points = [2,4], m = 3

**Output:** 4

**Explanation:**

Initially, index `i = -1` and `gameScore = [0, 0]`.

Move | Index | gameScore  
---|---|---  
Increase `i` | 0 | `[2, 0]`  
Increase `i` | 1 | `[2, 4]`  
Decrease `i` | 0 | `[4, 4]`  
  
The minimum value in `gameScore` is 4, and this is the maximum possible minimum among all configurations. Hence, 4 is the output.

**Example 2:**

**Input:** points = [1,2,3], m = 5

**Output:** 2

**Explanation:**

Initially, index `i = -1` and `gameScore = [0, 0, 0]`.

Move | Index | gameScore  
---|---|---  
Increase `i` | 0 | `[1, 0, 0]`  
Increase `i` | 1 | `[1, 2, 0]`  
Decrease `i` | 0 | `[2, 2, 0]`  
Increase `i` | 1 | `[2, 4, 0]`  
Increase `i` | 2 | `[2, 4, 3]`  
  
The minimum value in `gameScore` is 2, and this is the maximum possible minimum among all configurations. Hence, 2 is the output.

**Constraints:**

  * `2 <= n == points.length <= 5 * 10^4`
  * `1 <= points[i] <= 10^6`
  * `1 <= m <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Search | Short Code | Beginner Friendly | Example Walkthrough — [`Solution3449_MaximizeTheMinimumGameScore_Approach1.java`](./Solution3449_MaximizeTheMinimumGameScore_Approach1.java)

#### 📝 Explanation

**Intuition**

- **🎯 Key Observation:**
  To maximize the minimum value in the **gameScore** array after at most **m** moves, we must ensure every game’s score is raised to at least a target value **v**.
  - For each game with point value **p**, we need at least ⌈**v/p**⌉ moves to raise its score to **v**.
  - **Moving forward** (increase index) and **moving backward** (decrease index) incur extra move costs; roughly, to “fix” a game’s score you pay a cost of roughly **(2 × ops - 1)** moves.
  - We use a **binary search** over possible target values **v** to determine the maximum achievable minimum score while ensuring the total moves do not exceed **m**.

---

**Example**

Let’s take **points = [2, 4]** and **m = 3**. Our goal is to maximize the minimum value in **gameScore**.

| **Move** | **Action**      | **Index** | **gameScore**     | **Explanation**                          |
|:--------:|:---------------:|:---------:|:-----------------:|:-----------------------------------------|
| 1️⃣      | Increase index  | 0         | [**2**, 0]        | Added **2** from **points[0]** (2️⃣)       |
| 2️⃣      | Increase index  | 1         | [2, **4**]        | Added **4** from **points[1]** (4️⃣)       |
| 3️⃣      | Decrease index  | 0         | [**4**, 4]        | Added **2** again to gameScore[0]          |

- **Minimum gameScore:** 4
- **Output:** **4** ✅

---

**Complexity**

- **Time Complexity:** O(n · log(max_answer))
- **Space Complexity:** O(n)

---

---

**Happy coding! 🎉**

---

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-minimum-game-score/solutions/6396175/)_

```java
import java.util.*;

public class Solution3449_MaximizeTheMinimumGameScore_Approach1 {
    private boolean possible(long t, int[] pts, int M) {
        long mv = 0, ext = 0, bon = 0;
        for (int p : pts) {
            long req = (t + p - 1L) / p;
            if (ext >= req) { ext = 0; bon++; }
            else { long d = req - ext; mv += 2 * d - 1 + bon; ext = d - 1; bon = 0; }
            if (mv > M) return false;
        }
        return true;
    }
    public long maxScore(int[] pts, int M) {
        if (M < pts.length) return 0;
        long lo = 1, hi = (long)1e18, ans = 0;
        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            if (possible(mid, pts, M)) { ans = mid; lo = mid + 1; }
            else hi = mid - 1;
        }
        return ans;
    }
}
```

### 💡 Approach 2: [Java/C++/Python] Greedy + Binary Search — [`Solution3449_MaximizeTheMinimumGameScore_Approach2.java`](./Solution3449_MaximizeTheMinimumGameScore_Approach2.java)

#### 📝 Explanation

[Java/C++/Python] Greedy + Binary Search
----------------------------------------------

**Explanation**

`check` function will check the steps necessay to make game score to `target`.
If `gameScore[i]` doesn't reach the `target`,
we will move greedily by +1 then -1.

`k` is the number of move we reach at `A[i]`,
each time we will increment `k * 2 - 1` to the result `res`.

For example, if we need 3 of `A[0]`,
it takes `A[0], A[1], A[0], A[1], A[0]`,
which is 5 moves,
and we update `k = 2` for `A[1]`.

We binary search the result to find
the biggest `target` we can get.

**Complexity**

Time `O(logm + logA)`
Space `O(1)`
<br>

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-minimum-game-score/solutions/6401537/)_

```java
import java.util.*;

public class Solution3449_MaximizeTheMinimumGameScore_Approach2 {
    public long maxScore(int[] A, int m) {
            long l = 0, r = 1L * (m + 1) / 2 * A[0];
            while (l < r) {
                long mid = (l + r + 1) / 2;
                if (check(A, mid, m)) {
                    l = mid;
                } else {
                    r = mid - 1;
                }
            }
            return l;
        }
        private boolean check(int[] A, long target, int m) {
            long res = 0, k = 0;
            int n = A.length;
            for (int i = 0; i < n; ++i) {
                if (i == n - 1 && 1L * k * A[i] >= target) break;
                k = Math.max((target + A[i] - 1) / A[i] - k - 1, 0);
                res += k * 2 + 1;
                if (res > m) {
                    return false;
                }
            }
            return true;
        }
}
```

### 💡 Approach 3: EASY JAVA SOLUTION USING  BINARY SEARCH  {PLZ UPVOTE ME GUYS} — [`Solution3449_MaximizeTheMinimumGameScore_Approach3.java`](./Solution3449_MaximizeTheMinimumGameScore_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem requires us to maximize the score while ensuring that the total operations do not exceed a given limit, m. Since increasing the score monotonically requires more operations, we can leverage binary search to efficiently determine the maximum achievable score.

**Approach**

Binary Search on Answer:

The answer lies between 1 and 10^18, so we use binary search to find the maximum score.
We check whether a given score val can be achieved within m operations using a helper function.
Helper Function (canAchieve)

This function iterates over the points array while keeping track of total operations used.
It computes the minimum number of operations required to achieve val using the given points.
If the total operations exceed m, we return false; otherwise, we return true.
Updating the Search Space:

If canAchieve(mid) is true, we update ans = mid and continue searching in the upper half (left = mid + 1).
Otherwise, we search in the lower half (right = mid - 1).

**Complexity**

- Time complexity:
The binary search runs in O(log M) iterations, where M = 10^18.
The canAchieve function runs in O(n) for each binary search step.
Hence, the total time complexity is O(n log M).
- Space complexity:
We use only a few extra variables, leading to O(1) auxiliary space.

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-minimum-game-score/solutions/6396124/)_

```java
import java.util.*;

public class Solution3449_MaximizeTheMinimumGameScore_Approach3 {
    public long maxScore(int[] points, int m) {
        int n = points.length;
        if (m < n) return 0;

        long left = 1, right = (long) 1e18, ans = 0;
        
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (canAchieve(points, n, m, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return ans;
    }
    
    private boolean canAchieve(int[] points, int n, int m, long val) {
        long total = 0, transfer = 0, skipAdd = 0;
        
        for (int i = 0; i < n && total <= m; i++) {
            int point = points[i];
            long necessary = (val + point - 1) / point;
            
            if (transfer >= necessary) {
                transfer = 0;
                skipAdd++;
            } else {
                long p = transfer * (long) point;
                long ops = ((val - p) + point - 1) / point;
                total += 2 * ops - 1;
                total += skipAdd;
                
                transfer = Math.max(ops - 1, 0);
                skipAdd = 0;
            }
        }
        
        return total <= m;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3449_MaximizeTheMinimumGameScore_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3449_maximize_the_minimum_game_score/java/Solution3449_MaximizeTheMinimumGameScore_Approach1Test.java)
- [`Solution3449_MaximizeTheMinimumGameScore_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3449_maximize_the_minimum_game_score/java/Solution3449_MaximizeTheMinimumGameScore_Approach2Test.java)
- [`Solution3449_MaximizeTheMinimumGameScore_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3449_maximize_the_minimum_game_score/java/Solution3449_MaximizeTheMinimumGameScore_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
