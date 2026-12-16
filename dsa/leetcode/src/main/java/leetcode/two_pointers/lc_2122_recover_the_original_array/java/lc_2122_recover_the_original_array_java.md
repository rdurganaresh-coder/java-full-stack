<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2122 — Recover the Original Array

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2122** | 🔴 Hard | Array, Hash Table, Two Pointers, Sorting, Enumeration | [`Solution2122_RecoverTheOriginalArray.java`](./Solution2122_RecoverTheOriginalArray.java) | [Open Problem](https://leetcode.com/problems/recover-the-original-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice had a **0-indexed** array `arr` consisting of `n` **positive** integers. She chose an arbitrary **positive integer** `k` and created two new **0-indexed** integer arrays `lower` and `higher` in the following manner:

  1. `lower[i] = arr[i] - k`, for every index `i` where `0 <= i < n`
  2. `higher[i] = arr[i] + k`, for every index `i` where `0 <= i < n`



Unfortunately, Alice lost all three arrays. However, she remembers the integers that were present in the arrays `lower` and `higher`, but not the array each integer belonged to. Help Alice and recover the original array.

Given an array `nums` consisting of `2n` integers, where **exactly** `n` of the integers were present in `lower` and the remaining in `higher`, return _the**original** array_ `arr`. In case the answer is not unique, return _**any** valid array_.

**Note:** The test cases are generated such that there exists **at least one** valid array `arr`.

**Example 1:**
    
    
    **Input:** nums = [2,10,6,4,8,12]
    **Output:** [3,7,11]
    **Explanation:**
    If arr = [3,7,11] and k = 1, we get lower = [2,6,10] and higher = [4,8,12].
    Combining lower and higher gives us [2,6,10,4,8,12], which is a permutation of nums.
    Another valid possibility is that arr = [5,7,9] and k = 3. In that case, lower = [2,4,6] and higher = [8,10,12]. 
    

**Example 2:**
    
    
    **Input:** nums = [1,1,3,3]
    **Output:** [2,2]
    **Explanation:**
    If arr = [2,2] and k = 1, we get lower = [1,1] and higher = [3,3].
    Combining lower and higher gives us [1,1,3,3], which is equal to nums.
    Note that arr cannot be [1,3] because in that case, the only possible way to obtain [1,1,3,3] is with k = 0.
    This is invalid since k must be positive.
    

**Example 3:**
    
    
    **Input:** nums = [5,435]
    **Output:** [220]
    **Explanation:**
    The only possible combination is arr = [220] and k = 215. Using them, we get lower = [5] and higher = [435].
    

**Constraints:**

  * `2 * n == nums.length`
  * `1 <= n <= 1000`
  * `1 <= nums[i] <= 10^9`
  * The test cases are generated such that there exists **at least one** valid array `arr`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java || Easy Explanation || Beats 100% || Sorting || Two Pointers || Optimal Solution — [`Solution2122_RecoverTheOriginalArray.java`](./Solution2122_RecoverTheOriginalArray.java)

#### 📝 Explanation

**Approach**

Idea is straight forward - try every possible k.

1. First we sort array and get minimum value - minV in this array, then try all possible high value of minV to calculate k.
To get k, minV plus its high value s hould be even, and k can only be larger than 0.
2. Then we need to verify if k is valid. Here I used a used List to make sure we didn't use same index again, then use just two pointers to iterate the sorted array. If we can't find matching, just break and try other k.
3. During iteration, fill in result array. If we can iterate n times, then we found the result.

**Complexity**

- Time complexity:
O(nlogn)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/recover-the-original-array/solutions/8411823/)_

```java
import java.util.*;

public class Solution2122_RecoverTheOriginalArray {
    public int[] recoverArray(int[] nums) {
        int N = nums.length;
        Arrays.sort(nums);
        List<Integer> diffList = new ArrayList<>();
        for (int i = 1; i < N; i++) {
            int diff = Math.abs(nums[i] - nums[0]);
            if (diff % 2 == 0 && diff > 0) diffList.add(diff / 2);
        }
        Map<Integer, Integer> map1 = new HashMap<>();
        for (int i = 0; i < N; i++)
            map1.put(nums[i], map1.getOrDefault(nums[i], 0) + 1);
        for (int diff : diffList) {
            Map<Integer, Integer> map = new HashMap<>(map1);
            List<Integer> tmp = new ArrayList<>();
            for (int i = 0; i < N; i++) {
			    if (tmp.size() == N / 2) break;
                int low = nums[i];
                int high = low + 2 * diff;
                if (map.containsKey(low) && map.containsKey(high)) {
                    tmp.add(low + diff);
                    map.put(low, map.get(low) - 1); 
                    map.put(high, map.get(high) - 1);
                    if (map.get(low) == 0) map.remove(low);
                    if (map.get(high) == 0) map.remove(high);
                }
            }
            if (tmp.size() == N / 2) return tmp.stream().mapToInt(i -> i).toArray();
        }
        return null;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2122_RecoverTheOriginalArrayTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2122_recover_the_original_array/java/Solution2122_RecoverTheOriginalArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
