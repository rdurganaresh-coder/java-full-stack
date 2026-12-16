<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #35 — Search Insert Position

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#35** | 🟢 Easy | Array, Binary Search | [`Solution0035_SearchInsertPosition_Approach1.java`](./Solution0035_SearchInsertPosition_Approach1.java) · [`Solution0035_SearchInsertPosition_Approach2.java`](./Solution0035_SearchInsertPosition_Approach2.java) · [`Solution0035_SearchInsertPosition_Approach3.java`](./Solution0035_SearchInsertPosition_Approach3.java) | [Open Problem](https://leetcode.com/problems/search-insert-position/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

You must write an algorithm with `O(log n)` runtime complexity.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,6], target = 5
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** nums = [1,3,5,6], target = 2
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** nums = [1,3,5,6], target = 7
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `nums` contains **distinct** values sorted in **ascending** order.
  * `-10^4 <= target <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Return middle or left pointer — [`Solution0035_SearchInsertPosition_Approach1.java`](./Solution0035_SearchInsertPosition_Approach1.java)

#### 📝 Explanation

**Intuition**

Return middle or left pointer.

---

**Solution Video Link**

**[⭐️ Search Insert Position video is available from here](https://youtu.be/NermHA7VkEc)**

Thank you for your support!

---

**Approach**

The description says "Given a sorted array of distinct integers and ..." and "You must write an algorithm with $$O(log n)$$ runtime complexity".

So we should solve this question with `binary search`.

There are two cases that we should focus on. One is we have the target in the array and the other is we don't have the target in the array.

First of all, let's see we have the target in the array. Actually this is just typical binary search.

---

⭐️ Points

---

Now middle number(= `M`) is less than the `target`(= 5), so move left pointer(= `L`) to `M + 1`.

Now middle pointer is at index `2`. middle number is equal to the target.

That is typical case.

---

Let's look at the case where the target number is not present.

Now middle number is greater than the target, so move `R` to `M - 1`.

Now middle number is less than the target, so move `L` to `M + 1`.

Now `L` is greater than `R`. We stop binary search. As a result, we don't find the target.

The description says "return the index where it would be if it were inserted in order."

In this case, we should insert the target into index `1`. As you see, `L` is now at index `1`, so

---

⭐️ Points

Return left index if you don't find the target.

---

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Initialize Left and Right Pointers**

- **Explanation**: We initialize two pointers, `left` and `right`. `left` starts at the beginning of the list (`0`), and `right` starts at the end of the list (`len(nums) - 1`). These pointers help in performing the binary search.

**Binary Search Loop**

- **Explanation**: This `while` loop continues as long as `left` is less than or equal to `right`. The condition ensures that we are still considering a valid portion of the list to search.

**Calculate Midpoint**

- **Explanation**: Calculate the middle index `mid` of the current range defined by `left` and `right`. The `//` operator performs integer division.

**Check if Midpoint is Target**

- **Explanation**: If the element at the midpoint (`nums[mid]`) is equal to the `target`, we have found the target, and we return the index `mid`.

**Adjust Right Pointer**

- **Explanation**: If the element at the midpoint (`nums[mid]`) is greater than the `target`, it means the target must be in the left half of the current range. We adjust the `right` pointer to `mid - 1` to narrow the search to the left half.

**Adjust Left Pointer**

- **Explanation**: If the element at the midpoint (`nums[mid]`) is less than the `target`, it means the target must be in the right half of the current range. We adjust the `left` pointer to `mid + 1` to narrow the search to the right half.

**Return Insertion Point**

- **Explanation**: If the `target` is not found in the list, the `while` loop will terminate when `left` is greater than `right`. At this point, `left` will be the index where the `target` should be inserted to maintain the sorted order. We return `left` as the insertion point.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**My Next Question**

**[⭐️ 53. Maximum Subarray video is available from here](https://youtu.be/xV8vFEcLBCE)**

_Explanation source: [original post](https://leetcode.com/problems/search-insert-position/solutions/5361984/)_

```java
import java.util.*;

public class Solution0035_SearchInsertPosition_Approach1 {
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return left;        
    }
}
```

### 💡 Approach 2: Time: 100% Space: 97.87% Search Insert Position in a Sorted Array (Linear Search Approach) — [`Solution0035_SearchInsertPosition_Approach2.java`](./Solution0035_SearchInsertPosition_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to find the index at which a target value should be inserted in a sorted array nums so that the order is maintained. If the target is already present, return its index. Otherwise, return the position it would be inserted to keep the list sorted.

**Approach**

<!-- Describe your approach to solving the problem. -->
Linear Search: Iterate through the array to check if the target exists. If found, return the index.

Backward Search: If not found, traverse from the end to find the first element less than the target, and return its index + 1.

Edge Case Handling: Explicit checks for arrays of size 1, although these checks are redundant due to earlier loops.

**Complexity**

- Time complexity: O(n)
Because we are scanning the array once in a forward loop and potentially again in a backward loop.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
Only a few variables are used for indexing, no extra space is
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/search-insert-position/solutions/6785961/)_

```java
import java.util.*;

public class Solution0035_SearchInsertPosition_Approach2 {
    public int searchInsert(int[] nums, int target) {
        int size = nums.length;
        for (int i = 0 ; i < size ; i++){
            if(nums[i]==target){
                return i;
            }
        }
        int q=size-1;
        while(q>=0){
            if(target==0 && nums[0]>0){
                return 0;

            }
            if(nums[q]<target){
                return q+1;
            }
            else if(nums[0]>target){
                return 0;
            }
            q--;
            
        }
        
        if (size == 1 && target>nums[0]){
            return 1;
        }
        else if (size == 1 && target<nums[0]){
            return 0;
        }
        return -1;
    }
}
```

### 💡 Approach 3: 🚀 Best Optimal Solution | O(log n) | Beats 100% | Java | C++ | Python | JavaScript — [`Solution0035_SearchInsertPosition_Approach3.java`](./Solution0035_SearchInsertPosition_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

We are given a **sorted array** and a **target value**.

We must return:

1️⃣ The index if the target exists
2️⃣ Otherwise the **index where the target should be inserted** to keep the array sorted.

Example:

Output:

Because `5` already exists at index `2`.

---

Example where target does not exist:

Output:

Because `2` should be inserted between `1` and `3`.

Since the array is **sorted**, we can solve this efficiently using **Binary Search**.

---

**⚙️ Approach**

We use **Binary Search** to narrow down the correct position.

Initialize:

Now we repeatedly find the middle element.

---

**Case 1**

If:

Then the target already exists, so we return `mid`.

---

**Case 2**

If:

Then the target must lie **to the right side**, so we move:

---

**Case 3**

If:

Then the target must lie **to the left side**, so we move:

---

We continue until the search space becomes invalid:

At this point the element **does not exist**, but we know exactly where it should be inserted.

---

**🔍 Why We Return**

After the loop ends, the target was not found.
The variable `mid` represents the **last middle position checked**.

Now we determine where the target should go.

---

**Case 1**

If:

Then the target should come **after this position**.

Example:

Last checked:

Since:

Insert at:

---

**Case 2**

If:

Then the target should be inserted **before this position**.

Example:

Last checked:

Since:

Insert at:

This correctly handles the case where the target should be placed **at the beginning of the array**.

If we always returned `mid + 1`, this test case would fail.

So the ternary condition correctly determines the insertion index.

---

**⏱️ Complexity Analysis**

**Time Complexity:** `O(log n)`

Binary Search cuts the search space in half every iteration.

---

**Space Complexity:** `O(1)`

No extra memory is used.

---

**💻 Code**

---

**✅ Key Idea**

Binary Search helps us quickly find where the target should be placed.

If the target is not found, we use the last checked position (`mid`) to determine whether the element should be inserted **before or after that position**.

---

_Explanation source: [original post](https://leetcode.com/problems/search-insert-position/solutions/7642685/)_

```java
import java.util.*;

public class Solution0035_SearchInsertPosition_Approach3 {
    public int searchInsert(int[] nums, int target) {

        int start = 0;
        int end = nums.length - 1;
        int mid = 0;

        while (start <= end) {

            mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            else if (nums[mid] < target) {
                start = mid + 1;
            }

            else {
                end = mid - 1;
            }
        }

        return (target > nums[mid]) ? mid + 1 : mid;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0035_SearchInsertPosition_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0035_search_insert_position/java/Solution0035_SearchInsertPosition_Approach1Test.java)
- [`Solution0035_SearchInsertPosition_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0035_search_insert_position/java/Solution0035_SearchInsertPosition_Approach2Test.java)
- [`Solution0035_SearchInsertPosition_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0035_search_insert_position/java/Solution0035_SearchInsertPosition_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
