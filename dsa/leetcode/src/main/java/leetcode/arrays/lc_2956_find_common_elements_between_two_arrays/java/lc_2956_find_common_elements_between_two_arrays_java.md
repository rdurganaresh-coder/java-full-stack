<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2956 — Find Common Elements Between Two Arrays

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2956** | 🟢 Easy | Array, Hash Table | [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach1.java`](./Solution2956_FindCommonElementsBetweenTwoArrays_Approach1.java) · [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach2.java`](./Solution2956_FindCommonElementsBetweenTwoArrays_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-common-elements-between-two-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` of sizes `n` and `m`, respectively. Calculate the following values:

  * `answer1` : the number of indices `i` such that `nums1[i]` exists in `nums2`.
  * `answer2` : the number of indices `i` such that `nums2[i]` exists in `nums1`.



Return `[answer1,answer2]`.

**Example 1:**

**Input:** nums1 = [2,3,2], nums2 = [1,2]

**Output:** [2,1]

**Explanation:**

![](./images/lc_2956_find_common_elements_between_two_arrays_img1.gif)

**Example 2:**

**Input:** nums1 = [4,3,2,3,1], nums2 = [2,2,5,2,3,6]

**Output:** [3,4]

**Explanation:**

The elements at indices 1, 2, and 3 in `nums1` exist in `nums2` as well. So `answer1` is 3.

The elements at indices 0, 1, 3, and 4 in `nums2` exist in `nums1`. So `answer2` is 4.

**Example 3:**

**Input:** nums1 = [3,4,2,3], nums2 = [1,5]

**Output:** [0,0]

**Explanation:**

No numbers are common between `nums1` and `nums2`, so answer is [0,0].

**Constraints:**

  * `n == nums1.length`
  * `m == nums2.length`
  * `1 <= n, m <= 100`
  * `1 <= nums1[i], nums2[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 💙💙 3 - Optimal  Solution || Hash Set ||💯 FULL Logic Explained with Visualization 💯 || 💙💙 — [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach1.java`](./Solution2956_FindCommonElementsBetweenTwoArrays_Approach1.java)

#### 📝 Explanation

---

**Intuition**

We want to quickly check which elements in one array exist in the other.
Using a hash set allows us to do **O(1) average time lookup**, so we can avoid nested loops and count the matches efficiently.

---

**Approach**

1. Build a hash set `s1` from `nums1` and a hash set `s2` from `nums2`.
2. Initialize two counters: `answer1` and `answer2`.
3. Loop through `nums1` and check if each element exists in `s2`. Increment `answer1` for each match.
4. Loop through `nums2` and check if each element exists in `s1`. Increment `answer2` for each match.
5. Return the results as a vector `[answer1, answer2]`.

---

**Complexity**

- Time complexity:
  Building sets: `O(n + m)`
  Counting matches: `O(n + m)`
  **Total:** `O(n + m)`

- Space complexity:
  Two sets storing unique elements → `O(n + m)`

---

**If this breakdown helped, don’t forget to upvote so others can also understand .**

_Explanation source: [original post](https://leetcode.com/problems/find-common-elements-between-two-arrays/solutions/7124033/)_

```java
import java.util.*;

public class Solution2956_FindCommonElementsBetweenTwoArrays_Approach1 {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {

        // Step 1: Build hash sets for fast presence checking
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) set1.add(num);

        Set<Integer> set2 = new HashSet<>();
        for (int num : nums2) set2.add(num);

        int answer1 = 0, answer2 = 0;

        // Step 2: Count how many elements in nums1 exist in nums2
        for (int num : nums1) {
            if (set2.contains(num)) {
                answer1++;
            }
        }

        // Step 3: Count how many elements in nums2 exist in nums1
        for (int num : nums2) {
            if (set1.contains(num)) {
                answer2++;
            }
        }

        // Step 4: Return the results as an array
        return new int[]{answer1, answer2};
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% 🔥 | Easy to Understand 💡 | Efficient ⚡ | 2 Approaches 🔄 — [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach2.java`](./Solution2956_FindCommonElementsBetweenTwoArrays_Approach2.java)

#### 📝 Explanation

---
**Approach 1**

---

**Intuition**

Looking at this problem, I need to count how many elements from nums1 exist in nums2, and vice versa. Two separate counts are needed - one for each direction. I'll iterate through each array and check membership in the other array.

**Approach**

I'm using two separate counting loops:
1. Initialize left counter to 0 (for nums1 elements in nums2)
2. Initialize right counter to 0 (for nums2 elements in nums1)
3. First loop through nums1:
   - For each element, check if it exists in nums2
   - If yes, increment left counter
4. Second loop through nums2:
   - For each element, check if it exists in nums1
   - If yes, increment right counter
5. Return both counts as a list [left, right]

The two passes ensure we count both directions of intersection independently.

**Complexity**

- Time complexity: $$O(n \cdot m)$$
  where n is the length of nums1 and m is the length of nums2. For each element in nums1, we check membership in nums2 (O(m)), and vice versa.

- Space complexity: $$O(1)$$
  We only use two counter variables regardless of input size (not counting the output list).

**Approach 2**

---

**Intuition**

Looking at this problem, I realized the previous approach was inefficient because checking membership in a list is O(n). Converting the arrays to sets first makes membership checks O(1) on average, which speeds things up significantly when dealing with larger arrays.

**Approach**

I'm using sets for efficient membership testing:
1. Convert nums1 to set1 for fast lookups
2. Convert nums2 to set2 for fast lookups
3. Count elements from nums1 that exist in set2:
   - Use a generator expression with sum()
   - For each x in nums1, check if x is in set2
   - Count 1 for each match
4. Count elements from nums2 that exist in set1:
   - Same approach in reverse direction
5. Return both counts as [left, right]

The set conversion is the key optimization - it trades some upfront space for much faster lookups.

**Complexity**

- Time complexity: $$O(n + m)$$
  where n is the length of nums1 and m is the length of nums2. Converting to sets takes O(n) + O(m), and counting with set membership checks is O(n) + O(m).

- Space complexity: $$O(n + m)$$
  We create two sets that store unique elements from both arrays, which in the worst case could be all elements.

_Explanation source: [original post](https://leetcode.com/problems/find-common-elements-between-two-arrays/solutions/7414610/)_

```java
import java.util.*;

public class Solution2956_FindCommonElementsBetweenTwoArrays_Approach2 {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int left = 0, right = 0;

        for (int i : nums1) {
            for (int j : nums2) {
                if (i == j) {
                    left++;
                    break;
                }
            }
        }

        for (int i : nums2) {
            for (int j : nums1) {
                if (i == j) {
                    right++;
                    break;
                }
            }
        }

        return new int[]{left, right};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2956_find_common_elements_between_two_arrays/java/Solution2956_FindCommonElementsBetweenTwoArrays_Approach1Test.java)
- [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2956_find_common_elements_between_two_arrays/java/Solution2956_FindCommonElementsBetweenTwoArrays_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
