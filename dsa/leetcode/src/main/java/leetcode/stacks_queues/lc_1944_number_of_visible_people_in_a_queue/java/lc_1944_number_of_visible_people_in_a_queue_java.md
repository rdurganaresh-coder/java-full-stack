<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1944 — Number of Visible People in a Queue

### *Stacks & Queues · Array, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1944** | 🔴 Hard | Array, Stack, Monotonic Stack | [`Solution1944_NumberOfVisiblePeopleInAQueue.java`](./Solution1944_NumberOfVisiblePeopleInAQueue.java) | [Open Problem](https://leetcode.com/problems/number-of-visible-people-in-a-queue/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` people standing in a queue, and they numbered from `0` to `n - 1` in **left to right** order. You are given an array `heights` of **distinct** integers where `heights[i]` represents the height of the `i^th` person.

A person can **see** another person to their right in the queue if everybody in between is **shorter** than both of them. More formally, the `i^th` person can see the `j^th` person if `i < j` and `min(heights[i], heights[j]) > max(heights[i+1], heights[i+2], ..., heights[j-1])`.

Return _an array_`answer` _of length_`n` _where_`answer[i]`_is the**number of people** the _`i^th` _person can**see** to their right in the queue_.

**Example 1:**

![](./images/lc_1944_number_of_visible_people_in_a_queue_img1.jpg)
    
    
    **Input:** heights = [10,6,8,5,11,9]
    **Output:** [3,1,2,1,1,0]
    **Explanation:**
    Person 0 can see person 1, 2, and 4.
    Person 1 can see person 2.
    Person 2 can see person 3 and 4.
    Person 3 can see person 4.
    Person 4 can see person 5.
    Person 5 can see no one since nobody is to the right of them.
    

**Example 2:**
    
    
    **Input:** heights = [5,1,2,3,10]
    **Output:** [4,1,1,1,0]
    

**Constraints:**

  * `n == heights.length`
  * `1 <= n <= 10^5`
  * `1 <= heights[i] <= 10^5`
  * All the values of `heights` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅💯🔥SIMPLE FOR LOOP📌🚀|| 🔥✔️Easy to understand🎯 || 🎓🧠Beginner friendly🔥|| JAVA — [`Solution1944_NumberOfVisiblePeopleInAQueue.java`](./Solution1944_NumberOfVisiblePeopleInAQueue.java)

#### 📝 Explanation

**Intuition**

This solution efficiently counts the number of people visible from each person in a row based on their heights. The key idea is to use a monotonic decreasing stack (a stack where the heights of indices stored are in decreasing order) to process visibility in O(n) time.

**Approach**

1. Initialize an array ans for storing final answer of how many people each respective person in a queue can see behind.
2. Initialize a stack of type integer for this process.
3. Traverse through the heights array :
* While stack is not empty and height of stack topmost person is less than height of current person, increment and pop the topmost index of the ans array.
* If stack is not empty then increment topmost index of the ans array.
* Push current index in the stack.
4. Return ans array.

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/number-of-visible-people-in-a-queue/solutions/6323525/)_

```java
import java.util.*;

public class Solution1944_NumberOfVisiblePeopleInAQueue {
    public int[] canSeePersonsCount(int[] heights) {
        int n=heights.length;
        int[] ans=new int[n];
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && heights[stack.peek()] < heights[i]){
                ans[stack.pop()]++;
            }
            if(!stack.isEmpty()){
                ans[stack.peek()]++;
            }
            stack.push(i);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1944_NumberOfVisiblePeopleInAQueueTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1944_number_of_visible_people_in_a_queue/java/Solution1944_NumberOfVisiblePeopleInAQueueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
