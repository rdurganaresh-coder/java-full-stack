<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #274 — H-Index

### *Arrays, Hashing & Greedy · Array, Sorting, Counting Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#274** | 🟡 Medium | Array, Sorting, Counting Sort | [`Solution0274_HIndex_Approach1.java`](./Solution0274_HIndex_Approach1.java) · [`Solution0274_HIndex_Approach2.java`](./Solution0274_HIndex_Approach2.java) | [Open Problem](https://leetcode.com/problems/h-index/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `citations` where `citations[i]` is the number of citations a researcher received for their `i^th` paper, return _the researcher's h-index_.

According to the [definition of h-index on Wikipedia](https://en.wikipedia.org/wiki/H-index): The h-index is defined as the maximum value of `h` such that the given researcher has published at least `h` papers that have each been cited at least `h` times.

**Example 1:**
    
    
    **Input:** citations = [3,0,6,1,5]
    **Output:** 3
    **Explanation:** [3,0,6,1,5] means the researcher has 5 papers in total and each of them had received 3, 0, 6, 1, 5 citations respectively.
    Since the researcher has 3 papers with at least 3 citations each and the remaining two with no more than 3 citations each, their h-index is 3.
    

**Example 2:**
    
    
    **Input:** citations = [1,3,1]
    **Output:** 1
    

**Constraints:**

  * `n == citations.length`
  * `1 <= n <= 5000`
  * `0 <= citations[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】2 solutions - Counting and Sorting — [`Solution0274_HIndex_Approach1.java`](./Solution0274_HIndex_Approach1.java)

#### 📝 Explanation

**Intuition**

Counting or Sorting citation counts.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Solution 1**

The description says "The h-index is defined as the maximum value of `h` such that the given researcher has published at least `h` papers that have each been cited at least `h` times."

---

⭐️ Points

We will find...

1. the maximum value of `h`
2. the researcher has at least `h` papers
3. the papers were cited at least `h` times

For example, if a researcher has an h-index of `3`, it means they have `3` papers that have each been cited at least `3` times.

---

We have `5` papers. Let's group the number of papers based on their citation counts.

Indices are citation times. In the end,

For example, we have one paper cited `0` times, `1` time and `3` times. We have two papers cited `5` times.

We can include `6` times into `5` times. Since we have only `5` papers, the highest value of `h` should be `5`, so there’s no need to count citation times beyond `5` precisely. The description says "at least", so `6` times is "at least" more than `5` times.

The next step is to get maximum value of `h`, let's iteration through `citation_buckets` from the end. Indices are number of citations, so **if cumulative papers are greater than or equal to index number, that is h_index that meets 3 conditions above.**

At index `2`, `1` and `0`, seems like we find `h_index` but **they are not index == number of papers and even if they are eqaul, they are not maximum because we had already `3` as h-index. That's why we iterate through from the end.**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. Initialize Variables**

- **papers**: Calculate the total number of papers by getting the length of the `citations` list.
- **citation_buckets**: Create an array of size `papers + 1` initialized to zero. This array will count the number of papers that fall into different citation categories.

**2. Populate Citation Buckets**

- **Iterate through each citation count in the `citations` list**.
- For each citation, **determine the appropriate bucket index**:
  - Use `min(citation, papers)` to ensure that if a citation count exceeds the total number of papers, it counts towards the highest bucket (which is `papers`).
- **Increment the corresponding bucket in `citation_buckets`** to keep track of how many papers have that citation count.

**3. Calculate the h-index**

- **Initialize a variable `cumulative_papers` to zero**. This variable will track the cumulative count of papers with citations greater than or equal to the current h-index candidate.
- **Loop through `h_index` from `papers` down to `0`**:
  - For each `h_index`, **add the count of papers in the current bucket** (`citation_buckets[h_index]`) to `cumulative_papers`.
  - **Check if `cumulative_papers` is greater than or equal to `h_index`**. If so, **return `h_index`** as it represents the maximum h-index for which the condition is satisfied.

**4. Return 0 if no h-index Found**

- **If the loop completes without finding a valid h-index**, return `0`, indicating that the researcher does not meet the criteria for any h-index.

---

**Solution 2**

**Sorting the citations**

First, we sort the citation counts in ascending order. After sorting, the array becomes: `[0, 1, 3, 5, 6]`.

**Calculating the h-index**

Next, we check the condition by looking at each paper’s position (index). Specifically, we check if the citation count is greater than or equal to the number of papers that come after it (`n - i`).

In a nutshell, `n - i` represents the number of papers that have been cited more than the current citation value.

At this point, the condition holds for the first time, so the h-index is `n - i = 3`.

**Why is the first valid condition the answer?**

The first time the condition `citation >= n - i` holds is the maximum h-index. This is because it indicates that the paper has been cited more times than the number of papers that follow, and it’s impossible to satisfy this condition for larger indexes.

if we continue the example above...

**Another Example**

After sorting, the array becomes: `[3, 4, 5, 8, 10]`.
Let’s check the condition `citation >= n - i` for each step.

In this case, the h-index is `n - i = 4`.

---

**Complexity**

- Time complexity: $$O(nlogn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(sort)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**⭐️ Subscribe URL**

**⭐️ Related question**

**76 - Minimum Window Substring**

_Explanation source: [original post](https://leetcode.com/problems/h-index/solutions/6743916/)_

```java
import java.util.*;

public class Solution0274_HIndex_Approach1 {
    public int hIndex(int[] citations) {
        int papers = citations.length;
        int[] citationBuckets = new int[papers + 1];

        for (int citation : citations) {
            citationBuckets[Math.min(citation, papers)]++;
        }

        int cumulativePapers = 0;
        for (int hIndex = papers; hIndex >= 0; hIndex--) {
            cumulativePapers += citationBuckets[hIndex];
            if (cumulativePapers >= hIndex) {
                return hIndex;
            }
        }
        return 0;        
    }
}
```

### 💡 Approach 2: ✅ Simplest Soution [100%] | Python, C++, Java, JavaScript — [`Solution0274_HIndex_Approach2.java`](./Solution0274_HIndex_Approach2.java)

#### 📝 Explanation

**Intuition ✅**

We are trying to find a number h such that the researcher has at least h papers that each got h or more citations.

Think of it like this:

“If I have 3 papers that each got at least 3 citations, then my h-index is at least 3.”

**Approach 📌**

Let’s take a small example:

citations = `[3, 0, 6, 1, 5]`
If we sort it, we get:

sorted_array = `[0, 1, 3, 5, 6]`
Now, start checking from the right (highest citations):

- 6 → yes (that’s 1 paper with ≥1 citation) → `h = 1`

- 5 → yes (2 papers with ≥2) → `h = 2`

- 3 → yes (3 papers with ≥3) → `h = 3`

- 1 → no (only 3 papers with ≥4)

So the answer is `3`, because we have `3` papers with at least `3` citations each.

**Complexity 📊**

- Time complexity:
Time Complexity: $$O(n log n)$$ – because of sorting.

- Space complexity:
Space Complexity: $$O(1)$$ – constant extra space (ignoring sort’s internal space).

**Code 🧮**

_Explanation source: [original post](https://leetcode.com/problems/h-index/solutions/6652912/)_

```java
import java.util.*;

public class Solution0274_HIndex_Approach2 {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int h_index = 0;
        for (int i = citations.length - 1; i >= 0; i--) {
            if (citations[i] > h_index)
                h_index++;
            else
                break;
        }
        return h_index;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0274_HIndex_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0274_h_index/java/Solution0274_HIndex_Approach1Test.java)
- [`Solution0274_HIndex_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0274_h_index/java/Solution0274_HIndex_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
