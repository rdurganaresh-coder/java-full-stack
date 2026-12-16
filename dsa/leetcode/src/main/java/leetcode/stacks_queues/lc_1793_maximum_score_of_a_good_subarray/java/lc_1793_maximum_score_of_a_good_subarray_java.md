<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1793 — Maximum Score of a Good Subarray

### *Stacks & Queues · Array, Two Pointers, Binary Search, Stack, Monotonic Stack, Cartesian Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1793** | 🔴 Hard | Array, Two Pointers, Binary Search, Stack, Monotonic Stack, Cartesian Tree | [`Solution1793_MaximumScoreOfAGoodSubarray_Approach1.java`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach1.java) · [`Solution1793_MaximumScoreOfAGoodSubarray_Approach2.java`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach2.java) · [`Solution1793_MaximumScoreOfAGoodSubarray_Approach3.java`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-score-of-a-good-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` **(0-indexed)** and an integer `k`.

The **score** of a subarray `(i, j)` is defined as `min(nums[i], nums[i+1], ..., nums[j]) * (j - i + 1)`. A **good** subarray is a subarray where `i <= k <= j`.

Return _the maximum possible**score** of a **good** subarray._

**Example 1:**
    
    
    **Input:** nums = [1,4,3,7,4,5], k = 3
    **Output:** 15
    **Explanation:** The optimal subarray is (1, 5) with a score of min(4,3,7,4,5) * (5-1+1) = 3 * 5 = 15. 
    

**Example 2:**
    
    
    **Input:** nums = [5,5,4,5,4,1,1,1], k = 0
    **Output:** 20
    **Explanation:** The optimal subarray is (0, 4) with a score of min(5,5,4,5,4) * (4-0+1) = 4 * 5 = 20.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 2 * 10^4`
  * `0 <= k < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1793_MaximumScoreOfAGoodSubarray_Approach1.java`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The core of the problem revolves around identifying a subarray where the outcome of multiplying its length by its minimum element is the largest. A vital insight here is recognizing that the subarray yielding the utmost score will invariably encompass the element at index `k`. This observation drives the solution\'s strategy: initiate from the element at index `k` and consistently widen our window in both left and right directions. Throughout this expansion, we meticulously maintain the minimum element within this evolving window. This enables us to determine the score for every possible window and subsequently amplify it to the maximum.

**Live Coding with Comments**

**Approach**

1. **Initialization**:
   - We kick off by positioning the `left` and `right` pointers at index `k`.
   - The variable `min_val` is promptly initialized with the element present at index `k`.
   - Simultaneously, `max_score` is set to the value of `min_val`. This essentially represents the score of the subarray `[k, k]`, a window with only one element, the `k`-th element.

2. **Expansion**:
   - During every loop iteration, we\'re faced with a decision: Should we shift the `left` pointer to the left, or should we move the `right` pointer to the right?
   - This decision hinges on two factors:
     1. Ensuring we haven\'t reached the boundaries of the array.
     2. Comparing the values adjacent to the current `left` and `right` pointers to decide the more promising direction for expansion.

3. **Score Calculation**:
   - Post each expansion step, we refresh the value of `min_val`. This ensures it always mirrors the smallest element within our current window.
   - Subsequent to this update, we compute the score affiliated with the current window. This is straightforward and is the product of `min_val` and the current window\'s length. If this newly calculated score surpasses our existing `max_score`, we update `max_score`.

4. **Termination**:
   - The expansion loop is designed to persevere until it\'s impossible to further extend the window. This state is reached when the `left` pointer touches the start of the array or the `right` pointer hits the array\'s end.

**Complexity**

- **Time complexity**: $$ O(n) $$ - Each element of the array is visited at most twice: once when expanding to the left and once when expanding to the right.
- **Space complexity**: $$ O(1) $$ - We only use a constant amount of extra space, irrespective of the input size.

**Performance**

| Language   | Execution Time (ms) | Memory Usage (MB) |
|------------|---------------------|-------------------|
| Java       | 8                   | 59                |
| Rust       | 16                  | 3                 |
| JavaScript | 75                  | 53.7              |
| C++        | 127                 | 90.1              |
| Go         | 140                 | 8.6               |
| C#         | 238                 | 55.3              |
| PHP        | 360                 | 30.1              |
| Python3    | 1011                | 26.6              |

**Why It Works**

This strategy thrives due to the inherent constraint that the optimal subarray must include the element at index `k`. By commencing our search from this element and methodically expanding outwards, we ensure every possible subarray containing the element at `k` is evaluated. By perpetually updating `min_val` and recalculating the score after each expansion, we guarantee that the maximum score is captured by the time the algorithm concludes.

**What We Learned**

- The importance of identifying and leveraging the constraints of a problem. In this case, knowing that the subarray must contain the element at index $$ k $$ is crucial for devising the optimal strategy.
- The two-pointer approach is a versatile technique, especially for problems involving arrays and strings. By moving the pointers based on certain conditions, we can explore the solution space efficiently.

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-of-a-good-subarray/solutions/4194071/)_

```java
import java.util.*;

public class Solution1793_MaximumScoreOfAGoodSubarray_Approach1 {
    public int maximumScore(int[] nums, int k) {
        int ans = solve(nums, k);
        for (int i = 0; i < nums.length / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[nums.length - i - 1];
            nums[nums.length - i - 1] = temp;
        }
        
        return Math.max(ans, solve(nums, nums.length - k - 1));
    }
    
    public int solve(int[] nums, int k) {
        int n = nums.length;
        int left[] = new int[k];
        int currMin = Integer.MAX_VALUE;
        for (int i = k - 1; i >= 0; i--) {
            currMin = Math.min(currMin, nums[i]);
            left[i] = currMin;
        }
        
        List<Integer> right = new ArrayList();
        currMin = Integer.MAX_VALUE;
        for (int i = k; i < n; i++) {
            currMin = Math.min(currMin, nums[i]);
            right.add(currMin);
        }
        
        int ans = 0;
        for (int j = 0; j < right.size(); j++) {
            currMin = right.get(j);
            int i = binarySearch(left, currMin);
            int size = (k + j) - i + 1;
            ans = Math.max(ans, currMin * size);
        }

        return ans;
    }
    
    public int binarySearch(int[] nums, int num) {
        int left = 0;
        int right = nums.length;
        
        while (left < right) {
            int mid = (left + right) / 2;
            if (nums[mid] < num) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        
        return left;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1793_MaximumScoreOfAGoodSubarray_Approach2.java`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach2.java)

```java
import java.util.*;

public class Solution1793_MaximumScoreOfAGoodSubarray_Approach2 {
    public int maximumScore(int[] nums, int k) {
        int n = nums.length;
        int left[] = new int[n];
        Arrays.fill(left, -1);
        Stack<Integer> stack = new Stack<>();
        
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                left[stack.pop()] = i;
            }
            
            stack.push(i);
        }
        
        int right[] = new int[n];
        Arrays.fill(right, n);
        stack = new Stack<>();
        
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                right[stack.pop()] = i;
            }
            
            stack.push(i);
        }
        
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (left[i] < k && right[i] > k) {
                ans = Math.max(ans, nums[i] * (right[i] - left[i] - 1));
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1793_MaximumScoreOfAGoodSubarray_Approach3.java`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach3.java)

```java
import java.util.*;

public class Solution1793_MaximumScoreOfAGoodSubarray_Approach3 {
    public int maximumScore(int[] nums, int k) {
        int n = nums.length;
        int left = k;
        int right = k;
        int ans = nums[k];
        int currMin = nums[k];
        
        while (left > 0 || right < n - 1) {
            if ((left > 0 ? nums[left - 1]: 0) < (right < n - 1 ? nums[right + 1] : 0)) {
                right++;
                currMin = Math.min(currMin, nums[right]);
            } else {
                left--;
                currMin = Math.min(currMin, nums[left]);
            }
            
            ans = Math.max(ans, currMin * (right - left + 1));
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1793_MaximumScoreOfAGoodSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1793_maximum_score_of_a_good_subarray/java/Solution1793_MaximumScoreOfAGoodSubarray_Approach1Test.java)
- [`Solution1793_MaximumScoreOfAGoodSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1793_maximum_score_of_a_good_subarray/java/Solution1793_MaximumScoreOfAGoodSubarray_Approach2Test.java)
- [`Solution1793_MaximumScoreOfAGoodSubarray_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1793_maximum_score_of_a_good_subarray/java/Solution1793_MaximumScoreOfAGoodSubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
