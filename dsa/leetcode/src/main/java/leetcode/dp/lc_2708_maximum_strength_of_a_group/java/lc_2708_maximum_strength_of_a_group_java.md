<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2708 — Maximum Strength of a Group

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Greedy, Bit Manipulation, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2708** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Greedy, Bit Manipulation, Sorting, Enumeration | [`Solution2708_MaximumStrengthOfAGroup.java`](./Solution2708_MaximumStrengthOfAGroup.java) | [Open Problem](https://leetcode.com/problems/maximum-strength-of-a-group/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` representing the score of students in an exam. The teacher would like to form one **non-empty** group of students with maximal **strength** , where the strength of a group of students of indices `i_0`, `i_1`, `i_2`, ... , `i_k` is defined as `nums[i_0] * nums[i_1] * nums[i_2] * ... * nums[i_k​]`.

Return _the maximum strength of a group the teacher can create_.

**Example 1:**
    
    
    **Input:** nums = [3,-1,-5,2,5,-9]
    **Output:** 1350
    **Explanation:** One way to form a group of maximal strength is to group the students at indices [0,2,3,4,5]. Their strength is 3 * (-5) * 2 * 5 * (-9) = 1350, which we can show is optimal.
    

**Example 2:**
    
    
    **Input:** nums = [-4,-5,-4]
    **Output:** 20
    **Explanation:** Group the students at indices [0, 1] . Then, we’ll have a resulting strength of 20. We cannot achieve greater strength.
    

**Constraints:**

  * `1 <= nums.length <= 13`
  * `-9 <= nums[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Lookkkk At My Solution — [`Solution2708_MaximumStrengthOfAGroup.java`](./Solution2708_MaximumStrengthOfAGroup.java)

#### 📝 Explanation

**Intuition**

1️⃣ Positive numbers

Always increase the product
👉 Take all positives

2️⃣ Negative numbers

Negative × Negative = Positive

So:

Even count of negatives → good ✅

Odd count of negatives → bad ❌ (product becomes negative)

👉 If negatives are odd, remove the one closest to 0
(least damage to the product)

3️⃣ Zero

Zero is useless unless everything else fails

If all numbers are 0 or removing negatives leaves nothing → return the maximum element

**Approach**

Positive numbers always increase the product → keep all of them.

Negative numbers:

An even count gives a positive product → good.

An odd count gives a negative product → remove the weakest negative (closest to 0).

Zero:

Useful only when everything else gives a negative product.

If after filtering nothing is left, return the maximum single element.

_Explanation source: [original post](https://leetcode.com/problems/maximum-strength-of-a-group/solutions/7483388/)_

```java
import java.util.*;

public class Solution2708_MaximumStrengthOfAGroup {
    public long maxStrength(int[] nums) {
        ArrayList<Integer> pos=new ArrayList<>();
        ArrayList<Integer> neg=new ArrayList<>();
        for(int i:nums){
            if(i<0){
                neg.add(i);
            }
            else if(i>0){
                pos.add(i);
            }
        }
        Arrays.sort(nums);
         neg.sort((a, b) -> Math.abs(a) - Math.abs(b));
        if(neg.size()%2!=0){
            neg.remove(0);
        }
        if(pos.isEmpty() && neg.isEmpty()){
            int m=nums[0];
            for(int x:nums){
                m=Math.max(m,x);
            }
            return m;
        }
        long prod=1;
        for(int x:neg){
            prod*=x;

        }
        for(int x:pos){
            prod*=x;
        }
        return prod;



    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2708_MaximumStrengthOfAGroupTest.java`](../../../../../../test/java/leetcode/dp/lc_2708_maximum_strength_of_a_group/java/Solution2708_MaximumStrengthOfAGroupTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
