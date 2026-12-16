<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #948 — Bag of Tokens

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#948** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting | [`Solution0948_BagOfTokens_Approach1.java`](./Solution0948_BagOfTokens_Approach1.java) · [`Solution0948_BagOfTokens_Approach2.java`](./Solution0948_BagOfTokens_Approach2.java) · [`Solution0948_BagOfTokens_Approach3.java`](./Solution0948_BagOfTokens_Approach3.java) | [Open Problem](https://leetcode.com/problems/bag-of-tokens/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You start with an initial **power** of `power`, an initial **score** of `0`, and a bag of tokens given as an integer array `tokens`, where each `tokens[i]` denotes the value of token __i_.

Your goal is to **maximize** the total **score** by strategically playing these tokens. In one move, you can play an **unplayed** token in one of the two ways (but not both for the same token):

  * **Face-up** : If your current power is **at least** `tokens[i]`, you may play token __i_ , losing `tokens[i]` power and gaining `1` score.
  * **Face-down** : If your current score is **at least** `1`, you may play token __i_ , gaining `tokens[i]` power and losing `1` score.



Return _the**maximum** possible score you can achieve after playing **any** number of tokens_.

**Example 1:**

**Input:** tokens = [100], power = 50

**Output:** 0

**Explanation****:** Since your score is `0` initially, you cannot play the token face-down. You also cannot play it face-up since your power (`50`) is less than `tokens[0]` (`100`).

**Example 2:**

**Input:** tokens = [200,100], power = 150

**Output:** 1

**Explanation:** Play token __1_ (`100`) face-up, reducing your power to `50` and increasing your score to `1`.

There is no need to play token __0_ , since you cannot play it face-up to add to your score. The maximum score achievable is `1`.

**Example 3:**

**Input:** tokens = [100,200,300,400], power = 200

**Output:** 2

**Explanation:** Play the tokens in this order to get a score of `2`:

  1. Play token __0_ (`100`) face-up, reducing power to `100` and increasing score to `1`.
  2. Play token __3_ (`400`) face-down, increasing power to `500` and reducing score to `0`.
  3. Play token __1_ (`200`) face-up, reducing power to `300` and increasing score to `1`.
  4. Play token __2_ (`300`) face-up, reducing power to `0` and increasing score to `2`.



The maximum score achievable is `2`.

**Constraints:**

  * `0 <= tokens.length <= 1000`
  * `0 <= tokens[i], power < 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0948_BagOfTokens_Approach1.java`](./Solution0948_BagOfTokens_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

The code sorts an array of tokens and iterates through it with two pointers (`l` and `r`). It maximizes the score by consuming tokens based on conditions. Key points:

- **Sorting**: The array of tokens is sorted in ascending order.
- **Initialization**: Variables `s` (score) and `maxi` (maximum score) are initialized, and pointers `l` and `r` are set.
- **Main Loop**: It iterates while `l` is less than or equal to `r`.
  - Conditions inside the loop:
    1. If current power is enough, consume the token at `l`, increment score, move `l` forward, and update `maxi`.
    2. If the score is positive, consume the last token at `r`, decrement the score, and move `r` backward.
    3. Break if no valid moves are left.
- **Return**: Returns the maximum score (`maxi`).

**Time Complexity-O(N log N)**
**Space Complexity-O(1)**
**C++**

**Python**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/bag-of-tokens/solutions/4818922/)_

```java
import java.util.*;

public class Solution0948_BagOfTokens_Approach1 {
    public int bagOfTokensScore(int[] tokens, int power) {
        int low = 0;
        int high = tokens.length - 1;
        int score = 0;
        Arrays.sort(tokens);

        while (low <= high) {
            // When we have enough power, play lowest token face-up
            if (power >= tokens[low]) {
                score += 1;
                power -= tokens[low];
                low += 1;
            // We don't have enough power to play a token face-up
            // If there is at least one token remaining,
            // and we have enough score, play highest token face-down
            } else if (low < high && score > 0) {
                score -= 1;
                power += tokens[high];
                high -= 1;
            // We don't have enough score, power, or tokens 
            // to play face-up or down and increase our score
            } else {
                return score;
            }
        }
        return score;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0948_BagOfTokens_Approach2.java`](./Solution0948_BagOfTokens_Approach2.java)

```java
import java.util.*;

public class Solution0948_BagOfTokens_Approach2 {
    public int bagOfTokensScore(int[] tokens, int power) {
        int score = 0;
        Arrays.sort(tokens);
        Deque<Integer> deque = new LinkedList<>();

        for (int token : tokens) {
            deque.add(token);
        }

        while (!deque.isEmpty()) {
            // When we have enough power, play token face-up
            if (power >= deque.peekFirst()) {
                power -= deque.pollFirst();
                score++;
            // We don't have enough power to play a token face-up
            // When there is at least one token remaining,
            // and we have enough score, play token face-down
            } else if (deque.size() > 1 && score > 0) {
                power += deque.pollLast();
                score--;
            // We don't have enough score, power, or tokens 
            // to play face-up or down and increase our score
            } else {
                return score;
            }
        }
        return score;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0948_BagOfTokens_Approach3.java`](./Solution0948_BagOfTokens_Approach3.java)

```java
import java.util.*;

public class Solution0948_BagOfTokens_Approach3 {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int res = 0;
        int score = 0;

        int l = 0;
        int r = tokens.length - 1;
        while (l <= r) {
            if (power >= tokens[l]) {
                power -= tokens[l++];
                score++;
                res = Math.max(res, score);
            } else if (score > 0) {
                power += tokens[r--];
                score--;
            } else {
                break;
            }
        }

        return res;
    }
}
                    
/*------------------------------------------------------*/

class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int score = 0;
        int i = 0, j = tokens.length - 1;
        while (i < j) {
            if (power >= tokens[i]) {
                power -= tokens[i++];
                score += 1;
            }
            else if (score > 0 && i != j) {
                score -= 1;
                power += tokens[j--];
            }
            else
                break;
        }
        return score;
    } 
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0948_BagOfTokens_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0948_bag_of_tokens/java/Solution0948_BagOfTokens_Approach1Test.java)
- [`Solution0948_BagOfTokens_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0948_bag_of_tokens/java/Solution0948_BagOfTokens_Approach2Test.java)
- [`Solution0948_BagOfTokens_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0948_bag_of_tokens/java/Solution0948_BagOfTokens_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
