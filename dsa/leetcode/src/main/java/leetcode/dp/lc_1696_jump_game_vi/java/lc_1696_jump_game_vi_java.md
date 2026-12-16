<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1696 — Jump Game VI

### *Dynamic Programming · Array, Dynamic Programming, Queue, Heap (Priority Queue), Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1696** | 🟡 Medium | Array, Dynamic Programming, Queue, Heap (Priority Queue), Monotonic Queue | [`Solution1696_JumpGameVi.java`](./Solution1696_JumpGameVi.java) | [Open Problem](https://leetcode.com/problems/jump-game-vi/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `k`.

You are initially standing at index `0`. In one move, you can jump at most `k` steps forward without going outside the boundaries of the array. That is, you can jump from index `i` to any index in the range `[i + 1, min(n - 1, i + k)]` **inclusive**.

You want to reach the last index of the array (index `n - 1`). Your **score** is the **sum** of all `nums[j]` for each index `j` you visited in the array.

Return _the**maximum score** you can get_.

**Example 1:**
    
    
    **Input:** nums = [_1_ ,_-1_ ,-2,_4_ ,-7,_3_], k = 2
    **Output:** 7
    **Explanation:** You can choose your jumps forming the subsequence [1,-1,4,3] (underlined above). The sum is 7.
    

**Example 2:**
    
    
    **Input:** nums = [_10_ ,-5,-2,_4_ ,0,_3_], k = 3
    **Output:** 17
    **Explanation:** You can choose your jumps forming the subsequence [10,4,3] (underlined above). The sum is 17.
    

**Example 3:**
    
    
    **Input:** nums = [1,-5,-20,4,-1,3,-6,-3], k = 2
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length, k <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1696_JumpGameVi.java`](./Solution1696_JumpGameVi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Let\'s start our discussion from the most obvious initial thought looking at this problem. We need to try out all possible combinations for each index and it\'s k neighbours and pick the best out of them. Let\'s start from the initial thought and step by step try to improvise our solution and reach the accepted solutions \u2705

**BruteForce (Time Limited Exceed)**

In this approach we try out the above thought and try to process all the nodes with their k neighbours and get the max score.

*Time Complexity* - `O(k^n)` - As at each node we have k next nodes to be processed. So *k,k,k.....n times* gives k^n.

**Recursive + Memoization -- Top-Down DP (Time Limit Exceed)**

As it might be evident that we are recalculating many of the nodes again and again while their solution would remain the same as from a given node the maximum score to reach end would be same. e.g. 1,2,3,4,5,6,7   k - 3, so when we are at Node 1 - we process Node 2,3,4 and get the maximum value. When we move to node Node 2 - we process Node 3,4,5 So if we see we are again processing the Node 3, 4 which is not required at all.
So, this calls for introducing a memory to store the already processed nodes and just provide a lookup of `O(1)`.

*Time Complexity* - `O(k^n)` - As at each node we have k next nodes to be processed. So *k,k,k.....n times* gives k^n. Even though the lookup prevents further re-processing of already processed nodes(which can make it little faster).

**DP + Sliding Window -- Optimized using Priority Queue (Accepted) 170ms \u2705**

If we closely look at the problem we can understand that we need to get the maximum score within a given window ( k steps) preceeding current node(inclusive) and it would give us the maximum score for the current node. At a given node we only need the nearest k nodes data to process. For this we use a priority queue(PQ) to fetch maximum score in `O(1)` with overall cost of `O(nlog(n))` for interal sorting of PQ. Also, once we have moved forward we need to remove the element which is beyond the k step window( even if it is the maximum scoring).

To clear the last statement, we might have some values in Priority Queue which are outside of K step window but when we process a node we make sure we are using the score of the node within the acceptable window.

*Time Complexity* - `O(nlog(n))` - Although it seem that we have multiple while loops but if we think about we are only processing the nodes atmost twice once for processing that and second time while removing from the window. So, overall complexity depends on the sorting in PQ which is `O(nlog(n))` due to internal heap.

**DP + Sliding Window -- Deque (Accepted) 70ms \u2705**

Although the above PQ based solution is accepted, we can improve the overall complexity if we can handle getting maximum value for the window without the need to sort them. This can be achieved by maintaining the maximum score element at the front of the queue always.

Once the front element is out of window we can simply remove the element. Also, if we see once we get a score greater than the previous elements in the window we don\'t need th earlier elements as the current would be always selected for future elements due to it\'s score greater than earlier ones and also it is latest processed so would remain in the window for the last.

Seems easy ...right? Let\'s see the code.

*Time Complexity* - `O(n)` - At initial glance it might seem that we have multiple loops that might lead to complexity greater than `O(n)`; however, if we take a close look, we can see that each node would be processed maximum of 2 times. Once while the processing of itself and the second time either while removing out of window elements of the onces which are less than the current maximum score.

Hope that helps!! In case of any improvement or corrections please comment below. Thanks!!

_Explanation source: [original post](https://leetcode.com/problems/jump-game-vi/solutions/1261213/)_

```java
import java.util.*;

public class Solution1696_JumpGameVi {
    public int maxResult(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1696_JumpGameViTest.java`](../../../../../../test/java/leetcode/dp/lc_1696_jump_game_vi/java/Solution1696_JumpGameViTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
