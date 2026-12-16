<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1313 — Decompress Run-Length Encoded List

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1313** | 🟢 Easy | Array | [`Solution1313_DecompressRunLengthEncodedList_Approach1.java`](./Solution1313_DecompressRunLengthEncodedList_Approach1.java) · [`Solution1313_DecompressRunLengthEncodedList_Approach2.java`](./Solution1313_DecompressRunLengthEncodedList_Approach2.java) | [Open Problem](https://leetcode.com/problems/decompress-run-length-encoded-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We are given a list `nums` of integers representing a list compressed with run-length encoding.

Consider each adjacent pair of elements `[freq, val] = [nums[2*i], nums[2*i+1]]` (with `i >= 0`). For each such pair, there are `freq` elements with value `val` concatenated in a sublist. Concatenate all the sublists from left to right to generate the decompressed list.

Return the decompressed list.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** [2,4,4,4]
    **Explanation:** The first pair [1,2] means we have freq = 1 and val = 2 so we generate the array [2].
    The second pair [3,4] means we have freq = 3 and val = 4 so we generate [4,4,4].
    At the end the concatenation [2] + [4,4,4] is [2,4,4,4].
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2,3]
    **Output:** [1,3,3]
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `nums.length % 2 == 0`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: [C++/Java/C#] - Straight Forward Solutions ||  Simple Solutions Explained — [`Solution1313_DecompressRunLengthEncodedList_Approach1.java`](./Solution1313_DecompressRunLengthEncodedList_Approach1.java)

#### 📝 Explanation

We extract each pair and repeat the value by its frequency. The resulting decompressed list is useful for further analysis or manipulation.

------------

To solve this problem in C#, we need to get the frequency and value pairs from the array, where they are stored at odd and even indices respectively. This can be achieved by iterating through the array and collecting both values, which are then stored in an ArrayList.
Finally, we can use the ToArray method to return the extracted values by copying them to a new array. This approach is efficient and easy to understand, making it a useful solution for this problem.

_Explanation source: [original post](https://leetcode.com/problems/decompress-run-length-encoded-list/solutions/2090522/)_

```java
import java.util.*;

public class Solution1313_DecompressRunLengthEncodedList_Approach1 {
    public int[] decompressRLElist(int[] nums) {
        ArrayList<Integer> resList = new ArrayList<Integer>();  
        for (int i = 0; i < nums.length; i++) {
            int fre = nums[i++];  
            int val = nums[i];  
            for (int j = 0; j < fre; j++) 
                resList.add(val);  
        }
        int[] resArray = new int[resList.size()]; 
        Arrays.setAll(resArray, resList::get);  
        return resArray;  
    }
}
```

### 💡 Approach 2: ✅ 100% Beats | Beginner-Friendly |  Java, C, C++, JavaScript, Python — [`Solution1313_DecompressRunLengthEncodedList_Approach2.java`](./Solution1313_DecompressRunLengthEncodedList_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem involves decompressing a run-length encoded list. Run-length encoding (RLE) is a simple form of data compression where consecutive elements are stored as a single value and its frequency. For example,**[3, 1, 2, 4]** means 1 appears 3 times, followed by 4 appearing 2 times," resulting in **[1, 1, 1, 4, 4]**.

1)Iterate through the input array in pairs (frequency, value).
2)For each pair, append the value to the result list as many times as specified by the frequency.

**Approach**

<!-- Describe your approach to solving the problem. -->
**1)Calculate Total Length:**
Iterate through the input array in steps of 2.
Sum up all the frequency values to determine the total length of the decompressed array.

**2)Initialize Result Array:**
Create an array or list to store the decompressed values, with a size equal to the total length calculated in the previous step.

**3)Fill Result Array:**
Iterate through the input array again in steps of 2.
For each pair (freq, val), append val to the result array freq times.

**4)Return Result:**
Return the decompressed array or list.

**Complexity**

- Time complexity:
**O(n)**, where n is the total number of elements in the  decompressed array.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
**O(n)**, where n is the total number of elements in the decompressed array.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/decompress-run-length-encoded-list/solutions/6475062/)_

```java
import java.util.*;

public class Solution1313_DecompressRunLengthEncodedList_Approach2 {
    public int[] decompressRLElist(int[] nums) {
        int totalLength =0;
        int index=0;
        for(int i=0; i<nums.length; i=i+2){
            totalLength = totalLength+nums[i];

        }
        int[] result = new int[totalLength];
        
        for (int i = 0; i < nums.length; i =i+2) {
            int freq = nums[i];      
            int val = nums[i + 1];
            Arrays.fill(result,index,index+freq,val);
            index = index+freq;   
            
        }
        
        return result; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1313_DecompressRunLengthEncodedList_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1313_decompress_run_length_encoded_list/java/Solution1313_DecompressRunLengthEncodedList_Approach1Test.java)
- [`Solution1313_DecompressRunLengthEncodedList_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1313_decompress_run_length_encoded_list/java/Solution1313_DecompressRunLengthEncodedList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
