<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1877 — Minimize Maximum Pair Sum in Array

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1877** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting | [`Solution1877_MinimizeMaximumPairSumInArray_Approach1.java`](./Solution1877_MinimizeMaximumPairSumInArray_Approach1.java) · [`Solution1877_MinimizeMaximumPairSumInArray_Approach2.java`](./Solution1877_MinimizeMaximumPairSumInArray_Approach2.java) · [`Solution1877_MinimizeMaximumPairSumInArray_Approach3.java`](./Solution1877_MinimizeMaximumPairSumInArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **pair sum** of a pair `(a,b)` is equal to `a + b`. The **maximum pair sum** is the largest **pair sum** in a list of pairs.

  * For example, if we have pairs `(1,5)`, `(2,3)`, and `(4,4)`, the **maximum pair sum** would be `max(1+5, 2+3, 4+4) = max(6, 5, 8) = 8`.



Given an array `nums` of **even** length `n`, pair up the elements of `nums` into `n / 2` pairs such that:

  * Each element of `nums` is in **exactly one** pair, and
  * The **maximum pair sum** is **minimized**.



Return _the minimized**maximum pair sum** after optimally pairing up the elements_.

**Example 1:**
    
    
    **Input:** nums = [3,5,2,3]
    **Output:** 7
    **Explanation:** The elements can be paired up into pairs (3,3) and (5,2).
    The maximum pair sum is max(3+3, 5+2) = max(6, 7) = 7.
    

**Example 2:**
    
    
    **Input:** nums = [3,5,4,2,4,6]
    **Output:** 8
    **Explanation:** The elements can be paired up into pairs (3,5), (4,4), and (6,2).
    The maximum pair sum is max(3+5, 4+4, 6+2) = max(8, 8, 8) = 8.
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 10^5`
  * `n` is **even**.
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1877_MinimizeMaximumPairSumInArray_Approach1.java`](./Solution1877_MinimizeMaximumPairSumInArray_Approach1.java)

```java
import java.util.*;

public class Solution1877_MinimizeMaximumPairSumInArray_Approach1 {
  public int minPairSum(int[] nums) {
    Arrays.sort(nums);

    int maxSum = 0;
    for (int i = 0; i < nums.length / 2; i++) {
      maxSum = Math.max(maxSum, nums[i] + nums[nums.length - 1 - i]);
    }

    return maxSum;

  }
}
```

### 💡 Approach 2: B K's Solution (100% Beats✨|| O(n) & O(n log n) Solutions😎|| Two Approaches❤️) — [`Solution1877_MinimizeMaximumPairSumInArray_Approach2.java`](./Solution1877_MinimizeMaximumPairSumInArray_Approach2.java)

#### 📝 Explanation

**O(n) Using Hash Table**

**Beats**

**Intuition**

1. Take the **frequency** of the array **using Hash Table**.
2. Start to access from **left** starting from **array's min**.
3. At the same time Start to access from **right** starting from **array's max**.

**Approach**

1. **Take** the **frequency** of the array.
2. **Find** the **min and max** of the array.
3. **Assign** your **left as min** and **right as max**.
4. **Find** the **sum** of **1st min and 1st max**.
5. Continue it until it is possible.
6. **Find the maximum_sum among it**.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(10^5)**
**O(n log n) Using Sorting**

**Beats**

**Intuition**

1. **Sort the array**.
2. Start to access from **left** starting from array's as **0**.
3. At the same time Start to access from **right** starting from array's as **nums.length - 1**.

**Approach**

1. **Sort the array**.
2. **Add** the **value of nums** in **1st and last index**, Which is the 1st min and 1st max.
3. **Continue** it **until pairs is available**.
4. **Find the maximum_sum among it**.

**Complexity**

- Time complexity:
**O(n log n)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/solutions/7518835/)_

```java
import java.util.*;

public class Solution1877_MinimizeMaximumPairSumInArray_Approach2 {
    public int minPairSum(int[] nums) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        int[] freq = new int[100001];
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] < min) min = nums[i];
            if(nums[i] > max) max = nums[i];
            freq[nums[i]]++;
        }
        int max_sum = 0, l = min, r = max;
        while(l <= r) {
            if(freq[l] == 0) l++;
            else if(freq[r] == 0) r--;
            else {
                max_sum = Math.max(max_sum, l + r);
                freq[l]--;
                freq[r]--;
            }
        }
        return max_sum;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1877_MinimizeMaximumPairSumInArray_Approach3.java`](./Solution1877_MinimizeMaximumPairSumInArray_Approach3.java)

```java
import java.util.*;

/*--------------------------------
  Time Complexity: O(n)
  Space Complexity: O(1)
---------------------------------*/  
public class Solution1877_MinimizeMaximumPairSumInArray_Approach3 {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int res = Integer.MIN_VALUE;

        for(int i = 0, j = nums.length-1; i < j; i++,j--){
            res = Math.max(res, nums[i]+nums[j]);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1877_MinimizeMaximumPairSumInArray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1877_minimize_maximum_pair_sum_in_array/java/Solution1877_MinimizeMaximumPairSumInArray_Approach1Test.java)
- [`Solution1877_MinimizeMaximumPairSumInArray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1877_minimize_maximum_pair_sum_in_array/java/Solution1877_MinimizeMaximumPairSumInArray_Approach2Test.java)
- [`Solution1877_MinimizeMaximumPairSumInArray_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1877_minimize_maximum_pair_sum_in_array/java/Solution1877_MinimizeMaximumPairSumInArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
