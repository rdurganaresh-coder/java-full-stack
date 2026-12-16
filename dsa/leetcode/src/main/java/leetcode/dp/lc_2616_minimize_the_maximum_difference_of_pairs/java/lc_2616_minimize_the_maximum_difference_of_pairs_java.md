<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2616 — Minimize the Maximum Difference of Pairs

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2616** | 🟡 Medium | Array, Binary Search, Dynamic Programming, Greedy, Sorting | [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1.java`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1.java) · [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2.java`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2.java) · [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3.java`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimize-the-maximum-difference-of-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `p`. Find `p` pairs of indices of `nums` such that the **maximum** difference amongst all the pairs is **minimized**. Also, ensure no index appears more than once amongst the `p` pairs.

Note that for a pair of elements at the index `i` and `j`, the difference of this pair is `|nums[i] - nums[j]|`, where `|x|` represents the **absolute** **value** of `x`.

Return _the**minimum** **maximum** difference among all _`p` _pairs._ We define the maximum of an empty set to be zero.

**Example 1:**
    
    
    **Input:** nums = [10,1,2,7,1,3], p = 2
    **Output:** 1
    **Explanation:** The first pair is formed from the indices 1 and 4, and the second pair is formed from the indices 2 and 5. 
    The maximum difference is max(|nums[1] - nums[4]|, |nums[2] - nums[5]|) = max(0, 1) = 1. Therefore, we return 1.
    

**Example 2:**
    
    
    **Input:** nums = [4,2,1,2], p = 1
    **Output:** 0
    **Explanation:** Let the indices 1 and 3 form a pair. The difference of that pair is |2 - 2| = 0, which is the minimum we can attain.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= p <= (nums.length)/2`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1.java`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1.java)

```java
import java.util.*;

public class Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1 {
    // Find the number of valid pairs by greedy approach
    private int countValidPairs(int[] nums, int threshold) {
        int index = 0, count = 0;
        while (index < nums.length - 1) {
            // If a valid pair is found, skip both numbers.
            if (nums[index + 1] - nums[index] <= threshold) {
                count++;
                index++;
            }
            index++;
        }
        return count;
    }

    public int minimizeMax(int[] nums, int p) {
        Arrays.sort(nums);
        int n = nums.length;
        int left = 0, right = nums[n - 1] - nums[0];

        while (left < right) {
            int mid = left + (right - left) / 2;

            // If there are enough pairs, look for a smaller threshold.
            // Otherwise, look for a larger threshold.
            if (countValidPairs(nums, mid) >= p) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: Binary Search on Answer |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2.java`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2.java)

#### 📝 Explanation

**📝 Pre - Requisite To This Solution**

- If anyone reading this is **new** / **wants to revise** **binary search** or **binary search on answer**, I'd recommend them to quickly check out this blog which is like a **5 - 10 minute read** which will quickly take you over binary search & its types.
- [All About Binary Search & Its Types](https://leetcode.com/discuss/post/6595669/all-about-binary-search-by-leadingtheaby-bdch/)
---
**🚀 Using Binary Search on Answer**

- Our goal here is to find the `p-th` **smallest difference** between any pair of elements from the array `nums` and return that.
-  We basically start our binary search by taking the **maximum and minimum range of differences** possible.
---
**🤔 What are the ranges of difference?**

- **Lower Range :** As we're looking for the absolute difference here between pairs so the **lowest** possible result **cannot be negative**. Therefore the lower range is **0**.
- **Upper Range :** The **upper range / highest absolute difference** possible here is simply the difference between the **largest** element and the **smallest** element.
---
**🔍 How do we find the p`th smallest difference?**

- Technically we can use binary search on answer here, where :
- `left` **:** **Lower range** (mentioned above)
- `right` **:** **Upper range** (mentioned above)
- `mid` **:** The difference we're currently checking to be the **p'th smallest** in the array.
- Now we don't know what the position of `mid` is out of all the pair differences so we basically look for the **number of pairs** (stored in the variable `pairs`) with difference `< mid`.
- How do we look for the position of `mid`?
- We start by sorting the array and as we've sorted the array now, so the **minimum difference possible** between a pair would be between **adjacent elements** (elements far away have a **larger difference** in a sorted array).
- So we can just simply sort the array and look for **adjacent elements** with **difference** `<= mid`
- If we get to know the number of pairs with difference `<= mid`, we can determine what position the pair difference `mid` has out of all the possible pair differences.
- As we need to return the **p-th smallest difference** so the **2** possible cases here are :
1. `pairs < p`, there are **fewer** than `p` valid pairs, so **increase** `left` to `mid + 1`.
    - This will **increase** the value of `mid` on the next traversal so **more pair differences** will be counted as valid.
2. `pairs >= p`, there are **more** than `p` valid pairs, so **decrease** `right` to `mid`.
    - This will **decrease** the value of `mid` on the next traversal so **lesser pair differences** will be counted as valid.
- We simply continue our binary search using these updations until we reach the case `left == right` and then return that `left` at the end.
---
**🚶‍♂️ Example Walkthrough**

- Take `nums = [3, 4, 2, 3, 2, 1, 2]` and `p = 3`.
1. **Sort the array** to get : `[1, 2, 2, 2, 3, 3, 4]`
2. **Initial bounds :** `left = 0`, `right = 4 - 1 = 3`
- **Iteration 1** (`mid = 1`) :
    - **Pairs formed :** `(1, 2)`, `(2, 2)`, `(3, 3)` → **3 pairs** → set `right = 1`.
    - This looks like :

- Note that we haven't counted some adjacent differences as we basically **skip a step** ahead (`++i`) everytime we find a **valid pair**.
- **Iteration 2** (`mid = 0`) :
    - **Pairs formed :** `(2, 2)`, `(3, 3)` → 2 pairs → set `left = 1`.
    - This looks like :

- As `left == right` so we return the current `left` which is **1**.

| Iteration | Left | Right | Mid | Pairs (≤ Mid) | Action                                                                               |
|-----------|------|-------|-----|---------------|--------------------------------------------------------------------------------------|
| 1         | 0    | 3     | 1   | 3             | `pairs (3) ≥ p`(3) → `right = mid`(1)                                                |
| 2         | 0    | 1     | 0   | 2             | `pairs (2) < p`(3) → `left = mid + 1`(1)                                             |

- Now `left == right == 1`, so **answer = 1**.
---
**😇 What if you were unable to solve this problem / don't understand the solution?**

- This is honestly **not the best problem to start binary search on answer** with as its pretty un-intuitive for beginners.
- Kindly check out some other problems which will make this problem seem **much simpler and intuitive**.
    - **1️⃣ Problem 1 :** [House Robber IV](https://leetcode.com/problems/house-robber-iv/description/) → [Its Solution](https://leetcode.com/problems/house-robber-iv/solutions/6537429/4-lines-binary-search-c-python-java-go-j-0kdt/)
    - **2️⃣ Problem 2 :** [Maximum Candies Allocated to K Children](https://leetcode.com/problems/maximum-candies-allocated-to-k-children/description/)
    - **3️⃣ Problem 3 :** [Maximum Number of Tasks You Can Assign](https://leetcode.com/problems/maximum-number-of-tasks-you-can-assign/description/) → [Beginner Friendly Visual Solution](https://leetcode.com/problems/maximum-number-of-tasks-you-can-assign/solutions/6703695/binary-search-greedy-with-images-example-s44s/)
- Again the blog I'd posted earlier : [Binary Search & Its Types](https://leetcode.com/discuss/post/6595669/all-about-binary-search-by-leadingtheaby-bdch/)
- Has a bunch of problems which you should kindly try to go through if possible.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-difference-of-pairs/solutions/6833834/)_

```java
import java.util.*;

public class Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2 {
    public int minimizeMax(int[] nums, int p) {
        if (p == 0) return 0;
        Arrays.sort(nums);
        int n = nums.length, left = 0, right = nums[n-1] - nums[0];
        while (left < right) {
            int mid = left + (right - left) / 2, pairs = 0;
            for (int i = 1; i < n; i++) {
                if (nums[i] - nums[i-1] <= mid) {
                    pairs++;
                    i++;
                }
            }
            if (pairs >= p) right = mid;
            else left = mid + 1;
        }
        return left;
    }
}
```

### 💡 Approach 3: CPP / JAVA / PYTHON ||🫅Binary Search ||👍100% beats ||😊easy to understand — [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3.java`](./Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3.java)

#### 📝 Explanation

**🫅FOR CPP🫅**

**Intuition**

The problem requires minimizing the maximum absolute difference between `p` pairs in the array. Since we're picking `p` non-overlapping pairs, our goal is to find the smallest value such that we can form at least `p` such valid pairs.

The intuition is to sort the array first so that adjacent elements have the smallest difference, making it easier to form valid pairs. Then we can use **binary search** on the maximum allowed difference to find the minimum possible value that satisfies the constraint.

---
**Approach**

1. **Sort the array** to allow pairing adjacent elements for minimal differences.
2. Use **binary search** on the answer:
   - The range is from `-1` to `1e9+7` (since the differences can be large).
   - For each mid value in binary search:
     - Try to greedily form as many non-overlapping valid pairs as possible (difference ≤ mid).
     - If the number of such pairs ≥ `p`, it means we can try for a smaller `mid`, so update the `hi`.
     - Otherwise, update `lo` to search in the higher half.
3. Finally, return the lowest `hi` value that allowed us to make `p` pairs.

---
**Complexity**

- **Time complexity:** $$O(n \log M)$$
  Where `n` is the size of the array and `M` is the maximum difference (≈ 1e9). Sorting takes $$O(n \log n)$$ and binary search runs $$O(\log M)$$ times with each iteration checking all elements ($$O(n)$$).

- **Space complexity:** $$O(1)$$
  No extra space is used apart from variables for indexing and counting.

---
**✅ C++ Code**

---
**🫅FOR JAVA🫅**

**Intuition**

The goal is to form `p` non-overlapping pairs from the array such that the **maximum absolute difference** in each pair is minimized.

To achieve this, we observe:
- Sorting the array helps us to consider the smallest differences first (adjacent elements).
- We can then use **binary search** to find the smallest possible maximum difference that allows at least `p` valid pairs.

---

**Approach**

1. **Sort** the array to align similar elements and minimize pair differences.
2. Use **binary search** between 0 and the maximum difference (e.g. `10^9`).
3. For each mid in the binary search:
   - Try to count how many pairs you can form such that each pair’s difference is ≤ `mid`.
   - If you can form at least `p` such pairs, try a smaller value.
   - Else, try a larger value.
4. Return the minimum maximum difference that satisfies the requirement.

---
**Complexity**

- **Time complexity:** $$O(n \log M)$$
  - Sorting: $$O(n \log n)$$
  - Binary search: $$O(\log M)$$ with $$O(n)$$ per check.
  - `M` is the difference range (up to $$10^9$$).
- **Space complexity:** $$O(1)$$
  No extra space is used except a few variables.
---

**Java Code**

---
**🫅FOR PYTHON🫅**

**Intuition**

The goal is to form `p` non-overlapping pairs in the array such that the **maximum absolute difference** in each pair is minimized.

We observe:
- Sorting the array allows us to pair similar elements together.
- Using **binary search** over the possible value range helps efficiently minimize the maximum difference.

---

**Approach**

1. **Sort** the array to bring close values together.
2. Perform **binary search** on the possible maximum difference (from 0 to a large number, like \(10^9\)).
3. For each `mid` value during binary search:
   - Try forming as many valid non-overlapping pairs as possible where difference ≤ `mid`.
   - If number of such pairs ≥ `p`, then reduce the range to look for smaller possible difference.
   - Otherwise, increase the range.
4. Return the minimum maximum difference that allows forming `p` such pairs.

---
**Complexity**

- **Time complexity:** $$O(n \log M)$$
  - Sorting: $$O(n \log n)$$
  - Binary search with $$O(n)$$ check per step
- **Space complexity:** $$O(1)$$
  Only constant extra space used

---
**Code (Python)**

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-difference-of-pairs/solutions/6838110/)_

```java
import java.util.*;

public class Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3 {
    public int minimizeMax(int[] v, int p) {
        Arrays.sort(v); // Sort to ensure smallest differences come first
        int n = v.length;
        int lo = -1, hi = (int)1e9 + 7;

        while (lo < hi - 1) {
            int mid = lo + (hi - lo) / 2;
            int count = 0;

            for (int i = 1; i < n; i++) {
                if (v[i] - v[i - 1] <= mid) {
                    count++;
                    i++; // Skip next to ensure non-overlapping
                }
            }

            if (count >= p) {
                hi = mid;
            } else {
                lo = mid;
            }
        }

        return hi;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2616_minimize_the_maximum_difference_of_pairs/java/Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach1Test.java)
- [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2616_minimize_the_maximum_difference_of_pairs/java/Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach2Test.java)
- [`Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2616_minimize_the_maximum_difference_of_pairs/java/Solution2616_MinimizeTheMaximumDifferenceOfPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
