<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2761 — Prime Pairs With Target Sum

### *Bit Manipulation & Math · Array, Math, Enumeration, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2761** | 🟡 Medium | Array, Math, Enumeration, Number Theory | [`Solution2761_PrimePairsWithTargetSum.java`](./Solution2761_PrimePairsWithTargetSum.java) | [Open Problem](https://leetcode.com/problems/prime-pairs-with-target-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`. We say that two integers `x` and `y` form a prime number pair if:

  * `1 <= x <= y <= n`
  * `x + y == n`
  * `x` and `y` are prime numbers



Return _the 2D sorted list of prime number pairs_ `[x_i, y_i]`. The list should be sorted in **increasing** order of `x_i`. If there are no prime number pairs at all, return _an empty array_.

**Note:** A prime number is a natural number greater than `1` with only two factors, itself and `1`.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** [[3,7],[5,5]]
    **Explanation:** In this example, there are two prime pairs that satisfy the criteria. 
    These pairs are [3,7] and [5,5], and we return them in the sorted order as described in the problem statement.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** []
    **Explanation:** We can show that there is no prime number pair that gives a sum of 2, so we return an empty array. 
    

**Constraints:**

  * `1 <= n <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1:  💯 💯 EASY & FULL EXPLANATION | JAVA | Sieve of Eratosthenes | BEATS 100% | EASY | 💯 💯 — [`Solution2761_PrimePairsWithTargetSum.java`](./Solution2761_PrimePairsWithTargetSum.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1. First thing we use sieve of eratosthenes algorithm to find the prime number upto N given number
2. Then using the prime number we find whether the pair of number can be sumed up to target
**Approach**

<!-- Describe your approach to solving the problem. -->
**Step 1: Generate Prime Numbers Using Sieve of Eratosthenes**

- Create a boolean array prime[] of size 𝑛+1
- Mark 0 and 1 as false (since they are not prime).
- **Use the Sieve of Eratosthenes:**
  - Iterate over numbers from 2 to sqrt(N)
  - If a number is prime, mark all its multiples as false (they are not prime).

**Step 2: Find Valid Prime Pairs Iterate over numbers from 2 to n/2**

- Iterate through i
- Compute target as taget=n−i.
- **If both i and y are marked as true** (i.e., both are prime), add the pair (x, y) to the result list.

**Complexity**

- Time complexity: O(N log log N ) + O(N) = O(N log log N)
- This is becoz O(N log log N) dominates the O(N) as O(N log log N) grows slightly faster than O(N) for the larger N value as it has additional log component in it.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity: O(N) +O(N) = O(2N)
- As we can boolean array of size N for sieve of Eratosthene --O(N)
- And for storing the pairs,let the number of pairs be k ,Let us take for worst case scenario k will be N ---- O(K)
-
<!-- Add your space complexity hereN, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-pairs-with-target-sum/solutions/6611820/)_

```java
import java.util.*;

public class Solution2761_PrimePairsWithTargetSum {
    public List<List<Integer>> findPrimePairs(int n) {
        List<List<Integer>> list=new ArrayList<>();
        boolean[] prime=new boolean[n+1];
        Arrays.fill(prime,true);
        prime[0]=false;
        prime[1]=false;
        for(int i=2;i<prime.length;i++){
            if(prime[i]){
                for(int j=i*2;j<prime.length;j=j+i){
                    prime[j]=false;
                }
            }
        }  
        for(int i=2;i<=n/2;i++){
            int target=n-i;
            if(prime[i] && prime[target]){
                List<Integer> arr=new ArrayList<>();
                arr.add(i);
                arr.add(target);
                list.add(arr);
            }
        }
        return list;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2761_PrimePairsWithTargetSumTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2761_prime_pairs_with_target_sum/java/Solution2761_PrimePairsWithTargetSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
