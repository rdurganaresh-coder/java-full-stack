<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1340 — Jump Game V

### *Dynamic Programming · Array, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1340** | 🔴 Hard | Array, Dynamic Programming, Sorting | [`Solution1340_JumpGameV_Approach1.java`](./Solution1340_JumpGameV_Approach1.java) · [`Solution1340_JumpGameV_Approach2.java`](./Solution1340_JumpGameV_Approach2.java) · [`Solution1340_JumpGameV_Approach3.java`](./Solution1340_JumpGameV_Approach3.java) | [Open Problem](https://leetcode.com/problems/jump-game-v/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr` and an integer `d`. In one step you can jump from index `i` to index:

  * `i + x` where: `i + x < arr.length` and ` 0 < x <= d`.
  * `i - x` where: `i - x >= 0` and ` 0 < x <= d`.



In addition, you can only jump from index `i` to index `j` if `arr[i] > arr[j]` and `arr[i] > arr[k]` for all indices `k` between `i` and `j` (More formally `min(i, j) < k < max(i, j)`).

You can choose any index of the array and start jumping. Return _the maximum number of indices_ you can visit.

Notice that you can not jump outside of the array at any time.

**Example 1:**

![](./images/lc_1340_jump_game_v_img1.jpg)
    
    
    **Input:** arr = [6,4,14,6,8,13,9,7,10,6,12], d = 2
    **Output:** 4
    **Explanation:** You can start at index 10. You can jump 10 --> 8 --> 6 --> 7 as shown.
    Note that if you start at index 6 you can only jump to index 7. You cannot jump to index 5 because 13 > 9. You cannot jump to index 4 because index 5 is between index 4 and 6 and 13 > 9.
    Similarly You cannot jump from index 3 to index 2 or index 1.
    

**Example 2:**
    
    
    **Input:** arr = [3,3,3,3,3], d = 3
    **Output:** 1
    **Explanation:** You can start at any index. You always cannot jump to any index.
    

**Example 3:**
    
    
    **Input:** arr = [7,6,5,4,3,2,1], d = 1
    **Output:** 7
    **Explanation:** Start at index 0. You can visit all the indices. 
    

**Constraints:**

  * `1 <= arr.length <= 1000`
  * `1 <= arr[i] <= 10^5`
  * `1 <= d <= arr.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1340_JumpGameV_Approach1.java`](./Solution1340_JumpGameV_Approach1.java)

```java
import java.util.*;

public class Solution1340_JumpGameV_Approach1 {

    private int[] f;

    private void dfs(int[] arr, int id, int d, int n) {
        if (f[id] != -1) {
            return;
        }
        f[id] = 1;
        for (int i = id - 1; i >= 0 && id - i <= d && arr[id] > arr[i]; --i) {
            dfs(arr, i, d, n);
            f[id] = Math.max(f[id], f[i] + 1);
        }
        for (int i = id + 1; i < n && i - id <= d && arr[id] > arr[i]; ++i) {
            dfs(arr, i, d, n);
            f[id] = Math.max(f[id], f[i] + 1);
        }
    }

    public int maxJumps(int[] arr, int d) {
        int n = arr.length;
        f = new int[n];
        Arrays.fill(f, -1);
        for (int i = 0; i < n; ++i) {
            dfs(arr, i, d, n);
        }
        int ans = 0;
        for (int val : f) {
            ans = Math.max(ans, val);
        }
        return ans;
    }
}
```

### 💡 Approach 2: 🔥 NARUTO BEATS 100% | SEE IT IN ACTION 🔥 — [`Solution1340_JumpGameV_Approach2.java`](./Solution1340_JumpGameV_Approach2.java)

#### 📝 Explanation

> Hope this visual explanation made the intuition easier to grasp ❤️
> Wishing you success in your coding journey🤞

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v) 🔗

[](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)

---

**⚔️ [Naruto Analogy](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

> Skip if not interested‼️

**[Naruto's Forbidden Jump Training](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v) 🏔️**

<details>
<summary> 👈 Tap to open </summary>

<br>

Naruto is training on giant mountain pillars.

Each pillar has a height:

Kakashi explains:

> “You may only jump to LOWER pillars.”

Naruto instantly yells:

> “THAT’S EASY DATTEBAYO 😤”

But then Kakashi adds another condition:

Example:

Naruto can jump:

But:

Naruto:

> “EH?! THAT’S SO UNFAIR 😭”

Shikamaru:

> “What a drag…”

Now Sasuke notices something important:

Meaning:

Kakashi smiles:

> “Exactly.”
>
> “This is now a DAG longest path problem.”

Naruto:

> “I HAVE NO IDEA WHAT THAT MEANS 🔥”

Kurama from inside:

> “It means stop recomputing the same jumps, idiot.”

So Naruto finally learns:

Compute the best jump path once per index and reuse it everywhere.

</details>

---

**[What Are We Actually Doing?](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

For every index:

But only:

AND only onto:

Goal:

---

**[Key Insight](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

If:

then:

But if:

then:

because taller elements block all further jumps behind them.

---

**[Pattern](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

| Signal                          | Technique           |
| ------------------------------- | ------------------- |
| Strictly decreasing transitions | DAG                 |
| Repeated overlapping paths      | Memoization         |
| Explore neighbors recursively   | DFS                 |
| Maximum reachable chain         | Dynamic Programming |

Pattern →

---

**[Visual Walkthrough](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

> [SEE IT IN ACTION‼️](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)

Best valid chain:

Total visited:

---

**[Why Memoization?](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

Different paths may revisit the same index.

Without memoization:

With DP:

we instantly reuse already computed answers.

---

**[Code](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

---

**[Complexity](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

| Metric | Value        |
| ------ | ------------ |
| Time   | **O(n × d)** |
| Space  | **O(n)**     |

---

**[Recap](https://code-crusaders-leetcode.vercel.app/potd/1340-jump-game-v)**

Core idea:

Important rule:

Optimization:

Pattern:

---

| ------------------------------------------------------------------------------------------------------------------ |
|  |

_Explanation source: [original post](https://leetcode.com/problems/jump-game-v/solutions/8289742/)_

```java
import java.util.*;

public class Solution1340_JumpGameV_Approach2 {
    int[] dp;

    public int maxJumps(int[] arr, int d) {
        int n = arr.length;
        dp = new int[n];

        int ans = 1;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, dfs(i, arr, d));
        }

        return ans;
    }

    private int dfs(int i, int[] arr, int d) {
        if (dp[i] != 0)
            return dp[i];

        int best = 1;

        for (int nxt = i + 1; nxt <= Math.min(arr.length - 1, i + d); nxt++) {
            if (arr[nxt] >= arr[i])
                break;

            best = Math.max(best, 1 + dfs(nxt, arr, d));
        }

        for (int nxt = i - 1; nxt >= Math.max(0, i - d); nxt--) {
            if (arr[nxt] >= arr[i])
                break;

            best = Math.max(best, 1 + dfs(nxt, arr, d));
        }

        return dp[i] = best;
    }
}
```

### 💡 Approach 3: DFS + Memoization (Dp on Graph) | video solution available — [`Solution1340_JumpGameV_Approach3.java`](./Solution1340_JumpGameV_Approach3.java)

#### 📝 Explanation

**Intuition**

**watch out the video on "Code with vick" youtube channel** as i am unable to put the link here**

steps:
1. dp[i] = maximum indices that can be visited starting from index i including index i itself.
2. From every index i, we apply dfs and try jumping left and right within distance d.
3. Move Right
Try all positions from i+1 to i+d such that arr[j] < arr[i] and if arr[j] >= arr[i] then stop scanning further
4. Move Left
Similarly try from i-1 to i-d with the same conditions. also stop immediately if a blocking element appears.
5. For every valid jump, dp[i] = max(dp[i], 1 + dfs(j))
6. finally return max(dp)

_Explanation source: [original post](https://leetcode.com/problems/jump-game-v/solutions/8289492/)_

```java
import java.util.*;

public class Solution1340_JumpGameV_Approach3 {
     int n;

    public int dfs(int i,int[] arr,int d,int[] dp) {

        if(dp[i] != -1) {
            return dp[i];
        }

        int ans = 1;

        // move right
        for(int j = i + 1;j <= Math.min(n - 1, i + d);j++) {

            // blocked
            if(arr[j] >= arr[i]) {
                break;
            }

            ans = Math.max(ans,1 + dfs(j, arr, d, dp));
        }

        // move left
        for(int j = i - 1;j >= Math.max(0, i - d);j--) {

            // blocked
            if(arr[j] >= arr[i]) {
                break;
            }

            ans = Math.max(ans,1 + dfs(j, arr, d, dp));
        }

        return dp[i] = ans;
    }

    public int maxJumps(int[] arr, int d) {
        n = arr.length;

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        int ans = 1;

        for(int i = 0; i < n; i++) {
            ans = Math.max(ans,dfs(i, arr, d, dp));
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1340_JumpGameV_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1340_jump_game_v/java/Solution1340_JumpGameV_Approach1Test.java)
- [`Solution1340_JumpGameV_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1340_jump_game_v/java/Solution1340_JumpGameV_Approach2Test.java)
- [`Solution1340_JumpGameV_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1340_jump_game_v/java/Solution1340_JumpGameV_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
