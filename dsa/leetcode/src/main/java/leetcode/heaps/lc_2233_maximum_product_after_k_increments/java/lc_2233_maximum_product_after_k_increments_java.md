<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2233 — Maximum Product After K Increments

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2233** | 🟡 Medium | Array, Greedy, Heap (Priority Queue) | [`Solution2233_MaximumProductAfterKIncrements.java`](./Solution2233_MaximumProductAfterKIncrements.java) | [Open Problem](https://leetcode.com/problems/maximum-product-after-k-increments/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of non-negative integers `nums` and an integer `k`. In one operation, you may choose **any** element from `nums` and **increment** it by `1`.

Return _the**maximum** **product** of _`nums` _after**at most** _`k` _operations._ Since the answer may be very large, return it **modulo** `10^9 + 7`. Note that you should maximize the product before taking the modulo. 

**Example 1:**
    
    
    **Input:** nums = [0,4], k = 5
    **Output:** 20
    **Explanation:** Increment the first number 5 times.
    Now nums = [5, 4], with a product of 5 * 4 = 20.
    It can be shown that 20 is maximum product possible, so we return 20.
    Note that there may be other ways to increment nums to have the maximum product.
    

**Example 2:**
    
    
    **Input:** nums = [6,3,3,2], k = 2
    **Output:** 216
    **Explanation:** Increment the second number 1 time and increment the fourth number 1 time.
    Now nums = [6, 4, 3, 3], with a product of 6 * 4 * 3 * 3 = 216.
    It can be shown that 216 is maximum product possible, so we return 216.
    Note that there may be other ways to increment nums to have the maximum product.
    

**Constraints:**

  * `1 <= nums.length, k <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Math behind the intuition || Explained || Java Solution — [`Solution2233_MaximumProductAfterKIncrements.java`](./Solution2233_MaximumProductAfterKIncrements.java)

#### 📝 Explanation

**Intuition**

To maximise the  product , choose the minimum of both the elements and increment it

---

**Proof**

let there be **a,b (a>b)**
**CASE 1**: Increment a, ProductA will be = **(a+1) *  b** = **a*b+b**

**CASE 2**: Increment b, ProductB will be = **a * (b+1) = a*b+a**

In Both the cases, **a*b** is common, since a>b
**a * b+a > a * b+b**

Product B > Product A
Incrementing B > Incrementing A which in turn
Incrementing minimum value > Incrementing maximum value
Therefore it is always optimal to increment the minimum value to maximise the product

---

**Example**

a= 4 , b=8
**CASE 1** a=5, b=8  product = 40;
**CASE 2** a=4, b=9  product = 36
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

- Initialise a min heap to keep track of minimum elements to increment them easily
- Store all elements in min heap
- While k is greater than 0
  - Poll the min value
  - increment it
  - add it back to the min heap
- Initialise a res variable
- Poll all the values and get the result using mod every time
- Return the res.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(n\log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-after-k-increments/solutions/6704714/)_

```java
import java.util.*;

public class Solution2233_MaximumProductAfterKIncrements {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i : nums){
            pq.add(i); 
        }
        while(k-->0){
            int val = pq.poll();
            val++;
            pq.add(val);
        }
        long res = 1;
        int mod = 1000000007;
        while(!pq.isEmpty()){
            res = ((res%mod)*(pq.poll()%mod))%mod;
        }
        return (int)res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2233_MaximumProductAfterKIncrementsTest.java`](../../../../../../test/java/leetcode/heaps/lc_2233_maximum_product_after_k_increments/java/Solution2233_MaximumProductAfterKIncrementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
