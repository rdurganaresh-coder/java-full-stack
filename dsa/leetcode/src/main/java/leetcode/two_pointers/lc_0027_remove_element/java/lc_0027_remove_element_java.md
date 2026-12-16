<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #27 — Remove Element

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#27** | 🟢 Easy | Array, Two Pointers | [`Solution0027_RemoveElement_Approach1.java`](./Solution0027_RemoveElement_Approach1.java) · [`Solution0027_RemoveElement_Approach2.java`](./Solution0027_RemoveElement_Approach2.java) · [`Solution0027_RemoveElement_Approach3.java`](./Solution0027_RemoveElement_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-element/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `val`, remove all occurrences of `val` in `nums` [**in-place**](https://en.wikipedia.org/wiki/In-place_algorithm). The order of the elements may be changed. Then return _the number of elements in_`nums` _which are not equal to_`val`.

Consider the number of elements in `nums` which are not equal to `val` be `k`, to get accepted, you need to do the following things:

  * Change the array `nums` such that the first `k` elements of `nums` contain the elements which are not equal to `val`. The remaining elements of `nums` are not important as well as the size of `nums`.
  * Return `k`.



**Custom Judge:**

The judge will test your solution with the following code:
    
    
    int[] nums = [...]; // Input array
    int val = ...; // Value to remove
    int[] expectedNums = [...]; // The expected answer with correct length.
                                // It is sorted with no values equaling val.
    
    int k = removeElement(nums, val); // Calls your implementation
    
    assert k == expectedNums.length;
    sort(nums, 0, k); // Sort the first k elements of nums
    for (int i = 0; i < actualLength; i++) {
        assert nums[i] == expectedNums[i];
    }
    

If all assertions pass, then your solution will be **accepted**.

**Example 1:**
    
    
    **Input:** nums = [3,2,2,3], val = 3
    **Output:** 2, nums = [2,2,_,_]
    **Explanation:** Your function should return k = 2, with the first two elements of nums being 2.
    It does not matter what you leave beyond the returned k (hence they are underscores).
    

**Example 2:**
    
    
    **Input:** nums = [0,1,2,2,3,0,4,2], val = 2
    **Output:** 5, nums = [0,1,4,0,3,_,_,_]
    **Explanation:** Your function should return k = 5, with the first five elements of nums containing 0, 0, 1, 3, and 4.
    Note that the five elements can be returned in any order.
    It does not matter what you leave beyond the returned k (hence they are underscores).
    

**Constraints:**

  * `0 <= nums.length <= 100`
  * `0 <= nums[i] <= 50`
  * `0 <= val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Step by Step explanation — [`Solution0027_RemoveElement_Approach1.java`](./Solution0027_RemoveElement_Approach1.java)

#### 📝 Explanation

**Intuition**

Move current number if the number is not equal to `val`.

---

**Solution Video Link**

**[⭐️ 27. Remove Element is available from here](https://youtu.be/GDOxAHN4RSE)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

When we find numbers which are not equal to `val`, move current number to `k` position.

Let's see how it works!

**The first step**

We don't do anything.

**The second step**

They are different number. Update the number at `k` with the current number and `k` and `i` move next

**The third step**

We do the same thing of the second step. In the end

**The fourth step**

We don't do anything. `i` moves next

Finish. All we have to do is just to return `k`

Easy!😃
Let's see solution codes!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialize `k`**:
   - A variable `k` is initialized to `0`.
   - `k` will be used to keep track of the position in the list where the next element that is not equal to `val` should be placed.

2. **Loop through the List**:
   - A `for` loop is used to iterate through each index `i` of the list `nums`.
   - `range(len(nums))` generates a sequence of indices from `0` to `len(nums) - 1`.

3. **Check if the Current Element is not Equal to `val`**:
   - Inside the loop, an `if` statement checks if the current element `nums[i]` is not equal to `val`.
   - If the condition is true, it means the element should be kept in the list.

4. **Place the Element in the Correct Position**:
   - If the current element `nums[i]` is not equal to `val`, it is assigned to the position `k` in the list.
   - This effectively moves the element to the next available position for elements that are not `val`.

5. **Increment `k`**:
   - After placing the element in the correct position, `k` is incremented by `1`.
   - This prepares `k` to point to the next position for the next element that is not equal to `val`.

6. **Return the Count of Elements not Equal to `val`**:
   - After the loop completes, the function returns the value of `k`.
   - `k` represents the number of elements in the list that are not equal to `val`.

**Summary**

- The function iterates through the list, checking each element.
- If an element is not equal to the specified value (`val`), it is moved to the front of the list, and `k` is incremented.
- The function finally returns `k`, which is the count of elements that are not equal to `val`.

This algorithm modifies the list in-place and ensures that the first `k` elements of `nums` contain the elements that are not equal to `val`.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ My other video**

**[⭐️ 15. 3sum is available from here](https://youtu.be/9HDVSJn3obo)**

_Explanation source: [original post](https://leetcode.com/problems/remove-element/solutions/5468263/)_

```java
import java.util.*;

public class Solution0027_RemoveElement_Approach1 {
    public int removeElement(int[] nums, int val) {
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;        
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% 🔥 | Easy to Understand 💡 | Efficient ⚡ | 2 Approaches 🔄 — [`Solution0027_RemoveElement_Approach2.java`](./Solution0027_RemoveElement_Approach2.java)

#### 📝 Explanation

**Intuition**

My first thought was to simply remove all occurrences of the target value from the array. Python's `remove()` method can help with this, though we need to keep removing until there are no more instances of the value left.

**Approach**

The solution works like this:
1. Use a while loop to check if the target value `val` exists in the `nums` list
2. As long as `val` is present in the list, use the `remove()` method to delete one occurrence
3. The `remove()` method finds and removes the first occurrence of the value
4. Continue this process until no more instances of `val` remain in the list
5. Since we're modifying the list in-place, the changes are reflected in the original array

For example, with `nums = [3,2,2,3]` and `val = 3`:
- First iteration: remove first 3 → [2,2,3]
- Second iteration: remove second 3 → [2,2]
- 3 not in list anymore, exit loop
- Result: [2,2] with k = 2

**Complexity**

- Time complexity: $$O(n^2)$$

  In the worst case, if all elements equal `val`, we need to remove `n` elements. Each `remove()` operation takes $$O(n)$$ time because it needs to search for the element and shift remaining elements. So total time is $$O(n \times n) = O(n^2)$$.

- Space complexity: $$O(1)$$

  We're modifying the list in-place without using any additional data structures, so we only use constant extra space.

**Intuition**

My first thought was to use a two-pointer approach. Instead of actually removing elements (which is expensive), I can overwrite elements that should stay at the beginning of the array, effectively "removing" the unwanted values by placing all valid elements at the front.

**Approach**

The solution uses an efficient in-place modification strategy:
1. Initialize a pointer `i` at 0, which tracks where the next valid element should be placed
2. Iterate through each number in the array
3. If the current number is not equal to `val`, it's a number we want to keep:
   - Place it at position `i` in the array
   - Increment `i` to move to the next available position
4. If the current number equals `val`, skip it (don't increment `i`)
5. After the loop, all valid elements are at the front of the array (indices 0 to i-1)
6. Return `i`, which represents the count of valid elements

For example, with `nums = [3,2,2,3]` and `val = 3`:
- num=3: skip (3 == val)
- num=2: nums[0]=2, i=1
- num=2: nums[1]=2, i=2
- num=3: skip (3 == val)
- Result: [2,2,2,3], return 2

**Complexity**

- Time complexity: $$O(n)$$

  We iterate through the array exactly once, where `n` is the length of the array. Each operation inside the loop is constant time.

- Space complexity: $$O(1)$$

  We only use a single pointer variable `i` for tracking. The modification is done in-place without any extra data structures.

_Explanation source: [original post](https://leetcode.com/problems/remove-element/solutions/7263332/)_

```java
import java.util.*;

public class Solution0027_RemoveElement_Approach2 {
    public int removeElement(int[] nums, int val) {
        int i = 0;
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != val) {
                nums[i] = nums[j];
                i++;
            }
        }
        return i;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0027_RemoveElement_Approach3.java`](./Solution0027_RemoveElement_Approach3.java)

```java
import java.util.*;

public class Solution0027_RemoveElement_Approach3 {

    public void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public int removeElement(int[] nums, int val) {
        int boundary = nums.length - 1;
        int i = 0;
        while (i <= boundary) {
            if (nums[i] == val) {
                swap(nums, i, boundary);
                boundary -= 1;
            } else {
                i += 1;
            }
        }
        return i;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0027_RemoveElement_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0027_remove_element/java/Solution0027_RemoveElement_Approach1Test.java)
- [`Solution0027_RemoveElement_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0027_remove_element/java/Solution0027_RemoveElement_Approach2Test.java)
- [`Solution0027_RemoveElement_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0027_remove_element/java/Solution0027_RemoveElement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
