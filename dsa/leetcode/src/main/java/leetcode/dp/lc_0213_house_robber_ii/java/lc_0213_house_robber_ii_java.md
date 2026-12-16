<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #213 — House Robber II

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#213** | 🟡 Medium | Array, Dynamic Programming | [`Solution0213_HouseRobberIi_Approach1.java`](./Solution0213_HouseRobberIi_Approach1.java) · [`Solution0213_HouseRobberIi_Approach2.java`](./Solution0213_HouseRobberIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/house-robber-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed. All houses at this place are **arranged in a circle.** That means the first house is the neighbor of the last one. Meanwhile, adjacent houses have a security system connected, and **it will automatically contact the police if two adjacent houses were broken into on the same night**.

Given an integer array `nums` representing the amount of money of each house, return _the maximum amount of money you can rob tonight**without alerting the police**_.

**Example 1:**
    
    
    **Input:** nums = [2,3,2]
    **Output:** 3
    **Explanation:** You cannot rob house 1 (money = 2) and then rob house 3 (money = 2), because they are adjacent houses.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,1]
    **Output:** 4
    **Explanation:** Rob house 1 (money = 1) and then rob house 3 (money = 3).
    Total amount you can rob = 1 + 3 = 4.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 3
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Divide an input array into three cases. — [`Solution0213_HouseRobberIi_Approach1.java`](./Solution0213_HouseRobberIi_Approach1.java)

#### 📝 Explanation

**Intuition**

It's easy when you divide an input array into three cases.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This question is almost the same as House Robber I but the difference between House Robber II and House Robber I is that all houses are in a circle which means the first house is the neighbor of the last house.

---

⭐️ Points

In this case, if we rob money at index `0` house, we can't rob the last house because they are the neighbors. On the other hand if we rob the last house, we can't rob the first house.

---

It's though to manage two houses because there is distance between the first house and the last house.

To make the question easy, my strategy is to eliminate the first house or the last house, because we can't rob the first house and the last house at the same time, so possible cases should be

the first house `in` and the last house `out`
or
the first house `out` and the last house `in`

---

⭐️ Points

In the first try, we calculate max money with `[2,7,9,3]`(= Eliminate the last house)
In the second try, we calculate max money with `[7,9,3,1]`(= Eliminate the first house)

One more case, what if we have only one house like `[2]`. In this case, if we elimite the last house `[2]` will be `[]` so we return `0`?

That is wrong right? we should return `2`. The same thing will happen when we elimite the first house. The case is just `nums[0]`

We will return one of these max values.

- max value coming from `[2,7,9,3]`
- max value coming from `[7,9,3,1]`
- max value coming from `nums[0]`

---

**How it works**

Let's think about `[2,7,9,3]`.

---
◽️ Question

What numbers do we need to get max value?

---

Of course, we need max value so far. Let's say `max_rob`.

We can rob previous house if it is not a neighbor. For instance, we are now at index `2`(= `i`). In this case, we can rob index `0` house.

Let's say `prev_rob`.
We need current value. Let's say `cur_val`.

Let's iterate through the input array.

First of all, we calculate the max value, formula is

Then update `prev_rob` with `max_rob`(= `0`).
Then update `max_rob` with `temp`(= `2`).

We will repeat the same process.

Finish. In the first try we will get `11` as a max value.

Let me skip explanation with `[7,9,3,1]`. I guess we will get `10` as a max value.(See my video)

The third case is just `nums[0]` which is `2`.

Easy!😄
Let's see real solution codes!

---

◽️ Related Question - House Robber

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Helper Function `get_max`:**

   - `get_max` is defined within the `rob` method. It takes a list `nums` as its parameter.
   - `prev_rob` and `max_rob` are initialized to 0. These variables are used to keep track of the maximum amount of money robbed up to the previous house (`prev_rob`) and the current house (`max_rob`).

2. **Iterate Through Houses:**

   - The function iterates over each value in `nums` using a for loop.
   - For each house (`cur_val`), it calculates `temp` as the maximum of `max_rob` (the amount robbed without robbing the current house) and `prev_rob + cur_val` (the amount robbed if the current house is robbed).
   - `prev_rob` is updated to the previous `max_rob`.
   - `max_rob` is updated to `temp`, which is the maximum amount robbed up to the current house.

3. **Return the Maximum Robbed Amount:**

   - After the loop completes, `max_rob` is returned, representing the maximum amount of money that can be robbed from the list `nums`.

4. **Main Logic to Handle Circular Array:**

   - The `rob` method returns the maximum value among three scenarios:
     - `get_max(nums[:-1])`: The maximum amount that can be robbed from the first house to the second-to-last house (ignoring the last house).
     - `get_max(nums[1:])`: The maximum amount that can be robbed from the second house to the last house (ignoring the first house).
     - `nums[0]`: The amount in the first house, which is a special case when there is only one house.

---

**⭐️ Subscribe URL**

**⭐️ My previous video**

Top K Frequent Element - #347

_Explanation source: [original post](https://leetcode.com/problems/house-robber-ii/solutions/6744040/)_

```java
import java.util.*;

public class Solution0213_HouseRobberIi_Approach1 {
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        return Math.max(getMax(nums, 0, nums.length - 2), getMax(nums, 1, nums.length - 1));        
    }

    private int getMax(int[] nums, int start, int end) {
        int prevRob = 0, maxRob = 0;

        for (int i = start; i <= end; i++) {
            int temp = Math.max(maxRob, prevRob + nums[i]);
            prevRob = maxRob;
            maxRob = temp;
        }

        return maxRob;
    }    
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0213_HouseRobberIi_Approach2.java`](./Solution0213_HouseRobberIi_Approach2.java)

```java
import java.util.*;

public class Solution0213_HouseRobberIi_Approach2 {

    public int rob(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        return Math.max(
            robHelper(nums, 0, nums.length - 2),
            robHelper(nums, 1, nums.length - 1)
        );
    }

    public int robHelper(int[] nums, int start, int end) {
        int rob1 = 0;
        int rob2 = 0;
        for (int i = start; i <= end; i++) {
            int temp = Math.max(rob1 + nums[i], rob2);
            rob1 = rob2;
            rob2 = temp;
        }
        return rob2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0213_HouseRobberIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0213_house_robber_ii/java/Solution0213_HouseRobberIi_Approach1Test.java)
- [`Solution0213_HouseRobberIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0213_house_robber_ii/java/Solution0213_HouseRobberIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
