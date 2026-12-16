<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2799 — Count Complete Subarrays in an Array

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2799** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution2799_CountCompleteSubarraysInAnArray_Approach1.java`](./Solution2799_CountCompleteSubarraysInAnArray_Approach1.java) · [`Solution2799_CountCompleteSubarraysInAnArray_Approach2.java`](./Solution2799_CountCompleteSubarraysInAnArray_Approach2.java) · [`Solution2799_CountCompleteSubarraysInAnArray_Approach3.java`](./Solution2799_CountCompleteSubarraysInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-complete-subarrays-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers.

We call a subarray of an array **complete** if the following condition is satisfied:

  * The number of **distinct** elements in the subarray is equal to the number of distinct elements in the whole array.



Return _the number of**complete** subarrays_.

A **subarray** is a contiguous non-empty part of an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,1,2,2]
    **Output:** 4
    **Explanation:** The complete subarrays are the following: [1,3,1,2], [1,3,1,2,2], [3,1,2] and [3,1,2,2].
    

**Example 2:**
    
    
    **Input:** nums = [5,5,5,5]
    **Output:** 10
    **Explanation:** The array consists only of the integer 5, so any subarray is complete. The number of subarrays that we can choose is 10.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 2000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2799_CountCompleteSubarraysInAnArray_Approach1.java`](./Solution2799_CountCompleteSubarraysInAnArray_Approach1.java)

```java
import java.util.*;

public class Solution2799_CountCompleteSubarraysInAnArray_Approach1 {

    public int countCompleteSubarrays(int[] nums) {
        int res = 0;
        Map<Integer, Integer> cnt = new HashMap<>();
        int n = nums.length;
        int right = 0;
        int distinct = new HashSet<>(
            Arrays.asList(Arrays.stream(nums).boxed().toArray(Integer[]::new))
        ).size();

        for (int left = 0; left < n; left++) {
            if (left > 0) {
                int remove = nums[left - 1];
                cnt.put(remove, cnt.get(remove) - 1);
                if (cnt.get(remove) == 0) {
                    cnt.remove(remove);
                }
            }
            while (right < n && cnt.size() < distinct) {
                int add = nums[right];
                cnt.put(add, cnt.getOrDefault(add, 0) + 1);
                right++;
            }
            if (cnt.size() == distinct) {
                res += (n - right + 1);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: O(n²) ➜ O(n) | Sliding Window |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2799_CountCompleteSubarraysInAnArray_Approach2.java`](./Solution2799_CountCompleteSubarraysInAnArray_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an array `nums` and we need to find the number of subarrays in it which consist of the same number of distinct elements as the entire `nums` array.
- **For example :** for `nums = [1,3,1,2,2]`
    - The number of distinct elements in the array are `[1, 2, 3]`.
    - So we need to find the **number of subarrays** with **exactly 3 distinct** elements.
    - Therefore →

- Therefore the number of subarrays with **3 distinct elements** are `4`.
---
**💡 Approach 1 → Using Two Pointers**

- We first count the **number of distinct elements** in the `nums` array by using

- This works as unordered_set **stores unique elements only**, so the **size of a set** containing all the elements of `nums` is the number of distinct elements in `nums`.
- We then use two pointers `i` and `j` to traverse through `nums` and count the number of distinct elements in each subarray by maintaining a temporary `unordered_set` or map while looping.
- Lastly we return the **number of subarrays** with `k` distinct elements.
- **🕒 Time Complexity →** $$O(n^2)$$
---
**🛠️ Brute Force Implementation**

---
**🚀 Approach 2 → Using Sliding Window**

- Similar to the first approach we firstly calculate the number of distinct elements in the `nums` array.
- We then traverse through `nums` and keep inserting the elements into our map.
- Whenever our map reaches size `k` or the number of distinct elements in the map are the same as the number of distinct elements in `nums`.
- We simply count `nums.size() - 1` into our result count as from index `i` till the end of the array, all possible subarrays will be distinct.
- **For example :** for `nums = [5, 1, 1, 3, 1, 1, 5]`

- Here when we achieve `3` distincts at index `3` we must observe that all the subarrays from index `3` to the end also have `3` distinct elements each.
- That is the 3 subarrays, `[5, 1, 1, 3, 1]`, `[5, 1, 1, 3, 1, 1]`, `[5, 1, 1, 3, 1, 1, 5]` have **3 distinct elements each**.
- We then keep removing elements from the `left` from `nums` to reduce the size of our current window while maintaining the count of number of distincts as `3`.
**Why do we keep reducing the window from left?**

- This is because while

- this is a valid subarray with `k` distinct elements.
- These are also subarrays **not starting** from index `0` which are valid such as →

- So inorder to count these subarrays not starting from index `0` we also need to keep reducing our window from the left.
- Lastly we return the count of the `nums.size() - 1` we accumulated throughout the traversal.
- **🕒 Time Complexity →** $$O(n)$$
---
**🚶‍♂️Example Walkthrough**

- For `nums = [1, 3, 1, 2, 2]` and `k = 3`:
  - Initialize `left = 0`, `res = 0`, `mpp = {}`
  - Iterate `i` from **0 to 4**:
    1. `i = 0`: add `1` → `mpp = {1:1}` (size 1) → **no full** window
    2. `i = 1`: add `3` → `mpp = {1:1, 3:1}` (size 2) → **no full** window
    3. `i = 2`: add `1` → `mpp = {1:2, 3:1}` (size 2) → **no full** window
    4. `i = 3`: add `2` → `mpp = {1:2, 3:1, 2:1}` (size 3 == k)
       - **while** `size == k`:
         - `res += 5 - 3 = 2` → `res = 2`
         - **remove** `nums[left] = 1` → `mpp = {1:1, 3:1, 2:1}`, `left = 1`
         - **still full** →
           - `res += 2` → `res = 4`
           - **remove** `nums[left]=3` → `mpp = {1:1, 2:1}`, `left = 2`
    5. `i = 4`: **add** `2` → `mpp = {1:1, 2:2}` (size 2) → **no full** window
  - **Return** `res = 4`
---
**💻 Sliding Window Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-complete-subarrays-in-an-array/solutions/6681749/)_

```java
import java.util.*;

public class Solution2799_CountCompleteSubarraysInAnArray_Approach2 {
    public int countCompleteSubarrays(int[] nums) {
        int k = (int) Arrays.stream(nums).distinct().count(), res = 0;
        for (int i = 0; i < nums.length; i++) {
            Set<Integer> st = new HashSet<>();
            for (int j = i; j < nums.length; j++) {
                st.add(nums[j]);
                if (st.size() == k) res++;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2799_CountCompleteSubarraysInAnArray_Approach3.java`](./Solution2799_CountCompleteSubarraysInAnArray_Approach3.java)

#### 📝 Explanation

**Please Note: The above code submission is for `dart` langugage**

----
----

---

**🧠 Intuition**

We are asked to count how many subarrays contain *all* the distinct elements present in the original array. This is similar to the **sliding window** or **substring with all unique characters** type of problem.

We notice that:
- Once a subarray starting at index `i` includes **all distinct elements**, any extension of this subarray to the right will also be valid.
- So, for every valid window ending at `j`, we can contribute `n - j` valid subarrays starting at `i`.

---

**⚙️ Approach**

1. **Count the total number of distinct elements** in `nums` using a `Set`.
2. For each starting index `i`:
   - Initialize a `Set` called `seen` to track the distinct elements in the current subarray.
   - Expand the subarray to the right until the `seen` set size equals `totalDistinct`.
   - When that happens:
     - All subarrays starting at `i` and ending at `j, j+1, ..., n-1` are valid.
     - So, increment the result by `n - j`.
     - Break early since extending further will only increase valid subarrays.

---

**📊 Complexity**

- **Time Complexity:** $$O(n^2)$$
  Outer loop runs `n` times, and in the worst case, the inner loop runs up to `n` times.
  However, early break after matching all distinct elements optimizes the runtime in practice.

- **Space Complexity:** $$O(n)$$
  We use a set `seen` to store distinct elements in a window.

---
 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-complete-subarrays-in-an-array/solutions/6682509/)_

```java
import java.util.*;

public class Solution2799_CountCompleteSubarraysInAnArray_Approach3 {
    public int countCompleteSubarrays(int[] nums) {
        Set<Integer> unique = new HashSet<>();
        for (int num : nums) unique.add(num);
        int totalDistinct = unique.size(), count = 0, n = nums.length;

        for (int i = 0; i < n; i++) {
            Set<Integer> seen = new HashSet<>();
            for (int j = i; j < n; j++) {
                seen.add(nums[j]);
                if (seen.size() == totalDistinct) {
                    count += n - j;
                    break;
                }
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2799_CountCompleteSubarraysInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2799_count_complete_subarrays_in_an_array/java/Solution2799_CountCompleteSubarraysInAnArray_Approach1Test.java)
- [`Solution2799_CountCompleteSubarraysInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2799_count_complete_subarrays_in_an_array/java/Solution2799_CountCompleteSubarraysInAnArray_Approach2Test.java)
- [`Solution2799_CountCompleteSubarraysInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2799_count_complete_subarrays_in_an_array/java/Solution2799_CountCompleteSubarraysInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
