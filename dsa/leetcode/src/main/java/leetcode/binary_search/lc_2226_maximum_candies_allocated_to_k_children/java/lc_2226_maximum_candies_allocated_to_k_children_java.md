<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2226 — Maximum Candies Allocated to K Children

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2226** | 🟡 Medium | Array, Binary Search | [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach1.java`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach1.java) · [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach2.java`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach2.java) · [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach3.java`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-candies-allocated-to-k-children/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `candies`. Each element in the array denotes a pile of candies of size `candies[i]`. You can divide each pile into any number of **sub piles** , but you **cannot** merge two piles together.

You are also given an integer `k`. You should allocate piles of candies to `k` children such that each child gets the **same** number of candies. Each child can be allocated candies from **only one** pile of candies and some piles of candies may go unused.

Return _the**maximum number of candies** each child can get._

**Example 1:**
    
    
    **Input:** candies = [5,8,6], k = 3
    **Output:** 5
    **Explanation:** We can divide candies[1] into 2 piles of size 5 and 3, and candies[2] into 2 piles of size 5 and 1. We now have five piles of candies of sizes 5, 5, 3, 5, and 1. We can allocate the 3 piles of size 5 to 3 children. It can be proven that each child cannot receive more than 5 candies.
    

**Example 2:**
    
    
    **Input:** candies = [2,5], k = 11
    **Output:** 0
    **Explanation:** There are 11 children but only 7 candies in total, so it is impossible to ensure each child receives at least one candy. Thus, each child gets no candy and the answer is 0.
    

**Constraints:**

  * `1 <= candies.length <= 10^5`
  * `1 <= candies[i] <= 10^7`
  * `1 <= k <= 10^12`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach1.java`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach1.java)

```java
import java.util.*;

public class Solution2226_MaximumCandiesAllocatedToKChildren_Approach1 {

    public int maximumCandies(int[] candies, long k) {
        // Find the maximum number of candies in any pile
        int maxCandiesInPile = 0;
        for (int i = 0; i < candies.length; i++) {
            maxCandiesInPile = Math.max(maxCandiesInPile, candies[i]);
        }

        // Set the initial search range for binary search
        int left = 0;
        int right = maxCandiesInPile;

        // Binary search to find the maximum number of candies each child can get
        while (left < right) {
            // Calculate the middle value of the current range
            int middle = (left + right + 1) / 2;

            // Check if it's possible to allocate candies so that each child gets 'middle' candies
            if (canAllocateCandies(candies, k, middle)) {
                // If possible, move to the upper half to search for a larger number
                left = middle;
            } else {
                // Otherwise, move to the lower half
                right = middle - 1;
            }
        }

        return left;
    }

    private boolean canAllocateCandies(
        int[] candies,
        long k,
        int numOfCandies
    ) {
        // Initialize the total number of children that can be served
        long maxNumOfChildren = 0;

        // Iterate over all piles to calculate how many children each pile can serve
        for (int pileIndex = 0; pileIndex < candies.length; pileIndex++) {
            maxNumOfChildren += candies[pileIndex] / numOfCandies;
        }

        return maxNumOfChildren >= k;
    }
}
```

### 💡 Approach 2: ✔️ Binary Search | Python | C++ | Java | JS | Go | C# | Swift — [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach2.java`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the **maximum number of candies** we can give to each of k children. Since we can divide piles but can't merge them, and we're looking for a maximum value, this is a perfect candidate for **binary search**.

**Approach**

**Binary Search Setup**

  - `left = 1`: Minimum possible candies per child (if possible)
  - `right = max(candies)`: Maximum possible candies per child (limited by the largest pile)
  - `result = 0`: Variable to store our current best answer
**Binary Search Process**

  - For each middle value `mid`, calculate how many children can receive `mid` candies
  - This is done by summing up `pile / mid` for each pile
  - If we can satisfy at least `k` children, update our `result` to `mid` and search for larger values
  - Otherwise, search for smaller values

**Complexity**

- Time complexity: `O(n * log(m))`
    - `n` is the length of the candies array
    - `m` is the maximum value in the candies array

- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-candies-allocated-to-k-children/solutions/6534126/)_

```java
import java.util.*;

public class Solution2226_MaximumCandiesAllocatedToKChildren_Approach2 {
    public int maximumCandies(int[] candies, long k) {
        int left = 1, right = 10_000_000;
        int result = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long childrenCount = 0;

            for (int candy : candies) {
                childrenCount += candy / mid;
            }

            if (childrenCount >= k) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach3.java`](./Solution2226_MaximumCandiesAllocatedToKChildren_Approach3.java)

#### 📝 Explanation

---

**Intuition**

The problem requires us to distribute candies among `k` children such that each child gets the same number of candies, and we want to maximize this number.

To solve this efficiently, we can use **binary search** on the number of candies each child receives. The minimum possible candies per child is `1`, and the maximum is determined by the **largest pile**.

---

**Approach**

1. **Binary Search Setup**:
   - The **search range** is `[1, max(candies)]`.
   - If the total number of candies is **less than `k`**, we immediately return `0`, as it's impossible to distribute at least one candy per child.

2. **Binary Search Execution**:
   - We pick a middle value `mid` and check whether it's possible to distribute **at least `k`** candies per child (`canDistribute` function).
   - If possible, move the **left boundary (`left = mid + 1`)** to search for a higher possible value.
   - Otherwise, move the **right boundary (`right = mid - 1`)**.

3. **Checking Distribution** (`canDistribute` function):
   - We iterate over all candy piles and count how many children can be served if each child gets `mid` candies.
   - If we can serve `k` children or more, return `true`, otherwise return `false`.

---

**Complexity**

- **Time Complexity**:
  - The **binary search** runs in **O(log M)**, where `M` is the max pile size.
  - Checking distribution takes **O(N)**, where `N` is the number of candy piles.
  - **Total Complexity**: **O(N log M)**.

- **Space Complexity**: **O(1)** (No extra space used apart from variables).

---

---

------

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-candies-allocated-to-k-children/solutions/6534472/)_

```java
import java.util.*;

public class Solution2226_MaximumCandiesAllocatedToKChildren_Approach3 {
    public int maximumCandies(int[] candies, long k) {
        int left = 1, right = 0;
        for (int c : candies) right = Math.max(right, c); // Find max candy pile
        long total = 0;
        for (int c : candies) total += c;
        if (total < k) return 0; // Not enough candies

        int result = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canDistribute(candies, k, mid)) {
                result = mid;
                left = mid + 1; // Try larger value
            } else {
                right = mid - 1; // Reduce value
            }
        }

        return result;
    }

    private boolean canDistribute(int[] candies, long k, int val) {
        long count = 0; 
        for (int c : candies) {
            count += c / val;
            if (count >= k) return true;  
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2226_maximum_candies_allocated_to_k_children/java/Solution2226_MaximumCandiesAllocatedToKChildren_Approach1Test.java)
- [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2226_maximum_candies_allocated_to_k_children/java/Solution2226_MaximumCandiesAllocatedToKChildren_Approach2Test.java)
- [`Solution2226_MaximumCandiesAllocatedToKChildren_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2226_maximum_candies_allocated_to_k_children/java/Solution2226_MaximumCandiesAllocatedToKChildren_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
