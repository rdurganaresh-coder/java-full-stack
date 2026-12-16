<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3159 — Find Occurrences of an Element in an Array

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3159** | 🟡 Medium | Array, Hash Table | [`Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1.java`](./Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1.java) · [`Solution3159_FindOccurrencesOfAnElementInAnArray_Approach2.java`](./Solution3159_FindOccurrencesOfAnElementInAnArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-occurrences-of-an-element-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`, an integer array `queries`, and an integer `x`.

For each `queries[i]`, you need to find the index of the `queries[i]^th` occurrence of `x` in the `nums` array. If there are fewer than `queries[i]` occurrences of `x`, the answer should be -1 for that query.

Return an integer array `answer` containing the answers to all queries.

**Example 1:**

**Input:** nums = [1,3,1,7], queries = [1,3,2,4], x = 1

**Output:** [0,-1,2,-1]

**Explanation:**

  * For the 1^st query, the first occurrence of 1 is at index 0.
  * For the 2^nd query, there are only two occurrences of 1 in `nums`, so the answer is -1.
  * For the 3^rd query, the second occurrence of 1 is at index 2.
  * For the 4^th query, there are only two occurrences of 1 in `nums`, so the answer is -1.



**Example 2:**

**Input:** nums = [1,2,3], queries = [10], x = 5

**Output:** [-1]

**Explanation:**

  * For the 1^st query, 5 doesn't exist in `nums`, so the answer is -1.



**Constraints:**

  * `1 <= nums.length, queries.length <= 10^5`
  * `1 <= queries[i] <= 10^5`
  * `1 <= nums[i], x <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Finding Indexes of Specific Occurrences — [`Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1.java`](./Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1.java)

#### 📝 Explanation

**Approach**

1. *Count and Map Occurrences of x:*
    - The code iterates through the nums array to count occurrences
    of the integer x.
    - For each occurrence of x, it maps the occurrence count to the corresponding index in nums.
    - This is done using an unordered map (mp), where the key is the occurrence count and the value is the index of that occurrence.

2. *Prepare the Query Results:*

    - The code then processes each element in the queries array.
    - For each query, it checks if the queries[i]th occurrence of x exists in the map.
    - If it exists, the corresponding index is retrieved from the map and placed into the queries array. If not, -1 is placed instead.

3. *Finally, the modified queries array, which now contains the answers to all queries, is returned.*

**Complexity**

- Time complexity: $$O(nums.length + queries.length)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(nums.length)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Example Walkthrough**

*Consider an example:*

- nums = [1, 2, 3, 2, 4, 2, 5]
- queries = [1, 2, 3, 4]
- x = 2

1. Count and Map Occurrences:
---

    Initialize an unordered map mp.
    Traverse nums:
    At nums[1] = 2: Count = 1, Map: {1: 1}
    At nums[3] = 2: Count = 2, Map: {1: 1, 2: 3}
    At nums[5] = 2: Count = 3, Map: {1: 1, 2: 3, 3: 5}

2. Prepare the Query Results:

---

    For each query in queries:
    Query 1: Found in map, result is 1
    Query 2: Found in map, result is 3
    Query 3: Found in map, result is 5
    Query 4: Not found in map, result is -1
    Updated queries array: [1, 3, 5, -1]

Return the Results:

---

    The modified queries array [1, 3, 5, -1] is returned as the final answer.

_Explanation source: [original post](https://leetcode.com/problems/find-occurrences-of-an-element-in-an-array/solutions/5208055/)_

```java
import java.util.*;

public class Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1 {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        // Map to store occurrence count and corresponding index
        HashMap<Integer, Integer> mp = new HashMap<>();
        int count = 0;  // Counter for occurrences of x
        int n = nums.length;  // Size of the nums array

        // Traverse the nums array to count occurrences of x
        for (int i = 0; i < n; i++) {
            if (nums[i] == x) {
                count++;  // Increment count when x is found
                mp.put(count, i);  // Map the current count to the index i
            }
        }

        // Process each query to find the index of the queries[i]th occurrence of x
        for (int i = 0; i < queries.length; i++) {
            if (mp.containsKey(queries[i])) {
                // If the occurrence exists in the map, update queries[i] with the index
                queries[i] = mp.get(queries[i]);
            } else {
                // If the occurrence does not exist, update queries[i] with -1
                queries[i] = -1;
            }
        }

        // Return the modified queries array containing the results
        return queries;
    }
}
```

### 💡 Approach 2: Solution in Java — [`Solution3159_FindOccurrencesOfAnElementInAnArray_Approach2.java`](./Solution3159_FindOccurrencesOfAnElementInAnArray_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-occurrences-of-an-element-in-an-array/solutions/8431232/)_

```java
import java.util.*;

public class Solution3159_FindOccurrencesOfAnElementInAnArray_Approach2 {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        int n = nums.length;
        int count =0;
        int freq[] = new int[n];
        int k =0;

        for(int i =0 ;i<n ;i++){
            if(nums[i]==x){
                count++;
                freq[k]=i;
                k++;
            }
        }

        int[] ans = new int[queries.length];
        for(int i =0 ;i<queries.length ;i++){
            if(count<queries[i]){
                ans[i] = -1;
            }
            else{
                ans[i] = freq[queries[i]-1];
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3159_find_occurrences_of_an_element_in_an_array/java/Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1Test.java)
- [`Solution3159_FindOccurrencesOfAnElementInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3159_find_occurrences_of_an_element_in_an_array/java/Solution3159_FindOccurrencesOfAnElementInAnArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
