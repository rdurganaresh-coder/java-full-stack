<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1630 — Arithmetic Subarrays

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1630** | 🟡 Medium | Array, Hash Table, Sorting | [`Solution1630_ArithmeticSubarrays_Approach1.java`](./Solution1630_ArithmeticSubarrays_Approach1.java) · [`Solution1630_ArithmeticSubarrays_Approach2.java`](./Solution1630_ArithmeticSubarrays_Approach2.java) · [`Solution1630_ArithmeticSubarrays_Approach3.java`](./Solution1630_ArithmeticSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/arithmetic-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A sequence of numbers is called **arithmetic** if it consists of at least two elements, and the difference between every two consecutive elements is the same. More formally, a sequence `s` is arithmetic if and only if `s[i+1] - s[i] == s[1] - s[0] `for all valid `i`.

For example, these are **arithmetic** sequences:
    
    
    1, 3, 5, 7, 9
    7, 7, 7, 7
    3, -1, -5, -9

The following sequence is not **arithmetic** :
    
    
    1, 1, 2, 5, 7

You are given an array of `n` integers, `nums`, and two arrays of `m` integers each, `l` and `r`, representing the `m` range queries, where the `i^th` query is the range `[l[i], r[i]]`. All the arrays are **0-indexed**.

Return _a list of_`boolean` _elements_ `answer` _, where_ `answer[i]` _is_ `true` _if the subarray_ `nums[l[i]], nums[l[i]+1], ... , nums[r[i]]`_can be**rearranged** to form an **arithmetic** sequence, and_ `false` _otherwise._

**Example 1:**
    
    
    **Input:** nums = [4,6,5,9,3,7], l = [0,0,2], r = [2,3,5]
    **Output:** [true,false,true]
    **Explanation:**
    In the 0^th query, the subarray is [4,6,5]. This can be rearranged as [6,5,4], which is an arithmetic sequence.
    In the 1^st query, the subarray is [4,6,5,9]. This cannot be rearranged as an arithmetic sequence.
    In the 2^nd query, the subarray is [5,9,3,7]. This can be rearranged as [3,5,7,9], which is an arithmetic sequence.

**Example 2:**
    
    
    **Input:** nums = [-12,-9,-3,-12,-6,15,20,-25,-20,-15,-10], l = [0,1,6,4,8,7], r = [4,4,9,7,9,10]
    **Output:** [false,true,false,false,true,true]
    

**Constraints:**

  * `n == nums.length`
  * `m == l.length`
  * `m == r.length`
  * `2 <= n <= 500`
  * `1 <= m <= 500`
  * `0 <= l[i] < r[i] < n`
  * `-10^5 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1630_ArithmeticSubarrays_Approach1.java`](./Solution1630_ArithmeticSubarrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

**Approaches**

**(Also explained in the code)**

**Approach 1(With Sorting)**

1. **check function:** Sorts the given array and checks if the elements form an arithmetic sequence by verifying if the difference between consecutive elements remains constant.
1. **checkArithmeticSubarrays function:** Loops through the provided ranges `l` and `r` to extract subarrays from `nums`, then checks each subarray using the `check` function to determine if they form arithmetic sequences.
1. **ans vector:** Stores the boolean results indicating whether each subarray is an arithmetic sequence or not.
1. **Return:** Returns the vector containing results for each subarray\'s arithmetic sequence check.

**Complexity**

- *Time complexity:*
   $$O(m\u22C5n\u22C5logn)$$

- *Space complexity:*
   $$O(n)$$

**Approach 2(Without Sorting)**

1. **Libraries included:**

    - **<vector>:** To use the `vector` container for arrays.
    - **<unordered_set>:** To utilize an unordered set for efficient element lookup.
    - **<climits>:** For using `INT_MAX` and `INT_MIN` constants for integer limits.
1. **Class Solution:**

    - Contains two methods:
        - **bool check(vector<int>& arr):** Checks if an array forms an arithmetic sequence.
        - **vector<bool> checkArithmeticSubarrays(vector<int>& nums, vector<int>& l, vector<int>& r):** Checks arithmetic subarrays in the given range.
1. **bool check(vector<int>& arr) function:**

    - Calculates minimum and maximum elements in the array and stores them in `minElement` and `maxElement`.
    - Populates an `unordered_set` named `arrSet` with elements from the array `arr`.
    - Determines if the array elements can form an arithmetic sequence:
        - Computes the expected common difference diff if the elements are in an arithmetic sequence.
        - Validates the sequence by checking if the elements satisfy the arithmetic sequence condition:
            - Verifies the evenly spaced property using the modulus operation.
            - Validates if the expected elements are present by checking each one against the set.
1. **vector<bool> checkArithmeticSubarrays(vector<int>& nums, vector<int>& l, vector<int>& r) function:**

    - Iterates through the ranges defined by vectors `l` and `r`.
    - Extracts subarrays from `nums` based on the provided range.
    - Applies the `check` function to each subarray and stores the result in the `ans` vector.
1. **Overall Process:**

    - The code first defines methods to verify if a given array is an arithmetic sequence and then applies this check to multiple subarrays within a range.

**Complexity**

- *Time complexity:*
   $$O(m\u22C5n)$$

- *Space complexity:*
   $$O(n)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/arithmetic-subarrays/solutions/4318821/)_

```java
import java.util.*;

public class Solution1630_ArithmeticSubarrays_Approach1 {
    public Boolean check(int[] arr) {
        Arrays.sort(arr);
        int diff = arr[1] - arr[0];
        
        for (int i = 2; i < arr.length; i++) {
            if (arr[i] - arr[i - 1] != diff) {
                return false;
            }
        }
        
        return true;
    }
    
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> ans = new ArrayList();
        for (int i = 0; i < l.length; i++) {
            int[] arr = new int[r[i] - l[i] + 1];
            for (int j = 0; j < arr.length; j++) {
                arr[j] = nums[l[i] + j];
            }
            
            ans.add(check(arr));
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1630_ArithmeticSubarrays_Approach2.java`](./Solution1630_ArithmeticSubarrays_Approach2.java)

```java
import java.util.*;

public class Solution1630_ArithmeticSubarrays_Approach2 {
    public Boolean check(int[] arr) {
        int minElement = Integer.MAX_VALUE;
        int maxElement = Integer.MIN_VALUE;
        Set<Integer> arrSet = new HashSet();
        
        for (int num : arr) {
            minElement = Math.min(minElement, num);
            maxElement = Math.max(maxElement, num);
            arrSet.add(num);
        }
        
        if ((maxElement - minElement) % (arr.length - 1) != 0) {
            return false;
        }
        
        int diff = (maxElement - minElement) / (arr.length - 1);
        int curr = minElement + diff;
        
        while (curr < maxElement) {
            if (!arrSet.contains(curr)) {
                return false;
            }
            
            curr += diff;
        }
        
        return true;
    }
    
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> ans = new ArrayList();
        for (int i = 0; i < l.length; i++) {
            int[] arr = new int[r[i] - l[i] + 1];
            for (int j = 0; j < arr.length; j++) {
                arr[j] = nums[l[i] + j];
            }
            
            ans.add(check(arr));
        }

        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1630_ArithmeticSubarrays_Approach3.java`](./Solution1630_ArithmeticSubarrays_Approach3.java)

```java
import java.util.*;

public class Solution1630_ArithmeticSubarrays_Approach3 {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> res = new ArrayList<>();

        for(int i = 0; i < l.length; i++){
            int[] subArray = Arrays.copyOfRange(nums, l[i], r[i]+1);
            Arrays.sort(subArray);
            int diff = subArray[1] - subArray[0];
            boolean isArithmatic = true;
            for(int j = 1; j < subArray.length; j++){
                if(subArray[j] - subArray[j-1] != diff){
                    isArithmatic = false;
                    break;
                }
            }
            res.add(isArithmatic);
        }
        return res;
   }
  
  /* 
  ******************************************************
  ****************** SECOND SOLUTION *******************
  ******************************************************
  */
  
   /**
     * Runtime Complexity: O(n * m)
     * Space Complexity: O(n)
     */
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> res = new ArrayList<>();

        for (int i = 0; i < l.length; i++) {
            res.add(check(nums, l[i], r[i]));
        }

        return res;
    }

    private boolean check(int[] nums, int l, int r) {
        List<Integer> subArray = new ArrayList<>();
        for (int i = l; i < r + 1; i++) {
            subArray.add(nums[i]);
        }
        Collections.sort(subArray);

        Set<Integer> diffTrack = new HashSet<>();
        diffTrack.add(Math.abs(subArray.get(0) - subArray.get(1)));

        for (int i = 2; i < subArray.size(); i++) {
            int diff = Math.abs(subArray.get(i) - subArray.get(i - 1));
            if (!diffTrack.contains(diff))
                return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1630_ArithmeticSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1630_arithmetic_subarrays/java/Solution1630_ArithmeticSubarrays_Approach1Test.java)
- [`Solution1630_ArithmeticSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1630_arithmetic_subarrays/java/Solution1630_ArithmeticSubarrays_Approach2Test.java)
- [`Solution1630_ArithmeticSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1630_arithmetic_subarrays/java/Solution1630_ArithmeticSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
