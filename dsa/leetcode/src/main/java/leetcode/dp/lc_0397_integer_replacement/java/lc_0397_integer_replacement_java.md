<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #397 — Integer Replacement

### *Dynamic Programming · Dynamic Programming, Greedy, Bit Manipulation, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#397** | 🟡 Medium | Dynamic Programming, Greedy, Bit Manipulation, Memoization | [`Solution0397_IntegerReplacement_Approach1.java`](./Solution0397_IntegerReplacement_Approach1.java) · [`Solution0397_IntegerReplacement_Approach2.java`](./Solution0397_IntegerReplacement_Approach2.java) · [`Solution0397_IntegerReplacement_Approach3.java`](./Solution0397_IntegerReplacement_Approach3.java) | [Open Problem](https://leetcode.com/problems/integer-replacement/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, you can apply one of the following operations:

  1. If `n` is even, replace `n` with `n / 2`.
  2. If `n` is odd, replace `n` with either `n + 1` or `n - 1`.



Return _the minimum number of operations needed for_ `n` _to become_ `1`.

**Example 1:**
    
    
    **Input:** n = 8
    **Output:** 3
    **Explanation:** 8 -> 4 -> 2 -> 1
    

**Example 2:**
    
    
    **Input:** n = 7
    **Output:** 4
    **Explanation:** 7 -> 8 -> 4 -> 2 -> 1
    or 7 -> 6 -> 3 -> 2 -> 1
    

**Example 3:**
    
    
    **Input:** n = 4
    **Output:** 2
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅🔥🔥 Explained! No BFS, No DP, Optimal Greedy Proved By Bit Manipulation!🔥🔥✅ — [`Solution0397_IntegerReplacement_Approach1.java`](./Solution0397_IntegerReplacement_Approach1.java)

#### 📝 Explanation

**✅✅ Please upvote at the end! ✅✅**

[Key Idea](#-1-key-idea)
[Effects when divide by 2](#2-effects-to-the-binary-representation-of-the-number-when-dividing-it-by-2)
[Effects when Subtract/Add](#-3-what-happens-to-binary-when-we-add-or-subtract-1-from-an-odd-number)
[Approach](#4-approach)
Click Approach if you don't want to see the proof

**Please read the full solution to understand**

**🔑 1. Key Idea**

We want to reach $1$ in the fewest steps.
When `n` is even, just `n /= 2`. This is always the best move because dividing by $2$ shrinks the number the fastest.
When `n` is odd, this is where it gets tricky. We have two choices: `n - 1` or `n + 1`. To decide, we look at the binary representation:

**2. Effects to the binary representation of the number when dividing it by 2**

- Dividing by $2$ is the same as shifting the binary number to the right by $1$ bit (deleting the last bit).
- Example, `n = 12`:
    Decimal: `12`
    Binary: `1100`
    Divide by $2$ → `6 (110)`
    Divide by $2$ again → `3 (11)`
    So every `/ 2` removes one trailing zero from the binary representation.

**So the more 0s we have, the more / 2 we can do**

**🤔 3. What happens to binary when we add or subtract 1 from an odd number?**

NOTE: the last binary digit **cannot** be a $0$ because the number is an **odd** number (last digit in binary is `1`)
- **When we +1 on an odd number:**
    - The last $1$ becomes $0$.
    - If there are more $1$s before it, they all flip to $0$ until we hit a $0$, which becomes $1$.
    - Result: we often get many zeros at the end.
    - Examples:
        - Example1: `7 (111) → 7+1 = 8 (1000)` (three zeros, good)
        - Example2: `15 (1111) → 15+1 = 16 (10000)` (four zeros, good)
        - Example3: `5 (101) → 5+1 = 6 (110)` (one zero, not good)
- **When we -1 on an odd number:**
    - The last $1$ simply becomes $0$.
    - Digits before it don’t change.
    - Result: we usually get just one zero at the end.
    - Examples:
        - Example1: `7 (111) → 7-1 = 6 (110)` (one zero, not good)
        - Example2: `9 (1001) → 9-1 = 8 (1000)` (three zeros, good)
        - Example3: `5 (101) → 5-1 = 4 (100)` (two zeros, good)

**4. Approach**

To solve this, we look at `n % 4`:
- There are $2$ cases, `n % 4 == 1` or `n % 4 == 3`, the remainder can't be $0$ or $2$ because it's not divisible by $2$
- `If n % 4 == 1` (binary ends with $01$): subtract $1$ (turns to $00$).
    - Example1: `9 (1001) → 8 (1000) → 4 → 2 → 1`

- If `n % 4 == 3` (binary ends with $11$): add $1$ ($00$).
    - Example1: `7 (111) → 8 (1000) → 4 → 2 → 1`
    - Example2: `15 (1111) → 16 (10000) → 8 → 4 → 2 → 1`

**Exception: When `n = 3`, subtracting is better (`3 → 2 → 1 = 2` steps vs. `3 → 4 → 2 → 1 = 3` steps).**

**So the rule is**

- Even → divide by $2$
- Odd → if `3` or `% 4 == 1` → subtract, else add

This greedy rule guarantees the fewest steps because it always tries to create the most trailing zeros in binary, meaning more divisions by $2$ in the future.

**Complexity**

- Time complexity: $\mathcal{O}(\log(n))$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $\mathcal{O}(1)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/integer-replacement/solutions/7134820/)_

```java
import java.util.*;

public class Solution0397_IntegerReplacement_Approach1 {
    // please upvote :)
    public int integerReplacement(int n) {
        long num = n;  // use long to avoid overflow on n+1
        int cnt = 0;
        while (num != 1) {
            if (num % 2 == 0) {
                num /= 2;
            } else {
                if (num == 3 || num % 4 == 1) {
                    num--;
                } else {
                    num++;
                }
            }
            cnt++;
        }
        return cnt;
    }
}
```

### 💡 Approach 2: ✅🔥🔥Detailed Explanation with Diagram ||✅Beginner-Friendly 🔥|| Step-by-Step Solution ✅ || Why Map? — [`Solution0397_IntegerReplacement_Approach2.java`](./Solution0397_IntegerReplacement_Approach2.java)

#### 📝 Explanation

**Why are we using map instead of vector or array?**

- If we use an array of length n, for example, n = 10, we would create an array of size 10, which is unnecessary because we only compute values for numbers like `(10/2 = 5, 5, 6, 6/2 = 3, 3, 2.)` So, we only need space for values like `2, 3, 5, 6, and 10`, but using an array of size 10 wastes memory.
- **That's why we use a map**, which allows us to store only the necessary computed values.

**Why long long?**

In C++, the int type has a maximum value of 2,147,483,647 (INT_MAX). However, in this problem, the value of n can be large enough that we might need to add 1 to it, which could result in an overflow if n is already at INT_MAX. This is especially problematic when working with very large numbers.

To avoid this overflow, we use the long long data type instead of int. The long long type has a much larger range, with a maximum value of 9,223,372,036,854,775,807 (LLONG_MAX), which comfortably accommodates values much larger than INT_MAX. This ensures that operations like n + 1 will not overflow when n is close to the maximum value of int.

**Intuition**

The problem asks us to reduce a given number `n` to `1` with the minimum number of operations. We are allowed to perform the following operations:

- If `n` is even, we can divide it by `2`.
- If `n` is odd, we can either add `1` or subtract `1`.

Our goal is to find the optimal sequence of operations to reduce `n` to `1` using the fewest steps.

At first glance, this problem seems like it can be solved efficiently using dynamic programming (DP) or memoization. By breaking down the problem into smaller subproblems, we can avoid redundant calculations and improve performance.

**Approach**

We will use **memoization** to store the results of previously computed subproblems to avoid recomputation and thus speed up the solution. This approach is akin to dynamic programming, but instead of solving the problem iteratively, we will use recursion and store the results in a memoization table (`unordered_map`) for fast look-up.

1. **Base Case**: If `n == 1`, we return `0` because no operations are needed to make `1` become `1`.
2. **Even Case**: If `n` is even, the best operation is to divide `n` by `2`.
3. **Odd Case**: If `n` is odd, we have two possible operations: either subtract `1` or add `1`. We compute both recursively and return the minimum of the two results.
4. **Memoization**: Store the result of each recursive call in a memoization map to avoid redundant computations.

The key idea is that each state (number) can be reduced in either a logarithmic or linear fashion depending on whether it's even or odd, making this problem well-suited for recursion with memoization.

**Complexity**

- **Time complexity**:
  The time complexity is **O(log n)** because each operation either divides `n` by `2` (if even) or reduces it by 1 (if odd). In the worst case, we are recursively halving `n` or making small adjustments, leading to a logarithmic recursion depth.

- **Space complexity**:
  The space complexity is **O(log n)** due to the recursive call stack and the memoization map, which stores intermediate results for numbers that have been computed.

**Upvote if you found it helpful.**

**Upvote if you found it helpful.**

**Upvote if you found it helpful.**

_Explanation source: [original post](https://leetcode.com/problems/integer-replacement/solutions/6257232/)_

```java
import java.util.*;

public class Solution0397_IntegerReplacement_Approach2 {
    // Memoization map to store results of subproblems
    private HashMap<Long, Integer> memo = new HashMap<>();

    // Recursive function to solve the problem
    private int solve(long n) {
        if (n == 1) return 0;  // Base case
        if (memo.containsKey(n)) return memo.get(n);  // Return memoized result

        int even = Integer.MAX_VALUE;
        int oddMinus = Integer.MAX_VALUE;
        int oddPlus = Integer.MAX_VALUE;

        // If the number is even, the only choice is to divide by 2
        if (n % 2 == 0) {
            even = 1 + solve(n / 2);
        } else {
            // If the number is odd, try both n-1 and n+1
            oddMinus = 1 + solve(n - 1);
            oddPlus = 1 + solve(n + 1);
        }

        // Take the minimum of all possible operations
        int result = Math.min(even, Math.min(oddMinus, oddPlus));
        memo.put(n, result);  // Memoize the result
        return result;
    }

    // Main function to initiate the solving process
    public int integerReplacement(int n) {
        return solve(n);
    }
}
```

### 💡 Approach 3: 100%beats🔥🔥|| if-else condition😎😎|| easy solution👌 — [`Solution0397_IntegerReplacement_Approach3.java`](./Solution0397_IntegerReplacement_Approach3.java)

#### 📝 Explanation

**Intuition**

you have to deal when n=3 & n%4=1 , if is it, then you have to only -1 subtract . otherwise +1;

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(log N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/integer-replacement/solutions/6708800/)_

```java
import java.util.*;

public class Solution0397_IntegerReplacement_Approach3 {
    public int integerReplacement(int n) {
        long temp = n ;
        int c = 0;
        while(temp !=1){
            if(temp%2==0){
                temp/=2;
            }
            else if(temp==3 || temp%4==1){
                temp -=1;
            }
            else{
                temp+=1;
            }
            c++;
        }
        return c;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0397_IntegerReplacement_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0397_integer_replacement/java/Solution0397_IntegerReplacement_Approach1Test.java)
- [`Solution0397_IntegerReplacement_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0397_integer_replacement/java/Solution0397_IntegerReplacement_Approach2Test.java)
- [`Solution0397_IntegerReplacement_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0397_integer_replacement/java/Solution0397_IntegerReplacement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
