<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #1865 — Finding Pairs With a Certain Sum

### *Design & Data Structures · Array, Hash Table, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1865** | 🟡 Medium | Array, Hash Table, Design | [`Solution1865_FindingPairsWithACertainSum_Approach1.java`](./Solution1865_FindingPairsWithACertainSum_Approach1.java) · [`Solution1865_FindingPairsWithACertainSum_Approach2.java`](./Solution1865_FindingPairsWithACertainSum_Approach2.java) · [`Solution1865_FindingPairsWithACertainSum_Approach3.java`](./Solution1865_FindingPairsWithACertainSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/finding-pairs-with-a-certain-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2`. You are tasked to implement a data structure that supports queries of two types:

  1. **Add** a positive integer to an element of a given index in the array `nums2`.
  2. **Count** the number of pairs `(i, j)` such that `nums1[i] + nums2[j]` equals a given value (`0 <= i < nums1.length` and `0 <= j < nums2.length`).



Implement the `FindSumPairs` class:

  * `FindSumPairs(int[] nums1, int[] nums2)` Initializes the `FindSumPairs` object with two integer arrays `nums1` and `nums2`.
  * `void add(int index, int val)` Adds `val` to `nums2[index]`, i.e., apply `nums2[index] += val`.
  * `int count(int tot)` Returns the number of pairs `(i, j)` such that `nums1[i] + nums2[j] == tot`.



**Example 1:**
    
    
    **Input**
    ["FindSumPairs", "count", "add", "count", "count", "add", "add", "count"]
    [[[1, 1, 2, 2, 2, 3], [1, 4, 5, 2, 5, 4]], [7], [3, 2], [8], [4], [0, 1], [1, 1], [7]]
    **Output**
    [null, 8, null, 2, 1, null, null, 11]
    
    **Explanation**
    FindSumPairs findSumPairs = new FindSumPairs([1, 1, 2, 2, 2, 3], [1, 4, 5, 2, 5, 4]);
    findSumPairs.count(7);  // return 8; pairs (2,2), (3,2), (4,2), (2,4), (3,4), (4,4) make 2 + 5 and pairs (5,1), (5,5) make 3 + 4
    findSumPairs.add(3, 2); // now nums2 = [1,4,5,**_4_**,5,4]
    findSumPairs.count(8);  // return 2; pairs (5,2), (5,4) make 3 + 5
    findSumPairs.count(4);  // return 1; pair (5,0) makes 3 + 1
    findSumPairs.add(0, 1); // now nums2 = [**_2_** ,4,5,4,5,4]
    findSumPairs.add(1, 1); // now nums2 = [2,**_5_** ,5,4,5,4]
    findSumPairs.count(7);  // return 11; pairs (2,1), (2,2), (2,4), (3,1), (3,2), (3,4), (4,1), (4,2), (4,4) make 2 + 5 and pairs (5,3), (5,5) make 3 + 4
    

**Constraints:**

  * `1 <= nums1.length <= 1000`
  * `1 <= nums2.length <= 10^5`
  * `1 <= nums1[i] <= 10^9`
  * `1 <= nums2[i] <= 10^5`
  * `0 <= index < nums2.length`
  * `1 <= val <= 10^5`
  * `1 <= tot <= 10^9`
  * At most `1000` calls are made to `add` and `count` **each**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1865_FindingPairsWithACertainSum_Approach1.java`](./Solution1865_FindingPairsWithACertainSum_Approach1.java)

```java
import java.util.*;

public class Solution1865_FindingPairsWithACertainSum_Approach1 {
    class FindSumPairs {
    
        private int[] nums1;
        private int[] nums2;
        private Map<Integer, Integer> cnt;
    
        public FindSumPairs(int[] nums1, int[] nums2) {
            this.nums1 = nums1;
            this.nums2 = nums2;
            this.cnt = new HashMap<>();
            for (int num : nums2) {
                cnt.put(num, cnt.getOrDefault(num, 0) + 1);
            }
        }
    
        public void add(int index, int val) {
            int oldVal = nums2[index];
            cnt.put(oldVal, cnt.get(oldVal) - 1);
            nums2[index] += val;
            cnt.put(nums2[index], cnt.getOrDefault(nums2[index], 0) + 1);
        }
    
        public int count(int tot) {
            int ans = 0;
            for (int num : nums1) {
                int rest = tot - num;
                ans += cnt.getOrDefault(rest, 0);
            }
            return ans;
        }
    }
}
```

### 💡 Approach 2: Finding Pairs With a Certain Sum || Simple and Efficient Solution — [`Solution1865_FindingPairsWithACertainSum_Approach2.java`](./Solution1865_FindingPairsWithACertainSum_Approach2.java)

#### 📝 Explanation

**Intuition**

We need a data structure that supports:

1. Incrementing an element in $nums2$ ($add$ operation).
2. Counting the number of pairs $(i, j)$ such that:
$nums1[i] + nums2[j] == target$ ($count$ operation).

Naively iterating over all pairs in $count$ would be too slow because $nums2$ can be up to $10^5$ in length. So we need a faster way to get counts, ideally using frequency maps.

---

**Approach**

1. Keep a frequency map for $nums1$ $freq1$ and $nums2$ $freq2$ to quickly get how many times a number appears.

    - $freq1[val]$ = how many times $val$ appears in $nums1$.
    - $freq2[val]$ = how many times $val$ appears in $nums2$.

2. When performing $add(index, val)$ on $nums2$:

    - Update $nums2[index]$.
    - Update $freq2$ by decrementing the old value count and incrementing the new value count.

3. When performing $count(target)$:

    - For each unique value $v1$ in $nums1$ (from $freq1$):

      - Compute: $v2 = target - v1$.
      - If $v2$ exists in $freq2$, add $freq1[v1],   freq2[v2]$ to the total.

This avoids iterating over all $nums2$ elements directly and makes $count$ proportional to the number of unique elements in $nums1$, which is small $(\le 1000)$.

_Explanation source: [original post](https://leetcode.com/problems/finding-pairs-with-a-certain-sum/solutions/6925376/)_

```java
import java.util.*;

public class Solution1865_FindingPairsWithACertainSum_Approach2 {
    class FindSumPairs {
        int[] nums1;
        int[] nums2;
    
        Map<Integer, Integer> freq1;
        Map<Integer, Integer> freq2;
        List<Integer> sortedNums1Keys;
    
        public FindSumPairs(int[] arr1, int[] arr2) {
            nums1 = arr1;
            nums2 = arr2;
    
            freq1 = new HashMap<>();
            freq2 = new HashMap<>();
    
            for (int val : nums1) {
                freq1.put(val, freq1.getOrDefault(val, 0) + 1);
            }
            sortedNums1Keys = new ArrayList<>(freq1.keySet());
            Collections.sort(sortedNums1Keys);
    
            for (int val : nums2) {
                freq2.put(val, freq2.getOrDefault(val, 0) + 1);
            }
        }
    
        public void add(int index, int val) {
            int oldVal = nums2[index];
            int newVal = oldVal + val;
    
            int oldCount = freq2.get(oldVal);
            if (oldCount == 1) {
                freq2.remove(oldVal);
            } else {
                freq2.put(oldVal, oldCount - 1);
            }
    
            freq2.put(newVal, freq2.getOrDefault(newVal, 0) + 1);
            nums2[index] = newVal;
        }
    
        public int count(int target) {
            int total = 0;
            for (int val1 : sortedNums1Keys) {
                if (val1 > target)
                    break;
    
                int val2 = target - val1;
                Integer count2 = freq2.get(val2);
                if (count2 != null) {
                    total += freq1.get(val1) * count2;
                }
            }
            return total;
        }
    }
}
```

### 💡 Approach 3: Brute --> Better --> Optimal  (Something New) — [`Solution1865_FindingPairsWithACertainSum_Approach3.java`](./Solution1865_FindingPairsWithACertainSum_Approach3.java)

#### 📝 Explanation

**🔍 Problem Summary**

You’re given two arrays:

* `nums1` (length ≤ 1000)
* `nums2` (length ≤ 100000)

You need to support:

* `add(index, val)` → `nums2[index] += val`
* `count(tot)` → return number of `(i, j)` pairs where `nums1[i] + nums2[j] == tot`

---

**✅ Approach 1: Brute-Force**

**Intuition**

Loop through all pairs `(i, j)` and check if the sum equals the target.

**Complexity**

* Time: `O(n1 * n2)` for each `count` call
* Space: `O(1)`

**⚙️ Approach 2: Better Using HashMap on-the-fly**

**Intuition**

Each `count(tot)` can use a hashmap of `nums2` frequencies (built fresh each time).

---

**Complexity**

* Time: `O(n^2)` for count
* Space: `O(n^2)`

---

**🚀 Approach 3: Optimal (Persistent Frequency Map)**

**Intuition**

Precompute frequency of elements in `nums2` and update on-the-fly.

**Complexity**

* `add(index, val)` → `O(1)`
* `count(tot)` → `O(n1)`
* Space: `O(n2)` for the frequency map

---

**🔬 Deep Testcase Explanation**

**Example**

1. **count(7)** → Find `i, j` where `nums1[i] + nums2[j] == 7`
   For each value in `nums1`, check `tot - val` in `nums2_freq`:

   * 1 → need 6 → no
   * 2 → need 5 → exists 3 times
   * 3 → need 4 → exists 2 times
     So total: `3*3 + 1*2 = 11`

2. **add(3, 2)** → index 3 in `nums2` becomes 4 → freq of 2--, 4++

3. **count(8)** →
   Need pairs adding to 8

   * 3 → needs 5 → freq = 3
     So only (5,2) and (5,4) → Total = 2

---

**📊 Comparison of Approaches**

$$O(n)$$
| Approach    | Time for `add()` | Time for `count()` | Extra Space | Notes                         |
| ----------- | ---------------- | ------------------ | ----------- | ----------------------------- |
| Brute-force | $$O(1) $$            | $$O(n^1 × n^2)$$         | $$O(1)$$        | Too slow for large inputs     |
| Better      | O(1)             |$$ O(n^2) $$             | O$$(n^2)$$       | Builds map each time          |
| ✅ Optimal   | O(1)             |$$ O(n^1)$$              | O$$(n^2) $$      | Maintains freq map of `nums2` |

**📘 Deep Test Case Explanation (Optimal Approach)**

**Step-by-step**

* `nums1 = [1, 1, 2, 2, 2, 3]`
* `nums2 = [1, 4, 5, 2, 5, 4]`

Precomputed freq of nums2:

Now we compute for each element of `nums1` the needed complement:

| nums1\[i] | target - nums1\[i] | freq in nums2 | Contribution |
| --------- | ------------------ | ------------- | ------------ |
| 1         | 6                  | 0             | 0            |
| 1         | 6                  | 0             | 0            |
| 2         | 5                  | 2             | 2            |
| 2         | 5                  | 2             | 2            |
| 2         | 5                  | 2             | 2            |
| 3         | 4                  | 2             | 2            |

Total = `0 + 0 + 2 + 2 + 2 + 2 = 8`

_Explanation source: [original post](https://leetcode.com/problems/finding-pairs-with-a-certain-sum/solutions/6924332/)_

```java
import java.util.*;

public class Solution1865_FindingPairsWithACertainSum_Approach3 {
    class FindSumPairs {
        int[] n1, n2;
    
        public FindSumPairs(int[] nums1, int[] nums2) {
            n1 = nums1;
            n2 = nums2;
        }
    
        public void add(int index, int val) {
            n2[index] += val;
        }
    
        public int count(int tot) {
            int res = 0;
            for (int x : n1) {
                for (int y : n2) {
                    if (x + y == tot) res++;
                }
            }
            return res;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1865_FindingPairsWithACertainSum_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_1865_finding_pairs_with_a_certain_sum/java/Solution1865_FindingPairsWithACertainSum_Approach1Test.java)
- [`Solution1865_FindingPairsWithACertainSum_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_1865_finding_pairs_with_a_certain_sum/java/Solution1865_FindingPairsWithACertainSum_Approach2Test.java)
- [`Solution1865_FindingPairsWithACertainSum_Approach3Test.java`](../../../../../../test/java/leetcode/design/lc_1865_finding_pairs_with_a_certain_sum/java/Solution1865_FindingPairsWithACertainSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
