<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #3507 — Minimum Pair Removal to Sort Array I

### *Linked Lists · Array, Hash Table, Linked List, Heap (Priority Queue), Simulation, Doubly-Linked List, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3507** | 🟢 Easy | Array, Hash Table, Linked List, Heap (Priority Queue), Simulation, Doubly-Linked List, Ordered Set | [`Solution3507_MinimumPairRemovalToSortArrayI_Approach1.java`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach1.java) · [`Solution3507_MinimumPairRemovalToSortArrayI_Approach2.java`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach2.java) · [`Solution3507_MinimumPairRemovalToSortArrayI_Approach3.java`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-pair-removal-to-sort-array-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums`, you can perform the following operation any number of times:

  * Select the **adjacent** pair with the **minimum** sum in `nums`. If multiple such pairs exist, choose the leftmost one.
  * Replace the pair with their sum.



Return the **minimum number of operations** needed to make the array **non-decreasing**.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous element (if it exists).

**Example 1:**

**Input:** nums = [5,2,3,1]

**Output:** 2

**Explanation:**

  * The pair `(3,1)` has the minimum sum of 4. After replacement, `nums = [5,2,4]`.
  * The pair `(2,4)` has the minimum sum of 6. After replacement, `nums = [5,6]`.



The array `nums` became non-decreasing in two operations.

**Example 2:**

**Input:** nums = [1,2,2]

**Output:** 0

**Explanation:**

The array `nums` is already sorted.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `-1000 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3507_MinimumPairRemovalToSortArrayI_Approach1.java`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach1.java)

```java
import java.util.*;

public class Solution3507_MinimumPairRemovalToSortArrayI_Approach1 {

    public int minimumPairRemoval(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            list.add(num);
        }
        var count = 0;

        while (list.size() > 1) {
            var isAscending = true;
            var minSum = Integer.MAX_VALUE;
            var targetIndex = -1;

            for (var i = 0; i < list.size() - 1; i++) {
                var sum = list.get(i) + list.get(i + 1);

                if (list.get(i) > list.get(i + 1)) {
                    isAscending = false;
                }

                if (sum < minSum) {
                    minSum = sum;
                    targetIndex = i;
                }
            }

            if (isAscending) {
                break;
            }

            count++;
            list.set(targetIndex, minSum);
            list.remove(targetIndex + 1);
        }

        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3507_MinimumPairRemovalToSortArrayI_Approach2.java`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach2.java)

```java
import java.util.*;

public class Solution3507_MinimumPairRemovalToSortArrayI_Approach2 {

    public int minimumPairRemoval(int[] nums) {
        var n = nums.length;
        var next = new int[n];
        Arrays.setAll(next, i -> i + 1);
        next[n - 1] = -1;
        var count = 0;

        while (n - count > 1) {
            var curr = 0;
            var target = 0;
            var targetAdjSum = nums[target] + nums[next[target]];
            var isAscending = true;

            while (curr != -1 && next[curr] != -1) {
                if (nums[curr] > nums[next[curr]]) {
                    isAscending = false;
                }

                var currAdjSum = nums[curr] + nums[next[curr]];
                if (currAdjSum < targetAdjSum) {
                    target = curr;
                    targetAdjSum = currAdjSum;
                }
                curr = next[curr];
            }

            if (isAscending) {
                break;
            }

            count++;
            next[target] = next[next[target]];
            nums[target] = targetAdjSum;
        }

        return count;
    }
}
```

### 💡 Approach 3: Step by Step | Simulation | Beats 100% 🦉 — [`Solution3507_MinimumPairRemovalToSortArrayI_Approach3.java`](./Solution3507_MinimumPairRemovalToSortArrayI_Approach3.java)

#### 📝 Explanation

**Step 1 - The Checker**

We would write a check function to see if the current array is sorted:

Or we can use built-in function:

Time Complexity: $O(N)$
**Step 2 - Min Pair**

We can find the position of the pair with the minimum sum in one linear scan:

Time Complexity: $O(N)$.
**Step 3 - Merge the Pair**

We need to merge $nums[pos]$ and $nums[pos+1]$ into $(nums[pos] + nums[pos + 1])$
This is same as adding $nums[pos+1]$ to $nums[pos]$ and removing $nums[pos+1]$ from the $nums$:

Time Complexity: $O(N)$ - because of the erase method.

**Step 4 - Put everything together**

Time Complexity: $O(N^2)$

**Note about the complexity**

In the worst-case scenario, the while loop would run $(N-1)$ times, because each time we remove 2 elements and insert just 1, i.e., each operation takes away 1 element. Since an array of just 1 element is always going to be sorted, we have $(N-1)$ operations. In each operation, we do $O(N)$  methods, which brings us to $O(N^2)$.

_Explanation source: [original post](https://leetcode.com/problems/minimum-pair-removal-to-sort-array-i/solutions/7513811/)_

```java
import java.util.*;

public class Solution3507_MinimumPairRemovalToSortArrayI_Approach3 {
    public int minPair(List<Integer> v) {
        int minSum = (int)1e9;
        int pos = -1;

        for(int i = 0; i < v.size() - 1; i ++){
            int sum = v.get(i) + v.get(i + 1);
            if (sum < minSum) {
                minSum = sum;
                pos = i;
            }
        }
        return pos;
    }

    public void mergePair(List<Integer> v, int pos) {
        v.set(pos, v.get(pos) + v.get(pos + 1));
        v.remove(pos + 1);
    }

    public int minimumPairRemoval(int[] nums) {
        List<Integer> v = new ArrayList<>();
        for(int x : nums) v.add(x);

        int ops = 0;
        while(!isSorted(v)){
            int pos = minPair(v);
            mergePair(v, pos);
            ops++;
        }
        return ops;
    }

    private boolean isSorted(List <Integer> v) {
        for(int i = 0; i < v.size() - 1; i ++){
            if(v.get(i) > v.get(i + 1)) return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3507_MinimumPairRemovalToSortArrayI_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3507_minimum_pair_removal_to_sort_array_i/java/Solution3507_MinimumPairRemovalToSortArrayI_Approach1Test.java)
- [`Solution3507_MinimumPairRemovalToSortArrayI_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3507_minimum_pair_removal_to_sort_array_i/java/Solution3507_MinimumPairRemovalToSortArrayI_Approach2Test.java)
- [`Solution3507_MinimumPairRemovalToSortArrayI_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3507_minimum_pair_removal_to_sort_array_i/java/Solution3507_MinimumPairRemovalToSortArrayI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
