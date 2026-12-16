<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2121 — Intervals Between Identical Elements

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2121** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution2121_IntervalsBetweenIdenticalElements_Approach1.java`](./Solution2121_IntervalsBetweenIdenticalElements_Approach1.java) · [`Solution2121_IntervalsBetweenIdenticalElements_Approach2.java`](./Solution2121_IntervalsBetweenIdenticalElements_Approach2.java) | [Open Problem](https://leetcode.com/problems/intervals-between-identical-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of `n` integers `arr`.

The **interval** between two elements in `arr` is defined as the **absolute difference** between their indices. More formally, the **interval** between `arr[i]` and `arr[j]` is `|i - j|`.

Return _an array_ `intervals` _of length_ `n` _where_ `intervals[i]` _is**the sum of intervals** between _`arr[i]`_and each element in_`arr` _with the same value as_`arr[i]`_._

**Note:** `|x|` is the absolute value of `x`.

**Example 1:**
    
    
    **Input:** arr = [2,1,3,1,2,3,3]
    **Output:** [4,2,7,2,4,4,5]
    **Explanation:**
    - Index 0: Another 2 is found at index 4. |0 - 4| = 4
    - Index 1: Another 1 is found at index 3. |1 - 3| = 2
    - Index 2: Two more 3s are found at indices 5 and 6. |2 - 5| + |2 - 6| = 7
    - Index 3: Another 1 is found at index 1. |3 - 1| = 2
    - Index 4: Another 2 is found at index 0. |4 - 0| = 4
    - Index 5: Two more 3s are found at indices 2 and 6. |5 - 2| + |5 - 6| = 4
    - Index 6: Two more 3s are found at indices 2 and 5. |6 - 2| + |6 - 5| = 5
    

**Example 2:**
    
    
    **Input:** arr = [10,5,10,10]
    **Output:** [5,0,3,4]
    **Explanation:**
    - Index 0: Two more 10s are found at indices 2 and 3. |0 - 2| + |0 - 3| = 5
    - Index 1: There is only one 5 in the array, so its sum of intervals to identical elements is 0.
    - Index 2: Two more 10s are found at indices 0 and 3. |2 - 0| + |2 - 3| = 3
    - Index 3: Two more 10s are found at indices 0 and 2. |3 - 0| + |3 - 2| = 4
    

**Constraints:**

  * `n == arr.length`
  * `1 <= n <= 10^5`
  * `1 <= arr[i] <= 10^5`



**Note:** This question is the same as [ 2615: Sum of Distances.](https://leetcode.com/problems/sum-of-distances/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: [ Kotlin | Java | C++ | Python ] Simple Hash Map solution, detailed explanation, beats 100% 🚀 — [`Solution2121_IntervalsBetweenIdenticalElements_Approach1.java`](./Solution2121_IntervalsBetweenIdenticalElements_Approach1.java)

#### 📝 Explanation

**Intuition**

Indices sharing the same value form an independent sub-problem: for each group we need $\sum_{k \ne p} |i_p - i_k|$ at every position $p$. Since the indices are naturally collected in ascending order, absolute values disappear and the expression becomes a linear function of the prefix sum. That lets us sweep through each group once with a running value instead of recomputing $O(n^2)$ pairwise distances.

**Approach**

Group indices by their value using a hash map. For each group of sorted indices $i_0 < i_1 < \dots < i_{n-1}$:

$$\text{arr}[i_p] = \sum_{k<p}(i_p - i_k) + \sum_{k>p}(i_k - i_p) = (2p - n)\,i_p \;-\; 2\!\!\sum_{k<p} i_k \;+\; S$$

where $S$ is the sum of all indices in the group. Consecutive answers are related by the simple recurrence

$$\text{arr}[i_p] - \text{arr}[i_{p-1}] = (2p - n)\,(i_p - i_{p-1})$$

so one left-to-right pass updates the running total. A clever initialization — start `current = S` and treat `prev = 0` on the first iteration — folds the base case $\text{arr}[i_0] = S - n\,i_0$ into the same loop: `current += (i_0 - 0) * (0 - n)`. No special case needed.

Each original index is touched exactly twice (once to bucket it, once to write its answer), so the work is linear in `nums.length`.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/intervals-between-identical-elements/solutions/8065339/)_

```java
import java.util.*;

public class Solution2121_IntervalsBetweenIdenticalElements_Approach1 {
    public void processIndices(List<Integer> indices, long[] ans) {
        long current = 0;
        for (int idx : indices) current += idx;
        int prev = 0;
        int n = indices.size();
        for (int i = 0; i < n; i++) {
            int idx = indices.get(i);
            current += (long) (idx - prev) * (2L * i - n);
            ans[idx] = current;
            prev = idx;
        }
    }

    public long[] getDistances(int[] nums) {
        var dict = new HashMap<Integer, List<Integer>>();
        for (int i = 0; i < nums.length; i++) {
            dict.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        long[] ans = new long[nums.length];
        for (var indices : dict.values()) {
            processIndices(indices, ans);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Intuition explained || Brute Force || Optimzed || Java — [`Solution2121_IntervalsBetweenIdenticalElements_Approach2.java`](./Solution2121_IntervalsBetweenIdenticalElements_Approach2.java)

#### 📝 Explanation

**Intuition**

- for every same element, get the sum of all of its distances i.e.,
  if `nums[i]` appeared somewhere at  `j` and `k` positions,
  then `nums[i]` = `|i - j|+|i - k|`
where `|x|` is the absolute value of x.
- To achieve this , we need to have all the indexes wherever the `nums[i]` is present
- So, store the `nums[i]` and its indexes as an arraylist and store every unique `nums[i]` in a hashmap.
- Now iterate the `nums` array
  - for every `nums[i]` get it's list and compute answer and store in `res` array
- return the `res` array
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

- Initialise a HashMap which stores `nums[i]` (integer) and its `indexes` (Arraylist)
- Initialise a `res` array to store the answer.
- Run a loop from `0` to `nums.length`
  - For every unique `nums[i]` create an arraylist
  - add the current `i` to that arraylist
- Iterate `nums` array
  - get the arraylist of nums[i]
  - Initialise `ans` to `0`
  - Iterate over the arraylist `k`
    - compute the `ans` = `Math.abs(i-k)`
  - store it in `res`
- return the `res` array
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(N^2)$$
  - used 2 nested for loops
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Intuition**

In the previous approach , we are calling the same arraylist multiple times and computing answer for an index everytime
Instead of that , if an arraylist is iterating , calculate all results of index in a single traversal
Instead of computing `sum |i - j|` in a nested loop, we use the prefix sum technique:
- Compute the total sum of all indices
$$totalSum=∑indices$$
- Iterate through indices and compute distance
  - Maintain `prefixSum`, which stores the sum of elements seen so far.
     - At index `i`:
       - $$Left side : idx×leftCount−leftSum$$
       - $$Right side :rightSum−idx×rightCount$$
    - Update `prefixSum` after each step.

**Approach**

- Initialise a HashMap which stores `nums[i]` (integer) and its `indexes` (Arraylist)
- Initialise a `res` array to store the answer.
- Run a loop from `0` to `nums.length`
  - For every unique `nums[i]` create an arraylist
  - add the current `i` to that arraylist
- Iterate the values in hashmap
  - if size of arraylist is 1 , it is set to 0
  - initialise a total sum to 0 and sum up all the indexes
  - Iterate over the indexes stored in arraylist
  - Initialise a prefixsum to 0
    - get the current index
    - left would be `i` and right pointer would be `size-i-1`
    - leftsum would be ``prefixsum`` and rightsum would be `totalsum-prefixsum-index`
    - update res[index] = $$(index*left- leftsum) + (rightsum-index*right)$$
  - update the `prefixsum`
- return the `res` array
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/intervals-between-identical-elements/solutions/6587774/)_

```java
import java.util.*;

public class Solution2121_IntervalsBetweenIdenticalElements_Approach2 {
    public long[] distance(int[] nums) {
        int n = nums.length;
        long[] res = new long[n];
        HashMap<Integer, ArrayList<Integer>> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            hm.putIfAbsent(nums[i],new ArrayList<>());
            hm.get(nums[i]).add(i);
        }
      for(int i=0;i<n;i++){
        int val = nums[i];
        ArrayList<Integer> al = hm.get(val);
        long ans=0;
        for(int k :al){
            ans += Math.abs(i-k);
        }
        res[i]=ans;
      }  
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2121_IntervalsBetweenIdenticalElements_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2121_intervals_between_identical_elements/java/Solution2121_IntervalsBetweenIdenticalElements_Approach1Test.java)
- [`Solution2121_IntervalsBetweenIdenticalElements_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2121_intervals_between_identical_elements/java/Solution2121_IntervalsBetweenIdenticalElements_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
