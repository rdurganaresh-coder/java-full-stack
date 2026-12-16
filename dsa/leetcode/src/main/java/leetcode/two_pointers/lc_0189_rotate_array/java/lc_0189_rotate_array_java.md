<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #189 — Rotate Array

### *Sliding Window & Two Pointers · Array, Math, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#189** | 🟡 Medium | Array, Math, Two Pointers | [`Solution0189_RotateArray_Approach1.java`](./Solution0189_RotateArray_Approach1.java) · [`Solution0189_RotateArray_Approach2.java`](./Solution0189_RotateArray_Approach2.java) · [`Solution0189_RotateArray_Approach3.java`](./Solution0189_RotateArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/rotate-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, rotate the array to the right by `k` steps, where `k` is non-negative.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7], k = 3
    **Output:** [5,6,7,1,2,3,4]
    **Explanation:**
    rotate 1 steps to the right: [7,1,2,3,4,5,6]
    rotate 2 steps to the right: [6,7,1,2,3,4,5]
    rotate 3 steps to the right: [5,6,7,1,2,3,4]
    

**Example 2:**
    
    
    **Input:** nums = [-1,-100,3,99], k = 2
    **Output:** [3,99,-1,-100]
    **Explanation:** 
    rotate 1 steps to the right: [99,-1,-100,3]
    rotate 2 steps to the right: [3,99,-1,-100]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-2^31 <= nums[i] <= 2^31 - 1`
  * `0 <= k <= 10^5`



**Follow up:**

  * Try to come up with as many solutions as you can. There are at least **three** different ways to solve this problem.
  * Could you do it in-place with `O(1)` extra space?

---

## ☕ Java Solutions

### 💡 Approach 1: Brute Force to Optimised Approach 🎯| Java, Python, Javascript, C++ 🔥| 2 Pointors 🎯 — [`Solution0189_RotateArray_Approach1.java`](./Solution0189_RotateArray_Approach1.java)

#### 📝 Explanation

**Rotate Array (by k steps)**

---

**Intuition**

We need to rotate the array to the right by `k` steps.
Two main approaches exist:

1. Brute Force (shift elements step by step)
2. Optimized Reversal (efficient in-place rotation)

---

**Approach 1: Brute Force (Step by Step)**

1. Repeat `k` times:

   * Remove the last element.
   * Shift all other elements one step to the right.
   * Place the removed element at the front.

---

**Complexity**

* **Time Complexity:** `O(n * k)` (each rotation costs `O(n)`, repeated `k` times)
* **Space Complexity:** `O(1)`

---

**Approach 2: Optimized Reversal (Efficient)**

1. Normalize `k` → `k % n`.
2. Reverse the entire array.
3. Reverse the first `k` elements.
4. Reverse the last `n-k` elements.

---

**Complexity**

* **Time Complexity:** `O(n)` (each element reversed at most twice)
* **Space Complexity:** `O(1)`

---

**Please Upvote 🙏**

_Explanation source: [original post](https://leetcode.com/problems/rotate-array/solutions/7184902/)_

```java
import java.util.*;

public class Solution0189_RotateArray_Approach1 {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        for (int i = 0; i < k; i++) {
            int last = nums[n - 1];
            for (int j = n - 1; j > 0; j--) {
                nums[j] = nums[j - 1];
            }
            nums[0] = last;
        }
    }
}
```

### 💡 Approach 2: ✅ 🔥 0 ms Runtime Beats 100% User confirm 🔥|| Step By Steps Solution ✅ ||  Beginner Friendly  ✅ | — [`Solution0189_RotateArray_Approach2.java`](./Solution0189_RotateArray_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem requires rotating the array to the right by \( k \) steps. This can be achieved efficiently by using array manipulation instead of performing \( k \) rotations iteratively.

---

**Approach**

1. **Modulo Operation**: Since rotating \( n \) times brings the array back to its original state, \( k \) can be reduced to \( k \mod n \).
2. **Reverse Technique**:
   - Reverse the entire array.
   - Reverse the first \( k \) elements.
   - Reverse the remaining \( n-k \) elements.
3. The final array will be the desired rotated version.

---

**Complexity**

- **Time Complexity**: \( O(n) \), where \( n \) is the length of the array, as we perform three passes over the array.
- **Space Complexity**: \( O(1) \), as the rotation is performed in-place.

---

**C++ Code**

---

**Java Code**

---

**Python 3 Code**

---

**Steps Explanation**

1. Reverse the entire array:
   - Example: \( [1,2,3,4,5,6,7] \) → \( [7,6,5,4,3,2,1] \)
2. Reverse the first \( k \) elements:
   - Example: \( [7,6,5,4,3,2,1] \) → \( [5,6,7,4,3,2,1] \)
3. Reverse the last \( n-k \) elements:
   - Example: \( [5,6,7,4,3,2,1] \) → \( [5,6,7,1,2,3,4] \)

_Explanation source: [original post](https://leetcode.com/problems/rotate-array/solutions/6056598/)_

```java
import java.util.*;
public class Solution0189_RotateArray_Approach2{
public void rotate(int[]nums,int k){
int n=nums.length;
k%=n;
reverse(nums,0,n-1);
reverse(nums,0,k-1);
reverse(nums,k,n-1);
}
private void reverse(int[]nums,int start,int end){
while(start<end){
int temp=nums[start];
nums[start]=nums[end];
nums[end]=temp;
start++;
end--;
}
}
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0189_RotateArray_Approach3.java`](./Solution0189_RotateArray_Approach3.java)

```java
import java.util.*;

public class Solution0189_RotateArray_Approach3 {
    public void rotate(int[] nums, int k) {
        //Do not return anything, modify nums in-place instead
        k = k % nums.length;
        int l = 0, r = nums.length - 1;
        while(l < r) {
            int tmp = nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            l += 1;
            r -= 1;
        }
        l = 0;
        r = k - 1;
        while(l < r) {
            int tmp = nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            l += 1;
            r -= 1;
        }
        l = k;
        r = nums.length - 1;
        while(l < r) {
            int tmp = nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            l += 1;
            r -= 1;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0189_RotateArray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0189_rotate_array/java/Solution0189_RotateArray_Approach1Test.java)
- [`Solution0189_RotateArray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0189_rotate_array/java/Solution0189_RotateArray_Approach2Test.java)
- [`Solution0189_RotateArray_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0189_rotate_array/java/Solution0189_RotateArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
