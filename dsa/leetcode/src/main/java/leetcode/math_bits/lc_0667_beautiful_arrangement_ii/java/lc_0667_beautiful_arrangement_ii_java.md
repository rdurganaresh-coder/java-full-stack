<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #667 — Beautiful Arrangement II

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#667** | 🟡 Medium | Array, Math | [`Solution0667_BeautifulArrangementIi_Approach1.java`](./Solution0667_BeautifulArrangementIi_Approach1.java) · [`Solution0667_BeautifulArrangementIi_Approach2.java`](./Solution0667_BeautifulArrangementIi_Approach2.java) · [`Solution0667_BeautifulArrangementIi_Approach3.java`](./Solution0667_BeautifulArrangementIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/beautiful-arrangement-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `n` and `k`, construct a list `answer` that contains `n` different positive integers ranging from `1` to `n` and obeys the following requirement:

  * Suppose this list is `answer = [a_1, a_2, a_3, ... , a_n]`, then the list `[|a_1 - a_2|, |a_2 - a_3|, |a_3 - a_4|, ... , |a_n-1 - a_n|]` has exactly `k` distinct integers.



Return _the list_ `answer`. If there multiple valid answers, return **any of them**.

**Example 1:**
    
    
    **Input:** n = 3, k = 1
    **Output:** [1,2,3]
    Explanation: The [1,2,3] has three different positive integers ranging from 1 to 3, and the [1,1] has exactly 1 distinct integer: 1
    

**Example 2:**
    
    
    **Input:** n = 3, k = 2
    **Output:** [1,3,2]
    Explanation: The [1,3,2] has three different positive integers ranging from 1 to 3, and the [2,1] has exactly 2 distinct integers: 1 and 2.
    

**Constraints:**

  * `1 <= k < n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0667_BeautifulArrangementIi_Approach1.java`](./Solution0667_BeautifulArrangementIi_Approach1.java)

```java
import java.util.*;

public class Solution0667_BeautifulArrangementIi_Approach1 {

    private ArrayList<ArrayList<Integer>> permutations(int[] nums) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<ArrayList<Integer>>();
        permute(ans, nums, 0);
        return ans;
    }

    private void permute(
        ArrayList<ArrayList<Integer>> ans,
        int[] nums,
        int start
    ) {
        if (start >= nums.length) {
            ArrayList<Integer> cur = new ArrayList<Integer>();
            for (int x : nums) cur.add(x);
            ans.add(cur);
        } else {
            for (int i = start; i < nums.length; i++) {
                swap(nums, start, i);
                permute(ans, nums, start + 1);
                swap(nums, start, i);
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private int numUniqueDiffs(ArrayList<Integer> arr) {
        boolean[] seen = new boolean[arr.size()];
        int ans = 0;

        for (int i = 0; i < arr.size() - 1; i++) {
            int delta = Math.abs(arr.get(i) - arr.get(i + 1));
            if (!seen[delta]) {
                ans++;
                seen[delta] = true;
            }
        }
        return ans;
    }

    public int[] constructArray(int n, int k) {
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = i + 1;
        }
        for (ArrayList<Integer> cand : permutations(nums)) {
            if (numUniqueDiffs(cand) == k) {
                int[] ans = new int[n];
                int i = 0;
                for (int x : cand) ans[i++] = x;
                return ans;
            }
        }
        return null;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0667_BeautifulArrangementIi_Approach2.java`](./Solution0667_BeautifulArrangementIi_Approach2.java)

```java
import java.util.*;

public class Solution0667_BeautifulArrangementIi_Approach2 {

    public int[] constructArray(int n, int k) {
        int[] ans = new int[n];
        int c = 0;
        for (int v = 1; v < n - k; v++) {
            ans[c++] = v;
        }
        for (int i = 0; i <= k; i++) {
            ans[c++] = (i % 2 == 0) ? (n - k + i / 2) : (n - i / 2);
        }
        return ans;
    }
}
```

### 💡 Approach 3: Fastest and simplest algorithm — [`Solution0667_BeautifulArrangementIi_Approach3.java`](./Solution0667_BeautifulArrangementIi_Approach3.java)

#### 📝 Explanation

**Problem definition**

For the output array, you need to calculate the absolute difference of each adjacent items. The number of unique absolute differences needs to be exactly k.
For example in [1,3,2]:
abs(1-3) = 2
abs(3-2) = 1
Thus [2,1] with 2 unique values as in example 2.
credits: [@Frans Valli](/u/FransV)

**Approach**

Divide the array into 2 halves. The left half will contain numbers continously increasing by 1. The right half will contain numbers, such that the **differences** are continously decreasing by 1.

Move the max element to (n-k) index. The left half will have `1, 2, 3, ... n-k+1`. The right half will contain minimum and maximum numbers (from the elements that are left over)

Example:
For n=6 and k=1: Base case: max is at 6th position:
1,2,3,4,5,6
differences:
 1,1,1,1,1

For n=6 and k=2: Max is at 5th position
1,2,3,4,6,5
differences:
 1,1,1,2,1 -> 2 unique

For n=6 and k=3: Max is at 4th position
1,2,3,6,4,5
differences:
 1,1,3,2,1 -> 3 unique

For n=6 and k=4: Max is at 3rd position
1,2,6,3,5,4
differences:
 1,4,3,2,1   -> 4 unique

For n=6 and k=5: Max is at 2nd position
1,6,2,5,3,4
differences:
 5,4,3,2,1 -> 5 unique

**Procedure**

Let's take example of n=6 and k=3:
Let max = 6 and min =1

First add all n-k elements to result while incrementing min
res = [1,2,3], min = 4,max=6

Then, add max and min to the result alternatively, decreasing max and increasing min when adding them

Steps:
res = [1,2,3,6], min = 4, max = 5

res = [1,2,3,6,4], min = 5, max = 5

res = [1,2,3,6,4,5], min = 5, max = 4

credits: [@piyushkumar1993](/u/piyushkumar1993)

_Explanation source: [original post](https://leetcode.com/problems/beautiful-arrangement-ii/solutions/6925010/)_

```java
import java.util.*;

public class Solution0667_BeautifulArrangementIi_Approach3 {
    public int[] constructArray(int n, int k) {
        int[] res = new int[n];
        int left = 1, right = n;

        // 1,2,3... 
        for ( int i=0; i < (n-k); i++ ) {
            res[i] = left++;
        }

        // maximum element at (n-k)th index
        res[n-k] = right--;

        boolean add_left = true;
        
        // for index b/w [n-k+1,n) -> alternate b/w min and max
        for ( int i=n-k+1; i < n; i++ ) {
            res[i] = (add_left) ? left++ : right--;
            add_left = !add_left;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0667_BeautifulArrangementIi_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0667_beautiful_arrangement_ii/java/Solution0667_BeautifulArrangementIi_Approach1Test.java)
- [`Solution0667_BeautifulArrangementIi_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0667_beautiful_arrangement_ii/java/Solution0667_BeautifulArrangementIi_Approach2Test.java)
- [`Solution0667_BeautifulArrangementIi_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0667_beautiful_arrangement_ii/java/Solution0667_BeautifulArrangementIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
