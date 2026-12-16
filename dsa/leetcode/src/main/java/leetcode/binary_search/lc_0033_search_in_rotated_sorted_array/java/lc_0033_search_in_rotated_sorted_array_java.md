<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #33 — Search in Rotated Sorted Array

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#33** | 🟡 Medium | Array, Binary Search | [`Solution0033_SearchInRotatedSortedArray_Approach1.java`](./Solution0033_SearchInRotatedSortedArray_Approach1.java) · [`Solution0033_SearchInRotatedSortedArray_Approach2.java`](./Solution0033_SearchInRotatedSortedArray_Approach2.java) · [`Solution0033_SearchInRotatedSortedArray_Approach3.java`](./Solution0033_SearchInRotatedSortedArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/search-in-rotated-sorted-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an integer array `nums` sorted in ascending order (with **distinct** values).

Prior to being passed to your function, `nums` is **possibly left rotated** at an unknown index `k` (`1 <= k < nums.length`) such that the resulting array is `[nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]` (**0-indexed**). For example, `[0,1,2,4,5,6,7]` might be left rotated by `3` indices and become `[4,5,6,7,0,1,2]`.

Given the array `nums` **after** the possible rotation and an integer `target`, return _the index of_`target` _if it is in_`nums` _, or_`-1` _if it is not in_`nums`.

You must write an algorithm with `O(log n)` runtime complexity.

**Example 1:**
    
    
    **Input:** nums = [4,5,6,7,0,1,2], target = 0
    **Output:** 4
    

**Example 2:**
    
    
    **Input:** nums = [4,5,6,7,0,1,2], target = 3
    **Output:** -1
    

**Example 3:**
    
    
    **Input:** nums = [1], target = 0
    **Output:** -1
    

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `-10^4 <= nums[i] <= 10^4`
  * All values of `nums` are **unique**.
  * `nums` is an ascending array that is possibly rotated.
  * `-10^4 <= target <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1:  Explained Super Simply Beats 100% Best Solution — [`Solution0033_SearchInRotatedSortedArray_Approach1.java`](./Solution0033_SearchInRotatedSortedArray_Approach1.java)

#### 📝 Explanation

---

**Intuition**

When an array is rotated and sorted, one part of the array is always sorted, and the other part contains the pivot (the rotated part).
Using this observation, we can decide which side to eliminate using binary search.

At any index `mid`:

* Either the **left half** is sorted
* Or the **right half** is sorted

If the target lies inside the sorted half, we move towards that half.
Otherwise, we move towards the unsorted half.

This allows us to search in `O(log n)` time.

---

**Approach**

1. Use two pointers: `start` and `end`.
2. Calculate `mid`.
3. If `nums[mid] == target`, return the index directly.
4. Determine which half is sorted:

   * If `nums[mid] > nums[end]`, **left half is sorted**.
   * Else, **right half is sorted**.
5. Check if the `target` lies inside the sorted half:

   * If yes → move towards that side.
   * Else → move towards the other side.
6. Continue until `start > end`.
7. If not found, return `-1`.

---

**Complexity**

* **Time Complexity:**
  **O(log n)** — because we use binary search.

* **Space Complexity:**
  **O(1)** — no extra data structures used.

---

_Explanation source: [original post](https://leetcode.com/problems/search-in-rotated-sorted-array/solutions/7364936/)_

```java
import java.util.*;

public class Solution0033_SearchInRotatedSortedArray_Approach1 {
    public int search(int[] nums, int target) {
        int start = 0, end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) return mid;

            // Check if left part is sorted
            if (nums[mid] >= nums[start]) {
                if (target >= nums[start] && target < nums[mid]) {
                    end = mid - 1; // move left
                } else {
                    start = mid + 1; // move right
                }
            } 
            // Right part is sorted
            else {
                if (target > nums[mid] && target <= nums[end]) {
                    start = mid + 1; // move right
                } else {
                    end = mid - 1; // move left
                }
            }
        }

        return -1;
    }
}
```

### 💡 Approach 2: 【Video】Find a sorted part in ascending order — [`Solution0033_SearchInRotatedSortedArray_Approach2.java`](./Solution0033_SearchInRotatedSortedArray_Approach2.java)

#### 📝 Explanation

**Intuition**

Find a sorted part in ascending order.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Let's think about this case.

Input array is rotated, so seems like we can't use binary search but actually we can use idea of binary search.

When we use binary search, input array is sorted in ascending order. **Let's find a part of ascending order, because the input array is rotated.**

**Why do we need to find a part of ascending order? and How?**

I'll explain why later. I'll talk about "How" at first.

First of all, **Check middle number is equal to the target.** It's false.

Next let's focus on `L` and `M`. Between then all numbers are sorted in ascending order.

The description says "There is an integer array nums sorted in ascending order". That means the original array is also sorted in ascending order.

So,

---

⭐️ Points

**if true, all numbers are sorted in ascending order between them.**

On the other hand

**if false, all numbers are sorted in ascending order between `M` and `R`.**

For example,

(This is impossible but this is image of false case)

Look at all numbers between `M` and `R`. They are sorted(= `0,1,2`). Between `L` and `M`, all numbes are not sorted because `0` is coming after `7`.

---

In this case, it's true, so we are sure all numbers are sorted between `L` and `M`.

Next, typical binary search process is to move `L` or `R` depends on size of number in `M` and the target.

In this case,

---

⭐️ Points

**if true, we are sure that target number is somewhere between `L` and `M` because all numbers are sorted(except no target case).** `L` is the samllest number and `M` is the biggest number.

On the other hand **right side between `M` and `R` is not sorted, so we are not sure target is on the right side with the above condition. And it's tough to create another condition with unsorted numbers.**

We had a question above saying "Why do we need to find a part of ascending order?"

Creating this condtion the reason why we need to find the part of ascending order.

---

Let's go back to main point. We try to find the target with the part of ascending order, but it's false this time, so **we are sure we don't have the target between `L` and `M`. So we should move `L` to `M` + 1 position**

Why + 1 instead of just `M`?

That's because at first we check if current middle number is equal to the target and it was false, that's why current middle number is definitely not the target number. Now candidates of the target number should be all numbers after the current middle number(= `0`, `1` or `2`). The next search range should be from at index `4` to `6`.

Next, middle pointer should be at index `5`.

We will repeat the same process. At first check if the current middle number is equal to the target. it's false.

Next step,

We are sure all numbers between `L` and `M` are sorted, so

We are sure we have the target number between `L` and `M`, so move `R` to `M - 1`. We have the same reason of `+1` above for `-1`.

Next, middle pointer should be at `4`.

Check middle number is equal to the target. Yes, it's true.

This example was bad lol, I didn't explain false case of

Let me explain it briefly.

That means all numbers between `L` and `M` are not sorted and all numbers between `M` and `R` are sorted, so we can use range of `M` and `R` to find the target.

In this case, `M` should be the smallest and `R` is the biggest so,

If true, `L` should be `M + 1`.
If false, `R` should be `M - 1`.

So, move `R` to `M - 1` this case. we will repeat this process.

Easy!😄
Let's see solution codes and step by step algorithm!

---

---

**Complexity**

- Time complexity: $$O(log n)$$

- Space complexity: $$O(1)$$

**Step by Step Algorithm**

1. **Initialization**

    - Set the indices of the left and right boundaries of the array to `left` and `right`, respectively.

2. **while Loop**

    - Continue the loop as long as `left` is less than or equal to `right`. This means that there is still a search range to consider.

3. **Calculate the Midpoint**

    - Calculate the midpoint `mid` of the current search range.

4. **Check the Target Value**

    - If `nums[mid]` is equal to the `target`, return the index `mid`.

5. **Adjust the Search Range (If the Left Half is Sorted)**

    - If `nums[mid]` is greater than or equal to `nums[left]`, the left half is sorted.
        - If the `target` is between `nums[left]` and `nums[mid]`, narrow the search range to the left half by setting `right` to `mid - 1`.
        - Otherwise, narrow the search range to the right half by setting `left` to `mid + 1`.

6. **Adjust the Search Range (If the Right Half is Sorted)**

    - If `nums[mid]` is less than `nums[left]`, the right half is sorted.
        - If the `target` is between `nums[mid]` and `nums[right]`, narrow the search range to the right half by setting `left` to `mid + 1`.
        - Otherwise, narrow the search range to the left half by setting `right` to `mid - 1`.

7. **If the Target is Not Found**

    - If the loop ends and the `target` is not found, return `-1`.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ My previous video**

Find the Index of the First Occurrence in a String #28

_Explanation source: [original post](https://leetcode.com/problems/search-in-rotated-sorted-array/solutions/6753669/)_

```java
import java.util.*;

public class Solution0033_SearchInRotatedSortedArray_Approach2 {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] >= nums[left]) {
                if (nums[left] <= target && target <= nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] <= target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;        
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0033_SearchInRotatedSortedArray_Approach3.java`](./Solution0033_SearchInRotatedSortedArray_Approach3.java)

```java
import java.util.*;

public class Solution0033_SearchInRotatedSortedArray_Approach3 {
    public int search(int[] nums, int target) {

        int l = 0;
        int r = nums.length - 1;

        while(l<=r){

            int mid = (l+r)/2;

            if(nums[mid] == target){
                return mid;
            }
            //left sorted
            if(nums[l]<=nums[mid]){
                if(target > nums[mid] || target < nums[l]){
                    l = mid + 1;
                }else{
                    r = mid - 1;
                }
            }else{//right sorted
                if(target < nums[mid] || target > nums [r]){
                    r = mid - 1;
                }else{
                    l = mid + 1;
                }
            }

        }

        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0033_SearchInRotatedSortedArray_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0033_search_in_rotated_sorted_array/java/Solution0033_SearchInRotatedSortedArray_Approach1Test.java)
- [`Solution0033_SearchInRotatedSortedArray_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0033_search_in_rotated_sorted_array/java/Solution0033_SearchInRotatedSortedArray_Approach2Test.java)
- [`Solution0033_SearchInRotatedSortedArray_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0033_search_in_rotated_sorted_array/java/Solution0033_SearchInRotatedSortedArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
