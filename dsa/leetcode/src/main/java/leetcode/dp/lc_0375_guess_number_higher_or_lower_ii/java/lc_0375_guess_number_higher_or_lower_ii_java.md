<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #375 — Guess Number Higher or Lower II

### *Dynamic Programming · Math, Dynamic Programming, Minimax, Game Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#375** | 🟡 Medium | Math, Dynamic Programming, Minimax, Game Theory | [`Solution0375_GuessNumberHigherOrLowerIi_Approach1.java`](./Solution0375_GuessNumberHigherOrLowerIi_Approach1.java) · [`Solution0375_GuessNumberHigherOrLowerIi_Approach2.java`](./Solution0375_GuessNumberHigherOrLowerIi_Approach2.java) · [`Solution0375_GuessNumberHigherOrLowerIi_Approach3.java`](./Solution0375_GuessNumberHigherOrLowerIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/guess-number-higher-or-lower-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We are playing the Guessing Game. The game will work as follows:

  1. I pick a number between `1` and `n`.
  2. You guess a number.
  3. If you guess the right number, **you win the game**.
  4. If you guess the wrong number, then I will tell you whether the number I picked is **higher or lower** , and you will continue guessing.
  5. Every time you guess a wrong number `x`, you will pay `x` dollars. If you run out of money, **you lose the game**.



Given a particular `n`, return  _the minimum amount of money you need to**guarantee a win regardless of what number I pick**_.

**Example 1:**

![](./images/lc_0375_guess_number_higher_or_lower_ii_img1.png)
    
    
    **Input:** n = 10
    **Output:** 16
    **Explanation:** The winning strategy is as follows:
    - The range is [1,10]. Guess 7.
        - If this is my number, your total is $0. Otherwise, you pay $7.
        - If my number is higher, the range is [8,10]. Guess 9.
            - If this is my number, your total is $7. Otherwise, you pay $9.
            - If my number is higher, it must be 10. Guess 10. Your total is $7 + $9 = $16.
            - If my number is lower, it must be 8. Guess 8. Your total is $7 + $9 = $16.
        - If my number is lower, the range is [1,6]. Guess 3.
            - If this is my number, your total is $7. Otherwise, you pay $3.
            - If my number is higher, the range is [4,6]. Guess 5.
                - If this is my number, your total is $7 + $3 = $10. Otherwise, you pay $5.
                - If my number is higher, it must be 6. Guess 6. Your total is $7 + $3 + $5 = $15.
                - If my number is lower, it must be 4. Guess 4. Your total is $7 + $3 + $5 = $15.
            - If my number is lower, the range is [1,2]. Guess 1.
                - If this is my number, your total is $7 + $3 = $10. Otherwise, you pay $1.
                - If my number is higher, it must be 2. Guess 2. Your total is $7 + $3 + $1 = $11.
    The worst case in all these scenarios is that you pay $16. Hence, you only need $16 to guarantee a win.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 0
    **Explanation:** There is only one possible number, so you can guess 1 and not have to pay anything.
    

**Example 3:**
    
    
    **Input:** n = 2
    **Output:** 1
    **Explanation:** There are two possible numbers, 1 and 2.
    - Guess 1.
        - If this is my number, your total is $0. Otherwise, you pay $1.
        - If my number is higher, it must be 2. Guess 2. Your total is $1.
    The worst case is that you pay $1.
    

**Constraints:**

  * `1 <= n <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0375_GuessNumberHigherOrLowerIi_Approach1.java`](./Solution0375_GuessNumberHigherOrLowerIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This is to share my understanding about the amazing O(n^2) dp solution, which originates (I guess) from http://artofproblemsolving.com/community/c296841h1273742, and was introduced by https://discuss.leetcode.com/topic/51487/an-o-n-2-dp-solution-quite-hard/2 earlier.

The main idea of the algorithm is to optimize the computations for the trivial O(n^3) dp solution. My understanding for the algorithm is as follows. Notice that my code is a little different from the original code given by the two references.

First, define **f[a][b] = the min worst-cast cost to guess a number a<=m<=b**, thus, f[1][n] is the result, and **f[a][b] = min{max{f[a][k-1], f[k+1][b]}+k} for a<=k<=b**.

Second, define **k0[a][b] = max{k : a<=k<=b && f[a][k-1]<=f[k+1][b]}**. then
**max{f[a][k-1], f[k+1][b]} = f[k+1][b]** if a<=k<=k0[a][b], and **=f[a][k-1]** if k0[a][b]<k<=b.

Therefore, **f[a][b]=min( f1[a][b], f2[a][b] )**, where **f1[a][b] = min{ f[k+1][b]+k } for a<=k<=k0[a][b]**, and **f2[a][b] =** min{ f[a][k-1]+k, k0[a][b]<k<=b} = **f[a][k0[a][b]]+k0[a][b]+1**.

Now the key is: given a, b, how to find k0[a][b] and f1[a][b], in O(1) time. And I think that is also the most tricky or difficult part.

We shall run the algorithm in double-looping structure, which is **for(b=1, b<=n, b++){ for(a=b-1; a>0; a--) proceed_to_find_f[a][b]; }**. Therefore, f[i][j] for abs(i-j)<b-a are already obtained, and k0[a+1][b] was just found.

Clearly, a<=k0[a][b]<=k0[a+1][b]<=b. Thus, along the inner loop of (a=b-1; a>0; a--), **k0[all a's][b] would be found by definition in O(b) time**. In other words, it is O(1) time to get k0[a][b] for fixed a, b.

Now consider the index sequence: a, a+1,..., k0[a][b] ,..., k0[a+1][b], ..., b.

Suppose currently a deque is used to store the values of **{ f[k+1][b]+k, a+1<=k<=k0[a+1][b] } sorted** in ascending order (from the last step).

To find f1[a][b] = min{ f[k+1][b]+k } for a<=k<=k0[a][b], we have to **throw away the values** in the deque whose corresponding index j satisfies **k0[a][b]<j**<= k0[a+1][b], and **add the value f[a+1][b]+a** into deque, then **extract the minimum**. Since the deque is sorted, we can do the process by:

**while(peekFirst().index > k0[a][b]) pollFirst();**
**while(f[a+1][b]+a < peekLast().value) pollLast();** // The elements polled are useless in the later loops (when a is smaller)
**offerLast(new Item(index=a, value=f[a+1][b]+a));**
**f1[a][b] = peekFirst().value;**

Similar to the insertion sort, the above process still yields a sorted deque. Notice that given a, b, the deque is offered only once. Thus, for fixed b, deque.size()<= b. Hence along the inner loop of (a=b-1;a>0; a--), **deque is offered for b times, and so is polled at most for b times**. In other words, it is O(1) time to get f1[a][b] for fixed a, b.

Since we have a double-looping with variables a,b, **the overall time complexity is O(n^2)**. In fact, k0[ ][ ], f1[ ][ ], f2[ ][ ] needn't be stored. My java code is as follows:

Notice that the operations of deques are not quite efficient. However, from the analysis above, we know that deque.size()<= b, therefore, **we can just use arrays of size O(n) to fulfill the operations of the deque**. The code is as follows, which runs about 4 times faster than the one above.

_Explanation source: [original post](https://leetcode.com/problems/guess-number-higher-or-lower-ii/solutions/84823/)_

```java
import java.util.*;

public class Solution0375_GuessNumberHigherOrLowerIi_Approach1 {
    public int calculate(int low, int high) {
        if (low >= high)
            return 0;
        int minres = Integer.MAX_VALUE;
        for (int i = low; i <= high; i++) {
            int res = i + Math.max(calculate(i + 1, high), calculate(low, i - 1));
            minres = Math.min(res, minres);
        }

        return minres;
    }
    public int getMoneyAmount(int n) {
        return calculate(1, n);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0375_GuessNumberHigherOrLowerIi_Approach2.java`](./Solution0375_GuessNumberHigherOrLowerIi_Approach2.java)

```java
import java.util.*;

public class Solution0375_GuessNumberHigherOrLowerIi_Approach2 {
    public int calculate(int low, int high) {
        if (low >= high)
            return 0;
        int minres = Integer.MAX_VALUE;
        for (int i = (low + high) / 2; i <= high; i++) {
            int res = i + Math.max(calculate(i + 1, high), calculate(low, i - 1));
            minres = Math.min(res, minres);
        }
        return minres;
    }
    public int getMoneyAmount(int n) {
        return calculate(1, n);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0375_GuessNumberHigherOrLowerIi_Approach3.java`](./Solution0375_GuessNumberHigherOrLowerIi_Approach3.java)

```java
import java.util.*;

public class Solution0375_GuessNumberHigherOrLowerIi_Approach3 {
    public int getMoneyAmount(int n) {
        int[][] dp = new int[n + 1][n + 1];
        for (int len = 2; len <= n; len++) {
            for (int start = 1; start <= n - len + 1; start++) {
                int minres = Integer.MAX_VALUE;
                for (int piv = start; piv < start + len - 1; piv++) {
                    int res = piv + Math.max(dp[start][piv - 1], dp[piv + 1][start + len - 1]);
                    minres = Math.min(res, minres);
                }
                dp[start][start + len - 1] = minres;
            }
        }
        return dp[1][n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0375_GuessNumberHigherOrLowerIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0375_guess_number_higher_or_lower_ii/java/Solution0375_GuessNumberHigherOrLowerIi_Approach1Test.java)
- [`Solution0375_GuessNumberHigherOrLowerIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0375_guess_number_higher_or_lower_ii/java/Solution0375_GuessNumberHigherOrLowerIi_Approach2Test.java)
- [`Solution0375_GuessNumberHigherOrLowerIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0375_guess_number_higher_or_lower_ii/java/Solution0375_GuessNumberHigherOrLowerIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
