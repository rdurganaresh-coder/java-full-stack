<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #964 — Least Operators to Express Number

### *Dynamic Programming · Math, Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#964** | 🔴 Hard | Math, Dynamic Programming, Memoization | [`Solution0964_LeastOperatorsToExpressNumber_Approach1.java`](./Solution0964_LeastOperatorsToExpressNumber_Approach1.java) · [`Solution0964_LeastOperatorsToExpressNumber_Approach2.java`](./Solution0964_LeastOperatorsToExpressNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/least-operators-to-express-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a single positive integer `x`, we will write an expression of the form `x (op1) x (op2) x (op3) x ...` where each operator `op1`, `op2`, etc. is either addition, subtraction, multiplication, or division (`+`, `-`, `*`, or `/)`. For example, with `x = 3`, we might write `3 * 3 / 3 + 3 - 3` which is a value of 3.

When writing such an expression, we adhere to the following conventions:

  * The division operator (`/`) returns rational numbers.
  * There are no parentheses placed anywhere.
  * We use the usual order of operations: multiplication and division happen before addition and subtraction.
  * It is not allowed to use the unary negation operator (`-`). For example, "`x - x`" is a valid expression as it only uses subtraction, but "`-x + x`" is not because it uses negation.



We would like to write an expression with the least number of operators such that the expression equals the given `target`. Return the least number of operators used.

**Example 1:**
    
    
    **Input:** x = 3, target = 19
    **Output:** 5
    **Explanation:** 3 * 3 + 3 * 3 + 3 / 3.
    The expression contains 5 operations.
    

**Example 2:**
    
    
    **Input:** x = 5, target = 501
    **Output:** 8
    **Explanation:** 5 * 5 * 5 * 5 - 5 * 5 * 5 + 5 / 5.
    The expression contains 8 operations.
    

**Example 3:**
    
    
    **Input:** x = 100, target = 100000000
    **Output:** 3
    **Explanation:** 100 * 100 * 100 * 100.
    The expression contains 3 operations.
    

**Constraints:**

  * `2 <= x <= 100`
  * `1 <= target <= 2 * 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution — [`Solution0964_LeastOperatorsToExpressNumber_Approach1.java`](./Solution0964_LeastOperatorsToExpressNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/least-operators-to-express-number/solutions/8641527/)_

```java
import java.util.*;

public class Solution0964_LeastOperatorsToExpressNumber_Approach1 {
    public int leastOpsExpressTarget(int x, int target) {
        PriorityQueue<long[]> minHeap = new PriorityQueue<>(new Comparator<long[]>(){
            public int compare(long[] a, long[] b){
                if(a[0] != b[0]){
                    return Long.compare(a[0], b[0]);
                }
                return a[0] < b[0] ? -1 : 1;
            }
        });
        Set<Long> set = new HashSet<>();
        minHeap.offer(new long[]{0, target});
        while(!minHeap.isEmpty()){
            long[] current = minHeap.poll();
            long c = current[0];
            long t = current[1];
            if(t == 0){
                return (int)(c - 1);
            }
            if(set.contains(t)){
                continue;
            }
            set.add(t);
            int n = (int)(Math.log(t) / Math.log(x));
            long l = t - (long)(Math.pow(x, n));
            if(!set.contains(l)){
                minHeap.offer(new long[]{c + (n == 0 ? 2 : n), l});
            }
            long r = (long)(Math.pow(x, n + 1) - t);
            if(!set.contains(r)){
                minHeap.offer(new long[]{c + n + 1, r});
            }
        }
        return -1;
    }
}
```

### 💡 Approach 2: Memoization | Explained — [`Solution0964_LeastOperatorsToExpressNumber_Approach2.java`](./Solution0964_LeastOperatorsToExpressNumber_Approach2.java)

#### 📝 Explanation

**Method 1:** Brute Force DFS. Gets TLE

**Method 2:** Inject memoization in Method 1

**Core Idea**

* Find the smallest power of `x` that is **greater than or equal to** `target`
* Explore two options:

  1. **Overshoot:** Use `x^n` where `x^n > target`, and subtract the extra part
  2. **Undershoot:** Use `x^(n-1)` where `x^(n-1) < target`, and add the remaining part

We recursively solve for the remainder in both cases and pick the minimum operator count.

---

**Detailed Steps**

1. **Base Case:**

   * If `x == target`, return `0` (no operators needed)
   * If `x > target`, we have to express the target using **only division and subtraction** (i.e., break `x` into smaller units). We take the cheaper of:

     * Building `target` using multiple `1` units made by `/` operators
     * Building `x` and subtracting excess

2. **Recursive Case:**

   * Multiply `x` until `sum ≥ target`
   * Track how many multiplications (`ops`) were used to reach `sum`

3. **Two Strategies:**

   * **OverShoot:** We compute `sum = x^n`, and `extra = sum - target`. We recursively compute how many operators are needed to express this `extra`.

     * We only recurse if `extra < target` (optimization to avoid wasteful work)
   * **UnderShoot:** We compute how many operators are needed to express `target - x^(n-1)`

4. **Return:**

   * `ops + 1 + min(overshootCost, undershootCost)`
   * `+1` accounts for the operator used to combine the main power of `x` with the recursive remainder

5. **Memoization:**

   * Results of subproblems are stored in a map to avoid recomputation

---

**Key Points**

* It’s a form of **digit dynamic programming**, but applied recursively over powers of `x`
* Overshooting and undershooting gives flexibility
* Memoization ensures performance doesn’t degrade due to repeated computation

>T/S: O(lg target)/O(lg target)

_Explanation source: [original post](https://leetcode.com/problems/least-operators-to-express-number/solutions/6905136/)_

```java
import java.util.*;

public class Solution0964_LeastOperatorsToExpressNumber_Approach2 {
    public int leastOpsExpressTarget(int x, int target) {
        if (x == target)
            return 0;
        if (x > target) {
            var a = target * 2 - 1;
            var b = (x - target) * 2;
            return Math.min(a, b);
        }
    
        var ops = 0;
        var sum = (long) x;
        var subtract = Integer.MAX_VALUE;
    
        while (sum < target) {
            sum *= x;
            ops++;
        }
    
        var diff = sum - target;
        if (diff < target)
            subtract = leastOpsExpressTarget(x, (int) (diff));
    
        var newTarget = target - (int) (sum / x);
        var add = leastOpsExpressTarget(x, newTarget) - 1;
        return Math.min(subtract, add) + ops + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0964_LeastOperatorsToExpressNumber_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0964_least_operators_to_express_number/java/Solution0964_LeastOperatorsToExpressNumber_Approach1Test.java)
- [`Solution0964_LeastOperatorsToExpressNumber_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0964_least_operators_to_express_number/java/Solution0964_LeastOperatorsToExpressNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
