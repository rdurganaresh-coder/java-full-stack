<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1250 — Check If It Is a Good Array

### *Bit Manipulation & Math · Array, Math, Number Theory, Bézout's Lemma, Euclidean Algorithm, Greatest Common Divisor, Extended Euclidean Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1250** | 🔴 Hard | Array, Math, Number Theory, Bézout's Lemma, Euclidean Algorithm, Greatest Common Divisor, Extended Euclidean Algorithm | [`Solution1250_CheckIfItIsAGoodArray_Approach1.java`](./Solution1250_CheckIfItIsAGoodArray_Approach1.java) · [`Solution1250_CheckIfItIsAGoodArray_Approach2.java`](./Solution1250_CheckIfItIsAGoodArray_Approach2.java) · [`Solution1250_CheckIfItIsAGoodArray_Approach3.java`](./Solution1250_CheckIfItIsAGoodArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-it-is-a-good-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of positive integers. Your task is to select some subset of `nums`, multiply each element by an integer and add all these numbers. The array is said to be **good** if you can obtain a sum of `1` from the array by any possible subset and multiplicand.

Return `True` if the array is **good** otherwise return `False`.

**Example 1:**
    
    
    **Input:** nums = [12,5,7,23]
    **Output:** true
    **Explanation:** Pick numbers 5 and 7.
    5*3 + 7*(-2) = 1
    

**Example 2:**
    
    
    **Input:** nums = [29,6,10]
    **Output:** true
    **Explanation:** Pick numbers 29, 6 and 10.
    29*1 + 6*(-3) + 10*(-1) = 1
    

**Example 3:**
    
    
    **Input:** nums = [3,6]
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🎯⚙️ Java Insight | How GCD Silently Solves the Good Array ❓ — [`Solution1250_CheckIfItIsAGoodArray_Approach1.java`](./Solution1250_CheckIfItIsAGoodArray_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
An array is called “good” if some linear combination of its elements can produce 1.

👉 From number theory (Bézout’s Identity):

If the GCD of all numbers in an array is 1, then it is always possible to form 1 using those numbers.

So instead of checking all combinations (which is impossible for large arrays), we just:

Keep taking the GCD of all elements

If at any point the GCD becomes 1, we are done ✅
**Approach**

<!-- Describe your approach to solving the problem. -->
Start with gcdSoFar = 0

Because gcd(0, x) = x

Traverse the array:

Update gcdSoFar = gcd(gcdSoFar, currentElement)

Early exit optimization:

If gcdSoFar == 1, immediately return true

After the loop:

If GCD never became 1, return false
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
GCD computation: O(log(max(nums)))
For n elements:𝑂(𝑛log⁡𝑀)
where M = maximum value in the array
- Space complexity:
- O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-it-is-a-good-array/solutions/7497308/)_

```java
import java.util.*;

public class Solution1250_CheckIfItIsAGoodArray_Approach1 {
    public boolean isGoodArray(int[] nums) {
        int gcdSoFar = 0;   // start with 0 (gcd(0, x) = x)

        for (int num : nums) {
            gcdSoFar = gcd(gcdSoFar, num);
            if (gcdSoFar == 1) {
                return true;   //for early exit as we find the soliution.
            }
        }
        return false;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
```

### 💡 Approach 2: Optimized| GCD Approach | Bézout's Identity | Java, Python & C++ — [`Solution1250_CheckIfItIsAGoodArray_Approach2.java`](./Solution1250_CheckIfItIsAGoodArray_Approach2.java)

#### 📝 Explanation

**Intuition**

The key observation is that an array is good if and only if the GCD of all its elements is `1`.

According to Bézout's identity, the GCD of a set of integers can be expressed as an integer linear combination of those integers.

Therefore, if the GCD of all elements is `1`, we can choose integer multipliers such that their weighted sum equals `1`.

If the GCD is greater than `1`, every possible integer linear combination will be divisible by that GCD, making it impossible to obtain `1`.

Hence, instead of checking every possible subset and every combination of multipliers, we only need to calculate the GCD of the entire array.

**Approach**

1. Initialize `gcdValue` with the first element.
2. Iterate through the remaining elements and update the GCD using `gcd(gcdValue, nums[i])`.
3. If the final GCD is `1`, return `true`; otherwise, return `false`.

This reduces the problem to a single traversal of the array.

**Example 1**

**Input:** `nums = [12, 5, 7, 23]`

**Output:** `true`

**Explanation:**

Calculate the GCD step by step:

- `gcd(12, 5) = 1`
- `gcd(1, 7) = 1`
- `gcd(1, 23) = 1`

The GCD of the entire array is `1`, so the array is good.

For example, we can choose `5` and `7` with multipliers `3` and `-2`:

`5 × 3 + 7 × (-2) = 15 - 14 = 1`

Therefore, the answer is `true`.

**Example 2**

**Input:** `nums = [3, 6]`

**Output:** `false`

**Explanation:**

- `gcd(3, 6) = 3`

Every integer linear combination of `3` and `6` is divisible by `3`. Therefore, it is impossible to obtain `1`.

Since the GCD is not `1`, the array is not good.

**Complexity**

Let `n` be the length of the array and `M` be its maximum element.

- **Time complexity:** \(O(n \log M)\), because calculating the GCD takes logarithmic time and we process every element.
- **Space complexity:** \(O(\log M)\) for the recursive GCD call stack in Java. The iterative Python and C++ implementations use \(O(1)\) auxiliary space, excluding implementation-dependent library overhead.

**Java**

**Python**

**C++**

**Key Takeaway**

Whenever a problem asks whether a target integer can be expressed as an integer linear combination of given integers, think of **GCD and Bézout's identity** before attempting brute force.

_Explanation source: [original post](https://leetcode.com/problems/check-if-it-is-a-good-array/solutions/8572280/)_

```java
import java.util.*;

public class Solution1250_CheckIfItIsAGoodArray_Approach2 {
    public boolean isGoodArray(int[] nums) {
        int gcdValue = nums[0];

        for (int i = 1; i < nums.length; i++) {
            gcdValue = gcd(gcdValue, nums[i]);
        }

        return gcdValue == 1;
    }

    public int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
    }
}
```

### 💡 Approach 3: Easy Java Solution🔥|Bezout's identity•|Beats 90%✅|O(N)✅| — [`Solution1250_CheckIfItIsAGoodArray_Approach3.java`](./Solution1250_CheckIfItIsAGoodArray_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks if we can select a subset of elements from the array, multiply each by some integer (positive, negative, or zero), and sum them up to get exactly 1.

Mathematically, this means we are looking for a subset of numbers $x_1, x_2, \dots, x_k$ and integers $y_1, y_2, \dots, y_k$ such that:
$$x_1y_1 + x_2y_2 + \dots + x_ky_k = 1$$

This is a textbook application of *Bézout's Identity* (or Bézout's Lemma) from Number Theory.
> *Bézout's Identity states:* The linear combination of a set of integers can equal a target integer $d$ if and only if $d$ is a multiple of the Greatest Common Divisor (GCD) of those integers.

Since our target value is 1, and the only positive divisor of 1 is 1 itself, the equation has a solution *if and only if the Greatest Common Divisor (GCD) of the chosen subset is exactly 1. Furthermore, if any subset has a GCD of 1, the GCD of the entire array must also be 1. Thus, the problem simplifies entirely to: *Is the GCD of the entire array equal to 1?
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
1. *Initialize:* We start by assuming the running GCD is just the first element of the array: int gcd = nums[0];.
2. *Iterate:* We loop through every number in the array, continuously updating our running GCD by computing gcd = getGcd(gcd, num).
3. *Early Optimization:* If at any point during the loop the running GCD drops down to 1, we can instantly stop and return true. This is because $\text{GCD}(1, \text{any number})$ will always remain 1. No future numbers can change it, saving unnecessary operations.
4. *Fallback:* If the loop finishes checking the whole array and the final GCD is still greater than 1, it means it's impossible to form 1, so we return false.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
 $O(N)$ time
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/check-if-it-is-a-good-array/solutions/8391696/)_

```java
import java.util.*;

public class Solution1250_CheckIfItIsAGoodArray_Approach3 {
    public boolean isGoodArray(int[] nums) {
        int Gcd = nums[0];
        for(int num : nums){
            Gcd = Gcd(Gcd,num);
            if(Gcd==1){
                return true;
            }
        }
        return false;
    }
        public int Gcd(int a,int b){
            while(b != 0){
                int temp = b;
                b = a%b;
                a = temp;
            }
            return a;
        }  
     }
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1250_CheckIfItIsAGoodArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1250_check_if_it_is_a_good_array/java/Solution1250_CheckIfItIsAGoodArray_Approach1Test.java)
- [`Solution1250_CheckIfItIsAGoodArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1250_check_if_it_is_a_good_array/java/Solution1250_CheckIfItIsAGoodArray_Approach2Test.java)
- [`Solution1250_CheckIfItIsAGoodArray_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1250_check_if_it_is_a_good_array/java/Solution1250_CheckIfItIsAGoodArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
