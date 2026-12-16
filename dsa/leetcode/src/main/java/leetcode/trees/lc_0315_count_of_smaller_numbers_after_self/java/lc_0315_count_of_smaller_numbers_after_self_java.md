<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #315 — Count of Smaller Numbers After Self

### *Trees & Tries · Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set, Treap*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#315** | 🔴 Hard | Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set, Treap | [`Solution0315_CountOfSmallerNumbersAfterSelf.java`](./Solution0315_CountOfSmallerNumbersAfterSelf.java) | [Open Problem](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _an integer array_`counts` _where_`counts[i]`_is the number of smaller elements to the right of_`nums[i]`.

**Example 1:**
    
    
    **Input:** nums = [5,2,6,1]
    **Output:** [2,1,1,0]
    **Explanation:**
    To the right of 5 there are **2** smaller elements (2 and 1).
    To the right of 2 there is only **1** smaller element (1).
    To the right of 6 there is **1** smaller element (1).
    To the right of 1 there is **0** smaller element.
    

**Example 2:**
    
    
    **Input:** nums = [-1]
    **Output:** [0]
    

**Example 3:**
    
    
    **Input:** nums = [-1,-1]
    **Output:** [0,0]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 🎯🔥Clean & short solution using binary search✅ || Easyyy Solution — [`Solution0315_CountOfSmallerNumbersAfterSelf.java`](./Solution0315_CountOfSmallerNumbersAfterSelf.java)

#### 📝 Explanation

**If this helped you, don’t forget to upvote ✅**

---
**Approach 🚀**

<!-- Describe your approach to solving the problem. -->
 -  Process from right to left ⬅️: We start from the end of the array and move leftwards. This allows us to maintain a sorted list of numbers we've already processed (which are to the right of the current number in the original array).

- Binary search insertion ✂️: For each number, we use binary search to find the correct position where it would be inserted in the sorted list. The index where it would be inserted gives us the count of numbers smaller than it in the processed portion (which corresponds to numbers to its right in the original array).

- Build result in reverse 🔄: Since we're processing from right to left, we add each count to a list and then reverse it at the end to match the original array's order.

**Complexity ⏱️**

- Time Complexity: O(n log n) ⏳ - For each of the n elements, we perform a binary search (O(log n)) and an insertion (O(n) in worst case for ArrayList). However, with careful implementation, the average case can be O(n log n).

- Space Complexity: O(n) 💾 - We maintain a sorted list and a result list, both of size n.

This approach efficiently solves the problem by leveraging the properties of binary search and maintaining a dynamically sorted list of processed elements. 🎯

**💻 Solution Code**

**🌟 Key Takeaways**

- Right-to-left processing simplifies tracking smaller elements

- Binary search makes insertion position finding efficient

- Reversing the result gives us the correct order

**🔥 Super clean and multi-language solution!**

 - really helpful for beginners and experienced devs alike 👏

**If this helped you, don’t forget to upvote ✅**

Let’s keep the discussion going — feel free to share optimizations or other language versions below! 💬

**Happy coding! 😄🚀**

_Explanation source: [original post](https://leetcode.com/problems/count-of-smaller-numbers-after-self/solutions/6829778/)_

```java
import java.util.*;

public class Solution0315_CountOfSmallerNumbersAfterSelf {
    public List<Integer> countSmaller(int[] nums) {
        List<Integer> li = new ArrayList<>();
        List<Integer> sorted = new ArrayList<>();

        for(int i=nums.length-1;i>=0;i--){
            int ind = insert(sorted,nums[i]);
            li.add(ind);
            sorted.add(ind, nums[i]);
        }

        Collections.reverse(li);
        return li;
    }
    private int insert(List<Integer> arr, int num){
        int l =0;
        int r = arr.size()-1;

        while(l<=r){
            int mid = l+(r-l)/2;
            if(arr.get(mid)< num){
                l = mid+1;
            }else r = mid-1;
        }

        return l;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0315_CountOfSmallerNumbersAfterSelfTest.java`](../../../../../../test/java/leetcode/trees/lc_0315_count_of_smaller_numbers_after_self/java/Solution0315_CountOfSmallerNumbersAfterSelfTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
