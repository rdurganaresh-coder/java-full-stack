<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1200 — Minimum Absolute Difference

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1200** | 🟢 Easy | Array, Sorting | [`Solution1200_MinimumAbsoluteDifference_Approach1.java`](./Solution1200_MinimumAbsoluteDifference_Approach1.java) · [`Solution1200_MinimumAbsoluteDifference_Approach2.java`](./Solution1200_MinimumAbsoluteDifference_Approach2.java) · [`Solution1200_MinimumAbsoluteDifference_Approach3.java`](./Solution1200_MinimumAbsoluteDifference_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-absolute-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of **distinct** integers `arr`, find all pairs of elements with the minimum absolute difference of any two elements.

Return a list of pairs in ascending order(with respect to pairs), each pair `[a, b]` follows

  * `a, b` are from `arr`
  * `a < b`
  * `b - a` equals to the minimum absolute difference of any two elements in `arr`



**Example 1:**
    
    
    **Input:** arr = [4,2,1,3]
    **Output:** [[1,2],[2,3],[3,4]]
    **Explanation:** The minimum absolute difference is 1. List all pairs with difference equal to 1 in ascending order.

**Example 2:**
    
    
    **Input:** arr = [1,3,6,10,15]
    **Output:** [[1,3]]
    

**Example 3:**
    
    
    **Input:** arr = [3,8,-10,23,19,-4,-14,27]
    **Output:** [[-14,-10],[19,23],[23,27]]
    

**Constraints:**

  * `2 <= arr.length <= 10^5`
  * `-10^6 <= arr[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Sort 🦉 — [`Solution1200_MinimumAbsoluteDifference_Approach1.java`](./Solution1200_MinimumAbsoluteDifference_Approach1.java)

#### 📝 Explanation

**Key Observation**

An optimal pair would always be an adjacent pair of values in the sorted array.
To solve the problem, we would simply sort the array and check every consecutive pair of values.

**Tip**

***Most of the time, if sorting the input does not complicate the problem, it's a good idea to sort it, see if that helps, and continue from there.***

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference/solutions/7524904/)_

```java
import java.util.*;

public class Solution1200_MinimumAbsoluteDifference_Approach1 {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        int minDiff = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length - 1; i ++) {
            minDiff = Math.min(minDiff, arr[i + 1] - arr[i]);
        }
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < arr.length - 1; i ++){
            if (arr[i + 1] - arr[i] == minDiff) {
                res.add(Arrays.asList(arr[i], arr[i + 1]));
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Optimized Sorting Approach with Simulation | O(NlogN) | O(1) — [`Solution1200_MinimumAbsoluteDifference_Approach2.java`](./Solution1200_MinimumAbsoluteDifference_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve this, we use an **Optimized Sorting Approach**.
Since we need the minimum difference between any two elements, the optimal strategy relies on the fact that the smallest difference always occurs between **adjacent elements in a sorted array**.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the array `arr` in ascending order.
2. Initialize `min_diff` to infinity.
3. Iterate through the sorted array to find the minimum difference between adjacent elements` arr[i+1] - arr[i]`.
4. Clear the result list if a smaller difference is found, or append to the list if the same minimum difference is found.

**Complexity**

- Time complexity:  $O(N \log N)$ due to sorting. The pass to collect pairs is linear $O(N)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$ ignoring the output list (or $O(\log N)$ for sorting stack)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference/solutions/7525170/)_

```java
import java.util.*;

public class Solution1200_MinimumAbsoluteDifference_Approach2 {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> result = new ArrayList<>();
        int minDiff = Integer.MAX_VALUE;
        
        for (int i = 0; i < arr.length - 1; i++) {
            int currentDiff = arr[i + 1] - arr[i];
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                result.clear();
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            } else if (currentDiff == minDiff) {
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            }
        }
        return result;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1200_MinimumAbsoluteDifference_Approach3.java`](./Solution1200_MinimumAbsoluteDifference_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have an array of unique integers and need to find all pairs with the smallest possible difference between them. At first glance, you might think about comparing every possible pair, but that would be too slow for large arrays.

**Key Insight:** The smallest difference between any two numbers in a sorted array will always occur between adjacent elements. Once we realize this, the problem becomes much simpler — we just need to scan through the sorted array once and look at consecutive elements.

---

Think about it like people standing in a line by height. The two people closest in height won't be at opposite ends of the line — they'll be standing right next to each other. Sorting arranges everyone from shortest to tallest, and then you just walk down the line comparing each person with their immediate neighbor.

> We sort the array first. Then we look at adjacent pairs and track the smallest difference we find. Whenever we see that same smallest difference again, we add that pair to our result.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Step-by-step:**
1. Sort: `[1, 2, 3, 4]`
2. Check differences:
   - Between 1 and 2: difference = 1
   - Between 2 and 3: difference = 1
   - Between 3 and 4: difference = 1
3. Minimum difference = 1
4. All adjacent pairs have difference 1

**Answer:** `[[1, 2], [2, 3], [3, 4]]`

**💠 **Example 2**

**Step-by-step:**
1. Already sorted: `[1, 3, 6, 10, 15]`
2. Check differences:
   - Between 1 and 3: difference = 2
   - Between 3 and 6: difference = 3
   - Between 6 and 10: difference = 4
   - Between 10 and 15: difference = 5
3. Minimum difference = 2
4. Only the first pair has difference 2

**Answer:** `[[1, 3]]`

**💠 **Example 3**

**Step-by-step:**
1. Sort: `[-14, -10, -4, 3, 8, 19, 23, 27]`
2. Check differences:
   - Between -14 and -10: difference = 4
   - Between -10 and -4: difference = 6
   - Between -4 and 3: difference = 7
   - Between 3 and 8: difference = 5
   - Between 8 and 19: difference = 11
   - Between 19 and 23: difference = 4
   - Between 23 and 27: difference = 4
3. Minimum difference = 4
4. Pairs with difference 4: `[-14, -10]`, `[19, 23]`, `[23, 27]`

**Answer:** `[[-14, -10], [19, 23], [23, 27]]`

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SORTING THE ARRAY</span>**

**What's happening here:**
- The `Arrays.sort(arr)` method rearranges the elements from smallest to largest
- For example, `[4, 2, 1, 3]` becomes `[1, 2, 3, 4]`
- This is crucial because we only need to check adjacent elements after sorting
- Sorting takes O(n log n) time, which is acceptable for n up to 100,000

**Why sort first?**
Imagine trying to find the closest two people in a crowd without lining them up by height — you'd have to check every possible pair. Sorting creates an organized line where you only need to check each person with their immediate neighbors.

---

**<span style="color:#1E90FF">STEP 2: INITIALIZING VARIABLES</span>**

**Understanding the initialization:**
- `min_diff` starts at `Integer.MAX_VALUE` (which is 2,147,483,647)
- We do this because any actual difference we find will be smaller than this
- It's like setting a high score record to infinity — the first real score will always beat it
- `res` is our collection where we'll store all valid pairs

**The logic:**
We're preparing to hunt for the smallest difference. Starting with the maximum possible value ensures our first found difference becomes our initial minimum.

---

**<span style="color:#1E90FF">STEP 3: ITERATING THROUGH ADJACENT PAIRS</span>**

**The loop mechanics:**
- We use `arr.length - 1` as the limit because we're looking at pairs `(i, i+1)`
- For array of length 4: i = 0 (1,2), i = 1 (2,3), i = 2 (3,4)
- `Math.abs()` ensures the difference is always positive
- `curr_diff` stores how far apart the current neighbors are

**Why adjacent pairs only?**
Remember our insight: the smallest gap between any two numbers must be between neighbors in sorted order. We don't need to check non-adjacent pairs because their difference will always be larger or equal.

---

**<span style="color:#1E90FF">STEP 4: UPDATING MINIMUM DIFFERENCE</span>**

**When we find a better minimum:**
- This happens when current difference is strictly less than our recorded minimum
- We update `min_diff` to this new, smaller value
- We clear the result list because all previous pairs had a larger difference
- We add the current pair as the first (and currently only) valid pair

**Example scenario:**
If we previously found pairs with difference 5, and now find a difference of 3, we discard all those old pairs and start fresh with this new "record holder."

---

**<span style="color:#1E90FF">STEP 5: ADDING EQUAL DIFFERENCES</span>**

**When difference equals current minimum:**
- We don't need to change `min_diff` (it's already correct)
- We don't need to clear results (we want to keep previous valid pairs)
- We just add this additional pair to our collection

**This handles multiple pairs:**
In Example 1, all three adjacent pairs had difference 1, so we add all three. In Example 3, three different pairs had the minimum difference of 4.

---

**<span style="color:#1E90FF">STEP 7: HELPER METHOD FOR ADDING PAIRS</span>**

**The helper method:**
- `Arrays.asList(num1, num2)` creates a list containing exactly two elements
- This is cleaner than creating an ArrayList and adding elements separately
- The method keeps the main logic clean and focused on the algorithm

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **in-memory db**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference/solutions/7525227/)_

```java
import java.util.*;

public class Solution1200_MinimumAbsoluteDifference_Approach3 {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);  // → Sort the array in ascending order
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1200_MinimumAbsoluteDifference_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1200_minimum_absolute_difference/java/Solution1200_MinimumAbsoluteDifference_Approach1Test.java)
- [`Solution1200_MinimumAbsoluteDifference_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1200_minimum_absolute_difference/java/Solution1200_MinimumAbsoluteDifference_Approach2Test.java)
- [`Solution1200_MinimumAbsoluteDifference_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1200_minimum_absolute_difference/java/Solution1200_MinimumAbsoluteDifference_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
