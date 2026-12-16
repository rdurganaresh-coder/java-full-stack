<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #905 — Sort Array By Parity

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#905** | 🟢 Easy | Array, Two Pointers, Sorting | [`Solution0905_SortArrayByParity_Approach1.java`](./Solution0905_SortArrayByParity_Approach1.java) · [`Solution0905_SortArrayByParity_Approach2.java`](./Solution0905_SortArrayByParity_Approach2.java) | [Open Problem](https://leetcode.com/problems/sort-array-by-parity/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, move all the even integers at the beginning of the array followed by all the odd integers.

Return _**any array** that satisfies this condition_.

**Example 1:**
    
    
    **Input:** nums = [3,1,2,4]
    **Output:** [2,4,3,1]
    **Explanation:** The outputs [4,2,3,1], [2,4,1,3], and [4,2,1,3] would also be accepted.
    

**Example 2:**
    
    
    **Input:** nums = [0]
    **Output:** [0]
    

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `0 <= nums[i] <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】How we think about a solution - One Pointer - Python, JavaScript, Java, C++ — [`Solution0905_SortArrayByParity_Approach1.java`](./Solution0905_SortArrayByParity_Approach1.java)

#### 📝 Explanation

Welcome to my article! This artcle starts with "How we think about a solution". In other words, that is my thought process to solve the question. This article explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope this aricle is helpful for someone.

**Intuition**

Keep the next swapping place with left pointer for even number.

---

**Solution Video**

■ Timeline of the video
`0:00` Read the question of Sort Array By Parity
`0:14` How we think about a solution
`0:42` Demonstrate solution with an example.
`2:47` Coding
`3:50` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

This question is very simple. We just move all the even integers to the left side of array. That's why we need to have left pointer that indicates the next swapping place when we find the next even integer.

Now we have the left pointer at index 0. Iterate through the input array one by one.

Here is an interesting point.

**When we swap the two numbers, we know that current number at the left pointer is an even number**, so we should move the left pointer to next. In this case we move the left pointer from `0` to `1`.

The same reason above.

All we have to do is just return array `[2,4,3,1]`. This question accepts any order if we satisfy the condition.

Acutually, we can apply the same idea to `Move Zeroes` problem. I solved it about a year ago.

Let's see a real algorithm of this question.

**Algorithm Overview**

1. Initialize a variable `left` to 0.
2. Iterate through the input list `nums` and for each element:
   - If the element is even (divisible by 2), swap it with the element at index `left` and increment `left`.

**Detailed Explanation**

1. Initialize a variable `left` to 0. This variable will keep track of the position to which even numbers will be moved.

2. Iterate through the input list `nums` using a for loop with index `i`:
   - Check if the current element `nums[i]` is even (i.e., divisible by 2) by using the modulus operator (%). If `nums[i]` is even:
     - Swap the current element `nums[i]` with the element at index `left` in the `nums` array.
     - Increment the `left` variable by 1, effectively moving the even number to its correct position on the left side of the array.

3. Repeat step 2 for each element in the `nums` array.

4. Return the modified `nums` array, which now has even numbers grouped on the left side and odd numbers on the right side.

---

**Complexity**

**Time Complexity: $$O(n)$$**

`n` is the length of the input list `nums`. This is because the code iterates through the input list once, performing constant-time operations for each element (swapping and updating the `left` pointer). The number of operations is directly proportional to the length of the input list.

**Space Complexity: $$O(1)$$**

$$O(1)$$ is indicating constant space usage. The algorithm doesn't use any extra data structures that grow with the input size. The space used is independent of the input size and is mainly occupied by a few variables (`left`, `i`) used for bookkeeping during the iteration.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/sort-array-by-parity/solutions/6280114/)_

```java
import java.util.*;

public class Solution0905_SortArrayByParity_Approach1 {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                int temp = nums[left];
                nums[left] = nums[i];
                nums[i] = temp;
                left++;
            }
        }

        return nums;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0905_SortArrayByParity_Approach2.java`](./Solution0905_SortArrayByParity_Approach2.java)

```java
import java.util.*;

public class Solution0905_SortArrayByParity_Approach2 {
    public int[] sortArrayByParity(int[] nums) {
        int[] arr = new int[nums.length];
        int i = 0;
        int j = nums.length-1;
        for(int n : nums){
            if(n%2 == 0){
                arr[i] = n;
                i++;
            }
            else{
                arr[j] = n;
                j--;
            }

        }
        return arr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0905_SortArrayByParity_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0905_sort_array_by_parity/java/Solution0905_SortArrayByParity_Approach1Test.java)
- [`Solution0905_SortArrayByParity_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0905_sort_array_by_parity/java/Solution0905_SortArrayByParity_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
