<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2179 — Count Good Triplets in an Array

### *Trees & Tries · Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2179** | 🔴 Hard | Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set | [`Solution2179_CountGoodTripletsInAnArray_Approach1.java`](./Solution2179_CountGoodTripletsInAnArray_Approach1.java) · [`Solution2179_CountGoodTripletsInAnArray_Approach2.java`](./Solution2179_CountGoodTripletsInAnArray_Approach2.java) · [`Solution2179_CountGoodTripletsInAnArray_Approach3.java`](./Solution2179_CountGoodTripletsInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-good-triplets-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** arrays `nums1` and `nums2` of length `n`, both of which are **permutations** of `[0, 1, ..., n - 1]`.

A **good triplet** is a set of `3` **distinct** values which are present in **increasing order** by position both in `nums1` and `nums2`. In other words, if we consider `pos1_v` as the index of the value `v` in `nums1` and `pos2_v` as the index of the value `v` in `nums2`, then a good triplet will be a set `(x, y, z)` where `0 <= x, y, z <= n - 1`, such that `pos1_x < pos1_y < pos1_z` and `pos2_x < pos2_y < pos2_z`.

Return _the**total number** of good triplets_.

**Example 1:**
    
    
    **Input:** nums1 = [2,0,1,3], nums2 = [0,1,2,3]
    **Output:** 1
    **Explanation:** 
    There are 4 triplets (x,y,z) such that pos1_x < pos1_y < pos1_z. They are (2,0,1), (2,0,3), (2,1,3), and (0,1,3). 
    Out of those triplets, only the triplet (0,1,3) satisfies pos2_x < pos2_y < pos2_z. Hence, there is only 1 good triplet.
    

**Example 2:**
    
    
    **Input:** nums1 = [4,0,1,3,2], nums2 = [4,1,0,2,3]
    **Output:** 4
    **Explanation:** The 4 good triplets are (4,0,3), (4,0,2), (4,1,3), and (4,1,2).
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `3 <= n <= 10^5`
  * `0 <= nums1[i], nums2[i] <= n - 1`
  * `nums1` and `nums2` are permutations of `[0, 1, ..., n - 1]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2179_CountGoodTripletsInAnArray_Approach1.java`](./Solution2179_CountGoodTripletsInAnArray_Approach1.java)

```java
import java.util.*;

class FenwickTree {

    private int[] tree;

    public FenwickTree(int size) {
        tree = new int[size + 1];
    }

    public void update(int index, int delta) {
        index++;
        while (index < tree.length) {
            tree[index] += delta;
            index += index & -index;
        }
    }

    public int query(int index) {
        index++;
        int res = 0;
        while (index > 0) {
            res += tree[index];
            index -= index & -index;
        }
        return res;
    }
}

public class Solution2179_CountGoodTripletsInAnArray_Approach1 {

    public long goodTriplets(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] pos2 = new int[n], reversedIndexMapping = new int[n];
        for (int i = 0; i < n; i++) {
            pos2[nums2[i]] = i;
        }
        for (int i = 0; i < n; i++) {
            reversedIndexMapping[pos2[nums1[i]]] = i;
        }
        FenwickTree tree = new FenwickTree(n);
        long res = 0;
        for (int value = 0; value < n; value++) {
            int pos = reversedIndexMapping[value];
            int left = tree.query(pos);
            tree.update(pos, 1);
            int right = (n - 1 - pos) - (value - left);
            res += (long) left * right;
        }
        return res;
    }
}
```

### 💡 Approach 2: PBDS/Seg Tree/BIT |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2179_CountGoodTripletsInAnArray_Approach2.java`](./Solution2179_CountGoodTripletsInAnArray_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- Given two arrays `nums1` and `nums2`, both are permutations of `[0, 1, ..., n - 1].`
- A good triplet (x, y, z) satisfies:
  - `pos1[x]` < `pos1[y]` < `pos1[z]`
  - `pos2[x]` < `pos2[y]` < `pos2[z]`
- In simple terms: pick **3 distinct values** that appear in the **same increasing order** in both arrays `nums1` and `nums2`.
- **For example :** Let's take the test case,
    - `nums1` = `[2, 0, 1, 3]`, `nums2` = `[0, 1, 2, 3]`
    - The **valid triplet numbers** are **(0, 1, 3)** as ->
        - `nums1[1]` < `nums1[2]` < `nums1[3]`
        - `nums2[0]` < `nums2[1]` < `nums2[3]`
- We need return the count of all such **good triplets**.
---
**🧐 Overview of Approach Used in All 3 Methods**

- The approach basically used here in all the 3 cases is that we consider each element of `nums2` as the **middle of our triplet** one by one and then find how many elements `> nums2[i]` and `< nums2[i]` exist in `nums1`.
- Based on this we find the number of possible triplets with `nums2[i]` as its middle element and return the **sum** of this count after considering all the elements as the **middle of the triplets** from `nums2`.
---
**💡 Approach 1 → Policy Based Data Structure (Shortest)**

- We first use a hashmap `mpp` to **store the indexes** of numbers from `nums1`.
- We use `sorted_set` to store these indices in a **sorted collection** manner.
- `order_of_key` → This function is used to find the number of elements in the set that are **smaller** than any number `x`.
- We then simply traverse over the numbers in `nums2` and check for every element in `nums2` what is the index of that number in `nums` and store it in`idx` (which gives us the **corresponding position** of that number in `nums1` using the map that we made earlier). And we use our ordered_set that we initialized earlier to find both →
    - **left →** To find the number of elements less than `idx`.
    - **right →** To find the number of elements greater than `idx`.
- Now we can just multiply the **left** & the **right** to get the number of triplets where our current `nums2[i]` will be the middle element of the triplet.
- The example below will make this explanation even clearer.
---
**🚶‍♂️Example Walkthrough**

- For the given Test Case 2,
    - **nums1** = `[4, 0, 1, 3, 2]`, **nums2** = `[4, 1, 0, 2, 3]`

**1️⃣ Step 1 →**

- Store the indexes from `nums1` into `mpp`.

**2️⃣ Step 2 →**

- Initialise `total` & our ordered_set `st` and start traversing `nums2`.
- Initially,

- At `i = 0` →
1. `idx = mpp[nums2[i]] = mpp[4] = 0`
1. **left** / **order_of_key** is `0` as the set is currently empty.
3. **Total possible partitions to right** / `n - 1 - idx` = `5 - 1 - 0 = 4`
    **Processed elements >= idx** / `st.size() - left` = `0 - 0 = 0`
    **Right** = `4 - 0 = 4`.

- At `i = 1` →
1. `idx = mpp[nums2[i]] = mpp[1] = 2`
2. **left** / **order_of_key** is `1` as there is only 1 element `< 1` in the ordered set.
3. **Total possible partitions to right** / `n - 1 - idx` = `5 - 1 - 2 = 2`
    **Processed elements >= idx** / `st.size() - left` = `1 - 1 = 0`
    **Right** = `2 - 0 = 2`.

- At `i = 2` →
1. `idx = mpp[nums2[i]] = mpp[0] = 1`
2. **left** / **order_of_key** is `1` as there is only 1 element `<= 0` in the ordered set.
3. **Total possible partitions to right** / `n - 1 - idx` = `5 - 1 - 1 = 3`
    **Processed elements >= idx** / `st.size() - left` = `2 - 1 = 1`
    **Right** = `3 - 1 = 2`.

- At `i = 3` →
1. `idx = mpp[nums2[i]] = mpp[2] = 4`
2. **left** / **order_of_key** is `3` as there are 3 elements `[0, 1, 2]` which are `<= 2` in the ordered set.
3. **Total possible partitions to right** / `n - 1 - idx` = `5 - 1 - 4 = 0`
    **Processed elements >= idx** / `st.size() - left` = `3 - 3 = 0`
    **Right** = `0 - 0 = 0`.

- At `i = 4` →
1. `idx = mpp[nums2[i]] = mpp[3] = 3`
2. **left** / **order_of_key** is `3` as there are 3 elements `[0, 1, 2]` which are `<= 3` in the ordered set.
3. **Total possible partitions to right** = `5 - 1 - 2 = 2`
    **Processed elements >= idx** = `1 - 1 = 0`
    **Right** = `2 - 0 = 2`.

- **Final Answer →** total = 4
- **🕒 Time Complexity →** $$O(n \ log \ n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**🔍 How does the code work?**

**1️⃣ Step 1 → Storing indexes in the map**

- So we keep traversing the array `nums1` and store the numbers by `[number, index]` in the map `mpp`.
**2️⃣ Step 2 → Traversing over nums2 & idx**

- `idx` stores the current index of the element we're currently on in `nums1` from `nums2`.
- **For example →** if `nums1` = `[1, 3, 5]`, `nums2` = `[3, 1, 5]`
- So at index `i = 1`, we get `idx = 0` as the element `nums2[1]` is present at `nums1[0]` or at index `0` in the `nums1` vector.
**3️⃣ Step 3 → Left / order_of_key**

- This is simply used to find the number of elements which are **smaller than the current `idx`** in our ordered set / the number of elements that we have **"processed"** in the past which are smaller than `idx`.
**4️⃣ Step 4 → Right**

- This is used to find the number of elements which are present to the **right of the current number** in the ordered set / the number of elements that are **"unprocessed"** so far.
- This can be basically re-written as
- **right** = possible positions after `idx` in mpp - number of elements `>= idx`.
- It can also be re-explained as the count of how many elements can appear **after the current element** `idx` in a valid triplet.
**5️⃣ Step 5 → Total triplets count**

- This is simply used to find the **number of possible triplets** with `nums2[i]` as the **middle element** of the triplet.
---
**⚙️ PBDS Implementation**

---
**🚀 Approach 2 → Segment Tree**

- Instead of using PBDS / ordered set to store the indices in a sorted manner and fetch left/right we will try using two segment trees to answer range sum queries instead.
- The idea here is also very similar to the PBDS approach.
- We use a map `mpp` to store the indexes of elements in `nums1` the same as we did in PBDS.
- We then initialise our two arrays →
    - **leftArr →** Its initialized will all zeroes and it will track the count of numbers that we've processed in `nums2` that have appeared so far in `nums1`.
    - **rightArr →** Its initialized with all ones and every element is initially “unprocessed” (or available) to be used as a triplet's right part in this.
- We'll now finally initialize our two segment trees →
    - **leftTree →** Its built from `leftArr` to quickly query how many **processed indices** lie in a given range.
    - **rightTree →** its built from `rightArr` to quickly query how many **unprocessed indices** remain in a given range.
- Now similarly as we traversed over the elements in `nums2` here but we traverse from `1` to `nums2.size() - 1` here as we are considering each element as the middle element of the triplet one by one so the element at the **start** or at the **end** of the array can never be the middle of the triplet as there will be **no element present next to it**. Here we do the same as the last approach and keep updating the `leftTree` and `rightTree` trees with the values that we've processed so far.
- We also multiply `left` and `right` here to find the number of triplets where `nums2[i]` is the middle element of the triplet.
- And finally return the total sum accumulated at the end.
- **🕒 Time Complexity →** $$O(n \ log \ n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**🛠️ Segment Tree Implementation**

---
**✨ Approach 3 → Binary Indexed Tree / Fenwick Tree**

- This approach is very similar in logic to the previous two. We again consider each element of `nums2` as the middle of our triplet.
- Here we use a Fenwick Tree (Binary Indexed Tree) to track how many values have been **seen to the left** (stored in `left`).
- We use another Fenwick Tree (or a frequency array) for the right side, initialized with all counts as 1, and **decrease the count when a number is processed**.
- The Fenwick Tree allows **fast prefix sum queries** and point updates, so its ideal for **range sum queries** and finding how many elements lie to the left/right.
- Similar to how we did in the above two approaches we just traverse through `nums2` here and keep finding the `left` and `right` for the number of elements that we've **processed** and **not processed** so far and return the accumulated product of this at the end.
- **🕒 Time Complexity →** $$O(n \ log \ n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**💻 BIT / Fenwick Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-good-triplets-in-an-array/solutions/6651764/)_

```java
import java.util.*;

// Time Complexity: O(n^2)
public class Solution2179_CountGoodTripletsInAnArray_Approach2 {
    public long goodTriplets(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        for (int i = 0; i < nums1.length; i++) mpp.put(nums1[i], i);
        int n = nums2.length;
        long total = 0;
        ArrayList<Integer> st = new ArrayList<>();
        for (int x : nums2) {
            int idx = mpp.get(x);
            int left = orderOfKey(st, idx);
            int right = (n - 1 - idx) - (st.size() - left);
            total += (long) left * right;
            st.add(left, idx);
        }
        return total;
    }
    
    private int orderOfKey(ArrayList<Integer> st, int key) {
        int pos = Collections.binarySearch(st, key);
        return pos < 0 ? -pos - 1 : pos;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯%🎯 | 3 Approach |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART — [`Solution2179_CountGoodTripletsInAnArray_Approach3.java`](./Solution2179_CountGoodTripletsInAnArray_Approach3.java)

#### 📝 Explanation

---
---

-----
-----
**Approach 1 (BruteForce (TLE) - DP)**

---

**💡 Intuition**

The problem is asking for the number of **good triplets** that appear as **subsequences in the same order** in both arrays `nums1` and `nums2`. A natural way to approach this is to generate **all common subsequences** of both arrays and extract triplets (length-3 subsequences) from them. We can then count the number of unique such triplets.

---

**⚙️ Approach**

1. **Recursive Dynamic Programming with Memoization**:
   We define a recursive function `dp(i, j)` that computes all common subsequences starting from indices `i` in `nums1` and `j` in `nums2`. Memoization is used to avoid recomputation.

2. **Generate All Common Subsequences**:
   Using the `dp` function, we generate all subsequences that appear in both `nums1` and `nums2` in the same relative order.

3. **Filter for Valid Triplets**:
   We only keep subsequences longer than length 2. Then, for each such sequence, we extract all unique combinations of triplets using three nested loops.

4. **Avoid Duplicates**:
   We use a `Set<String>` to store unique triplets by converting them to comma-separated strings.

---

**⏱ Complexity**

- **Time Complexity**:
  - Worst-case exponential due to recursive generation of all subsequences:
    $$O(3^{\min(n, m)})$$
    where `n` and `m` are the lengths of `nums1` and `nums2`.
  - Extracting triplets from each subsequence adds another factor depending on the number and length of common subsequences.

- **Space Complexity**:
  - Memoization storage:
    $$O(n \cdot m)$$ keys × average size of sets of lists.
  - Total space depends on the number of unique subsequences and triplets, which could be large:
    $$O(k \cdot l)$$ where `k` is the number of subsequences and `l` is their average length.

---

**✅ Code**

---
---

**Approach 2 (Fenwick Tree)**

---

------

**💡 Intuition**

The problem is to find the number of **good triplets** where triplets `(i, j, k)` satisfy `nums1[i] < nums1[j] < nums1[k]` and these indices also appear in the same order in `nums2`. The goal is to efficiently compute this using data structures that allow us to count occurrences of elements satisfying the constraints for each potential triplet.

We use a **Fenwick Tree (Binary Indexed Tree)** for both the left and right side queries. The idea is to calculate for each element in `nums1`, how many elements to the left are smaller (`left`), and how many elements to the right are larger (`right`), then multiply them to get the total number of good triplets.

---

**⚙️ Approach**

1. **Position Mapping**:
   First, we map each element of `nums1` to its position in `nums2` using a hash map `pos2`. This allows us to compare the positions of elements in `nums1` relative to `nums2`.

2. **Fenwick Tree (BIT)**:
   We use two Fenwick Trees (`bitLeft` and `bitRight`):
   - `bitLeft`: This will be used to track how many elements to the left of the current element in `nums1` are smaller.
   - `bitRight`: This will track how many elements to the right of the current element in `nums1` are larger.

3. **Count Right Side First**:
   Traverse `nums1` from right to left, and for each element, calculate how many elements larger than it have appeared so far using `bitRight`. Update `bitRight` to include the current element's position after processing.

4. **Count Left and Calculate Triplets**:
   Traverse `nums1` from left to right, and for each element, calculate how many elements smaller than it have appeared on the left using `bitLeft`. Then, using the precomputed `rightCount`, calculate the number of valid triplets by multiplying the left count and right count. Update `bitLeft` after processing the element.

5. **Result**:
   The final result is the sum of all valid triplets computed during the traversal.

---

**⏱ Complexity**

- **Time Complexity**:
  Each update and query operation in the Fenwick Tree takes `O(log n)`. Since we perform an update and query for each element in `nums1`, the total time complexity is:
  $$O(n \log n)$$ where `n` is the length of `nums1`.

- **Space Complexity**:
  We store the positions of elements (`pos2`), the mapped positions of `nums1` in `nums2` (`mapped`), and the Fenwick Trees (`bitLeft` and `bitRight`), each of which takes `O(n)` space. Thus, the space complexity is:
  $$O(n)$$.

---

**✅ Code**

-----
-----

**Approach 3**

---

**💡 Intuition**

We want to count triplets `(i, j, k)` in two arrays `nums1` and `nums2`, where:
- `nums1[i] < nums1[j] < nums1[k]` (in `nums1`)
- These triplets also appear in the same relative order in `nums2`.

The core idea here is to:
1. **Map values of `nums1` to their indices**, so we can easily compare their positions.
2. **Sort and count** the elements in `nums1` as we iterate over `nums2`, calculating how many smaller elements appear before the current element (for the left side) and how many larger elements appear after (for the right side).

To achieve efficient counting, we use a **binary search** approach to find the positions of elements in `sortedIndices`, ensuring that the complexity of insertion and counting is kept minimal.

---

**⚙️ Approach**

1. **Mapping Values to Indices**:
   For each element in `nums1`, we store its index in a map (`valueToIndex`). This allows us to quickly find the index of any element from `nums2` in `nums1`.

2. **Sorted Indices List**:
   We maintain a list `sortedIndices` that stores the indices of elements from `nums2` that we've processed so far, **sorted in ascending order**. For each element in `nums2`, we find:
   - **Left Count**: The number of elements in `sortedIndices` that are smaller than the current element's index.
   - **Right Count**: The number of elements greater than the current index in `nums1` (calculated from the total number of elements in `nums1` and the left count).

3. **Binary Search for Position**:
   To efficiently find how many elements in `sortedIndices` are smaller than the current index, we use a helper function `_binarySearchInsertPosition`, which performs a binary search to find the insertion point in the sorted list.

4. **Count Triplets**:
   For each element in `nums2`, the total number of triplets is incremented by the product of `leftCount` and `rightCount`.

5. **Insert Element**:
   After counting the triplets for the current element, its index is inserted into `sortedIndices` at the correct position using the binary search helper.

---

**⏱ Complexity**

- **Time Complexity**:
  - **Mapping indices**: O(n), where `n` is the length of `nums1`.
  - **Binary search and insert**: For each element in `nums2`, both the binary search and insertion take O(log n), and this is done `n` times. So the total complexity for this part is O(n log n).
  - Therefore, the overall time complexity is:
    $$O(n \log n)$$

- **Space Complexity**:
  - We store the mapping (`valueToIndex`) and the sorted indices list (`sortedIndices`), both of which take O(n) space.
  - The space complexity is:
    $$O(n)$$

---

**✅ Code**

----
----
 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-good-triplets-in-an-array/solutions/6652444/)_

```java
import java.util.*;

public class Solution2179_CountGoodTripletsInAnArray_Approach3 {
    public int goodTriplets(int[] nums1, int[] nums2) {
        List<List<Integer>> result = allCommonSubsequences(nums1, nums2);
        return extractTriplets(result).size();
    }

    private Map<String, Set<List<Integer>>> memo = new HashMap<>();

    private List<List<Integer>> allCommonSubsequences(int[] nums1, int[] nums2) {
        Set<List<Integer>> allSubsequences = dp(nums1, nums2, 0, 0);
        allSubsequences.removeIf(seq -> seq.size() <= 2);
        return new ArrayList<>(allSubsequences);
    }

    private Set<List<Integer>> dp(int[] nums1, int[] nums2, int i, int j) {
        String key = i + "|" + j;
        if (memo.containsKey(key)) return memo.get(key);

        Set<List<Integer>> result = new HashSet<>();

        if (i >= nums1.length || j >= nums2.length) {
            result.add(new ArrayList<>());
        } else {
            if (nums1[i] == nums2[j]) {
                for (List<Integer> subseq : dp(nums1, nums2, i + 1, j + 1)) {
                    List<Integer> newSeq = new ArrayList<>();
                    newSeq.add(nums1[i]);
                    newSeq.addAll(subseq);
                    result.add(newSeq);
                }
            }

            result.addAll(dp(nums1, nums2, i + 1, j));
            result.addAll(dp(nums1, nums2, i, j + 1));
        }

        memo.put(key, result);
        return result;
    }

    private Set<List<Integer>> extractTriplets(List<List<Integer>> subsequences) {
        Set<String> tripletsStr = new HashSet<>();

        for (List<Integer> subseq : subsequences) {
            int n = subseq.size();
            for (int i = 0; i < n - 2; i++) {
                for (int j = i + 1; j < n - 1; j++) {
                    for (int k = j + 1; k < n; k++) {
                        tripletsStr.add(subseq.get(i) + "," + subseq.get(j) + "," + subseq.get(k));
                    }
                }
            }
        }

        Set<List<Integer>> triplets = new HashSet<>();
        for (String s : tripletsStr) {
            List<Integer> triplet = new ArrayList<>();
            for (String val : s.split(",")) {
                triplet.add(Integer.parseInt(val));
            }
            triplets.add(triplet);
        }

        return triplets;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2179_CountGoodTripletsInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2179_count_good_triplets_in_an_array/java/Solution2179_CountGoodTripletsInAnArray_Approach1Test.java)
- [`Solution2179_CountGoodTripletsInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2179_count_good_triplets_in_an_array/java/Solution2179_CountGoodTripletsInAnArray_Approach2Test.java)
- [`Solution2179_CountGoodTripletsInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2179_count_good_triplets_in_an_array/java/Solution2179_CountGoodTripletsInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
