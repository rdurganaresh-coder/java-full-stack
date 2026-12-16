<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #60 — Permutation Sequence

### *Bit Manipulation & Math · Math, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#60** | 🔴 Hard | Math, Recursion | [`Solution0060_PermutationSequence_Approach1.java`](./Solution0060_PermutationSequence_Approach1.java) · [`Solution0060_PermutationSequence_Approach2.java`](./Solution0060_PermutationSequence_Approach2.java) | [Open Problem](https://leetcode.com/problems/permutation-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The set `[1, 2, 3, ..., n]` contains a total of `n!` unique permutations.

By listing and labeling all of the permutations in order, we get the following sequence for `n = 3`:

  1. `"123"`
  2. `"132"`
  3. `"213"`
  4. `"231"`
  5. `"312"`
  6. `"321"`



Given `n` and `k`, return the `k^th` permutation sequence.

**Example 1:**
    
    
    **Input:** n = 3, k = 3
    **Output:** "213"
    

**Example 2:**
    
    
    **Input:** n = 4, k = 9
    **Output:** "2314"
    

**Example 3:**
    
    
    **Input:** n = 3, k = 1
    **Output:** "123"
    

**Constraints:**

  * `1 <= n <= 9`
  * `1 <= k <= n!`

---

## ☕ Java Solutions

### 💡 Approach 1: Mathematical Approach |⚡CLEAN CODE⚡| ✅✅BEATS 94.83%🍨| 🗝️ EASY EXPLANATION🧊 | — [`Solution0060_PermutationSequence_Approach1.java`](./Solution0060_PermutationSequence_Approach1.java)

#### 📝 Explanation

**Intuition**

The set [1, 2, 3, ..., n] contains a total of n! unique permutations.
We need to get kth permutation.

**Approach**

1. Initialize a list to store the no of permutation digits.
2. Initialize fact to count overall permutations possible and a stringbuilder for storing numbers.
3. Operation :
*  Add numbers to list and calculate factorial.
*  Divide fact by n, to get permutations for n-1 digits.
*  Decrement k for 0 indexed calculations.
4. While loop :
   *  Traverse in a endless while loop with base condition, untill list get empty.
   * Append (k / fact)th indexed number from list(e.g 16/6) to the stringbuilder.
   * Remove that number which is appended from list.
   *  Update k as (k % fact) and fact as (fact / list.size()).
5. Return string value of stringbuilder.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/permutation-sequence/solutions/6604582/)_

```java
import java.util.*;

public class Solution0060_PermutationSequence_Approach1 {
    public String getPermutation(int n, int k) {
      List<Integer> list=new ArrayList<>();
      int fact=1;
      for(int i=1;i<=n;i++){
            fact*=i;
            list.add(i);
      }  
      fact/=n;
      k-=1;
      StringBuilder sb=new StringBuilder();
      while(true){
        sb.append(list.get(k / fact));
        list.remove(k / fact);
        if(list.size() == 0)break;
        k%=fact;
        fact/=list.size();
      }
      return String.valueOf(sb);
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0060_PermutationSequence_Approach2.java`](./Solution0060_PermutationSequence_Approach2.java)

```java
import java.util.*;

public class Solution0060_PermutationSequence_Approach2 {

    // Time complexity O(N^2) becuase of remove method
    public String getPermutation(int n, int k) {
        StringBuilder kthPerm = new StringBuilder();
        int fact = 1;
        //this list will contain all the values from 1 to n for reference
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i < n; i++) {
            fact = fact * i;
            list.add(i);
        }
        list.add(n);
        k--;
        while (true) {
            kthPerm.append(list.get(k / fact));
            list.remove(k / fact);
            if (list.size() == 0) break;
            k = k % fact;
            fact = fact / (list.size());
        }
        return kthPerm.toString();
    }

    {
        //Bruteforce solution (gives TLE) similar to Next Permutation problem no.31

        //         public String getPermutation(int n, int k) {
        //         int[] num = new int[n];
        //         for (int i = 1; i<=n; i++) {
        //             num[i-1] = i;
        //         }
        //         for (int i = 1; i<k; i++) {
        //             nextPermutation(num);
        //         }
        //         return numToString(num);
        //     }

        //     public void nextPermutation(int[] nums) {
        //         int pivot = nums.length-1;
        //         while (pivot>0 && nums[pivot]<nums[pivot-1]) {
        //             pivot--;
        //         }
        //         pivot--;
        //         int j = nums.length-1;
        //         while (j>0 && nums[j]<nums[pivot]) {
        //             j--;
        //         }
        //         System.out.println(pivot+" "+j);
        //         swap(nums, j, pivot);
        //         reverse(nums, pivot+1);
        //     }

        //     public void reverse(int[] num, int start) {
        //         int end = num.length-1;
        //         while (start<end) {
        //             int temp = num[start];
        //             num[start] = num[end];
        //             num[end] = temp;
        //             start++;
        //             end--;
        //         }
        //     }

        //     public void swap(int[] num, int i, int j) {
        //         int temp = num[i];
        //         num[i] = num[j];
        //         num[j] = temp;
        //     }

        //     public String numToString(int[] arr) {
        //         StringBuilder sb = new StringBuilder();
        //         for (int num: arr)
        //             sb.append(num);
        //         return sb.toString();
        //     }

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0060_PermutationSequence_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0060_permutation_sequence/java/Solution0060_PermutationSequence_Approach1Test.java)
- [`Solution0060_PermutationSequence_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0060_permutation_sequence/java/Solution0060_PermutationSequence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
