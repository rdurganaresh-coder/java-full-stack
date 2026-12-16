<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #406 — Queue Reconstruction by Height

### *Trees & Tries · Array, Binary Indexed Tree, Segment Tree, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#406** | 🟡 Medium | Array, Binary Indexed Tree, Segment Tree, Sorting | [`Solution0406_QueueReconstructionByHeight.java`](./Solution0406_QueueReconstructionByHeight.java) | [Open Problem](https://leetcode.com/problems/queue-reconstruction-by-height/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of people, `people`, which are the attributes of some people in a queue (not necessarily in order). Each `people[i] = [h_i, k_i]` represents the `i^th` person of height `h_i` with **exactly** `k_i` other people in front who have a height greater than or equal to `h_i`.

Reconstruct and return _the queue that is represented by the input array_`people`. The returned queue should be formatted as an array `queue`, where `queue[j] = [h_j, k_j]` is the attributes of the `j^th` person in the queue (`queue[0]` is the person at the front of the queue).

**Example 1:**
    
    
    **Input:** people = [[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]
    **Output:** [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
    **Explanation:**
    Person 0 has height 5 with no other people taller or the same height in front.
    Person 1 has height 7 with no other people taller or the same height in front.
    Person 2 has height 5 with two persons taller or the same height in front, which is person 0 and 1.
    Person 3 has height 6 with one person taller or the same height in front, which is person 1.
    Person 4 has height 4 with four people taller or the same height in front, which are people 0, 1, 2, and 3.
    Person 5 has height 7 with one person taller or the same height in front, which is person 1.
    Hence [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]] is the reconstructed queue.
    

**Example 2:**
    
    
    **Input:** people = [[6,0],[5,0],[4,0],[3,2],[2,2],[1,4]]
    **Output:** [[4,0],[5,0],[2,2],[3,2],[1,4],[6,0]]
    

**Constraints:**

  * `1 <= people.length <= 2000`
  * `0 <= h_i <= 10^6`
  * `0 <= k_i < people.length`
  * It is guaranteed that the queue can be reconstructed.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0406_QueueReconstructionByHeight.java`](./Solution0406_QueueReconstructionByHeight.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Introduction**

In my opinion, this is quite a tricky question since it can be hard to understand why it works even after understanding the code for the algorithm. With that being said, I\'ll try my best to help you understand how to solve the question over an example and a series of illustrations! We\'ll use the below example with input `people = [[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]`:

___
**Logic**

Before we understand how the problem is solved as a whole, we have to break down each relationship individually.

Let\'s start with the simplest situation of two people who share the same height:

The key observation here is that **two people who share the same height must have their `k` values sorted in ascending order**. Since we\'re considering people with greater height and *equal* height, this is important to do.

One major thing to keep in mind here is that these people need not be right next to each other. In fact, if you put someone shorter in between them, neither of them will notice. However, if you were to put someone taller than them in between, the people behind this person must have a `k` value that accommodates them. In this case, we need to put someone taller in between these two individuals since the second person requires a 2nd person taller than him in front.
In fact, let\'s introduce two new taller people:

The same rule applies to these two people; `k` values sorted in ascending order. Now, what happens if we combine them?

As you can see, the people who share the same heights maintain their relative order. But now comes the question, how did we decide the order of people with *different* heights? Now is where things get a bit strange.

The trick here is this:
> We insert the tallest people into our output first. Then we insert the people of the next tallest height into the output **using their `k` value as their index**.
>> The reason this works is because <ins>people of taller heights don\'t care about the positions of those who are shorter than them</ins>. So we can do this height-by-height.

Let\'s follow this entire process with our example:
___
**Example**

As mentioned above, we insert the tallest first, and then the second-tallest, and so forth. The gray numbers below represent the indexes of the output array.

And there we have it; a completely reconstructed queue.
Just to be completely clear, this works because of two reasons:
1. Taller heights aren\'t affected by shorter heights
2. We can sort each individual height in ascending order by `k`

___
**How would this work in code**

Well, at least this is quite simple. We just need to sort our array in descending order by height and in ascending order by `k` for people that share the same height. Then, we quite literally just insert into an array based on the `k` value as the index. We\'ll use a linked list initially for insertion before converting to a 2D array.
___

_Explanation source: [original post](https://leetcode.com/problems/queue-reconstruction-by-height/solutions/2211641/)_

```java
import java.util.*;

public class Solution0406_QueueReconstructionByHeight {
    public int[][] reconstructQueue(int[][] people) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0406_QueueReconstructionByHeightTest.java`](../../../../../../test/java/leetcode/trees/lc_0406_queue_reconstruction_by_height/java/Solution0406_QueueReconstructionByHeightTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
