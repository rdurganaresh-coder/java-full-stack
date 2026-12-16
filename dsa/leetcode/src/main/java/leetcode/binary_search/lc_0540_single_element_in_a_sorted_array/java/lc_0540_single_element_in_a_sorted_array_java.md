<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #540 — Single Element in a Sorted Array

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#540** | 🟡 Medium | Array, Binary Search | [`Solution0540_SingleElementInASortedArray_Approach1.java`](./Solution0540_SingleElementInASortedArray_Approach1.java) · [`Solution0540_SingleElementInASortedArray_Approach2.java`](./Solution0540_SingleElementInASortedArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/single-element-in-a-sorted-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a sorted array consisting of only integers where every element appears exactly twice, except for one element which appears exactly once.

Return _the single element that appears only once_.

Your solution must run in `O(log n)` time and `O(1)` space.

**Example 1:**
    
    
    **Input:** nums = [1,1,2,3,3,4,4,8,8]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** nums = [3,3,7,7,10,11,11]
    **Output:** 10
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】3 solutions - brute force, bit manipulation and binary search — [`Solution0540_SingleElementInASortedArray_Approach1.java`](./Solution0540_SingleElementInASortedArray_Approach1.java)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**Problem Statement**

In a sorted array where every element appears exactly twice except for one element which appears exactly once, find the single element.

**Example:**

Let's solve this problem using three different approaches, exploring the detailed thought process behind each solution. Solution1 and Solution 2 don't meet leetcode constraints but it's good idea to have multiple solutions for real interviews.

---

**Solution 1: Brute Force (Linear Search)**

**"What's the most straightforward way to solve this?"**

Let's start by understanding the problem. We need to find an element that appears exactly once, while all others appear exactly twice.

The most naive approach would be:

1. **Count occurrences of each element**
   - Go through the array sequentially
   - For each element, count how many times it appears
   - Return the element that appears exactly once

2. **Implementation approach**

**But wait... this is inefficient (O(n²))**

Let's think of a more efficient brute force approach:

3. **Improved approach: Focus on pair patterns**

   Since the array is sorted and every element appears twice, we can observe:

   **Key insight**: Normal pairs should appear at `(even index, odd index)` positions!

   This means if we check pairs starting from indices 0, 2, 4, 6, ...:
   - `nums[0] == nums[1]` → normal pair
   - `nums[2] == nums[3]` → normal pair
   - `nums[4] == nums[5]` → **different!** So `nums[4]` is our answer

4. **Final brute force approach**
   - Start from even indices (0, 2, 4, ...)
   - At each position, check if `nums[i] == nums[i+1]`
   - If they're different, `nums[i]` is the single element
   - If all pairs are normal, the last element is the answer

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

---

**Solution 2: Bit Manipulation (XOR)**

**"Can we use mathematical properties?"**

We have a brute force solution, but is there a more elegant mathematical approach?

1. **Recall XOR properties**

   A common technique in computer science:
   - `a XOR a = 0` (XOR of identical values is 0)
   - `a XOR 0 = a` (XOR with 0 returns the original value)
   - XOR follows commutative and associative properties

2. **Apply to our problem**

   What happens if we XOR all elements?

   **Brilliant!** All elements that appear twice cancel out, leaving only the single element!

3. **Why does this work?**
   - Same values XORed twice result in 0
   - 0 XORed with any value returns that value
   - XOR order doesn't affect the result (commutative property)

4. **Implementation consideration**

---

Actually, we can solve single number question with the same idea.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

---

**Solution 3: Binary Search**

**"Sorted array = Binary Search opportunity?"**

We have O(n) solutions, but can we leverage the sorted array property even more?

Remember from the brute force explanation that "normal pairs appear at `(even index, odd index)` positions".

1. **Pattern observation**

   There seems to be a pattern around the single element (10) position...

2. **Analyze pair index relationships**

   **Before** the single element:

   First element of pairs are at even indices (0, 2)

   **After** the single element:

   First element of pairs are at odd indices (5)

3. **Crucial insight**

   The single element's position changes the **parity (even/odd) of pair starting indices!**

   - Before single element: pairs start at (even, odd)
   - After single element: pairs start at (odd, even)

4. **Apply Binary Search**

   We can use this property to eliminate half the search space:

5. **Why make mid even?**

   To maintain consistent logic:
   - We always want to check at the "start of a pair"
   - If mid is odd, we do `mid -= 1` to make it even
   - This simplifies our decision logic

---

**Complexity**

- Time complexity: $$O(log n)$$

- Space complexity: $$O(1)$$

---

**Summary**

| Solution | Time Complexity | Space Complexity | Key Insight |
|----------|-----------------|------------------|-------------|
| Brute Force | O(n) | O(1) | "Pair pattern checking" |
| XOR | O(n) | O(1) | "Mathematical property utilization" |
| Binary Search | O(log n) | O(1) | "Pattern disruption detection" |

**Thought Process Lessons**

1. **Start with certainty** - Brute force helps understand the problem
2. **Explore mathematical properties** - Apply known techniques like XOR
3. **Leverage data characteristics** - Maximize the use of sorted array properties

Each solution has its own elegance, but the Binary Search approach particularly demonstrates the beautiful leap from "pattern recognition" to "efficient algorithm design".

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/single-element-in-a-sorted-array/solutions/7065433/)_

```java
import java.util.*;

public class Solution0540_SingleElementInASortedArray_Approach1 {
    public int singleNonDuplicate(int[] nums) {
        for (int i = 0; i < nums.length - 1; i += 2) {
            if (nums[i] != nums[i + 1]) {
                return nums[i];
            }
        }
        return nums[nums.length - 1];        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0540_SingleElementInASortedArray_Approach2.java`](./Solution0540_SingleElementInASortedArray_Approach2.java)

```java
import java.util.*;

/*
----------------------------------
  Time Complexity: O(log(n))
  Space Complexity: O(1)
---------------------------------*/  

public class Solution0540_SingleElementInASortedArray_Approach2 {
    public int singleNonDuplicate(int[] nums) {
        int l = 0;
        int r = nums.length-1;

        while(l <= r){
            int m = l + (r-l)/2 ;  
            if((m - 1 < 0 || nums[m-1] != nums[m]) && (m + 1 == nums.length || nums[m] != nums[m+1]))
                return nums[m];

            int leftSize = 0;
            leftSize = (nums[m-1] == nums[m])? m-1 : m;
            if(leftSize % 2 == 1)
                r = m - 1;
            else
                l = m + 1;    
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0540_SingleElementInASortedArray_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0540_single_element_in_a_sorted_array/java/Solution0540_SingleElementInASortedArray_Approach1Test.java)
- [`Solution0540_SingleElementInASortedArray_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0540_single_element_in_a_sorted_array/java/Solution0540_SingleElementInASortedArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
