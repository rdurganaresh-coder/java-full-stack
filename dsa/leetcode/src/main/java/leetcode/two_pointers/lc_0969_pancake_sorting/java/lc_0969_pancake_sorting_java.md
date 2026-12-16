<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #969 — Pancake Sorting

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#969** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting | [`Solution0969_PancakeSorting_Approach1.java`](./Solution0969_PancakeSorting_Approach1.java) · [`Solution0969_PancakeSorting_Approach2.java`](./Solution0969_PancakeSorting_Approach2.java) | [Open Problem](https://leetcode.com/problems/pancake-sorting/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`, sort the array by performing a series of **pancake flips**.

In one pancake flip we do the following steps:

  * Choose an integer `k` where `1 <= k <= arr.length`.
  * Reverse the sub-array `arr[0...k-1]` (**0-indexed**).



For example, if `arr = [3,2,1,4]` and we performed a pancake flip choosing `k = 3`, we reverse the sub-array `[3,2,1]`, so `arr = [_1_ ,_2_ ,_3_ ,4]` after the pancake flip at `k = 3`.

Return _an array of the_`k` _-values corresponding to a sequence of pancake flips that sort_`arr`. Any valid answer that sorts the array within `10 * arr.length` flips will be judged as correct.

**Example 1:**
    
    
    **Input:** arr = [3,2,4,1]
    **Output:** [4,2,4,3]
    **Explanation:**
    We perform 4 pancake flips, with k values 4, 2, 4, and 3.
    Starting state: arr = [3, 2, 4, 1]
    After 1st flip (k = 4): arr = [_1_ , _4_ , _2_ , _3_]
    After 2nd flip (k = 2): arr = [_4_ , _1_ , 2, 3]
    After 3rd flip (k = 4): arr = [_3_ , _2_ , _1_ , _4_]
    After 4th flip (k = 3): arr = [_1_ , _2_ , _3_ , 4], which is sorted.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,3]
    **Output:** []
    **Explanation:** The input is already sorted, so there is no need to flip anything.
    Note that other answers, such as [3, 3], would also be accepted.
    

**Constraints:**

  * `1 <= arr.length <= 100`
  * `1 <= arr[i] <= arr.length`
  * All integers in `arr` are unique (i.e. `arr` is a permutation of the integers from `1` to `arr.length`).

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0969_PancakeSorting_Approach1.java`](./Solution0969_PancakeSorting_Approach1.java)

```java
import java.util.*;

public class Solution0969_PancakeSorting_Approach1 {
    /**
     * sort like bubble-sort i.e. sink the largest number to the bottom at each round.
     */
    public List<Integer> pancakeSort(int[] A) {
        List<Integer> ans = new ArrayList<>();

        for (int valueToSort = A.length; valueToSort > 0; valueToSort--) {
            // locate the position for the value to sort in this round
            int index = this.find(A, valueToSort);

            // sink the value_to_sort to the bottom,
            // with at most two steps of pancake flipping.
            if (index == valueToSort - 1)
                continue;
            // 1). flip the value to the head if necessary
            if (index != 0) {
                ans.add(index + 1);
                this.flip(A, index + 1);
            }
            // 2). now that the value is at the head, flip it to the bottom
            ans.add(valueToSort);
            this.flip(A, valueToSort);
        }

        return ans;
    }

    protected void flip(int[] sublist, int k) {
        int i = 0;
        while (i < k / 2) {
            int temp = sublist[i];
            sublist[i] = sublist[k - i - 1];
            sublist[k - i - 1] = temp;
            i += 1;
        }
    }

    protected int find(int[] a, int target) {
        for (int i = 0; i < a.length; i++)
            if (a[i] == target)
                return i;
        return -1;
    }
}
```

### 💡 Approach 2: 🔥From Bill Gates' Research Paper to LeetCode | Pancake Sorting | Greedy + Prefix Reversal — [`Solution0969_PancakeSorting_Approach2.java`](./Solution0969_PancakeSorting_Approach2.java)

#### 📝 Explanation

**Intuition**

The main idea is to place the largest remaining element at its correct position in each iteration.

We can only perform prefix reversals (flips), so we use at most two flips to move the current maximum element to its correct position:

1. Bring the maximum element to the beginning.
2. Move it from the beginning to its correct position.

After placing the maximum element, we reduce the unsorted portion and repeat.

[👉Bill Gates' Research Paper Link :- Click](https://smallpdf.com/file#s=cc76bad3-9fef-417a-b707-e78a02dd1332)

**Approach**

1. Initialize `end = arr.length` and an empty list `ans` to store flip operations.
2. Find the index of the current maximum element (`end`) using the `find()` method.
3. Flip the array from index `0` to `idx` to bring the maximum element to the beginning.
4. Flip the array from index `0` to `end - 1` to move the maximum element to its correct position.
5. Store both flip sizes (`idx + 1` and `end`) in the answer list.
6. Decrease `end` and repeat until the array is sorted.
7. Return the list of flip operations.

**Complexity Analysis**

- **Time Complexity: O(n²)** — Finding the maximum element takes O(n), and flipping takes O(n) in the worst case. We repeat this process for each element.
- **Space Complexity: O(1) auxiliary space** — We modify the input array in place. The answer list is excluded from auxiliary space.

_Explanation source: [original post](https://leetcode.com/problems/pancake-sorting/solutions/8643452/)_

```java
import java.util.*;

public class Solution0969_PancakeSorting_Approach2 {
    public void flip(int arr[], int end) {
        int start = 0;

        while (start < end) {
            int temp = arr[start];
            arr[start++] = arr[end];
            arr[end--] = temp;
        }
    }

    public int find(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public List<Integer> pancakeSort(int[] arr) {
        int end = arr.length;
        List<Integer> ans = new ArrayList<>();

        while (end != 1) {
            int idx = find(arr, end);

            flip(arr, idx);
            flip(arr, end - 1);

            ans.add(idx + 1);
            ans.add(end);

            end--;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0969_PancakeSorting_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0969_pancake_sorting/java/Solution0969_PancakeSorting_Approach1Test.java)
- [`Solution0969_PancakeSorting_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0969_pancake_sorting/java/Solution0969_PancakeSorting_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
