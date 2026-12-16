<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1785 — Minimum Elements to Add to Form a Given Sum

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1785** | 🟡 Medium | Array, Greedy | [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach1.java`](./Solution1785_MinimumElementsToAddToFormAGivenSum_Approach1.java) · [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2.java`](./Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2.java) · [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach3.java`](./Solution1785_MinimumElementsToAddToFormAGivenSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers `limit` and `goal`. The array `nums` has an interesting property that `abs(nums[i]) <= limit`.

Return _the minimum number of elements you need to add to make the sum of the array equal to_`goal`. The array must maintain its property that `abs(nums[i]) <= limit`.

Note that `abs(x)` equals `x` if `x >= 0`, and `-x` otherwise.

**Example 1:**
    
    
    **Input:** nums = [1,-1,1], limit = 3, goal = -4
    **Output:** 2
    **Explanation:** You can add -2 and -3, then the sum of the array will be 1 - 1 + 1 - 2 - 3 = -4.
    

**Example 2:**
    
    
    **Input:** nums = [1,-10,9,1], limit = 100, goal = 0
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= limit <= 10^6`
  * `-limit <= nums[i] <= limit`
  * `-10^9 <= goal <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum Elements to Reach Goal | Simple Math Approach — [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach1.java`](./Solution1785_MinimumElementsToAddToFormAGivenSum_Approach1.java)

#### 📝 Explanation

**Intuition**

We are given an array nums, a value limit, and a target goal.

We can add new elements to the array, and every new element must lie within the range [-limit, limit].

First, we calculate the current sum of the array.
Then we check how far this sum is from the goal.

The difference between the current sum and the goal tells us how much value we still need to add. Since every new element can contribute at most limit, we divide the required difference by limit to find the minimum number of elements needed.
**Approach**

1️⃣ Calculate the sum of all elements in the array.

2️⃣ Compute the absolute difference between the current sum and the goal.

                        diff=∣goal−sum∣

3️⃣ Each new element can contribute at most limit.

4️⃣ To cover the total difference, we compute:

                        minimum elements=⌈diff/limit⌉

5️⃣ To implement ceiling division in code we use:

                        (diff + limit - 1) / limit

6️⃣ Return the result as the minimum number of elements required.
**Complexity**

- Time complexity:
**O(n)**
- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/solutions/7627949/)_

```java
import java.util.*;

public class Solution1785_MinimumElementsToAddToFormAGivenSum_Approach1 {
    public int minElements(int[] nums, int limit, int goal) {
        int n = nums.length;
        long sum = 0;
        long diff = 0;
        for(int i=0;i<n;i++){
            sum += nums[i];
        }
        diff = Math.abs(goal-sum);
        return (int) ((diff+limit-1)/limit);
    }
}
```

### 💡 Approach 2: Minimum Elements to Reach the Target Sum — [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2.java`](./Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2.java)

#### 📝 Explanation

**Intuition**

We are allowed to add numbers between -limit and +limit to the array.
Each added number can change the total sum by at most limit (in absolute value).

So the problem reduces to:

Find how far the current sum is from the goal

Cover that difference using steps of size at most limit

**Approach**

Calculate the current sum of the array nums.

If the sum is already equal to goal, no elements are needed → return 0.

Compute the absolute difference between goal and current sum.

Each added element can contribute at most limit to reduce this difference.

Therefore, the minimum number of elements required is:

diff / limit if perfectly divisible

Otherwise, one extra element is needed

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/solutions/7499712/)_

```java
import java.util.*;

public class Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2 {
    public int minElements(int[] nums, int limit, int goal) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        if(sum==goal){
            return 0;
        }
        long diff=Math.abs(goal-sum);
        if(diff%limit==0){
            return (int)(diff/(long)limit);
        }
        else{
            return (int)((diff/(long)limit)+1);
        }
    }
}
```

### 💡 Approach 3: ||  1ms  ||  Beats 100 %  ||  5 Lines  ||  Java  ||   TC : O(N)  ||  SC: O(1)  || — [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach3.java`](./Solution1785_MinimumElementsToAddToFormAGivenSum_Approach3.java)

```java
import java.util.*;

public class Solution1785_MinimumElementsToAddToFormAGivenSum_Approach3 {
    public int minElements(int[] nums, int limit, int goal){
        long sum = 0;

        for (int x : nums) sum += x;

        if(sum == goal)return 0;

        long target = Math.abs(goal - sum);

        return (int)((target + limit - 1) / limit);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1785_minimum_elements_to_add_to_form_a_given_sum/java/Solution1785_MinimumElementsToAddToFormAGivenSum_Approach1Test.java)
- [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1785_minimum_elements_to_add_to_form_a_given_sum/java/Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2Test.java)
- [`Solution1785_MinimumElementsToAddToFormAGivenSum_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1785_minimum_elements_to_add_to_form_a_given_sum/java/Solution1785_MinimumElementsToAddToFormAGivenSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
