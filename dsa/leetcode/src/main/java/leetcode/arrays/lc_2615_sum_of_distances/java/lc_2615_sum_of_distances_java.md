<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2615 — Sum of Distances

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2615** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution2615_SumOfDistances_Approach1.java`](./Solution2615_SumOfDistances_Approach1.java) · [`Solution2615_SumOfDistances_Approach2.java`](./Solution2615_SumOfDistances_Approach2.java) · [`Solution2615_SumOfDistances_Approach3.java`](./Solution2615_SumOfDistances_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-distances/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

There exists an array `arr` of length `nums.length`, where `arr[i]` is the sum of `|i - j|` over all `j` such that `nums[j] == nums[i]` and `j != i`. If there is no such `j`, set `arr[i]` to be 0.

Return the array `arr`.

**Example 1:**
    
    
    **Input:** nums = [1,3,1,1,2]
    **Output:** [5,0,3,4,0]
    **Explanation:** 
    When i = 0, nums[0] == nums[2] and nums[0] == nums[3]. Therefore, arr[0] = |0 - 2| + |0 - 3| = 5. 
    When i = 1, arr[1] = 0 because there is no other index with value 3.
    When i = 2, nums[2] == nums[0] and nums[2] == nums[3]. Therefore, arr[2] = |2 - 0| + |2 - 3| = 3. 
    When i = 3, nums[3] == nums[0] and nums[3] == nums[2]. Therefore, arr[3] = |3 - 0| + |3 - 2| = 4. 
    When i = 4, arr[4] = 0 because there is no other index with value 2. 
    
    

**Example 2:**
    
    
    **Input:** nums = [0,5,3]
    **Output:** [0,0,0]
    **Explanation:** Since each element in nums is distinct, arr[i] = 0 for all i.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`



**Note:** This question is the same as [ 2121: Intervals Between Identical Elements.](https://leetcode.com/problems/intervals-between-identical-elements/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2615_SumOfDistances_Approach1.java`](./Solution2615_SumOfDistances_Approach1.java)

```java
import java.util.*;

public class Solution2615_SumOfDistances_Approach1 {

    public long[] distance(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        long[] res = new long[n];
        for (List<Integer> group : groups.values()) {
            long total = 0;
            for (int idx : group) {
                total += idx;
            }
            long prefixTotal = 0;
            int sz = group.size();
            for (int i = 0; i < sz; i++) {
                int idx = group.get(i);
                res[idx] = total - prefixTotal * 2 + (long) idx * (2 * i - sz);
                prefixTotal += idx;
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: prefix sum + hash map | step wise optimization | video solution avaialble — [`Solution2615_SumOfDistances_Approach2.java`](./Solution2615_SumOfDistances_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. first group indices based on value
2. process each group seperately
3. pick pos i in the group say pos[i] and group has m indices
4. left contribution: (pos[i]-i0) + (pos[i]-i1) + (pos[i]-i2) +...
   left contribution : pos[i] * i - (i0+i1+i2+...) = pos[i] * i - left_sum
5. right contribution: (i4-pos[i]) + (i5-pos[i]) + (i6-pos[i]) +...
   right contribution : (i4+i5+i6+...) - pos[i] * (m-i-1) = right_sum - pos[i] * (m-i-1)
6. ans[pos[i]] = left contribution + right contribution
7. return ans array

_Explanation source: [original post](https://leetcode.com/problems/sum-of-distances/solutions/8061942/)_

```java
import java.util.*;

public class Solution2615_SumOfDistances_Approach2 {
    public long[] distance(int[] nums) {
        int n = nums.length;
        long[] ans = new long[n];

        Map<Integer, List<Integer>> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            mp.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        for (List<Integer> pos : mp.values()) {

            long sum = 0;
            for (int x : pos) sum += x;

            long leftSum = 0;
            int m = pos.size();

            for (int i = 0; i < m; i++) {
                long rightSum = sum - leftSum - pos.get(i);

                long left  = (long) pos.get(i) * i - leftSum;
                long right = rightSum - (long) pos.get(i) * (m - i - 1);

                ans[pos.get(i)] = left + right;

                leftSum += pos.get(i);
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: From O(n²) to O(n) — Easiest Prefix Sum Trick Explained | C++ | Java | Python — [`Solution2615_SumOfDistances_Approach3.java`](./Solution2615_SumOfDistances_Approach3.java)

#### 📝 Explanation

**Intuition 🌕**

Brute force idea is simple: for each index, find all same elements and sum distances.
But that becomes **O(n²)** in worst case — too slow.

Better observation:
Group all same values together and work only within those indices.

Now instead of computing distances one by one, we split it into:
- distance to elements on the **left**
- distance to elements on the **right**

Using prefix sums, we can calculate both in **O(1)** time per index.

---

**Approach**

1. Use a hashmap:
   - key → value in array
   - value → list of indices where it appears

2. For each group of indices (`arr`):
   - Build prefix sum array `pref`

3. For each index `i` in that group:
   - Left part:
     sum of distances with all indices before it
   - Right part:
     sum of distances with all indices after it

4. Add both contributions and store result

**🔹 Left side (j < i) 🌕**

We are looking at all indices **before** `i`.

Distance we want:
(arr[i] - arr[0]) + (arr[i] - arr[1]) + ... + (arr[i] - arr[i-1])

Now instead of computing one by one, we simplify:

- There are **i elements** on the left
- Each contributes `arr[i]`

So total becomes:
i * arr[i]  −  (sum of all left elements)

That’s why:
left = i * arr[i] - pref[i-1]

👉 `pref[i-1]` already stores:
(arr[0] + arr[1] + ... + arr[i-1])

---

**🔹 Right side (j > i)**

Now look at all indices **after** `i`.

Distance:
(arr[i+1] - arr[i]) + (arr[i+2] - arr[i]) + ...

Here:
- Sum of right elements = (arr[i+1] + arr[i+2] + ...)
- Number of elements = (siz - i - 1)

So:
total = (sum of right elements) − (count * arr[i])

That’s why:
right = (pref[last] - pref[i]) - (siz-i-1) * arr[i]

👉 `pref[last] - pref[i]` gives sum of all elements after `i`

---

**✅ Final**

We just add both contributions:
res[arr[i]] = left + right

👉 This gives total distance from current index to all same elements efficiently.

**Complexity**

- Time complexity:
  O(n)

- Space complexity:
  O(n)

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-distances/solutions/8062042/)_

```java
import java.util.*;

public class Solution2615_SumOfDistances_Approach3 {
    public long[] distance(int[] nums) {
        int n = nums.length;
        long[] res = new long[n];

        HashMap<Integer, ArrayList<Integer>> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            mp.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        for (ArrayList<Integer> arr : mp.values()) {
            int siz = arr.size();

            long[] pref = new long[siz];
            pref[0] = arr.get(0);

            for (int i = 1; i < siz; i++) {
                pref[i] = pref[i - 1] + arr.get(i);
            }

            for (int i = 0; i < siz; i++) {
                long left = 0, right = 0;

                if (i > 0) {
                    left = (long)i * arr.get(i) - pref[i - 1];
                }
                if (i < siz - 1) {
                    right = (pref[siz - 1] - pref[i]) - (long)(siz - i - 1) * arr.get(i);
                }

                res[arr.get(i)] = left + right;
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2615_SumOfDistances_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2615_sum_of_distances/java/Solution2615_SumOfDistances_Approach1Test.java)
- [`Solution2615_SumOfDistances_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2615_sum_of_distances/java/Solution2615_SumOfDistances_Approach2Test.java)
- [`Solution2615_SumOfDistances_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2615_sum_of_distances/java/Solution2615_SumOfDistances_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
