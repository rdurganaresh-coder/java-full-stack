<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #80 — Remove Duplicates from Sorted Array II

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#80** | 🟡 Medium | Array, Two Pointers | [`Solution0080_RemoveDuplicatesFromSortedArrayIi.java`](./Solution0080_RemoveDuplicatesFromSortedArrayIi.java) | [Open Problem](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` sorted in **non-decreasing order** , remove some duplicates [**in-place**](https://en.wikipedia.org/wiki/In-place_algorithm) such that each unique element appears **at most twice**. The **relative order** of the elements should be kept the **same**.

Since it is impossible to change the length of the array in some languages, you must instead have the result be placed in the **first part** of the array `nums`. More formally, if there are `k` elements after removing the duplicates, then the first `k` elements of `nums` should hold the final result. It does not matter what you leave beyond the first `k` elements.

Return `k` after placing the final result in the first `k` slots of `nums`.

Do **not** allocate extra space for another array. You must do this by **modifying the input array[in-place](https://en.wikipedia.org/wiki/In-place_algorithm)** with O(1) extra memory.

**Custom Judge:**

The judge will test your solution with the following code:
    
    
    int[] nums = [...]; // Input array
    int[] expectedNums = [...]; // The expected answer with correct length
    
    int k = removeDuplicates(nums); // Calls your implementation
    
    assert k == expectedNums.length;
    for (int i = 0; i < k; i++) {
        assert nums[i] == expectedNums[i];
    }
    

If all assertions pass, then your solution will be **accepted**.

**Example 1:**
    
    
    **Input:** nums = [1,1,1,2,2,3]
    **Output:** 5, nums = [1,1,2,2,3,_]
    **Explanation:** Your function should return k = 5, with the first five elements of nums being 1, 1, 2, 2 and 3 respectively.
    It does not matter what you leave beyond the returned k (hence they are underscores).
    

**Example 2:**
    
    
    **Input:** nums = [0,0,1,1,1,1,2,3,3]
    **Output:** 7, nums = [0,0,1,1,2,3,3,_,_]
    **Explanation:** Your function should return k = 7, with the first seven elements of nums being 0, 0, 1, 1, 2, 3 and 3 respectively.
    It does not matter what you leave beyond the returned k (hence they are underscores).
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `nums` is sorted in **non-decreasing** order.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0080_RemoveDuplicatesFromSortedArrayIi.java`](./Solution0080_RemoveDuplicatesFromSortedArrayIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The point is how we can decide whether current number is valid or not.

**Solution Video**

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

Thank you for your support!

---

**Approach**

First of all, simply we don\'t have to care about the first two numbers because **each unique element appears at most twice**. Even if the first two numbers are `[0,1,,,]`, it meets the condition, so we can start from index `2`. Let\'s say `k`.

`i` is current index number.
`k` is the number to update next time

We can\'t put the same number `3` times in a row.

---

\u25FD\uFE0F Question

How can you decide current number(= `i`) is valid(= 1st or 2nd) or not(= 3rd or more).

---

My strategy is like this. If the number at `k - 2` is different from current number `i`, we should keep `i` number. In other word, it\'s time to update `k` number with `i` number.

Let\'s see how it works!

As I told you, we don\'t have to care about the first two numbers, so now `i` and `k` are at index `2`. Every time we compare current number(= `i`) with the number at `k - 2`.

Now current number and the number at `k - 2` the same, just move `i` to next. **That means we have the same number `3` time in a row.** That\'s why `k` will stay at the same index to update the number next time.

Current number is `2` the number at `k - 2` is `1`, they are different. It\'s time to update `k` number with current number, then move `k` to next.

Next, check current number and `k - 2`. They are different.

Be careful, seems like current `i` number is invalid because you see three `2` but in the previous step, we moved `2` from index `3` to index `2`, so you still see `2` at index `3` but actually it was already moved.

We can imagine like this.

Update `k` with `i`. Since update `2` with `2`, nothing will happen.

Next, current number is different from `k - 2`, so current number is valid. Update `k` with `i`

Then finish.

All we have to do is just return `k`.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. **Initialize the `k` pointer**

- **Explanation**: We initialize `k` to 2 because the problem allows each unique element to appear at most **twice**. So the first two elements are automatically considered valid, and we will start modifying the array from index 2.

**2. **Iterate through the array starting from index 2**

- **Explanation**: This loop starts from index 2 and goes until the end of the array. We skip the first two elements because we know that the first two elements are allowed to be duplicates, and we don\u2019t need to process them.
- **Main Idea**: For each element starting from index 2, we check whether it\u2019s valid (i.e., if it\'s not a duplicate appearing more than twice) by comparing it with the element located at `k - 2`.

**3. **Check if the current element is valid**

- **Explanation**: This condition checks if the current element (`nums[i]`) is different from the element located at `k - 2`. This means that we only allow an element to appear at most twice in the array.
    - If `nums[i] == nums[k - 2]`, it means the element is appearing for the third time, so it\u2019s invalid.
    - If `nums[i] != nums[k - 2]`, the current element can be allowed in the result array.
- **Main Idea**: This check ensures that any element is only repeated up to two times.

**4. **Modify the array in-place and update `k`**

- **Explanation**: If the current element is valid (i.e., it hasn\u2019t appeared more than twice), it is moved to the position `k`. Then, `k` is incremented to point to the next available position in the result array.
- **Main Idea**: The array is modified in-place, meaning we don\'t create a new array, but instead rearrange the elements of `nums` to reflect the result.

**5. **Return the length of the modified array**

- **Explanation**: Finally, the value of `k` is returned. This represents the number of valid elements in the array after removing duplicates. The first `k` elements in the array will contain the result with at most two occurrences of each unique element.
- **Main Idea**: The function returns the length of the modified array, where each element appears no more than twice.

---

**Coding Exercise**

Since it\'s good idea to have multiple solutions in real interview, let\'s solve the question in a differernt way even if it doesn\'t meet constraints.

We use `HashMap` and it has frequency of each number. If frequency of each number is less than or eaul to `2`, we keep current number.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$

---

\u2B50\uFE0F Twitter
https://twitter.com/CodingNinjaAZ

\u2B50\uFE0F Related video - #26 Remove Duplicates from Sorted Array

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/solutions/5792415/)_

```java
import java.util.*;

public class Solution0080_RemoveDuplicatesFromSortedArrayIi {
    public int removeDuplicates(int[] nums) {
        int l = 0, r = 0, n = nums.length;

        while (r < n) {
            int count = 1;
            while (r + 1 < n && nums[r] == nums[r + 1]) {
                r++;
                count++;
            }

            for (int i = 0; i < Math.min(2, count); i++) {
                nums[l] = nums[r];
                l++;
            }
            r++;
        }
        return l;
    }
}

/*
 * Time Complexity: O(n);
 * Space Complexity: O(1);
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        int count = 1;
        int index1 = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[index1]) {
                count = 1;
                index1++;
                nums[index1] = nums[i];
            } else {
                count++;
                if (count <= 2) {
                    index1++;                    
                    nums[index1] = nums[i];
                }
            };
        };
        return index1 + 1;
    }
}

class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 0;
        for (int num: nums) {
            if (k < 2 || nums[k-2] != num) {
                nums[k++] = num;
            }
        }
        return k;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0080_RemoveDuplicatesFromSortedArrayIiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0080_remove_duplicates_from_sorted_array_ii/java/Solution0080_RemoveDuplicatesFromSortedArrayIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
