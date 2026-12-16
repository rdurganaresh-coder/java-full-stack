<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1713 — Minimum Operations to Make a Subsequence

### *Binary Search · Array, Hash Table, Binary Search, Greedy, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1713** | 🔴 Hard | Array, Hash Table, Binary Search, Greedy, Longest Increasing Subsequence | [`Solution1713_MinimumOperationsToMakeASubsequence_Approach1.java`](./Solution1713_MinimumOperationsToMakeASubsequence_Approach1.java) · [`Solution1713_MinimumOperationsToMakeASubsequence_Approach2.java`](./Solution1713_MinimumOperationsToMakeASubsequence_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `target` that consists of **distinct** integers and another integer array `arr` that **can** have duplicates.

In one operation, you can insert any integer at any position in `arr`. For example, if `arr = [1,4,1,2]`, you can add `3` in the middle and make it `[1,4,_3_ ,1,2]`. Note that you can insert the integer at the very beginning or end of the array.

Return _the**minimum** number of operations needed to make _`target` _a**subsequence** of _`arr` _._

A **subsequence** of an array is a new array generated from the original array by deleting some elements (possibly none) without changing the remaining elements' relative order. For example, `[2,7,4]` is a subsequence of `[4,_2_ ,3,_7_ ,2,1,_4_]` (the underlined elements), while `[2,4,2]` is not.

**Example 1:**
    
    
    **Input:** target = [5,1,3], arr = [9,4,2,3,4]
    **Output:** 2
    **Explanation:** You can add 5 and 1 in such a way that makes arr = [_5_ ,9,4,_1_ ,2,3,4], then target will be a subsequence of arr.
    

**Example 2:**
    
    
    **Input:** target = [6,4,8,1,3,2], arr = [4,7,6,2,3,8,6,1]
    **Output:** 3
    

**Constraints:**

  * `1 <= target.length, arr.length <= 10^5`
  * `1 <= target[i], arr[i] <= 10^9`
  * `target` contains no duplicates.

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Mastering Minimum Operations to Make a Subsequence - O(N log N) Solution — [`Solution1713_MinimumOperationsToMakeASubsequence_Approach1.java`](./Solution1713_MinimumOperationsToMakeASubsequence_Approach1.java)

#### 📝 Explanation

**🚀 Mastering Minimum Operations to Make a Subsequence - O(N log N) Solution**

**🧠 Intuition**

Instead of directly modifying `arr`, we observe that our problem boils down to **finding the longest subsequence** of `target` that already appears in `arr` (in the correct order). If we maximize this subsequence, we **minimize the number of insertions** required.

**Key Observations**

1. **Mapping Elements to Indexes:**
   - Convert `target` into a **hash map** where each value maps to its index.
   - This allows quick lookup of each element’s position.

2. **Finding the Longest Increasing Subsequence (LIS):**
   - Convert `arr` into a sequence of indices based on `target`.
   - Find the **LIS** of this index sequence.
   - The length of this LIS tells us how many elements are already in order.

3. **Compute the Result:**
   - The minimum insertions required = `target.length - length_of_LIS`.

---

**⚙️ Approach**

1. **Map target elements to indices:**
   - Create a **hash map** `map` where `target[i] -> i`.
2. **Transform `arr` into an index sequence:**
   - If `arr[j]` exists in `target`, add `map[arr[j]]` to a new list `sequence`.
3. **Find LIS in `sequence`:**
   - Use **Binary Search + Greedy (O(N log N))** to compute LIS.
4. **Compute the final answer:**
   - `target.length - LIS(sequence)` gives the minimum operations.

---

**✅ Code Implementation**

---

**⏳ Complexity Analysis**

**Time Complexity: O(N log N)**

- **Mapping target elements** takes **O(N)**.
- **Building the index sequence** takes **O(M)** (where `M` is the length of `arr`).
- **Finding LIS** using **binary search** takes **O(M log M)**.
- Overall, the complexity is **O(N + M log M)**, which is efficient for large inputs.

**Space Complexity: O(N)**

- The `map` stores **target indices** (`O(N)`).
- The `sequence` and `max` lists take up to **O(M)** space.
- The overall space complexity is **O(N + M)**.

---

**📊 Example Walkthrough**

**Example 1**

**Input:**

**Step-by-step Execution:**
1. **Mapping `target` indices:** `{5: 0, 1: 1, 3: 2}`
2. **Convert `arr` to index sequence:** `[2]` (since only `3` is in `target`)
3. **Compute LIS:** `LIS([2]) = 1`
4. **Final answer:** `3 - 1 = 2`

**Output:**

**Example 2**

**Input:**

**Step-by-step Execution:**
1. **Mapping `target` indices:** `{6: 0, 4: 1, 8: 2, 1: 3, 3: 4, 2: 5}`
2. **Convert `arr` to index sequence:** `[1, 0, 5, 4, 2, 0, 3]`
3. **Compute LIS:** `LIS([1, 0, 5, 4, 2, 0, 3]) = 4`
4. **Final answer:** `6 - 4 = 2`

**Output:**

---

**🚀 Final Thoughts**

- This **O(N log N) solution** efficiently finds the longest subsequence and minimizes operations.
- **Binary Search + Greedy LIS approach** ensures optimal performance.
- This is a **must-know** technique for competitive programming! 🚀

If you found this helpful, please consider **upvoting** on LeetCode! ⭐💪 Happy coding! 💻

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/solutions/6556343/)_

```java
import java.util.*;

public class Solution1713_MinimumOperationsToMakeASubsequence_Approach1 {
    public int minOperations(int[] target, int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < target.length; i++) {
            map.put(target[i], i);
        }
        
        List<Integer> sequence = new ArrayList<>();
        for (int num : arr) {
            if (map.containsKey(num)) {
                sequence.add(map.get(num));
            }
        }
        
        int maxSubsequence = lis(sequence);
        return target.length - maxSubsequence;
    }
    
    private int lis(List<Integer> list) {
        List<Integer> max = new ArrayList<>();
        for (int num : list) {
            if (max.isEmpty() || num > max.get(max.size() - 1)) {
                max.add(num);
            } else {
                int pos = Collections.binarySearch(max, num);
                if (pos >= 0) {
                    max.set(pos, num);
                } else {
                    max.set(-(pos + 1), num);
                }
            }
        }
        return max.size();
    }
}
```

### 💡 Approach 2: Reduce LCS to LIS via Index Mapping (O(n log m)) — [`Solution1713_MinimumOperationsToMakeASubsequence_Approach2.java`](./Solution1713_MinimumOperationsToMakeASubsequence_Approach2.java)

#### 📝 Explanation

**Intuition**

The minimum number of insertions equals `target.length - LCS(target, arr)`, since every element of `target` not already present (in order) inside `arr` must be inserted. The catch: a generic LCS is $$O(mn)$$, which is up to $$10^{10}$$ given the constraints — far too slow.

The escape hatch is the problem's special condition: **`target` contains no duplicates**. That means we can map each value in `target` to its index, and translate `arr` into a sequence of those indices (dropping anything not in `target`). Since `target` itself is just `0, 1, 2, …` in index space, any common subsequence with `arr` corresponds to a strictly **increasing** subsequence of the translated array. So the LCS length is exactly the **Longest Increasing Subsequence (LIS)** length of the translated sequence — and LIS has a well-known $$O(n \log n)$$ solution.

**Approach**

1. **Build an index map.** For each `target[i]`, store `target[i] → i` in a hash map.
2. **Stream through `arr` and run LIS on the indices.** For each element of `arr`:
   - Look up its index in `target`. Skip elements that aren't in `target`.
   - Otherwise, run the patience-sorting LIS step on the index value.
3. **Patience sorting (LIS in $$O(n \log n)$$).** Maintain a `tails` array where `tails[k]` is the smallest possible tail of any increasing subsequence of length `k+1` seen so far. For each new index value `tPos`:
   - Binary-search for the leftmost slot in `tails` whose value is `≥ tPos` (lower bound).
   - If the slot is at the end, append — the LIS just grew by one.
   - Otherwise, overwrite that slot — same LIS length, but with a smaller (more extensible) tail.
4. **Return** `target.length - size`, where `size` is the final LIS length.

The binary search uses the half-open convention `[left, right)` with `right = size` initially, so the search range correctly spans every valid `tails` slot plus the "append at end" position.

**Complexity**

- **Time complexity:** $$O((m + n) \log m)$$, where $$m$$ is `target.length` and $$n$$ is `arr.length`. Building the map is $$O(m)$$. For each of the $$n$$ elements of `arr`, we do an $$O(1)$$ map lookup plus an $$O(\log m)$$ binary search.
- **Space complexity:** $$O(m)$$ — the hash map holds one entry per element of `target`, and the `tails` array is at most `m` long.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-a-subsequence/solutions/8184631/)_

```java
import java.util.*;

public class Solution1713_MinimumOperationsToMakeASubsequence_Approach2 {
    public int minOperations(int[] target, int[] arr) {
        Map<Integer, Integer> numToIndex = buildNumToIndexMap(target);

        int[] tails = new int[target.length];
        int size = 0;

        for (int num : arr) {
            Integer tPos = numToIndex.get(num);
            if (tPos == null) continue;

            int left = 0, right = size;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] < tPos) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            tails[left] = tPos;
            if (left == size) {
                size++;
                if (size == tails.length) {
                    break;
                }
            }
        }

        return target.length - size;
    }

    private static Map<Integer, Integer> buildNumToIndexMap(int[] target) {
        Map<Integer, Integer> numToIndex = new HashMap<>();

        for (int i = 0; i < target.length; i++) {
            numToIndex.put(target[i], i);
        }

        return numToIndex;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1713_MinimumOperationsToMakeASubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1713_minimum_operations_to_make_a_subsequence/java/Solution1713_MinimumOperationsToMakeASubsequence_Approach1Test.java)
- [`Solution1713_MinimumOperationsToMakeASubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1713_minimum_operations_to_make_a_subsequence/java/Solution1713_MinimumOperationsToMakeASubsequence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
