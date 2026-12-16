<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #912 — Sort an Array

### *Heaps & Priority Queues · Array, Divide and Conquer, Sorting, Heap (Priority Queue), Merge Sort, Bucket Sort, Radix Sort, Counting Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#912** | 🟡 Medium | Array, Divide and Conquer, Sorting, Heap (Priority Queue), Merge Sort, Bucket Sort, Radix Sort, Counting Sort | [`Solution0912_SortAnArray.java`](./Solution0912_SortAnArray.java) | [Open Problem](https://leetcode.com/problems/sort-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums`, sort the array in ascending order and return it.

You must solve the problem **without using any built-in** functions in `O(nlog(n))` time complexity and with the smallest space complexity possible.

**Example 1:**
    
    
    **Input:** nums = [5,2,3,1]
    **Output:** [1,2,3,5]
    **Explanation:** After sorting the array, the positions of some numbers are not changed (for example, 2 and 3), while the positions of other numbers are changed (for example, 1 and 5).
    

**Example 2:**
    
    
    **Input:** nums = [5,1,1,2,0,0]
    **Output:** [0,0,1,1,2,5]
    **Explanation:** Note that the values of nums are not necessarily unique.
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `-5 * 10^4 <= nums[i] <= 5 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0912_SortAnArray.java`](./Solution0912_SortAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

7 Sorting Algorithms:
1. quick sort
2. top-down merge sort
3. bottom-up merge sort
4. heap sort
5. selection sort
6. insertion sort
7. bubble sort (TLE)

The implementations are as below:
1. quick sort

2. top-down merge sort

3. bottom-up merge sort

4. heap sort

5. selection sort

6. insertion sort

7. bubble sort (TLE)

_Explanation source: [original post](https://leetcode.com/problems/sort-an-array/solutions/492042/)_

```java
import java.util.*;

public class Solution0912_SortAnArray {
    //Using Merge Sort
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length-1);
        return nums;
    }
    public void mergeSort(int []arr, int low, int high){
        if(low >= high) return;

        int mid = (low+high)/2;
        mergeSort(arr, low, mid);
        mergeSort(arr, mid+1, high);
        merge(arr, low, high, mid);
    }
    public void merge(int []arr, int low, int high, int mid){
        ArrayList<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid+1;

        while(left <= mid && right <= high){
            if(arr[left] <= arr[right]){
                temp.add(arr[left]);
                left++;
            }else{
                temp.add(arr[right]);
                right++;
            }
        }
        while(left <= mid){
            temp.add(arr[left]);
            left++;
        }
        while(right <= high){
            temp.add(arr[right]);
            right++;
        }
        for(int i=low; i<= high; i++){
            arr[i] = temp.get(i-low);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0912_SortAnArrayTest.java`](../../../../../../test/java/leetcode/heaps/lc_0912_sort_an_array/java/Solution0912_SortAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
