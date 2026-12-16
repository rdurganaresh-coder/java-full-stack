<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #368 — Largest Divisible Subset

### *Dynamic Programming · Array, Math, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#368** | 🟡 Medium | Array, Math, Dynamic Programming, Sorting | [`Solution0368_LargestDivisibleSubset_Approach1.java`](./Solution0368_LargestDivisibleSubset_Approach1.java) · [`Solution0368_LargestDivisibleSubset_Approach2.java`](./Solution0368_LargestDivisibleSubset_Approach2.java) | [Open Problem](https://leetcode.com/problems/largest-divisible-subset/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a set of **distinct** positive integers `nums`, return the largest subset `answer` such that every pair `(answer[i], answer[j])` of elements in this subset satisfies:

  * `answer[i] % answer[j] == 0`, or
  * `answer[j] % answer[i] == 0`



If there are multiple solutions, return any of them.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** [1,2]
    **Explanation:** [1,3] is also accepted.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,4,8]
    **Output:** [1,2,4,8]
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 2 * 10^9`
  * All the integers in `nums` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: DP + Sorting |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution0368_LargestDivisibleSubset_Approach1.java`](./Solution0368_LargestDivisibleSubset_Approach1.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- We're given a set of numbers and we need to find the largest subset such that each number in that group is divisible by another in the group i.e

---

**💡 Approach**

- We firstly need to **sort the array** as it'll help us in finding the largest possible subset & simplifying divisibility checks.
- We then need to create a `dp` array where `dp[i]` stores the **longest subset upto this index**.
- And a `prev` array which keeps track of the **previous index in the subset** chain.
- We then traverse the input array and for every index where the condition `nums[j] % nums[i] == 0` holds we **update** our `dp` and `prev` array to check if the subset can be made longer.
- We also use a pointer `maxi` to track the **end of the longest subset so far**.
- Lastly we need to **backtrack** using `prev` from `maxi` to store the **numbers which are a part of the longest subset** we found.
- **Time Complexity :** $$O(n^2)$$
- **Space Complexity :** $$O(n)$$
---
**🚶‍♂️ Example Walkthrough**

- Let's take an example for the array ⟶ `[1, 2, 4, 8]`
- This is how our **initial setup** looks like ⟶

- Let's start traversing from **1 to n** in our `i` loop and from **0 to i** in our `j` loop to check the conditions given in the question now.
- At `i = 1` & `j = 0`,

- For `i = 2` & `j = 0`,

- For `i = 2` & `j = 1`,

- For `i = 3` & `j = 0`,

- For `i = 3` & `j = 1`,

- For `i = 3` & `j = 2`,

- Here is the above testcase dry run in tabular format,

| i | nums[i] | j | nums[j] | dp[i] before | dp[j] + 1 | dp[i] after | prev[i] |
|---|---------|---|---------|---------------|------------|--------------|----------|
| 1 |    2    | 0 |    1    |       1       |     2      |      2       |    0     |
| 2 |    4    | 0 |    1    |       1       |     2      |      2       |    0     |
| 2 |    4    | 1 |    2    |       2       |     3      |      3       |    1     |
| 3 |    8    | 0 |    1    |       1       |     2      |      2       |    0     |
| 3 |    8    | 1 |    2    |       2       |     3      |      3       |    1     |
| 3 |    8    | 2 |    4    |       3       |     4      |      4       |    2     |

- And lastly, here is how our backtracking works on `prev` array,

---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/largest-divisible-subset/solutions/6620153/)_

```java
import java.util.*;

public class Solution0368_LargestDivisibleSubset_Approach1 {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int[] dp = new int[nums.length];
        int[] prev = new int[nums.length];
        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);
        int maxi = 0;
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 && dp[i] < dp[j] + 1) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (dp[i] > dp[maxi]) maxi = i;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = maxi; i >= 0; i = prev[i]) {
            res.add(nums[i]);
        }
        return res;
    }
}
```

### 💡 Approach 2: 💡 Interview Approach for Beginners - Clean Code — [`Solution0368_LargestDivisibleSubset_Approach2.java`](./Solution0368_LargestDivisibleSubset_Approach2.java)

#### 📝 Explanation

**Youtube Solution ( In Hindi Language Only )**

**Common Sense**

In Each group atleast one element would be present, so for size 1 we can have n no. of groups.

Now let's make some sense, how would you add a number in the group
Group: [1, 3, 6]
and you have 9, would you be able to add ?
Of Course not why because 9 would not be divisble by 6.

What about 12 ? Yes you can add 12.

**Observation to Add New Number**

Now one more thing to observe here is If I just divide the newly (to be) added number by the maximum element of my group I can make sure the whole group is divided. ( Because the group's LCM is the maximum number )

**Can I add number less than the maximum number in group ?**

Well yes ! Let's see
Group: [1, 4, 8]
and now can I add 2 here ? yes ! Now new Group would be [1, 2, 4, 8]

So I have to handle two things,
1. If the number is greater or equal to maximum of group, then it should be divisible by maximum.
2. If the number is less than maximum of group, it should divide all the group members.

We can see that in first point, It is much easy to add I just need to know maximum but in second point I need to traverse the whole group to be able to add new element.

**What If Say, I Can handle both in First Point itself**

Previously we have seen two points by which we can add new number to a group.
But What if I always make sure that I add new number using first point only. I mean what if I always make sure that the number I am adding is always greater than group ?

Take a Pause and Think about it , How can we do it ?

Okay, so basically I will sort the array to make sure the element which I am going to add is always greater.

Now I don't need to know the group.

So for current element, I can check all the previous and check divisibility and if it is divisble then it can be added to group so I will increase the group size by 1.

Now I know the size, but here I also need to know the group element, So I also keep track of the element. So whenever I increase the group size I will add the previous element. So that I can backtrack the origin of the group. ( Group's starting point would be marked as -1 )

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the Array ( ascending order )
2. For Each Element traverse the previous element
3. If element is divisible by any previous element it means it can be part of that group by we also need to make sure it is part of the group with maximum size, So if we found any bigger group we will add it to that group
4. If we update the group size, it means we have added new element I will update my previous of the current element with group's maximum till now ( before adding )
5. I will also track the index of the last element added in the biggest group
6. Now I will backtraverse from that maximum index ( defined in previous point ) using my previous element array and one by one add into my result list

**Complexity**

- Time complexity: O(n^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If you really come this far, just smile !**

_Explanation source: [original post](https://leetcode.com/problems/largest-divisible-subset/solutions/4699839/)_

```java
import java.util.*;

public class Solution0368_LargestDivisibleSubset_Approach2 {

    public List<Integer> largestDivisibleSubset(int[] nums) {
       
        Arrays.sort(nums);
        int n = nums.length;
       
        int[] groupSize = new int[n];
        int[] prevElement = new int[n];
        int maxIndex = 0;

        for(int i=0;i<n;i++) {
            groupSize[i] = 1;
            prevElement[i] = -1;
            for(int j=0;j<i;j++) {
                if(nums[i]%nums[j] == 0) {
                    if(groupSize[i] < 1 + groupSize[j]) {
                        groupSize[i] = 1 + groupSize[j];
                        prevElement[i] = j;
                    }
                }
            }
            if(groupSize[i] > groupSize[maxIndex]) {
                maxIndex = i;
            }
        }

        List<Integer> result = new ArrayList();
        while(maxIndex != -1) {
            result.add(0, nums[maxIndex]);
            maxIndex = prevElement[maxIndex];
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0368_LargestDivisibleSubset_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0368_largest_divisible_subset/java/Solution0368_LargestDivisibleSubset_Approach1Test.java)
- [`Solution0368_LargestDivisibleSubset_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0368_largest_divisible_subset/java/Solution0368_LargestDivisibleSubset_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
