<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3375 — Minimum Operations to Make Array Values Equal to K

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3375** | 🟢 Easy | Array, Hash Table | [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1.java`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1.java) · [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2.java`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2.java) · [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3.java`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

An integer `h` is called **valid** if all values in the array that are **strictly greater** than `h` are _identical_.

For example, if `nums = [10, 8, 10, 8]`, a **valid** integer is `h = 9` because all `nums[i] > 9` are equal to 10, but 5 is not a **valid** integer.

You are allowed to perform the following operation on `nums`:

  * Select an integer `h` that is _valid_ for the **current** values in `nums`.
  * For each index `i` where `nums[i] > h`, set `nums[i]` to `h`.



Return the **minimum** number of operations required to make every element in `nums` **equal** to `k`. If it is impossible to make all elements equal to `k`, return -1.

**Example 1:**

**Input:** nums = [5,2,5,4,5], k = 2

**Output:** 2

**Explanation:**

The operations can be performed in order using valid integers 4 and then 2.

**Example 2:**

**Input:** nums = [2,1,2], k = 2

**Output:** -1

**Explanation:**

It is impossible to make all the values equal to 2.

**Example 3:**

**Input:** nums = [9,7,5,3], k = 1

**Output:** 4

**Explanation:**

The operations can be performed using valid integers in the order 7, 5, 3, and 1.

**Constraints:**

  * `1 <= nums.length <= 100 `
  * `1 <= nums[i] <= 100`
  * `1 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1.java`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1.java)

```java
import java.util.*;

public class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1 {

    public int minOperations(int[] nums, int k) {
        Set<Integer> st = new HashSet<>();
        for (int x : nums) {
            if (x < k) {
                return -1;
            } else if (x > k) {
                st.add(x);
            }
        }
        return st.size();
    }
}
```

### 💡 Approach 2: ✅ 4 Methods | Sorting/Map/Set/Bitset |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2.java`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- You're given an array `nums` and a target number `k`.
- In one operation, you can:
	- Pick a number `h`, such that all numbers greater than `h` are the same
	- Then change those greater numbers to `h`
- Your goal is to make all numbers in the array equal to `k` using as few operations as possible.
- Return the minimum number of operations needed,
  or `-1` if it's not possible.
- This is how it works **For Test Case 1:**
`nums = [5, 2, 5, 4, 5]` and `k = 2`,
- The elements `> k` are `[4, 5]`, so in one operation we can convert all `5`s to `4`.
- **Note →** We **cannot** pick `2` directly, because all numbers `> h` must be the **same value**, and the unique elements greater than `2` → `[4, 5]` — are different.

---

**⏱️ Time & Space Complexity Comparison**

| Approach        | Technique       | Time Complexity | Space Complexity |
|----------------|-----------------|------------------|------------------|
| 🐢 Sorting      | Brute Force     | $$O(n \log n)$$   | $$O(1)$$         |
| 🧠 Hashmap      | Unique Tracking | $$O(n)$$          | $$O(n)$$         |
| 💡 Set          | Unique Tracking | $$O(n)$$          | $$O(n)$$         |
| 🚀 Bitset       | Optimal Space   | $$O(n)$$          | $$O(1)$$         |

---

**<span style="font-size: 35px;">🐢</span> Approach 1 → Using Sorting**

- This is the **Brute Force approach** where we sort all the elements of the array and then fetch the minimum value.
- Since the first edge case is that all values must be `>= k`, we return `-1` if the **smallest element** is `< k`.
- Next, we traverse the array and **increment the count** for every element greater than `k`.
- We **skip over consecutive duplicate elements** by moving the index `i` ahead.
- Finally, we return the `count` we tracked.
- **Time Complexity:** $$O(n \ log \ n)$$
- **Space Complexity:** $$O(1)$$

---
**🚶‍♂️Example Walkthrough**

- **For Example** → `nums = [5, 7, 7, 5, 8]`, `k = 5`
- Sorted Array → `[5, 5, 7, 7, 8]`
- `min = 5` → valid since `5 >= k`
- **Count unique elements > k** → `[7, 8]`, so the **answer = 2.**

---
**💻 Implementation**

---
**🧠 Approach 2 → Using Hashmap**

- Here, we store all elements in a hashmap to automatically keep only unique values.
- Similar to the previous approach, if any number in `nums` is `< k`, we return `-1`.
- Otherwise, we count how many unique elements are greater than `k`.
- Finally, we return the number of such unique elements with value `> k`.
- **Time Complexity:** $$O(n)$$.
- **Space Complexity:** $$O(n)$$.

---
**🚶‍♂️Example Walkthrough**

- **For Example** → `nums = [6, 8, 5, 8]`, `k = 5`
- All elements `>= k` → therefore the input is valid
- We insert only elements `> k` in hashmap → `{6 → 1, 8 → 2}`
- **Unique keys** in map → `[6, 8]` → **so answer = 2**

---
**🔨 Implementation**

---
**💡 Approach 3 → Using Set**

- As a set **only includes unique elements**, we build a set from the elements of `nums`.
- If the minimum element in `nums` is equal to `k`, we return $$(number \ of \ unique \ elements \ - \ 1)$$.
- Otherwise, we return the **total number of unique elements**.
- **Time Complexity:** $$O(n)$$.
- **Space Complexity:** $$O(n)$$.

---
**🚶‍♂️Example Walkthrough**

- **For Example** → `nums = [5, 6, 5, 6, 7]`, `k = 5`
- All elements `>= k` → therefore the input is valid
- **Unique elements** → `{5, 6, 7}`, so **size = 3**
- `min = 5`, and `5 == k` → **so subtract 1** from the result
- So **Final Answer = 3 - 1 = 2**

---
**🔧 Implementation**

---
**🚀 Approach 4 → Using Bitset**

- We use a `bitset` to efficiently track unique values greater than `k` (since values are $$≤ 10^6$$).
- First, we check if the minimum element in `nums` is less than `k`. If yes, we return `-1`.
- Then, for every number `> k`, we set its **corresponding bit** in the bitset.
- Finally, we return the **count of set bits**, which represents the **number of unique elements greater than `k`**.
- **Time Complexity:** $$O(n)$$.
- **Space Complexity:** $$O(1)$$.

---
**🚶‍♂️Example Walkthrough**

- **For Example** → `nums = [9, 10, 5, 10, 8]`, `k = 5`
- `min = 5` → valid since `min >= k`
- Track values `> k` → `[8, 9, 10]` → **set bits for each**
- **Count of set bits** = 3 → **so the answer = 3**

---
**🛠️ Implementation**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/solutions/6631205/)_

```java
import java.util.*;

public class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2 {
    public int minOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int mini = nums[0];
        if (mini < k) return -1;

        int cnt = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > k) {
                cnt++;
                while (i + 1 < nums.length && nums[i] == nums[i + 1]) 
                    i++;
            }
        }
        return cnt;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3.java`](./Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3.java)

#### 📝 Explanation

----

---

**Intuition**

The key insight is to identify how many elements in the array are already equal to `k`, how many are greater than `k`, and whether any are smaller than `k`. If an element is **smaller than `k`**, we cannot transform it into `k` (based on the problem's implied rules), so the task becomes **impossible** in that case.

**Approach**

1. **Sort** the array to process elements in increasing order.
2. Count how many elements are:
   - Exactly equal to `k` (`countK`)
   - **Distinctly** greater than `k` (`greater`)
   - **Less than `k`** (if any, immediately return `-1`)
3. If all elements are already equal to `k`, return `0`.
4. If any element is less than `k`, it's not possible to transform it to `k` → return `-1`.
5. Otherwise, return the number of distinct values **greater than `k`**, since each such distinct value might need a separate operation to reduce it to `k`.

**Complexity**

- **Time complexity:** $$O(n \log n)$$
  Due to sorting the array.

- **Space complexity:** $$O(1)$$
  Only constant extra space is used.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/solutions/6632024/)_

```java
import java.util.*;

public class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3 {
    public int minOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int countK = 0, greater = 0;
        int lastGreater = -1;
        boolean smallerExist = false;

        for (int num : nums) {
            if (num == k) {
                countK++;
            } else if (num > k) {
                if (lastGreater != num) {
                    lastGreater = num;
                    greater++;
                }
            } else {
                smallerExist = true;
            }
        }

        if (countK == nums.length) return 0;
        if (smallerExist) return -1;
        return greater;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3375_minimum_operations_to_make_array_values_equal_to_k/java/Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1Test.java)
- [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3375_minimum_operations_to_make_array_values_equal_to_k/java/Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach2Test.java)
- [`Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3375_minimum_operations_to_make_array_values_equal_to_k/java/Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
