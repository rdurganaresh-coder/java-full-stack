<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1863 — Sum of All Subset XOR Totals

### *Backtracking · Array, Math, Backtracking, Bit Manipulation, Combinatorics, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1863** | 🟢 Easy | Array, Math, Backtracking, Bit Manipulation, Combinatorics, Enumeration | [`Solution1863_SumOfAllSubsetXorTotals_Approach1.java`](./Solution1863_SumOfAllSubsetXorTotals_Approach1.java) · [`Solution1863_SumOfAllSubsetXorTotals_Approach2.java`](./Solution1863_SumOfAllSubsetXorTotals_Approach2.java) · [`Solution1863_SumOfAllSubsetXorTotals_Approach3.java`](./Solution1863_SumOfAllSubsetXorTotals_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-all-subset-xor-totals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **XOR total** of an array is defined as the bitwise `XOR` of**all its elements** , or `0` if the array is**empty**.

  * For example, the **XOR total** of the array `[2,5,6]` is `2 XOR 5 XOR 6 = 1`.



Given an array `nums`, return _the**sum** of all **XOR totals** for every **subset** of _`nums`. 

**Note:** Subsets with the **same** elements should be counted **multiple** times.

An array `a` is a **subset** of an array `b` if `a` can be obtained from `b` by deleting some (possibly zero) elements of `b`.

**Example 1:**
    
    
    **Input:** nums = [1,3]
    **Output:** 6
    **Explanation:** The 4 subsets of [1,3] are:
    - The empty subset has an XOR total of 0.
    - [1] has an XOR total of 1.
    - [3] has an XOR total of 3.
    - [1,3] has an XOR total of 1 XOR 3 = 2.
    0 + 1 + 3 + 2 = 6
    

**Example 2:**
    
    
    **Input:** nums = [5,1,6]
    **Output:** 28
    **Explanation:** The 8 subsets of [5,1,6] are:
    - The empty subset has an XOR total of 0.
    - [5] has an XOR total of 5.
    - [1] has an XOR total of 1.
    - [6] has an XOR total of 6.
    - [5,1] has an XOR total of 5 XOR 1 = 4.
    - [5,6] has an XOR total of 5 XOR 6 = 3.
    - [1,6] has an XOR total of 1 XOR 6 = 7.
    - [5,1,6] has an XOR total of 5 XOR 1 XOR 6 = 2.
    0 + 5 + 1 + 6 + 4 + 3 + 7 + 2 = 28
    

**Example 3:**
    
    
    **Input:** nums = [3,4,5,6,7,8]
    **Output:** 480
    **Explanation:** The sum of all XOR totals for every subset is 480.
    

**Constraints:**

  * `1 <= nums.length <= 12`
  * `1 <= nums[i] <= 20`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1863_SumOfAllSubsetXorTotals_Approach1.java`](./Solution1863_SumOfAllSubsetXorTotals_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

*Why use Backtracking?*

One of the indicators from the description to use backtracking are the words "All subset". Looking at the constraints, the length of the input array is relatively small, so we can approach this question using brute force.

*General Approach*

1.  Firstly, we need to generate all the possible subsets from the input array.
2.  Then, for all calculated subsets, calculate the XOR of all elements in each subset.
3.  Return the sum of all calculated XORs.

*Detailed Approach*
1. Generate all possible subsets:
We can recursively generate all possible subsets given an array. For each element in the array, you will have two choices: Include the current element in the array in the generated subset, or withhold the current element from the generated subset.
Visualization:

2. If we are going the step by step approach, we would store all the subsets in a list and calculate their XORs. However, this is not necessary as we can calculate the ongoing XOR total while generating the subsets. The trick is to be able to remember the state of the current xor that is calculated for each recursive step.

3. As we are not explicitly storing the subsets in a list, we just need to return the sum of the calculated xor when the current element is considered + the calculated xor when the current element is not considered.

*Code*

_Explanation source: [original post](https://leetcode.com/problems/sum-of-all-subset-xor-totals/solutions/1242073/)_

```java
import java.util.*;

public class Solution1863_SumOfAllSubsetXorTotals_Approach1 {
    public int subsetXORSum(int[] nums) {
        List<List<Integer>> subsets = new ArrayList<>();
        // Generate all of the subsets
        generateSubsets(nums, 0, new ArrayList<>(), subsets);

        // Compute the XOR total for each subset and add to the result
        int result = 0;
        for (List<Integer> subset : subsets) {
            int subsetXORTotal = 0;
            for (int num : subset) {
                subsetXORTotal ^= num;
            }
            result += subsetXORTotal;
        }
        return result;
    }

    private void generateSubsets(int[] nums, int index, List<Integer> subset, List<List<Integer>> subsets) {
        // Base case: index reached end of nums
        // Add the current subset to subsets
        if (index == nums.length) {
            subsets.add(new ArrayList<>(subset));
            return;
        }

        // Generate subsets with nums[i]
        subset.add(nums[index]);
        generateSubsets(nums, index + 1, subset, subsets);
        subset.remove(subset.size() - 1);

        // Generate subsets without nums[i]
        generateSubsets(nums, index + 1, subset, subsets);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1863_SumOfAllSubsetXorTotals_Approach2.java`](./Solution1863_SumOfAllSubsetXorTotals_Approach2.java)

```java
import java.util.*;

public class Solution1863_SumOfAllSubsetXorTotals_Approach2 {
    public int subsetXORSum(int[] nums) {
        return XORSum(nums, 0, 0);
    }

    private int XORSum(int[] nums, int index, int currentXOR) {
        // Return currentXOR when all elements in nums are already considered
        if (index == nums.length) return currentXOR;

        // Calculate sum of subset xor with current element
        int withElement = XORSum(nums, index + 1, currentXOR ^ nums[index]);

        // Calculate sum of subset xor without current element
        int withoutElement = XORSum(nums, index + 1, currentXOR);

        // Return sum of xor totals
        return withElement + withoutElement;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1863_SumOfAllSubsetXorTotals_Approach3.java`](./Solution1863_SumOfAllSubsetXorTotals_Approach3.java)

```java
import java.util.*;

public class Solution1863_SumOfAllSubsetXorTotals_Approach3 {
    public int subsetXORSum(int[] nums) {
        int result = 0;
        // Capture each bit that is set in any of the elements
        for (int num : nums) {
            result |= num;
        }
        // Multiply by the number of subset XOR totals that will have each bit set
        return result << (nums.length - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1863_SumOfAllSubsetXorTotals_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1863_sum_of_all_subset_xor_totals/java/Solution1863_SumOfAllSubsetXorTotals_Approach1Test.java)
- [`Solution1863_SumOfAllSubsetXorTotals_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1863_sum_of_all_subset_xor_totals/java/Solution1863_SumOfAllSubsetXorTotals_Approach2Test.java)
- [`Solution1863_SumOfAllSubsetXorTotals_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1863_sum_of_all_subset_xor_totals/java/Solution1863_SumOfAllSubsetXorTotals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
