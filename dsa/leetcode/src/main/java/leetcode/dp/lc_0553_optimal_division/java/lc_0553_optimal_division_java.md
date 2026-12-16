<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #553 — Optimal Division

### *Dynamic Programming · Array, Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#553** | 🟡 Medium | Array, Math, Dynamic Programming | [`Solution0553_OptimalDivision_Approach1.java`](./Solution0553_OptimalDivision_Approach1.java) · [`Solution0553_OptimalDivision_Approach2.java`](./Solution0553_OptimalDivision_Approach2.java) · [`Solution0553_OptimalDivision_Approach3.java`](./Solution0553_OptimalDivision_Approach3.java) | [Open Problem](https://leetcode.com/problems/optimal-division/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. The adjacent integers in `nums` will perform the float division.

  * For example, for `nums = [2,3,4]`, we will evaluate the expression `"2/3/4"`.



However, you can add any number of parenthesis at any position to change the priority of operations. You want to add these parentheses such the value of the expression after the evaluation is maximum.

Return _the corresponding expression that has the maximum value in string format_.

**Note:** your expression should not contain redundant parenthesis.

**Example 1:**
    
    
    **Input:** nums = [1000,100,10,2]
    **Output:** "1000/(100/10/2)"
    **Explanation:** 1000/(100/10/2) = 1000/((100/10)/2) = 200
    However, the bold parenthesis in "1000/(**(** 100/10**)** /2)" are redundant since they do not influence the operation priority.
    So you should return "1000/(100/10/2)".
    Other cases:
    1000/(100/10)/2 = 50
    1000/(100/(10/2)) = 50
    1000/100/10/2 = 0.5
    1000/100/(10/2) = 2
    

**Example 2:**
    
    
    **Input:** nums = [2,3,4]
    **Output:** "2/(3/4)"
    **Explanation:** (2/(3/4)) = 8/3 = 2.667
    It can be shown that after trying all possibilities, we cannot get an expression with evaluation greater than 2.667
    

**Constraints:**

  * `1 <= nums.length <= 10`
  * `2 <= nums[i] <= 1000`
  * There is only one optimal division for the given input.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0553_OptimalDivision_Approach1.java`](./Solution0553_OptimalDivision_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

we just need to put parenthesis at index 1  and last  index (0 baised index) everytime.
except 1st index every value will be at numerator if we put parenthesis at index 1 and last index

**Time:O(n)**

_Explanation source: [original post](https://leetcode.com/problems/optimal-division/solutions/1109725/)_

```java
import java.util.*;

public class Solution0553_OptimalDivision_Approach1 {
    public String optimalDivision(int[] nums) {
        T t = optimal(nums, 0, nums.length - 1, "");
        return t.max_str;
    }
    class T {
        float max_val, min_val;
        String min_str, max_str;
    }
    public T optimal(int[] nums, int start, int end, String res) {
        T t = new T();
        if (start == end) {
            t.max_val = nums[start];
            t.min_val = nums[start];
            t.min_str = "" + nums[start];
            t.max_str = "" + nums[start];
            return t;
        }
        t.min_val = Float.MAX_VALUE;
        t.max_val = Float.MIN_VALUE;
        t.min_str = t.max_str = "";
        for (int i = start; i < end; i++) {
            T left = optimal(nums, start, i, "");
            T right = optimal(nums, i + 1, end, "");
            if (t.min_val > left.min_val / right.max_val) {
                t.min_val = left.min_val / right.max_val;
                t.min_str = left.min_str + "/" + (i + 1 != end ? "(" : "") + right.max_str + (i + 1 != end ? ")" : "");
            }
            if (t.max_val < left.max_val / right.min_val) {
                t.max_val = left.max_val / right.min_val;
                t.max_str = left.max_str + "/" + (i + 1 != end ? "(" : "") + right.min_str + (i + 1 != end ? ")" : "");
            }
        }
        return t;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0553_OptimalDivision_Approach2.java`](./Solution0553_OptimalDivision_Approach2.java)

```java
import java.util.*;

public class Solution0553_OptimalDivision_Approach2 {
    class T {
        float max_val, min_val;
        String min_str, max_str;
    }
    public String optimalDivision(int[] nums) {
        T[][] memo = new T[nums.length][nums.length];
        T t = optimal(nums, 0, nums.length - 1, "", memo);
        return t.max_str;
    }
    public T optimal(int[] nums, int start, int end, String res, T[][] memo) {
        if (memo[start][end] != null)
            return memo[start][end];
        T t = new T();
        if (start == end) {
            t.max_val = nums[start];
            t.min_val = nums[start];
            t.min_str = "" + nums[start];
            t.max_str = "" + nums[start];
            memo[start][end] = t;
            return t;
        }
        t.min_val = Float.MAX_VALUE;
        t.max_val = Float.MIN_VALUE;
        t.min_str = t.max_str = "";
        for (int i = start; i < end; i++) {
            T left = optimal(nums, start, i, "", memo);
            T right = optimal(nums, i + 1, end, "", memo);
            if (t.min_val > left.min_val / right.max_val) {
                t.min_val = left.min_val / right.max_val;
                t.min_str = left.min_str + "/" + (i + 1 != end ? "(" : "") + right.max_str + (i + 1 != end ? ")" : "");
            }
            if (t.max_val < left.max_val / right.min_val) {
                t.max_val = left.max_val / right.min_val;
                t.max_str = left.max_str + "/" + (i + 1 != end ? "(" : "") + right.min_str + (i + 1 != end ? ")" : "");
            }
        }
        memo[start][end] = t;
        return t;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0553_OptimalDivision_Approach3.java`](./Solution0553_OptimalDivision_Approach3.java)

```java
import java.util.*;

public class Solution0553_OptimalDivision_Approach3 {
    public String optimalDivision(int[] nums) {
        if (nums.length == 1)
            return nums[0] + "";
        if (nums.length == 2)
            return nums[0] + "/" + nums[1];
        StringBuilder res = new StringBuilder(nums[0] + "/(" + nums[1]);
        for (int i = 2; i < nums.length; i++) {
            res.append("/" + nums[i]);
        }
        res.append(")");
        return res.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0553_OptimalDivision_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0553_optimal_division/java/Solution0553_OptimalDivision_Approach1Test.java)
- [`Solution0553_OptimalDivision_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0553_optimal_division/java/Solution0553_OptimalDivision_Approach2Test.java)
- [`Solution0553_OptimalDivision_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0553_optimal_division/java/Solution0553_OptimalDivision_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
