<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #53 — Maximum Subarray

### *Dynamic Programming · Array, Divide and Conquer, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#53** | 🟡 Medium | Array, Divide and Conquer, Dynamic Programming | [`Solution0053_MaximumSubarray_Approach1.java`](./Solution0053_MaximumSubarray_Approach1.java) · [`Solution0053_MaximumSubarray_Approach2.java`](./Solution0053_MaximumSubarray_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, find the subarray with the largest sum, and return _its sum_.

**Example 1:**
    
    
    **Input:** nums = [-2,1,-3,4,-1,2,1,-5,4]
    **Output:** 6
    **Explanation:** The subarray [4,-1,2,1] has the largest sum 6.
    

**Example 2:**
    
    
    **Input:** nums = [1]
    **Output:** 1
    **Explanation:** The subarray [1] has the largest sum 1.
    

**Example 3:**
    
    
    **Input:** nums = [5,4,-1,7,8]
    **Output:** 23
    **Explanation:** The subarray [5,4,-1,7,8] has the largest sum 23.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`



**Follow up:** If you have figured out the `O(n)` solution, try coding another solution using the **divide and conquer** approach, which is more subtle.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple Solution — [`Solution0053_MaximumSubarray_Approach1.java`](./Solution0053_MaximumSubarray_Approach1.java)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 53. Maximum Subarray video is available from here](https://youtu.be/xV8vFEcLBCE)**

**You can understand my solution with visualization and I have more +450 videos including System Design for technical interviews. Check it out!!**

Thank you for your support!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ 152. Maximum Product Subarray video is available from here](https://youtu.be/b_8pqvT0pdE)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray/solutions/6075383/)_

```java
import java.util.*;

public class Solution0053_MaximumSubarray_Approach1 {
    public int maxSubArray(int[] nums) {
        int res = nums[0];
        int total = 0;

        for (int n : nums) {
            if (total < 0) {
                total = 0;
            }

            total += n;
            res = Math.max(res, total);
        }

        return res;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0053_MaximumSubarray_Approach2.java`](./Solution0053_MaximumSubarray_Approach2.java)

```java
import java.util.*;

public class Solution0053_MaximumSubarray_Approach2 {

    public int maxSubArray(int[] nums) {
        if (nums.length == 1) return nums[0];

        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int n : nums) {
            sum += n;
            max = Math.max(max, sum);

            if (sum < 0) {
                sum = 0;
            }
        }
        return max;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0053_MaximumSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0053_maximum_subarray/java/Solution0053_MaximumSubarray_Approach1Test.java)
- [`Solution0053_MaximumSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0053_maximum_subarray/java/Solution0053_MaximumSubarray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
