<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3495 — Minimum Operations to Make Array Elements Zero

### *Bit Manipulation & Math · Array, Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3495** | 🔴 Hard | Array, Math, Bit Manipulation | [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach1.java`](./Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach1.java) · [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2.java`](./Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2.java) · [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3.java`](./Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-array-elements-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D array `queries`, where `queries[i]` is of the form `[l, r]`. Each `queries[i]` defines an array of integers `nums` consisting of elements ranging from `l` to `r`, both **inclusive**.

In one operation, you can:

  * Select two integers `a` and `b` from the array.
  * Replace them with `floor(a / 4)` and `floor(b / 4)`.



Your task is to determine the **minimum** number of operations required to reduce all elements of the array to zero for each query. Return the sum of the results for all queries.

**Example 1:**

**Input:** queries = [[1,2],[2,4]]

**Output:** 3

**Explanation:**

For `queries[0]`:

  * The initial array is `nums = [1, 2]`.
  * In the first operation, select `nums[0]` and `nums[1]`. The array becomes `[0, 0]`.
  * The minimum number of operations required is 1.



For `queries[1]`:

  * The initial array is `nums = [2, 3, 4]`.
  * In the first operation, select `nums[0]` and `nums[2]`. The array becomes `[0, 3, 1]`.
  * In the second operation, select `nums[1]` and `nums[2]`. The array becomes `[0, 0, 0]`.
  * The minimum number of operations required is 2.



The output is `1 + 2 = 3`.

**Example 2:**

**Input:** queries = [[2,6]]

**Output:** 4

**Explanation:**

For `queries[0]`:

  * The initial array is `nums = [2, 3, 4, 5, 6]`.
  * In the first operation, select `nums[0]` and `nums[3]`. The array becomes `[0, 3, 4, 1, 6]`.
  * In the second operation, select `nums[2]` and `nums[4]`. The array becomes `[0, 3, 1, 1, 1]`.
  * In the third operation, select `nums[1]` and `nums[2]`. The array becomes `[0, 0, 0, 1, 1]`.
  * In the fourth operation, select `nums[3]` and `nums[4]`. The array becomes `[0, 0, 0, 0, 0]`.
  * The minimum number of operations required is 4.



The output is 4.

**Constraints:**

  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `queries[i] == [l, r]`
  * `1 <= l < r <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach1.java`](./Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach1.java)

```java
import java.util.*;

public class Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach1 {

    private long get(int num) {
        long cnt = 0;
        int i = 1;
        int base = 1;
        while (base <= num) {
            int end = Math.min(base * 2 - 1, num);
            cnt += (long) ((i + 1) / 2) * (end - base + 1);
            i++;
            base *= 2;
        }
        return cnt;
    }

    public long minOperations(int[][] queries) {
        long res = 0;
        for (int[] q : queries) {
            long count1 = get(q[1]);
            long count2 = get(q[0] - 1);
            res += (count1 - count2 + 1) / 2;
        }
        return res;
    }
}
```

### 💡 Approach 2: Group in pow of 4s — [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2.java`](./Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2.java)

#### 📝 Explanation

**Intuition**

- To reduce a number `n` to `0` by repeated division by say `x` we need `floor(logₓn) + 1` operations. So we can group numbers based on the no. of operations they need.
    - All numbers in `[1, 3]` (i.e., from 4⁰ to 4¹ - 1) require 1 division.
    - All numbers in `[4, 15]` (i.e., from 4¹ to 4² - 1) require 2 divisions.
    - All numbers in `[16, 63]` (i.e., from 4² to 4³ - 1) require 3 divisions.
    - and so on
- My solution is based on this observation only...
**Approach**

- Now `4¹⁶ is greater than 1e9` so we need to atmost `16` intervals which is sufficient to cover all the numbers given in the range `[l, r]` of each query.
- Which is what is done in code, i.e., for each query:
    - `d` represents the number of divisions required for numbers in a particular range.
    - `prev` is set to 4 ^ (d - 1) (the start of the interval).
    - `cur` is 4 ^ d (so the interval is `[prev, cur − 1]`).
- now we check overlap of numbers with each interval and add to operations the no. of divisions required i.e., `(length of interval) * d`.
- Then, we slide the interval `(prev = cur)` --> `d = 1 : [1, 3] -> d = 2 : [4, 15] -> d = 3 : [16, 63]`...
- Finally, since we can choose 2 numbers at a time we would need `ceil(total operations / 2)`.

**Complexity**

- Time complexity: $$O(queries.length)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-elements-zero/solutions/6568597/)_

```java
import java.util.*;

public class Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2 {
    public long minOperations(int[][] queries) {
        long ans = 0;
        for (int i = 0; i < queries.length; i++) {
            long start = queries[i][0], end = queries[i][1];
            long ops = 0;
            for (long d = 1, prev = 1; d < 17; d++) {
                long cur = prev * 4;
                // Find the intersection between the query interval [start, end] and [prev, cur - 1]
                long l = Math.max(start, prev);
                long r = Math.min(end, cur - 1);
                if (r >= l) {
                    ops += (r - l + 1) * d;
                }
                prev = cur;
            }
            // Each operation handles 2 steps, so we take ceil(ops / 2)
            ans += (ops + 1) / 2;
        }
        return ans;
    }
}
```

### 💡 Approach 3: Sum of Exponent+1 of base 4|beats 100% — [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3.java`](./Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use Math recurrence to solve.
It's good to know that $\lfloor \log_4(x)\rfloor=$`(31-countl_zero(x))/2`
Count firstly the summation  of exponent+1 of base 4 for each x in `[1...4^i]` where i=0,...,17. i.e.
$$
expSum4[i]=expSum(4^i) \quad \text{ where}\\
expSum(x)=\sum_{i=1}^x(\lfloor \log_4(x)\rfloor+1)
$$
To store all `expSum(x)` in a container is impossible & unnecessary, but a small table `expSum4[i]` is sufficent for look-up plus $O(1)$ computation. The other is easy to find its corresponding summation  of exponent+1 of base 4, that is.

[Please turn on the English subtitles if necessary]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare the array `expSum4[18]={1}`
2. Define the function `long long expSum(unsigned x)` to compute the corresponding summation  of exponent+1 of base 4; this function uses the following equation to compute:
$$
expSum(x)=expSum4[\lfloor \log_4(x)\rfloor]+r(\lfloor \log_4(x)\rfloor+1)
$$
where $r=x-4^{\lfloor \log_4(x)\rfloor}$
3. In the function `long long minOperations(vector<vector<int>>& queries)` compute `expSum4[i]`  the summation  of exponent+1 of base 4 for each x in `[1...4^i]` where i=0,...,17 in a loop; use the followingformula to compute:
$$
expSum4[i]=expSum4[i-1]+3\times i \times (4^{i-1})+1
$$
4. let `op=0`
5. Use a loop to proceed `op+=(expSum(r)-expSum(l)+1)/2;` for `l+1, r in queries`
6. `op` is the answer.
7. C code is made in the same way which beats 100%.
8. Py3 code is made which beats 100%
9. Java code beats 100%
10. Computations for expSum4[]

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(18)$$
**Code||C++ 0ms beats 100%|Py3 155ms 100%|C beats 100%| Java 100%**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-elements-zero/solutions/7159801/)_

```java
import java.util.*;

public class Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3 {
    static long expSum4[]=new long[18];
    static long expSum(int x){
        if (x==0) return 0;
        int log4=(31-Integer.numberOfLeadingZeros(x))>>1;
        int r=x-(1<<(log4<<1));
        return expSum4[log4]+r*(log4+1L);
    }
    static public long minOperations(int[][] queries) {
        expSum4[0]=1;
        for(int i=1; i<18; i++)
            expSum4[i]=expSum4[i-1]+3L*i*(1L<<(2*(i-1)))+1;
        long op=0;
        for(int[] q : queries){
            int l=q[0]-1, r=q[1];
            op+=(expSum(r)-expSum(l)+1)>>1;// ceiling of (expSum(r)-expSum(l))/2
        }
        return op;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3495_minimum_operations_to_make_array_elements_zero/java/Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach1Test.java)
- [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3495_minimum_operations_to_make_array_elements_zero/java/Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2Test.java)
- [`Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3495_minimum_operations_to_make_array_elements_zero/java/Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
