<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #16 — 3Sum Closest

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#16** | 🟡 Medium | Array, Two Pointers, Sorting | [`Solution0016_Problem3sumClosest_Approach1.java`](./Solution0016_Problem3sumClosest_Approach1.java) · [`Solution0016_Problem3sumClosest_Approach2.java`](./Solution0016_Problem3sumClosest_Approach2.java) | [Open Problem](https://leetcode.com/problems/3sum-closest/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and an integer `target`.

Find three integers at **distinct indices** in `nums` such that the sum is **closest** to `target`.

Return the sum of the three integers.

You may assume that each input would have **exactly** one solution.

**Example 1:**
    
    
    **Input:** nums = [-1,2,1,-4], target = 1
    **Output:** 2
    **Explanation:** The sum that is closest to the target is 2. (-1 + 2 + 1 = 2).
    

**Example 2:**
    
    
    **Input:** nums = [0,0,0], target = 1
    **Output:** 0
    **Explanation:** The sum that is closest to the target is 0. (0 + 0 + 0 = 0).
    

**Constraints:**

  * `3 <= nums.length <= 500`
  * `-1000 <= nums[i] <= 1000`
  * `-10^4 <= target <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 2 WAYS || TO THE POINT EXPLANATION || JAVA C++ PYTHON — [`Solution0016_Problem3sumClosest_Approach1.java`](./Solution0016_Problem3sumClosest_Approach1.java)

#### 📝 Explanation

**BOISS PLEASE JUST UPVOTE , I WORK SO HARD WRITNG THIS OUT PEOPLE DONT EVEN LIKE THE POST. It feels like my posts are not upto the mark. PLS UPVOTE IT.**

**Approach 1: Sorting and Two Pointers**

1. **Sort the array**.
2. **Iterate through the array** and use a **two-pointer technique** for each element to find the closest sum.
3. **Track the closest sum** encountered.

**Python Solution (Approach 1)**

**C++ Solution (Approach 1)**

**Java Solution (Approach 1)**

**Approach 2: Brute Force**

1. **Iterate through all possible triplets** in the array.
2. **Calculate the sum** for each triplet.
3. **Track the closest sum** to the target.

**Python Solution (Approach 2)**

**C++ Solution (Approach 2)**

**Java Solution (Approach 2)**

**Explanation**

**Approach 1**

- **Sorting**: Helps to efficiently find the closest sum using two pointers.
- **Two Pointers**: Allows narrowing down the search space for each element efficiently.

**Time Complexity**: O(n^2) due to the nested loops after sorting.
**Space Complexity**: O(1) as it only requires a few extra variables.

**Approach 2**

- **Brute Force**: Checks all possible combinations of triplets.

**Time Complexity**: O(n^3) due to the triple nested loops.
**Space Complexity**: O(1) as it only requires a few extra variables.

Both approaches will provide the same correct result, but Approach 1 is significantly more efficient.

_Explanation source: [original post](https://leetcode.com/problems/3sum-closest/solutions/5446457/)_

```java
import java.util.*;

public class Solution0016_Problem3sumClosest_Approach1 {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closest_sum = Integer.MAX_VALUE / 2;  // A large value but not overflow
        
        for (int i = 0; i < nums.length - 2; ++i) {
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int current_sum = nums[i] + nums[left] + nums[right];
                if (Math.abs(current_sum - target) < Math.abs(closest_sum - target)) {
                    closest_sum = current_sum;
                }
                if (current_sum < target) {
                    ++left;
                } else if (current_sum > target) {
                    --right;
                } else {
                    return current_sum;
                }
            }
        }
        
        return closest_sum;
    }
}
```

### 💡 Approach 2: [Using Two Pointer🔥] | Easiest Explanation and Code🚀 | Java, Python, C++, JavaScript — [`Solution0016_Problem3sumClosest_Approach2.java`](./Solution0016_Problem3sumClosest_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

We want the sum of three numbers closest to the target. Sorting the array allows us to use the **two-pointer** technique for efficient scanning, similar to the 3Sum problem, while always tracking the closest sum found so far.

---

**🛠️ Approach**

1. **Sort the array** to simplify two-pointer usage.
2. Fix the first element using index `i`, and apply two pointers:
   - `left = i + 1`
   - `right = n - 1`
3. At each iteration, calculate `sum = nums[i] + nums[left] + nums[right]`.
4. If it's closer to the target than the current best result, update the result.
5. Return immediately if exact target is found.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n^2)$$
- **Space complexity:** $$O(1)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/3sum-closest/solutions/6830683/)_

```java
import java.util.*;

public class Solution0016_Problem3sumClosest_Approach2 {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int result = nums[0] + nums[1] + nums[2]; // Initial best guess

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1, right = n - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (Math.abs(target - sum) < Math.abs(target - result)) {
                    result = sum;
                }

                if (sum == target) return target;
                else if (sum < target) left++;
                else right--;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0016_Problem3sumClosest_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0016_3sum_closest/java/Solution0016_Problem3sumClosest_Approach1Test.java)
- [`Solution0016_Problem3sumClosest_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0016_3sum_closest/java/Solution0016_Problem3sumClosest_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
