<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3576 — Transform Array to All Equal Elements

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3576** | 🟡 Medium | Array, Greedy | [`Solution3576_TransformArrayToAllEqualElements_Approach1.java`](./Solution3576_TransformArrayToAllEqualElements_Approach1.java) · [`Solution3576_TransformArrayToAllEqualElements_Approach2.java`](./Solution3576_TransformArrayToAllEqualElements_Approach2.java) · [`Solution3576_TransformArrayToAllEqualElements_Approach3.java`](./Solution3576_TransformArrayToAllEqualElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/transform-array-to-all-equal-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of size `n` containing only `1` and `-1`, and an integer `k`.

You can perform the following operation at most `k` times:

  * Choose an index `i` (`0 <= i < n - 1`), and **multiply** both `nums[i]` and `nums[i + 1]` by `-1`.




**Note** that you can choose the same index `i` more than once in **different** operations.

Return `true` if it is possible to make all elements of the array **equal** after at most `k` operations, and `false` otherwise.

**Example 1:**

**Input:** nums = [1,-1,1,-1,1], k = 3

**Output:** true

**Explanation:**

We can make all elements in the array equal in 2 operations as follows:

  * Choose index `i = 1`, and multiply both `nums[1]` and `nums[2]` by -1. Now `nums = [1,1,-1,-1,1]`.
  * Choose index `i = 2`, and multiply both `nums[2]` and `nums[3]` by -1. Now `nums = [1,1,1,1,1]`.



**Example 2:**

**Input:** nums = [-1,-1,-1,1,1,1], k = 5

**Output:** false

**Explanation:**

It is not possible to make all array elements equal in at most 5 operations.

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `nums[i]` is either -1 or 1.
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Transform Array to All Equal Elements — [`Solution3576_TransformArrayToAllEqualElements_Approach1.java`](./Solution3576_TransformArrayToAllEqualElements_Approach1.java)

#### 📝 Explanation

---

Our goal is to determine whether we can convert the entire array to all $1$s or all $-1$s using at most $k$ operations.

**Using helper function convert(arr, v)**

- Try to convert the array so all elements become value $v$.
- For each index from $0$ to $n-2$, if $arr[i]$ is not equal to $v$, we perform a flip operation on $arr[i]$ and $arr[i+1]$.
- We track the number of flips.
- At the end, if the last element is equal to $v$ and the total number of flips is $≤ k$, return true.

We try to convert the array to all $1$s and all $-1$s, and return true if either is possible.

---

**Time complexity:** $$O(n)$$
**Space complexity:** $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/transform-array-to-all-equal-elements/solutions/6822622/)_

```java
import java.util.*;

public class Solution3576_TransformArrayToAllEqualElements_Approach1 {
    public boolean canMakeEqual(int[] nums, int k) {
        return check(nums, 1, k) || check(nums, -1, k);
    }

    private boolean check(int[] arr, int v, int k) {
        int count = 0;
        int curr = arr[0];
        
        for (int i = 0; i < arr.length - 1; i++) {
            if (curr != v) {
                curr = -arr[i + 1];
                count++;
            } else curr = arr[i + 1];
        }
        
        return curr == v && count <= k;
    }
}
```

### 💡 Approach 2:  [Beats 98.04%🔥] | Easiest Solution and Code using Greedy🚀| Java, Python, C++, JavaScript  — [`Solution3576_TransformArrayToAllEqualElements_Approach2.java`](./Solution3576_TransformArrayToAllEqualElements_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

We want to make all elements in the array equal to either `1` or `-1` using at most `k` operations.
In each operation, we can multiply an element and its next one by `-1`.
So we try both targets (`1` and `-1`) and simulate flipping operations greedily:
- Traverse the array and flip the current and next element if the current isn't equal to the target.
- Keep track of how many such flips we use.
If the last element is also not equal to the target, the transformation isn't possible.

---

**🛠️ Approach**

- Clone the original array to preserve the input.
- For both possible targets (1 and -1), simulate flipping from left to right.
- Each time a value doesn’t match the target, flip the current and the next value.
- If flips exceed `k` or the last element still isn't target, return false.
- If any direction works within the allowed `k`, return true.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n)$$ — one pass per direction (two total).
- **Space complexity:** $$O(n)$$ — for array copy.

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/transform-array-to-all-equal-elements/solutions/6823293/)_

```java
import java.util.*;

public class Solution3576_TransformArrayToAllEqualElements_Approach2 {
    public boolean canMakeEqual(int[] nums, int k) {
        return check(nums, k, 1) || check(nums, k, -1);
    }

    static boolean check(int[] nums, int k, int tar) {
        int n = nums.length;
        int[] arr = nums.clone();
        int count = 0;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] != tar) {
                arr[i] *= -1;
                arr[i + 1] *= -1;
                count++;
                if (count > k) return false;
            }
        }

        return arr[n - 1] == tar;
    }
}
```

### 💡 Approach 3: o(n) approach - java — [`Solution3576_TransformArrayToAllEqualElements_Approach3.java`](./Solution3576_TransformArrayToAllEqualElements_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The intuition is very simple to simply convert all the elements to either 1 or -1.
**Approach**

<!-- Describe your approach to solving the problem. -->
start iterating from 1st element of the array and check whether it can be converted to either 1 or -1 by taking a common function isTransformed, and increment the count for each change or conversion of state pass state as 1 , -1 two times and check which is possible or neither of them is possible or both can be possible based on function isTransformed

NOTE : Inside function isTransformed we considered taking an duplicate array arr since the original array shouldn't be modified. As it may effect the second function call for isTransformed.
**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N) - for Auxilary array nums
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/transform-array-to-all-equal-elements/solutions/6969977/)_

```java
import java.util.*;

public class Solution3576_TransformArrayToAllEqualElements_Approach3 {
    public boolean isTransformed(int[] nums,int state,int k){
        int ct=0;
        int[] arr=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            arr[i]=nums[i];
        }
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]!=state){
                arr[i]=-(arr[i]);
                arr[i+1]=-(arr[i+1]);
                ct++;
            }
        }
        if(arr[arr.length-1]!=state)return false;
        return ct<=k;
    }
    public boolean canMakeEqual(int[] nums, int k) {
        boolean can1=isTransformed(nums,1,k);
        boolean cannot1=isTransformed(nums,-1,k);
        return can1 || cannot1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3576_TransformArrayToAllEqualElements_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3576_transform_array_to_all_equal_elements/java/Solution3576_TransformArrayToAllEqualElements_Approach1Test.java)
- [`Solution3576_TransformArrayToAllEqualElements_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3576_transform_array_to_all_equal_elements/java/Solution3576_TransformArrayToAllEqualElements_Approach2Test.java)
- [`Solution3576_TransformArrayToAllEqualElements_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3576_transform_array_to_all_equal_elements/java/Solution3576_TransformArrayToAllEqualElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
