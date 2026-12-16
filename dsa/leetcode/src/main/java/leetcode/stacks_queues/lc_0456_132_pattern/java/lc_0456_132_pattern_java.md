<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #456 — 132 Pattern

### *Stacks & Queues · Array, Binary Search, Stack, Monotonic Stack, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#456** | 🟡 Medium | Array, Binary Search, Stack, Monotonic Stack, Ordered Set | [`Solution0456_Problem132Pattern_Approach1.java`](./Solution0456_Problem132Pattern_Approach1.java) · [`Solution0456_Problem132Pattern_Approach2.java`](./Solution0456_Problem132Pattern_Approach2.java) · [`Solution0456_Problem132Pattern_Approach3.java`](./Solution0456_Problem132Pattern_Approach3.java) | [Open Problem](https://leetcode.com/problems/132-pattern/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of `n` integers `nums`, a **132 pattern** is a subsequence of three integers `nums[i]`, `nums[j]` and `nums[k]` such that `i < j < k` and `nums[i] < nums[k] < nums[j]`.

Return `true` _if there is a**132 pattern** in _`nums` _, otherwise, return_`false` _._

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** false
    **Explanation:** There is no 132 pattern in the sequence.
    

**Example 2:**
    
    
    **Input:** nums = [3,1,4,2]
    **Output:** true
    **Explanation:** There is a 132 pattern in the sequence: [1, 4, 2].
    

**Example 3:**
    
    
    **Input:** nums = [-1,3,2,0]
    **Output:** true
    **Explanation:** There are three 132 patterns in the sequence: [-1, 3, 2], [-1, 3, 0] and [-1, 2, 0].
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 2 * 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0456_Problem132Pattern_Approach1.java`](./Solution0456_Problem132Pattern_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Comprehensive Guide to Solving "132 Pattern": Detecting the Sneaky Subsequence**

**Introduction & Problem Statement**

Hello, fellow code enthusiasts! Today, we\'re diving deep into the realm of number patterns. Specifically, we\'re tackling the "132 Pattern" problem. The task is to determine if there exists a subsequence of three integers in a given array such that the numbers follow the pattern: `nums[i] < nums[k] < nums[j]` with `i < j < k`. Sounds intriguing, right? Let\'s unwrap the intricacies of this problem and decode the solutions.

**Key Concepts and Constraints**

**Why is This Problem Unique?**

1. **Subsequence Challenge**:
   Unlike other problems where you might need to find contiguous subsequences, here you\'re looking for any subsequence that matches the pattern.

2. **Dual Approach**:
   We have two intriguing methods to solve this challenge, both with their unique mechanisms.

3. **Constraints**:
   - The length of the array, `n`, is between $$1$$ and $$2 \\times 10^5$$.
   - Array elements are integers between $$-10^9$$ and $$10^9$$.

**Strategies to Tackle the Problem**

1. **Stack-Based Approach**:
   Using a stack, we can traverse the array in reverse and efficiently check for the pattern.

2. **Minimum from the Left (MinLeft) Approach**:
   By keeping track of the minimum value from the left for each element, we can employ another efficient method to detect the pattern.

3. **Binary Search Approach**:
   While not the most optimal, this approach offers a unique perspective on the problem. Leveraging binary search, we maintain a sorted list of numbers encountered so far. This method systematically detects the 132 pattern and showcases the versatility of binary search in algorithmic challenges beyond traditional searching.

---

**Live Coding + Explenation of Stack-Based Approach**

**Stack-Based Approach Explained**

**The Mechanics of the Stack Approach**

1. **Initialize Stack and Third Variable**:
   Begin by initializing an empty stack and a variable `third` with a value of negative infinity. The `third` variable will store the value of our `nums[k]` when we find it.

2. **Reverse Iteration**:
   Traverse the array in reverse. For each number:

   - If it\'s smaller than `third`, you\'ve found the pattern and can return `True`.
   - While the stack is not empty and the top of the stack is smaller than the current number, pop the stack and assign the popped value to `third`.
   - Push the current number onto the stack.

3. **End of Iteration**:
   If the iteration completes without finding the pattern, return `False`.

**Time and Space Complexity**

- **Time Complexity**: $$O(n)$$, as we make a single pass through the array.
- **Space Complexity**: $$O(n)$$, due to the use of the stack.

**Code Stack**

---

**Minimum from the Left (MinLeft) Approach Explained**

**The Intricacies of the MinLeft Approach**

1. **Compute MinLeft Array**:
   Construct an array, `minFromLeft`, such that for every element in the original array, `minFromLeft[i]` represents the minimum value from index `0` to `i-1`.

2. **Initialize a Stack**:
   This stack will assist in checking for the existence of the `132` pattern.

3. **Reverse Iteration**:
   Traverse the array in reverse. For each number:

   - If the current number is greater than its corresponding value in `minFromLeft`, it means we have a potential `nums[i]` and `nums[j]` pair. Now, we aim to find a `nums[k]` such that `minFromLeft[j] < nums[k] < nums[j]`.
   - While the stack is not empty and the top of the stack is less than or equal to `minFromLeft[j]`, pop the stack.
   - If there\'s still a number in the stack and it\'s less than the current number, we\'ve found our pattern and can return `True`.
   - Push the current number onto the stack.

4. **End of Iteration**:
   If the iteration completes without finding the pattern, return `False`.

**Time and Space Complexity**

- **Time Complexity**: $$O(n)$$, as we make a single pass through the array.
- **Space Complexity**: $$O(n)$$, due to the use of the `minFromLeft` array and the stack.

**Code MinLeft**

---

**Binary Search Approach Explained**

**The Mechanism of the Binary Search Approach**

1. **Pre-compute Running Minimum**:
   Create an array, `min_i`, where each entry `min_i[j]` denotes the minimum value in the array `nums` from index `0` to `j`. This helps us quickly identify the smallest value before our current index  `j` in constant time.

2. **Maintain a Sorted `afters` List**:
   As we traverse the array in reverse, this list keeps track of the numbers we\'ve seen so far in a sorted manner. This allows us to efficiently search for potential $$ \\text{nums}[k] $$ values for each $$ \\text{nums}[j] $$ using binary search.

3. **Reverse Iteration**:
   Traverse the array from the end to the start:

   - If the current number $$ \\text{nums}[j] $$ is greater than the running minimum up to  `j` , it indicates a potential increasing pattern.
   - We perform a binary search in the `afters` list to identify a potential $$ \\text{nums}[k] $$ that\'s less than $$ \\text{nums}[j] $$ but greater than the running minimum. If such a value exists, we\'ve found our 132 pattern.
   - Insert the current number $$ \\text{nums}[j] $$ into the `afters` list, ensuring it remains sorted.

4. **Completion of Iteration**:
   If we traverse the entire array without detecting the 132 pattern, we return `False`.

**Time and Space Complexity**

- **Time Complexity**: $$O(n \\log n)$$. While we do traverse the array in $$O(n)$$ time, the insertion into a sorted list takes $$O(\\log n)$$ time due to the binary search. Thus, the overall time complexity is $$O(n \\log n)$$.
- **Space Complexity**: $$O(n)$$. We use additional space for the `min_i` array and the `afters` list. Both of these are of length $$ n $$ in the worst case.

**Code Binary Search**

**Code Highlights and Best Practices**

- **Stack-Based Approach**:
  This method is straightforward yet powerful. By cleverly using a stack, the solution efficiently checks for the 132 pattern in reverse, making it a favorite for many due to its simplicity and effectiveness.

- **MinLeft Approach**:
  This technique offers a different lens to view the problem. By keeping track of the minimum value from the left for each element, it effectively checks for the pattern\'s existence. The approach underscores the usefulness of pre-computation and data preparation in problem-solving.

- **Binary Search Approach**:
  This is a more intricate method that leverages the power of binary search. By maintaining a sorted list of numbers encountered so far and using binary search to find potential matches, it offers a unique and systematic way to detect the 132 pattern. While it might be a tad more involved than the other two methods, it demonstrates the versatility of binary search in problems beyond mere searching.

**Performance**

| Language     | Time (ms) | Memory (MB) | Method          |
|--------------|-----------|-------------|-----------------|
| Rust         | 7         | 4.8         | Stack           |
| Java         | 24        | 63.3        | Stack           |
| JavaScript   | 54        | 54          | Stack           |
| Go           | 60        | 11.1        | Stack           |
| C++          | 72        | 49          | Stack           |
| PHP          | 143       | 36.4        | Stack           |
| C#           | 150       | 57.5        | Stack           |
| Python3      | 359       | 36.6        | Stack           |
| Python3      | 401       | 36.2        | Left Min        |
| Python3      | 3406      | 36.2        | Binary Search   |

By understanding and mastering these three techniques, coders can not only tackle this particular problem efficiently but also gain insights that can be applied to a plethora of other algorithmic challenges. Being equipped with multiple approaches for a single problem is always advantageous, especially in situations like coding interviews or competitions where thinking on one\'s feet is paramount.

_Explanation source: [original post](https://leetcode.com/problems/132-pattern/solutions/4107421/)_

```java
import java.util.*;

public class Solution0456_Problem132Pattern_Approach1 {
    public boolean find132pattern(int[] nums) {
        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[k] > nums[i] && nums[j] > nums[k]) return true;
                }
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0456_Problem132Pattern_Approach2.java`](./Solution0456_Problem132Pattern_Approach2.java)

```java
import java.util.*;

public class Solution0456_Problem132Pattern_Approach2 {
    public boolean find132pattern(int[] nums) {
        int min_i = Integer.MAX_VALUE;
        for (int j = 0; j < nums.length - 1; j++) {
            min_i = Math.min(min_i, nums[j]);
            for (int k = j + 1; k < nums.length; k++) {
                if (nums[k] < nums[j] && min_i < nums[k]) return true;
            }
        }
        return false;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0456_Problem132Pattern_Approach3.java`](./Solution0456_Problem132Pattern_Approach3.java)

```java
import java.util.*;

public class Solution0456_Problem132Pattern_Approach3 {
    public boolean find132pattern(int[] nums) {
        List<int[]> intervals = new ArrayList<>();
        int i = 1, s = 0;
        while (i < nums.length) {
            if (nums[i] < nums[i - 1]) {
                if (s < i - 1) intervals.add(
                    new int[] { nums[s], nums[i - 1] }
                );
                s = i;
            }
            for (int[] a : intervals) if (
                nums[i] > a[0] && nums[i] < a[1]
            ) return true;
            i++;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0456_Problem132Pattern_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0456_132_pattern/java/Solution0456_Problem132Pattern_Approach1Test.java)
- [`Solution0456_Problem132Pattern_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0456_132_pattern/java/Solution0456_Problem132Pattern_Approach2Test.java)
- [`Solution0456_Problem132Pattern_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0456_132_pattern/java/Solution0456_Problem132Pattern_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
