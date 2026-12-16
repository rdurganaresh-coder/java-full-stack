<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #275 — H-Index II

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#275** | 🟡 Medium | Array, Binary Search | [`Solution0275_HIndexIi_Approach1.java`](./Solution0275_HIndexIi_Approach1.java) · [`Solution0275_HIndexIi_Approach2.java`](./Solution0275_HIndexIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/h-index-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `citations` where `citations[i]` is the number of citations a researcher received for their `i^th` paper and `citations` is sorted in **non-descending order** , return _the researcher's h-index_.

According to the [definition of h-index on Wikipedia](https://en.wikipedia.org/wiki/H-index): The h-index is defined as the maximum value of `h` such that the given researcher has published at least `h` papers that have each been cited at least `h` times.

You must write an algorithm that runs in logarithmic time.

**Example 1:**
    
    
    **Input:** citations = [0,1,3,5,6]
    **Output:** 3
    **Explanation:** [0,1,3,5,6] means the researcher has 5 papers in total and each of them had received 0, 1, 3, 5, 6 citations respectively.
    Since the researcher has 3 papers with at least 3 citations each and the remaining two with no more than 3 citations each, their h-index is 3.
    

**Example 2:**
    
    
    **Input:** citations = [1,2,100]
    **Output:** 2
    

**Constraints:**

  * `n == citations.length`
  * `1 <= n <= 10^5`
  * `0 <= citations[i] <= 1000`
  * `citations` is sorted in **ascending order**.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Answer Using Binary Search  — [`Solution0275_HIndexIi_Approach1.java`](./Solution0275_HIndexIi_Approach1.java)

```java
import java.util.*;

public class Solution0275_HIndexIi_Approach1 {
    public int hIndex(int[] citations) 
    {
        int l=0;
        int h=citations.length-1;
        int n=citations.length;
        int ans=0;
        while(l<=h)
        {
            int mid=l+(h-l)/2;
            if(citations[mid]>=n-mid)
            {
                ans=n-mid;
                h=mid-1;
            }
            else
            {
                l=mid+1;
            }
        }
        return ans;
    }
//please upvote;
}
```

### 💡 Approach 2: Easiest Way to find H-Index (Java, C++)  🚀  — [`Solution0275_HIndexIi_Approach2.java`](./Solution0275_HIndexIi_Approach2.java)

#### 📝 Explanation

**Intuition**

The **h-index** represents the highest number \( h \) such that at least \( h \) papers have been cited at least \( h \) times.

Since the citations array is **sorted in ascending order**, we can efficiently find the h-index using **binary search** instead of iterating through all elements.

---

**Approach**

1. We define `left = 0` and `right = n - 1`, where `n` is the number of papers.
2. Perform **binary search**:
   - Find the middle index: `mid = left + (right - left) / 2`.
   - Check if `citations[mid]` is **greater than or equal to** `n - mid` (number of papers that have at least `citations[mid]` citations).
     - If **true**, move `right = mid - 1` (try for a higher h-index).
     - If **false**, move `left = mid + 1` (increase citation requirement).
3. The final h-index is given by `n - left`, representing the number of papers meeting the h-index condition.

---

**Complexity Analysis**

- **Time Complexity:** O(log n) (binary search).
- **Space Complexity:** O(1) (constant space).

---

**Example Walkthrough**

**Example 1**

**Input:** `citations = [0,1,3,5,6]`
**Process:**
- `mid = 2` → `citations[2] = 3`, check `3 >= 5 - 2 → true`, move `right = 1`.
- `mid = 0` → `citations[0] = 0`, check `0 >= 5 - 0 → false`, move `left = 1`.
- `mid = 1` → `citations[1] = 1`, check `1 >= 5 - 1 → false`, move `left = 2`.
- Loop exits, return `n - left = 5 - 2 = 3`.

**Output:** `3` ✅

---

_Explanation source: [original post](https://leetcode.com/problems/h-index-ii/solutions/6529821/)_

```java
import java.util.*;

public class Solution0275_HIndexIi_Approach2 {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int left = 0, right = n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Check if citations[mid] can be an h-index
            if (citations[mid] >= n - mid) {
                right = mid - 1; // Try for a larger h-index
            } else {
                left = mid + 1; // Increase citation count requirement
            }
        }

        // The number of papers with at least `n - left` citations
        return n - left; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0275_HIndexIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0275_h_index_ii/java/Solution0275_HIndexIi_Approach1Test.java)
- [`Solution0275_HIndexIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0275_h_index_ii/java/Solution0275_HIndexIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
