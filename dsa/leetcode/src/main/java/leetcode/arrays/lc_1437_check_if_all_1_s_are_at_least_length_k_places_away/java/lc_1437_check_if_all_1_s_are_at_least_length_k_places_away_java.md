<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1437 — Check If All 1's Are at Least Length K Places Away

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1437** | 🟢 Easy | Array | [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1.java`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1.java) · [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2.java`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2.java) · [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3.java`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an binary array `nums` and an integer `k`, return `true` _if all_`1` _'s are at least_`k` _places away from each other, otherwise return_`false`.

**Example 1:**

![](./images/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away_img1.png)
    
    
    **Input:** nums = [1,0,0,0,1,0,0,1], k = 2
    **Output:** true
    **Explanation:** Each of the 1s are at least 2 places away from each other.
    

**Example 2:**

![](./images/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away_img2.png)
    
    
    **Input:** nums = [1,0,0,1,0,1], k = 2
    **Output:** false
    **Explanation:** The second 1 and third 1 are only one apart from each other.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= k <= nums.length`
  * `nums[i]` is `0` or `1`

---

## ☕ Java Solutions

### 💡 Approach 1: ⚡️Solution of the Day || 🎯99.99% Beats || ✅ Step by Step Explanation — [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1.java`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1.java)

#### 📝 Explanation

**Intuition**

- Two `1`s must be separated by at least `k` zeros.
- That means:

So the intuition is:

- Keep track of the last position where a `1` was found.

- Every time a new `1` appears, check if the gap satisfies the requirement.

- If the gap is too small, the condition fails.

This is simply a **single pass** comparison of distances between consecutive `1`s.

**Approach**

The function checks whether all `1`s in the binary array nums are at least `k` places apart.

To do this, it:

1. Scans the array from left to right.

1. Records the index of the previous `1` found.

1. For each new `1` encountered, it computes the distance `(i − previous_index − 1)`.

1. If the distance is less than `k`, it returns `false`.

1. Otherwise, it updates `previous_index` and continues scanning.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

**✅ Summary**

| Aspect               | Explanation                                                    |
| -------------------- | -------------------------------------------------------------- |
| **Problem**          | Check if all `1`s in the array are at least `k` apart          |
| **Approach**         | Track previous index of `1`, verify distance for every new `1` |
| **Intuition**        | Consecutive `1`s must have at least `k` zeros between them     |
| **Time Complexity**  | O(n)                                                           |
| **Space Complexity** | O(1)

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/solutions/7353642/)_

```java
import java.util.*;

public class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1 {
    public boolean kLengthApart(int[] nums, int k) {
        int lastIndex = -1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 1) {
                if (lastIndex != -1 && i - lastIndex - 1 < k) {
                    return false;
                }
                lastIndex = i;
            }
        }

        return true;
    }
}
```

### 💡 Approach 2: Check i-last-1<k if s[i]==1||beats 100% — [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2.java`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A fairely easy question, just check `i-last-1<k if s[i]==1` where `last` is the last position for `s[last]==1`.

It's to note if `distance=|i-j|`, there are `distance-1` positions between i  & j.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|` & initialize `last` with a negative number with large absolute value, say 1e9, such that `i-last-1>=k` for the 1st i with `s[i]==1`
2. Use a loop to check:

3. If the loop is through, no 2 1's have distance+1<k return true
4. Add a Python code
5. Add a Java code
6. Add a Rust code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 0ms|Java 1ms|Rust 0ms**

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/solutions/7353666/)_

```java
import java.util.*;

public class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2 {
    public boolean kLengthApart(int[] nums, int k) {
        final int n=nums.length;
        int last=-100000000;
        for(int i=0; i<n; i++){
            if (nums[i]==1){
                if (i-last-1<k) return false;
                last=i;
            }
        }
        return true;
        
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3.java`](./Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3.java)

#### 📝 Explanation

----
---

---
---

**Intuition**

We need to verify if all `1`s in the binary array are at least `k` distance apart.
That means: for every pair of consecutive `1`s, there should be at least `k` zeros between them.

We can simply keep track of the last seen position of a `1` and check if the gap between consecutive ones violates the rule.

---

**Approach**

1. Initialize a variable `lastOccured = -1` to store the index of the last `1`.
2. Traverse the array:

   * When we encounter a `1`:

     * If it’s the first one, update `lastOccured = i`.
     * Otherwise, compute the gap as `i - lastOccured - 1`.
     * If `gap < k`, return `false` immediately.
     * Update `lastOccured = i`.
3. If the loop completes without violations, return `true`.

This ensures a **single-pass O(n)** scan with constant extra space.

---

**Complexity**

* **Time Complexity:** ( O(n) ) — single traversal through the array.
* **Space Complexity:** ( O(1) ) — only one variable used.

---

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/solutions/7354200/)_

```java
import java.util.*;

public class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3 {
  bool kLengthApart(List<int> nums, int k) {
 int lastOccured = -1;
 for(int i= 0 ; i < nums.length; i++){
    if(nums[i] == 1){
        if(lastOccured == -1){
            lastOccured = i;
            continue;
        }
            int gap = i - lastOccured - 1;
            if( gap < k) return false;
            lastOccured = i;
    }
 } 

    return true;
      }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away/java/Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1Test.java)
- [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away/java/Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2Test.java)
- [`Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1437_check_if_all_1_s_are_at_least_length_k_places_away/java/Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
