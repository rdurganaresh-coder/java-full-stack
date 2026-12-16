<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #179 — Largest Number

### *Strings · Array, String, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#179** | 🟡 Medium | Array, String, Greedy, Sorting | [`Solution0179_LargestNumber_Approach1.java`](./Solution0179_LargestNumber_Approach1.java) · [`Solution0179_LargestNumber_Approach2.java`](./Solution0179_LargestNumber_Approach2.java) · [`Solution0179_LargestNumber_Approach3.java`](./Solution0179_LargestNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a list of non-negative integers `nums`, arrange them such that they form the largest number and return it.

Since the result may be very large, so you need to return a string instead of an integer.

**Example 1:**
    
    
    **Input:** nums = [10,2]
    **Output:** "210"
    

**Example 2:**
    
    
    **Input:** nums = [3,30,34,5,9]
    **Output:** "9534330"
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0179_LargestNumber_Approach1.java`](./Solution0179_LargestNumber_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To solve this, convert numbers to strings, sort them by custom logic (comparing concatenated values), and join them to form the largest possible number, handling leading zeros.

**Approach**

<!-- Describe your approach to solving the problem. -->
1) Convert Integers to Strings: Since comparing individual digits of integers won\'t work directly for concatenation, first convert the integer array into an array of strings. This allows us to concatenate and compare the results of a + b and b + a.

2) Custom Sorting: Use a custom comparator to sort the string array. The comparator should compare two strings a and b by checking the results of a + b vs b + a. If a + b is larger, then a should come before b in the sorted array.

3) Edge Case: After sorting, if the largest number is "0" (i.e., if the first element in the sorted array is "0"), return "0", since this means all numbers were zeros.

4) Construct the Result: Use a StringBuilder to concatenate all the strings in the sorted array into the final result.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
the total complexity is: O(nlogn)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
the overall space complexity is: O(n)

_Explanation source: [original post](https://leetcode.com/problems/largest-number/solutions/5785445/)_

```java
import java.util.*;

public class Solution0179_LargestNumber_Approach1 {

    public String largestNumber(int[] nums) {
        // Convert each integer to a string
        String[] numStrings = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            numStrings[i] = Integer.toString(nums[i]);
        }

        // Sort strings based on concatenated values
        Arrays.sort(numStrings, (a, b) -> (b + a).compareTo(a + b));

        // Handle the case where the largest number is zero
        if (numStrings[0].equals("0")) {
            return "0";
        }

        // Concatenate sorted strings to form the largest number
        StringBuilder largestNum = new StringBuilder();
        for (String numStr : numStrings) {
            largestNum.append(numStr);
        }

        return largestNum.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0179_LargestNumber_Approach2.java`](./Solution0179_LargestNumber_Approach2.java)

```java
import java.util.*;

public class Solution0179_LargestNumber_Approach2 {

    public String largestNumber(int[] nums) {
        // Sort the numbers using Quick Sort
        quickSort(nums, 0, nums.length - 1);
        // Concatenate sorted numbers to form the largest number
        StringBuilder largestNum = new StringBuilder();
        for (int num : nums) {
            largestNum.append(num);
        }
        // Handle the case where the largest number is zero
        return largestNum.charAt(0) == '0' ? "0" : largestNum.toString();
    }

    private void quickSort(int[] nums, int left, int right) {
        // Base case: if the range has one or no elements, it is already sorted
        if (left >= right) return;
        // Partition the array and get the pivot index
        int pivotIndex = partition(nums, left, right);
        // Recursively sort the sub-arrays
        quickSort(nums, left, pivotIndex - 1);
        quickSort(nums, pivotIndex + 1, right);
    }

    private int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int lowIndex = left;
        // Rearrange elements so that those greater than the pivot are on the left
        for (int i = left; i < right; ++i) {
            if (compare(nums[i], pivot)) {
                swap(nums, i, lowIndex);
                ++lowIndex;
            }
        }
        // Place the pivot in its correct position
        swap(nums, lowIndex, right);
        return lowIndex;
    }

    private boolean compare(int firstNum, int secondNum) {
        // Compare concatenated strings to decide the order
        String str1 = String.valueOf(firstNum) + String.valueOf(secondNum);
        String str2 = String.valueOf(secondNum) + String.valueOf(firstNum);
        return str1.compareTo(str2) > 0;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0179_LargestNumber_Approach3.java`](./Solution0179_LargestNumber_Approach3.java)

```java
import java.util.*;

public class Solution0179_LargestNumber_Approach3 {

    public String largestNumber(int[] nums) {
        // Sort the numbers using Merge Sort
        List<Integer> sortedNums = mergeSort(nums, 0, nums.length - 1);
        // Concatenate sorted numbers to form the largest number
        StringBuilder largestNum = new StringBuilder();
        for (int num : sortedNums) {
            largestNum.append(num);
        }
        // Handle the case where the largest number is zero
        return largestNum.charAt(0) == '0' ? "0" : largestNum.toString();
    }

    private List<Integer> mergeSort(int[] nums, int left, int right) {
        // Base case: a single element is already sorted
        if (left >= right) return List.of(nums[left]);
        int mid = left + (right - left) / 2;
        // Recursively sort the left and right halves
        List<Integer> leftHalf = mergeSort(nums, left, mid);
        List<Integer> rightHalf = mergeSort(nums, mid + 1, right);
        // Merge the sorted halves
        return merge(leftHalf, rightHalf);
    }

    private List<Integer> merge(
        List<Integer> leftHalf,
        List<Integer> rightHalf
    ) {
        List<Integer> sortedNums = new ArrayList<>();
        int leftIndex = 0, rightIndex = 0;
        // Merge the two halves based on custom comparison
        while (leftIndex < leftHalf.size() && rightIndex < rightHalf.size()) {
            if (compare(leftHalf.get(leftIndex), rightHalf.get(rightIndex))) {
                sortedNums.add(leftHalf.get(leftIndex++));
            } else {
                sortedNums.add(rightHalf.get(rightIndex++));
            }
        }
        // Append remaining elements from left half
        while (leftIndex < leftHalf.size()) sortedNums.add(
            leftHalf.get(leftIndex++)
        );
        // Append remaining elements from right half
        while (rightIndex < rightHalf.size()) sortedNums.add(
            rightHalf.get(rightIndex++)
        );
        return sortedNums;
    }

    private boolean compare(int firstNum, int secondNum) {
        // Compare concatenated strings to decide the order
        String s1 = String.valueOf(firstNum) + String.valueOf(secondNum);
        String s2 = String.valueOf(secondNum) + String.valueOf(firstNum);
        return s1.compareTo(s2) > 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0179_LargestNumber_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0179_largest_number/java/Solution0179_LargestNumber_Approach1Test.java)
- [`Solution0179_LargestNumber_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0179_largest_number/java/Solution0179_LargestNumber_Approach2Test.java)
- [`Solution0179_LargestNumber_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0179_largest_number/java/Solution0179_LargestNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
