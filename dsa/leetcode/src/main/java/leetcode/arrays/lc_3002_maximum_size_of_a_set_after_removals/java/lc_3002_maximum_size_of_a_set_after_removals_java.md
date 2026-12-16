<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3002 — Maximum Size of a Set After Removals

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3002** | 🟡 Medium | Array, Hash Table, Greedy | [`Solution3002_MaximumSizeOfASetAfterRemovals.java`](./Solution3002_MaximumSizeOfASetAfterRemovals.java) | [Open Problem](https://leetcode.com/problems/maximum-size-of-a-set-after-removals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2` of even length `n`.

You must remove `n / 2` elements from `nums1` and `n / 2` elements from `nums2`. After the removals, you insert the remaining elements of `nums1` and `nums2` into a set `s`.

Return _the**maximum** possible size of the set_ `s`.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,1,2], nums2 = [1,1,1,1]
    **Output:** 2
    **Explanation:** We remove two occurences of 1 from nums1 and nums2. After the removals, the arrays become equal to nums1 = [2,2] and nums2 = [1,1]. Therefore, s = {1,2}.
    It can be shown that 2 is the maximum possible size of the set s after the removals.
    

**Example 2:**
    
    
    **Input:** nums1 = [1,2,3,4,5,6], nums2 = [2,3,2,3,2,3]
    **Output:** 5
    **Explanation:** We remove 2, 3, and 6 from nums1, as well as 2 and two occurrences of 3 from nums2. After the removals, the arrays become equal to nums1 = [1,4,5] and nums2 = [2,3,2]. Therefore, s = {1,2,3,4,5}.
    It can be shown that 5 is the maximum possible size of the set s after the removals.
    

**Example 3:**
    
    
    **Input:** nums1 = [1,1,2,2,3,3], nums2 = [4,4,5,5,6,6]
    **Output:** 6
    **Explanation:** We remove 1, 2, and 3 from nums1, as well as 4, 5, and 6 from nums2. After the removals, the arrays become equal to nums1 = [1,2,3] and nums2 = [4,5,6]. Therefore, s = {1,2,3,4,5,6}.
    It can be shown that 6 is the maximum possible size of the set s after the removals.
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `1 <= n <= 2 * 10^4`
  * `n` is even.
  * `1 <= nums1[i], nums2[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 👉 Easy Beginner Friendly Java Solution 🚀📘 — [`Solution3002_MaximumSizeOfASetAfterRemovals.java`](./Solution3002_MaximumSizeOfASetAfterRemovals.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1. Take as many unique numbers as possible from nums1 (but max n/2).

2. Take as many unique numbers as possible from nums2 (but max n/2).

3. Add them together.

4. Finally, the answer is the smaller of:

   (unique from nums1 + unique from nums2)

   (all unique numbers in both arrays)

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Store uniques separately
Use three sets:

n1 → unique elements of nums1

n2 → unique elements of nums2

n → unique elements across both arrays

2. Count sizes

n1Unique = n1.size()

n2Unique = n2.size()

totalUnique = n.size()

3. Limit contribution from each array

From nums1, at most min(n1Unique, n/2) unique elements can survive.

From nums2, at most min(n2Unique, n/2) unique elements can survive.

So,

  ans = min(n1Unique, n/2) + min(n2Unique, n/2)

4. Ensure not to exceed total unique
Even if the sum is large, we can’t have more than totalUnique.
So the final answer is:

  return Math.min(ans, totalUnique);

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-size-of-a-set-after-removals/solutions/7248466/)_

```java
import java.util.*;

public class Solution3002_MaximumSizeOfASetAfterRemovals {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        int length = nums1.length;
        // ✅ Step 1: Store unique elements of nums1 and nums2
        Set<Integer> n1 = new HashSet<>();
        Set<Integer> n2 = new HashSet<>();
        Set<Integer> n = new HashSet<>();

        for(int i=0;i<length*2;i++){
            if(i<length){
                n1.add(nums1[i]);
                n.add(nums1[i]);
            }
            else{
                n2.add(nums2[i-length]);
                n.add(nums2[i-length]);
            }
        }

         // ✅ Step 2: Count unique numbers
        int n1Unique = n1.size();
        int n2Unique = n2.size();
        int totalUnique = n.size();

        int ans = 0;

         // ✅ Step 3: Each array can keep at most n/2 unique elements
        int fromNums1 = Math.min(unique1, n / 2);
        int fromNums2 = Math.min(unique2, n / 2);

        int ans = fromNums1 + fromNums2;

        // ✅ Step 4: Final answer can't exceed total unique numbers
        return Math.min(ans, totalUnique);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3002_MaximumSizeOfASetAfterRemovalsTest.java`](../../../../../../test/java/leetcode/arrays/lc_3002_maximum_size_of_a_set_after_removals/java/Solution3002_MaximumSizeOfASetAfterRemovalsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
