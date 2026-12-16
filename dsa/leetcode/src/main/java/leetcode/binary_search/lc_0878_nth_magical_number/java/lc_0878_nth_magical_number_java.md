<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #878 — Nth Magical Number

### *Binary Search · Math, Binary Search, Least Common Multiple, Inclusion-Exclusion Principle*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#878** | 🔴 Hard | Math, Binary Search, Least Common Multiple, Inclusion-Exclusion Principle | [`Solution0878_NthMagicalNumber_Approach1.java`](./Solution0878_NthMagicalNumber_Approach1.java) · [`Solution0878_NthMagicalNumber_Approach2.java`](./Solution0878_NthMagicalNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/nth-magical-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A positive integer is _magical_ if it is divisible by either `a` or `b`.

Given the three integers `n`, `a`, and `b`, return the `n^th` magical number. Since the answer may be very large, **return it modulo**`10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 1, a = 2, b = 3
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** n = 4, a = 2, b = 3
    **Output:** 6
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `2 <= a, b <= 4 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1:  Beats 100% 🔥. Efficient Binary Search for Finding the Nth Magical Number 💡🎯 — [`Solution0878_NthMagicalNumber_Approach1.java`](./Solution0878_NthMagicalNumber_Approach1.java)

#### 📝 Explanation

**Intuition 💭**

The problem asks us to find the nth magical number, where a magical number is divisible by either a or b. My first thought was to use binary search to efficiently locate this number since the range can be very large. The key insight is that we need to count how many numbers from 1 to x are divisible by either a or b, and find the smallest x where this count equals n.

**Approach 🧠**

I used binary search on the range of possible magical numbers. For any given number x, we can count how many magical numbers exist from 1 to x using the inclusion-exclusion principle:

- Numbers divisible by a: x/a
- Numbers divisible by b: x/b
- Numbers counted twice (divisible by both): x/lcm(a,b)
- Total magical numbers: x/a + x/b - x/lcm(a,b)

The binary search finds the smallest number x where this count equals or exceeds n. The search range starts from min(a,b) (the smallest possible magical number) and ends at a sufficiently large number (10^18, which is guaranteed to be beyond our answer).

**Complexity ⏱**

**Time Complexity**

The binary search performs O(log(N × min(A, B))) iterations, where N×min(A, B) approximates the upper bound on the result. Each iteration involves constant time operations:
- Calculating the count of magical numbers less than or equal to x, which takes constant time due to simple arithmetic operations.
- Computing the Least Common Multiple (LCM) of a and b, which is done using the greatest common divisor (GCD) function, also taking constant time for the values involved.

Therefore, the overall time complexity is **O(log(N × min(A, B)))**, where N is the maximum possible answer, and min(A, B) is the smaller of the two inputs.

**Space Complexity**

The space complexity is **O(1)** because we only use a constant amount of extra space. We only need a few variables to track the binary search range, the LCM, and the final result. No additional data structures are used.

**C++ ✅**

**Java ✅**

**Do Upvote🔥**

_Explanation source: [original post](https://leetcode.com/problems/nth-magical-number/solutions/6715102/)_

```java
import java.util.*;

public class Solution0878_NthMagicalNumber_Approach1 {
    public int nthMagicalNumber(int n, int a, int b) {
        int mod = 1_000_000_007;
        long lcm = lcm(a, b);
        long low = Math.min(a, b), high = (long) 1e18;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            long count = mid / a + mid / b - mid / lcm;

            if (count >= n) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) (low % mod);
    }

    private long lcm(int a, int b) {
        return (long) a * b / gcd(a, b);
    }

    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
```

### 💡 Approach 2: Java Solution — [`Solution0878_NthMagicalNumber_Approach2.java`](./Solution0878_NthMagicalNumber_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$ O(log(n⋅min(a,b)))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/nth-magical-number/solutions/6293123/)_

```java
import java.util.*;

public class Solution0878_NthMagicalNumber_Approach2 {
    public long LCM(int a, int b){
        return (a*(long)b)/GCD(a,b);
    }
    public long GCD(int a,int b){
        if(b==0)return a;
        return GCD(b,a%b);
    }
    public int nthMagicalNumber(int n, int a, int b) {
        long ans=0;
        long start=Math.min(a,b);
        long end=(long)n*Math.min(a,b);
        long lcm=LCM(a,b);
        long mod=1000000007;
        while(start<=end){
            long mid= start+(end-start)/2;
            long multiples=mid/a +mid/b-mid/lcm;
            if(multiples>=n){
                ans=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        ans= ans%mod;
        return (int)(ans);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0878_NthMagicalNumber_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0878_nth_magical_number/java/Solution0878_NthMagicalNumber_Approach1Test.java)
- [`Solution0878_NthMagicalNumber_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0878_nth_magical_number/java/Solution0878_NthMagicalNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
