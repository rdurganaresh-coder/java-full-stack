<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2289 — Steps to Make Array Non-decreasing

### *Dynamic Programming · Array, Linked List, Dynamic Programming, Stack, Monotonic Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2289** | 🟡 Medium | Array, Linked List, Dynamic Programming, Stack, Monotonic Stack, Simulation | [`Solution2289_StepsToMakeArrayNonDecreasing_Approach1.java`](./Solution2289_StepsToMakeArrayNonDecreasing_Approach1.java) · [`Solution2289_StepsToMakeArrayNonDecreasing_Approach2.java`](./Solution2289_StepsToMakeArrayNonDecreasing_Approach2.java) | [Open Problem](https://leetcode.com/problems/steps-to-make-array-non-decreasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. In one step, **remove** all elements `nums[i]` where `nums[i - 1] > nums[i]` for all `0 < i < nums.length`.

Return _the number of steps performed until_`nums` _becomes a**non-decreasing** array_.

**Example 1:**
    
    
    **Input:** nums = [5,3,4,4,7,3,6,11,8,5,11]
    **Output:** 3
    **Explanation:** The following are the steps performed:
    - Step 1: [5,**_3_** ,4,4,7,_**3**_ ,6,11,_**8**_ ,_**5**_ ,11] becomes [5,4,4,7,6,11,11]
    - Step 2: [5,_**4**_ ,4,7,_**6**_ ,11,11] becomes [5,4,7,11,11]
    - Step 3: [5,_**4**_ ,7,11,11] becomes [5,7,11,11]
    [5,7,11,11] is a non-decreasing array. Therefore, we return 3.
    

**Example 2:**
    
    
    **Input:** nums = [4,5,7,7,13]
    **Output:** 0
    **Explanation:** nums is already a non-decreasing array. Therefore, we return 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy & Simple JAVA Solution — [`Solution2289_StepsToMakeArrayNonDecreasing_Approach1.java`](./Solution2289_StepsToMakeArrayNonDecreasing_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/steps-to-make-array-non-decreasing/solutions/7507922/)_

```java
import java.util.*;

public class Solution2289_StepsToMakeArrayNonDecreasing_Approach1 {
    public int totalSteps(int[] nums) {
        int ans=0;
        Stack<int[]>st = new Stack<>();
        for(int i=nums.length-1;i>=0;i--){
            int count=0;
            while(!st.isEmpty() && st.peek()[0]<nums[i]){
                count= Math.max(count+1, st.peek()[1]);
                st.pop();
            }
            ans = Math.max(ans,count);
            st.push(new int[]{nums[i], count});
        }

        return ans;
    }
}
```

### 💡 Approach 2: find brute to optimal solution — [`Solution2289_StepsToMakeArrayNonDecreasing_Approach2.java`](./Solution2289_StepsToMakeArrayNonDecreasing_Approach2.java)

#### 📝 Explanation

**Intuition**

According to the problem, in one step all elements whose left neighbour
is greater are removed simultaneously.

The most straightforward way to solve this is to simulate the process:
- In each step, scan the entire array
- Find all elements that should be removed
- Remove them together
- Count how many such steps are needed until the array becomes non-decreasing

**Approach**

1. Convert the array into an ArrayList to allow dynamic removals.
2. For each step:
   - Traverse the list from left to right.
   - Mark indices where list[i-1] > list[i].
   - Remove all marked indices from back to front to avoid index shifting.
3. Increase the step count after each round of removals.
4. Stop when no element is removed in a step.

**Complexity**

- Time complexity:
O(n²)

In the worst case:
- Each step scans the entire list → O(n)
- Up to O(n) steps may be required
Hence overall time complexity is O(n²), which leads to TLE for large inputs.

- Space complexity:
O(n)

Extra space is used for:
- The ArrayList copy of the input
- Temporary storage of indices to remove

**Intuition**

Instead of simulating each step, we determine for every element
how many steps it will take before it gets removed.

An element is removed only if there exists a greater element on its left.
If smaller or equal elements are in between, they must be removed first.

So, each element’s removal time depends on:
- the nearest greater element on its left
- and the maximum delay caused by smaller elements between them

**Approach**

1. Use a monotonic decreasing stack to store elements from the left.
   Each stack entry keeps:
   - the value
   - the number of steps after which it will be removed

2. For each element:
   - Pop all elements from the stack that are smaller or equal,
     since they cannot remove the current element.
   - Track the maximum steps among the popped elements.
   - If the stack is not empty after popping, the current element
     will be removed one step after the maximum delay.
   - If the stack becomes empty, the current element is never removed.

3. The answer is the maximum removal step among all elements.

**Complexity**

- Time complexity:
O(n)

Each element is pushed and popped from the stack at most once.
Hence, the total number of stack operations is linear.

_Explanation source: [original post](https://leetcode.com/problems/steps-to-make-array-non-decreasing/solutions/7532393/)_

```java
import java.util.*;

public class Solution2289_StepsToMakeArrayNonDecreasing_Approach2 {
    public int totalSteps(int[] nums) {
        Stack<int[]> st=new Stack<>();
        int ans=0;
        for(int x:nums){
            int steps=0;
            while(!st.isEmpty() && st.peek()[0]<=x){
                steps=Math.max(steps,st.peek()[1]);
                st.pop();
            }
            if(!st.isEmpty()){
                steps++;
            }
            ans=Math.max(ans,steps);
            st.push(new int[]{x,steps});
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2289_StepsToMakeArrayNonDecreasing_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2289_steps_to_make_array_non_decreasing/java/Solution2289_StepsToMakeArrayNonDecreasing_Approach1Test.java)
- [`Solution2289_StepsToMakeArrayNonDecreasing_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2289_steps_to_make_array_non_decreasing/java/Solution2289_StepsToMakeArrayNonDecreasing_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
