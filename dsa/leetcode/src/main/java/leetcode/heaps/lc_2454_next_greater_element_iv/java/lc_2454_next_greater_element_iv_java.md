<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2454 — Next Greater Element IV

### *Heaps & Priority Queues · Array, Binary Search, Stack, Sorting, Heap (Priority Queue), Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2454** | 🔴 Hard | Array, Binary Search, Stack, Sorting, Heap (Priority Queue), Monotonic Stack | [`Solution2454_NextGreaterElementIv_Approach1.java`](./Solution2454_NextGreaterElementIv_Approach1.java) · [`Solution2454_NextGreaterElementIv_Approach2.java`](./Solution2454_NextGreaterElementIv_Approach2.java) · [`Solution2454_NextGreaterElementIv_Approach3.java`](./Solution2454_NextGreaterElementIv_Approach3.java) | [Open Problem](https://leetcode.com/problems/next-greater-element-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of non-negative integers `nums`. For each integer in `nums`, you must find its respective **second greater** integer.

The **second greater** integer of `nums[i]` is `nums[j]` such that:

  * `j > i`
  * `nums[j] > nums[i]`
  * There exists **exactly one** index `k` such that `nums[k] > nums[i]` and `i < k < j`.



If there is no such `nums[j]`, the second greater integer is considered to be `-1`.

  * For example, in the array `[1, 2, 4, 3]`, the second greater integer of `1` is `4`, `2` is `3`, and that of `3` and `4` is `-1`.



Return _an integer array_`answer` _, where_`answer[i]`_is the second greater integer of_`nums[i]`_._

**Example 1:**
    
    
    **Input:** nums = [2,4,0,9,6]
    **Output:** [9,6,6,-1,-1]
    **Explanation:**
    0th index: 4 is the first integer greater than 2, and 9 is the second integer greater than 2, to the right of 2.
    1st index: 9 is the first, and 6 is the second integer greater than 4, to the right of 4.
    2nd index: 9 is the first, and 6 is the second integer greater than 0, to the right of 0.
    3rd index: There is no integer greater than 9 to its right, so the second greater integer is considered to be -1.
    4th index: There is no integer greater than 6 to its right, so the second greater integer is considered to be -1.
    Thus, we return [9,6,6,-1,-1].
    

**Example 2:**
    
    
    **Input:** nums = [3,3]
    **Output:** [-1,-1]
    **Explanation:**
    We return [-1,-1] since neither integer has any integer greater than it.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Its is similar to find a first greater element ...... — [`Solution2454_NextGreaterElementIv_Approach1.java`](./Solution2454_NextGreaterElementIv_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iv/solutions/8329394/)_

```java
import java.util.*;

public class Solution2454_NextGreaterElementIv_Approach1 {
    public int[] secondGreaterElement(int[] nums) {
        int n=nums.length;
        int[] ans=new int[nums.length];
        Arrays.fill(ans,-1);
        Stack<Integer> s1=new Stack<>();
        Stack<Integer> s2=new Stack<>();
        for(int i=0;i<n;i++){
            while(!s2.isEmpty() && nums[s2.peek()]<nums[i]){
                ans[s2.pop()]=nums[i];
            }
            Stack<Integer> temp =new Stack<>();
            while(!s1.isEmpty() && nums[s1.peek()]<nums[i]){
                temp.push(s1.pop());
            }
            while(!temp.isEmpty()){
                s2.push(temp.pop());
            }
            s1.push(i);
        }
        return ans;
    }
}
```

### 💡 Approach 2: 2 * Monotonic Decreasing (not strictly) Stack + tempStack — [`Solution2454_NextGreaterElementIv_Approach2.java`](./Solution2454_NextGreaterElementIv_Approach2.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iv/solutions/7561781/)_

```java
import java.util.*;

public class Solution2454_NextGreaterElementIv_Approach2 {
    public int[] secondGreaterElement(int[] nums) {
        // corner case
        if (nums == null || nums.length == 0) return new int[]{};

        Deque<Integer> mdStack1 = new ArrayDeque<>(); // non-increasing
        Deque<Integer> mdStack2 = new ArrayDeque<>(); // non-increasing

        int[] result = new int[nums.length];
        Arrays.fill(result, -1); // pre-processing

        for (int i = 0; i < nums.length; i++) {
            // Case 1: nums[i] is "second larger"
            // build result by checking mdStack2
            while (
                !mdStack2.isEmpty() && 
                nums[mdStack2.peekLast()] < nums[i]
            ) result[mdStack2.pollLast()] = nums[i];

            // Case 2: nums[i] is first larger
            // check mdStack1, move elements to mdStack2 if needed
            Deque<Integer> tempStack = new ArrayDeque<>();
            while (
                !mdStack1.isEmpty() && 
                nums[mdStack1.peekLast()] < nums[i]
            ) {
                tempStack.offerFirst(mdStack1.pollLast());
            }
            /* All elements in mdStack2 < nums[i] has been removed in Case 1. 
                At this point mdStack2 only contains elements >= nums[i]. 
                We can safely add elements polled from mdStack1 to mdStack2. */
            while (!tempStack.isEmpty())
                mdStack2.offerLast(tempStack.pollFirst());
            
            // offer nums[i] to mdStack1
            mdStack1.offerLast(i);
        }

        return result;
    }
}
```

### 💡 Approach 3: using 3 stack || java easy to understand code || beginner friendly — [`Solution2454_NextGreaterElementIv_Approach3.java`](./Solution2454_NextGreaterElementIv_Approach3.java)

#### 📝 Explanation

**Note : Biggest doubt which i had that this question could be solved by 2 stack also here when we directly push from st1 to st2 it reverses the order of stack but when we use temp array it pushes element in st2 with correct order but i did dry and run on many example with two stack even i asked gpt for such example but all the example was running successfully so i have attached the ss of array example which gives wrong ans when we push directly from st1 to st2  so its very much neccessary to push elements in st2 in correct order rather than putting it in reverse order directly**

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-iv/solutions/7269985/)_

```java
import java.util.*;
public class Solution2454_NextGreaterElementIv_Approach3 {
    public int[] secondGreaterElement(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        Stack<Integer> st1 = new Stack<>();// waiting for 1st greater
        Stack<Integer> st2 = new Stack<>();// waiting for 2nd greater

        for(int i = 0 ; i < nums.length ; i++){
        
        // Handle second greater
            while(!st2.isEmpty() && nums[st2.peek()] < nums[i]){
                ans[st2.pop()] = nums[i];
            }

  // Move from st1 → st2 (those who found first greater)
            Stack<Integer> temp = new Stack<>();
            while(!st1.isEmpty() && nums[st1.peek()] < nums[i]){
                temp.push(st1.pop());
            }

            while(!temp.isEmpty()){
                st2.push(temp.pop());
            }

// Current element waiting for 1st greater
            st1.push(i);
        }

        return ans;
    }
}












// import java.util.*;
// class Solution {
//     public int[] secondGreaterElement(int[] nums) {
//         int n = nums.length;
//         int[] ans = new int[n];
//         Arrays.fill(ans, -1);

//         Stack<Integer> st1 = new Stack<>();// waiting for 1st greater
//         Stack<Integer> st2 = new Stack<>();// waiting for 2nd greater

//         for(int i = 0 ; i < nums.length ; i++){
        
//         // Handle second greater
//             while(!st2.isEmpty() && nums[st2.peek()] < nums[i]){
//                 ans[st2.pop()] = nums[i];
//             }

//   // Move from st1 → st2 (those who found first greater)
//             Stack<Integer> temp = new Stack<>();
//             while(!st1.isEmpty() && nums[st1.peek()] < nums[i]){
//                 st2.push(st1.pop());
//             }

//             // while(!temp.isEmpty()){
//             //     st2.push(temp.pop());
//             // }

// // Current element waiting for 1st greater
//             st1.push(i);
//         }

//         return ans;
//     }
// }
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2454_NextGreaterElementIv_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2454_next_greater_element_iv/java/Solution2454_NextGreaterElementIv_Approach1Test.java)
- [`Solution2454_NextGreaterElementIv_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2454_next_greater_element_iv/java/Solution2454_NextGreaterElementIv_Approach2Test.java)
- [`Solution2454_NextGreaterElementIv_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2454_next_greater_element_iv/java/Solution2454_NextGreaterElementIv_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
