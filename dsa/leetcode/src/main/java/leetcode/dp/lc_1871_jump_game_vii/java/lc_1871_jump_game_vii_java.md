<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1871 — Jump Game VII

### *Dynamic Programming · String, Dynamic Programming, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1871** | 🟡 Medium | String, Dynamic Programming, Sliding Window, Prefix Sum | [`Solution1871_JumpGameVii_Approach1.java`](./Solution1871_JumpGameVii_Approach1.java) · [`Solution1871_JumpGameVii_Approach2.java`](./Solution1871_JumpGameVii_Approach2.java) · [`Solution1871_JumpGameVii_Approach3.java`](./Solution1871_JumpGameVii_Approach3.java) | [Open Problem](https://leetcode.com/problems/jump-game-vii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** binary string `s` and two integers `minJump` and `maxJump`. In the beginning, you are standing at index `0`, which is equal to `'0'`. You can move from index `i` to index `j` if the following conditions are fulfilled:

  * `i + minJump <= j <= min(i + maxJump, s.length - 1)`, and
  * `s[j] == '0'`.



Return `true` _if you can reach index_`s.length - 1` _in_`s` _, or_`false` _otherwise._

**Example 1:**
    
    
    **Input:** s = "_0_ 11 _0_ 1 _0_ ", minJump = 2, maxJump = 3
    **Output:** true
    **Explanation:**
    In the first step, move from index 0 to index 3. 
    In the second step, move from index 3 to index 5.
    

**Example 2:**
    
    
    **Input:** s = "01101110", minJump = 2, maxJump = 3
    **Output:** false
    

**Constraints:**

  * `2 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.
  * `s[0] == '0'`
  * `1 <= minJump <= maxJump < s.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1871_JumpGameVii_Approach1.java`](./Solution1871_JumpGameVii_Approach1.java)

```java
import java.util.*;

public class Solution1871_JumpGameVii_Approach1 {

    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        int[] f = new int[n];
        int[] pre = new int[n];
        f[0] = 1;
        // since we start dynamic programming from i=minJump, we need to precompute the prefix sums for the part [0, minJump)
        for (int i = 0; i < minJump; i++) {
            pre[i] = 1;
        }
        for (int i = minJump; i < n; i++) {
            int left = i - maxJump;
            int right = i - minJump;
            if (s.charAt(i) == '0') {
                int total = pre[right] - (left <= 0 ? 0 : pre[left - 1]);
                f[i] = total != 0 ? 1 : 0;
            }
            pre[i] = pre[i - 1] + f[i];
        }
        return f[n - 1] == 1;
    }
}
```

### 💡 Approach 2: DP + Sliding Window | easy solution — [`Solution1871_JumpGameVii_Approach2.java`](./Solution1871_JumpGameVii_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. For every index i, a previous index j can jump to i if:
j + minJump <= i <= j + maxJump
2. Rearranging the inequality: i - maxJump <= j <= i - minJump
So all valid previous jump positions for index i lie inside [i-maxJump , i-minJump]
3. Index i becomes reachable if:
- s[i] == '0'
- there exists at least one reachable index inside: [i-maxJump , i-minJump]
4. Instead of scanning the entire range for every index,
maintain a sliding window storing: count of reachable indices
inside the current valid range.
5. and we have used dp, where dp[i] will tells whether index i is reachable or not
6. window updates:
- Add i - minJump, because it enters the window.
- Remove i - maxJump - 1, because it leaves the window.
7. return dp[n-1]

**add new index entering window**

            if i - minJump >= 0 and dp[i - minJump]:
                reachable += 1

**remove old index leaving window**

            if i - maxJump - 1 >= 0 and dp[i - maxJump - 1]:
                reachable -= 1

            dp[i] = (reachable > 0 and s[i] == '0')

        return dp[n - 1]
``

_Explanation source: [original post](https://leetcode.com/problems/jump-game-vii/solutions/8291603/)_

```java
import java.util.*;

public class Solution1871_JumpGameVii_Approach2 {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();

        boolean[] dp = new boolean[n];
        dp[0] = true;

        int reachable = 0;

        for(int i = 1; i < n; i++) {

            // add new index entering window
            if(i - minJump >= 0 && dp[i - minJump]) {
                reachable++;
            }

            // remove old index leaving window
            if(i - maxJump - 1 >= 0 && dp[i - maxJump - 1]) {
                reachable--;
            }

            dp[i] =(reachable > 0 && s.charAt(i) == '0');
        }

        return dp[n - 1];
    }
}
```

### 💡 Approach 3: 🔥 NARUTO BEATS 100% | SEE IT IN ACTION 🔥 — [`Solution1871_JumpGameVii_Approach3.java`](./Solution1871_JumpGameVii_Approach3.java)

#### 📝 Explanation

> Hope this visual explanation made the intuition easier to grasp ❤️
> Wishing you success in your coding journey🤞

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii) 🔗

[](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)

---

**⚔️ [Naruto Analogy](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

> Skip if not interested‼️

[](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)

**[Naruto’s Chakra Path Training](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii) 🏔️**

<details>
<summary> 👈 Tap to open </summary>

<br>

Naruto is running across a long training bridge made of chakra platforms.

Each spot on the bridge is either:

Kakashi gives a rule:

> “You can only jump forward within a fixed range.”

Naruto confidently says:

> “Easy! I’ll just keep jumping forward 😤”

But then Kakashi adds:

Naruto:

> “So I have to find the *right distance zone*?! 😭”

Shikamaru sighs:

> “What a drag…”

Now Naruto realizes something:

At any position, he only cares if:

Not all of them… just at least one.

Kurama whispers:

> “Stop checking everything again and again… just track what’s usable.”

So Naruto learns:

Now every step becomes fast and smooth.

Naruto:

> “I’m basically surfing forward now 🔥”

</details>

---

**[What Are We Actually Doing?](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

We move left → right through the string.

At each index:

But only indices inside:

If at least one reachable index exists → current becomes reachable.

---

**[Key Insight](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

Instead of scanning every time:

So each step becomes:

---

**[Pattern](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

| Signal                  | Technique                 |
| ----------------------- | ------------------------- |
| Fixed jump range        | Sliding Window            |
| Reachability chain      | Dynamic Tracking          |
| Avoid repeated scanning | Prefix-style accumulation |
| Binary string path      | Greedy DP                 |

Pattern →

---

**[Example Walkthrough](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

Final:

---

**[Why This Works?](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

Instead of re-checking every past index:

If:

then:

---

**[Code](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

---

**[Complexity](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

| Metric | Value    |
| ------ | -------- |
| Time   | **O(n)** |
| Space  | **O(n)** |

---

**[Recap](https://code-crusaders-leetcode.vercel.app/potd/1871-jump-game-vii)**

Core idea:

Optimization:

Pattern:

---

| -------------------------------------------------------------------------------------------------------------------- |                                                                                                                     |
|  |

_Explanation source: [original post](https://leetcode.com/problems/jump-game-vii/solutions/8291518/)_

```java
import java.util.*;

public class Solution1871_JumpGameVii_Approach3 {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        if (s.charAt(n - 1) == '1') return false;

        boolean[] dp = new boolean[n];
        dp[0] = true;

        int reachable = 0;

        for (int i = 1; i < n; i++) {
            if (i >= minJump && dp[i - minJump]) reachable++;

            if (i > maxJump && dp[i - maxJump - 1]) reachable--;

            if (reachable > 0 && s.charAt(i) == '0')
                dp[i] = true;
        }

        return dp[n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1871_JumpGameVii_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1871_jump_game_vii/java/Solution1871_JumpGameVii_Approach1Test.java)
- [`Solution1871_JumpGameVii_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1871_jump_game_vii/java/Solution1871_JumpGameVii_Approach2Test.java)
- [`Solution1871_JumpGameVii_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1871_jump_game_vii/java/Solution1871_JumpGameVii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
