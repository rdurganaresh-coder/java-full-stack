<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #75 — Sort Colors

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting, Quicksort, Bubble Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#75** | 🟡 Medium | Array, Two Pointers, Sorting, Quicksort, Bubble Sort | [`Solution0075_SortColors_Approach1.java`](./Solution0075_SortColors_Approach1.java) · [`Solution0075_SortColors_Approach2.java`](./Solution0075_SortColors_Approach2.java) · [`Solution0075_SortColors_Approach3.java`](./Solution0075_SortColors_Approach3.java) | [Open Problem](https://leetcode.com/problems/sort-colors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` with `n` objects colored red, white, or blue, sort them **[in-place](https://en.wikipedia.org/wiki/In-place_algorithm) **so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

You must solve this problem without using the library's sort function.

**Example 1:**

**Input:** nums = [2,0,2,1,1,0]

**Output:** [0,0,1,1,2,2]

**Explanation:**

The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.

**Example 2:**

**Input:** nums = [2,0,1]

**Output:** [0,1,2]

**Explanation:**

The array has one each of 0, 1, and 2, arranged in-place in the order 0, 1, 2.

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 300`
  * `nums[i]` is either 0, 1, or 2.



**Follow up:** Could you come up with a one-pass algorithm using only constant extra space?

---

## ☕ Java Solutions

### 💡 Approach 1: Dutch National Flag Algorithm |✅With Images|🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution0075_SortColors_Approach1.java`](./Solution0075_SortColors_Approach1.java)

#### 📝 Explanation

**🚀 Dutch National Flag Algorithm**

- The dutch national flag algorithm involves sorting the `nums` array by partitioning it into 3 segments.
- `nums[0]...nums[low - 1]` : This part should consist of **all zeroes**.
- `nums[low]...nums[mid - 1]` : This part should consist of **all ones**.
- `nums[mid]...nums[end of array]` : This part should consist of **all twos**.
- Here is how the 3 segments look like →

- We basically look for 3 possible cases for 3 values of mid here,
**1️⃣ Case 1 → Value of mid is 0**

- Swap it with `low` because we want all 0's to be before `mid`.
**2️⃣ Case 2 → Value of mid is 1**

- Increment `mid` because `1` is at the correct position it should be.
**3️⃣ Case 3 → Value of mid is 2**

- We swap it with `high` because we want all 2's to be after `high`.

- **🕒 Time Complexity:** $$O(n)$$
- **💾 Space Complexity:** $$O(1)$$
---
**🚶‍♂️ Example Walkthrough**

- Here is how it looks like for the array `nums = [0, 1, 2, 0, 1, 2]`.
- $Source : geekforgeeks$

---

---

_Explanation source: [original post](https://leetcode.com/problems/sort-colors/solutions/6751648/)_

```java
import java.util.*;

public class Solution0075_SortColors_Approach1 {
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                int tmp = nums[low];
                nums[low++] = nums[mid];
                nums[mid++] = tmp;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                int tmp = nums[mid];
                nums[mid] = nums[high];
                nums[high--] = tmp;
            }
        }
    }
}
```

### 💡 Approach 2: 【Video】2 solutions with frequency or 3 pointers — [`Solution0075_SortColors_Approach2.java`](./Solution0075_SortColors_Approach2.java)

#### 📝 Explanation

**Intuition**

Count frequency or use 3 pointers.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

I'll show you two ways to solve this question. It's good idea to have multiple solutions even if we don't meet constraints or follow-up. Solution 2 meets follow-up.

**Solution 1**

Simply if we know frequency of each number, we can solve this question, so the first step of solution 1 is to count each number. I'll keep them with `HashMap`.

Next step is to update input array. We can update it **because we know that we have 2 red, 2 white and 2 blue and order of colors.**

For instance, we have 2 red. **That means we should update index 0 and index 1 with 0.**

Then update `i` with freqency of red. **That should be the next update start point with white number**(= `1`).

Then update index `2` and `3` with white number, **because we have 2 white.**

Update `i`.

Then we will update index `4` and `5` with blue number(= `2`)

Update `i`

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
We have only red, white and blue colors.

**Step by Step Algorithm**

1. **Initialization**:
   - Create an empty dictionary `count` to store the frequency of each color (0, 1, 2).

2. **Count Frequencies**:
   - Iterate through each element in the input array `nums`.
   - For each element (color) in `nums`, update its count in the `count` dictionary. If the color is not already in the dictionary, initialize it with 0 and then increment it by 1.

   - **Explanation**:
     - Loop through each element in `nums`:
       - If `nums[i]` is already a key in `count`, increment its value by 1.
       - If `nums[i]` is not a key in `count`, add it with a value of 1.

3. **Reconstruct the Array**:
   - Initialize a variable `idx` to 0. This will be used to keep track of the position in the `nums` array where the next color should be placed.

4. **Iterate through the colors 0, 1, and 2**:
   - For each color, get its frequency from the `count` dictionary (default to 0 if the color is not present).
   - Update the segment of the `nums` array from `idx` to `idx + freq` with the current color repeated `freq` times.
   - Increment `idx` by `freq` to move to the next segment of the array for the next color.

   - **Explanation**:
     - Loop through each color (0, 1, 2):
       - Get the frequency of the current color from `count`. If the color is not found, use 0.
       - Update the segment of `nums` from `idx` to `idx + freq` with the current color repeated `freq` times.
       - Increment `idx` by `freq` to prepare for the next color.

---

**Solution 2**

We use `3` pointers which are for red, white and blue. But it's tough to manage `3` pointers at the same time, so my strategy is to fix both sides of array which are `red` (= `0`) and `blue`(= `2`)

We know that red is left side of array and blue is right side of array in the end, so seems like we should start `red` pointer from index `0` and `blue` pointer from `the last index`.

- How about `white` pointer?
We use `white` pointer for current position, so start from index `0`. If we fix both side of colors, all `white` number will be around center of array.

Let's see how it works.

Now check `white` pointer. It's pointing to `2` that is `blue`, so swap `2` and the number at `blue` pointer.

Then move `blue` pointer to next, becuase we fix `2` at the last index. The next blue number should move to `the last index - 1`.

In this case, we don't move `white` pointer, because there are cases where swapped number should move to earlier index. I'll show you later.

Anyway, Let's move on. Next check `white` pointer again. It's `0`, so swap `0` with the number at `red` pointer. They are pointing to the same `0`, so nothing will change.

We fix `0` at index `0`, so move `red` pointer to next.

In this case, we should move `white` pointer to next. **That's because all white numbers will be behind all red numbers.**

Next, check `white` pointer again. It's `0`, so swap `0` with the number at `red` pointer. Nothing will change and move `red` and `white` pointer to next.

Next, check `white` pointer again. It's `2`. It's `blue`, so swap `2` and the number at `blue` pointer. Move `blue` pointer to the next.

Next, check `white` pointer again. It's `1`. Now `white` pointer is pointing to `white` number. In this case no swap, just move `white` pointer to next **because we are tring to fix both side of array with `red` and `blue`.**

Again `white` pointer is pointing `white` number. Move `white` pointer to next. No swap.

Now `white` pointer is greater than `blue` pointer. We stop iteration. We fix both sides of array with `red` and `blue`. That leads to collecting `white` around center of array.

---

Let's see if we move `white` and `blue` pointer at the same time.

`white` pointer is now `1`. Just move `white` pointer to next.

`white` pointer is now `2`. Swap `2` with `0` at `blue` pointer.

In this case, just move `blue` pointer only but let's move `white` and `blue` pointer.

Now `white` pointer is greater than `blue` pointer. We stop iteration.

That is wrong. Let's move `blue` pointer only.

Now `white` pointer is pointing `0`, so swap `0` with the number at `red` pointer. Then move `red` and `white` to next.

We stop iteration.

Easy!😄
Let's see solution codes!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$

**Step by Step Algorithm**

1. **Initialize Pointers**:
   - Three pointers are initialized: `red`, `white`, and `blue`.
   - `red` is initialized to 0 and will track the position where the next 0 should be placed.
   - `white` is initialized to 0 and will scan through the array.
   - `blue` is initialized to the last index of `nums` and will track the position where the next 2 should be placed.

2. **Process Elements in the Array**:
   - A while loop is used to process elements until `white` surpasses `blue`.

3. **Check the Value at the `white` Pointer**:
   - If `nums[white]` is 0, swap it with the element at the `red` pointer. This ensures that 0s are moved to the beginning of the array.
   - After the swap, increment both `red` and `white` pointers.

   - **Explanation**:
     - `nums[white]` is 0, so swap it with `nums[red]` to move the 0 to the beginning of the array.
     - Increment `red` because the next 0 should go to the next position.
     - Increment `white` to continue scanning the array.

4. **Check if `nums[white]` is 1**:
   - If `nums[white]` is 1, simply increment the `white` pointer.

   - **Explanation**:
     - `nums[white]` is 1, which is already in the correct place for the middle section.
     - Increment `white` to continue scanning the array.

5. **Check if `nums[white]` is 2**:
   - If `nums[white]` is 2, swap it with the element at the `blue` pointer. This ensures that 2s are moved to the end of the array.
   - After the swap, decrement the `blue` pointer.

   - **Explanation**:
     - `nums[white]` is 2, so swap it with `nums[blue]` to move the 2 to the end of the array.
     - Decrement `blue` because the next 2 should go to the previous position.
     - Note that we do not increment `white` here because we need to recheck the element at the `white` position after the swap.

---

**⭐️ Subscribe URL**

**⭐️ My other video #15 - 3sum**

_Explanation source: [original post](https://leetcode.com/problems/sort-colors/solutions/6843641/)_

```java
import java.util.*;

public class Solution0075_SortColors_Approach2 {
    public void sortColors(int[] nums) {
        HashMap<Integer, Integer> count = new HashMap<>();
        count.put(0, 0);
        count.put(1, 0);
        count.put(2, 0);

        for (int num : nums) {
            count.put(num, count.get(num) + 1);
        }

        int idx = 0;
        for (int color = 0; color < 3; color++) {
            int freq = count.get(color);
            for (int j = 0; j < freq; j++) {
                nums[idx] = color;
                idx++;
            }
        }        
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0075_SortColors_Approach3.java`](./Solution0075_SortColors_Approach3.java)

```java
import java.util.*;

public class Solution0075_SortColors_Approach3 {

    public void sortColors(int[] nums) {
        int left = 0, mid = 0, right = nums.length - 1;
        while (mid <= right) {
            System.out.println(nums[mid]);
            if (nums[mid] == 1) mid++; else if (nums[mid] == 0) {
                swap(nums, mid++, left++);
            } else if (nums[mid] == 2) {
                swap(nums, mid, right--);
            }
        }
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0075_SortColors_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0075_sort_colors/java/Solution0075_SortColors_Approach1Test.java)
- [`Solution0075_SortColors_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0075_sort_colors/java/Solution0075_SortColors_Approach2Test.java)
- [`Solution0075_SortColors_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0075_sort_colors/java/Solution0075_SortColors_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
