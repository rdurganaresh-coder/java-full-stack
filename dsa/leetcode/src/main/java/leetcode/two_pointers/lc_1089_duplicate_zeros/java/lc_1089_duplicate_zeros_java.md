<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1089 — Duplicate Zeros

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1089** | 🟢 Easy | Array, Two Pointers | [`Solution1089_DuplicateZeros_Approach1.java`](./Solution1089_DuplicateZeros_Approach1.java) · [`Solution1089_DuplicateZeros_Approach2.java`](./Solution1089_DuplicateZeros_Approach2.java) | [Open Problem](https://leetcode.com/problems/duplicate-zeros/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a fixed-length integer array `arr`, duplicate each occurrence of zero, shifting the remaining elements to the right.

**Note** that elements beyond the length of the original array are not written. Do the above modifications to the input array in place and do not return anything.

**Example 1:**
    
    
    **Input:** arr = [1,0,2,3,0,4,5,0]
    **Output:** [1,0,0,2,3,0,0,4]
    **Explanation:** After calling your function, the input array is modified to: [1,0,0,2,3,0,0,4]
    

**Example 2:**
    
    
    **Input:** arr = [1,2,3]
    **Output:** [1,2,3]
    **Explanation:** After calling your function, the input array is modified to: [1,2,3]
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `0 <= arr[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1089_DuplicateZeros_Approach1.java`](./Solution1089_DuplicateZeros_Approach1.java)

```java
import java.util.*;

public class Solution1089_DuplicateZeros_Approach1 {
    public void duplicateZeros(int[] arr) {
        int possibleDups = 0;
        int length_ = arr.length - 1;

        // Find the number of zeros to be duplicated
        // Stopping when left points beyond the last element in the original array
        // which would be part of the modified array
        for (int left = 0; left <= length_ - possibleDups; left++) {

            // Count the zeros
            if (arr[left] == 0) {

                // Edge case: This zero can't be duplicated. We have no more space,
                // as left is pointing to the last element which could be included  
                if (left == length_ - possibleDups) {
                    // For this zero we just copy it without duplication.
                    arr[length_] = 0;
                    length_ -= 1;
                    break;
                }
                possibleDups++;
            }
        }

        // Start backwards from the last element which would be part of new array.
        int last = length_ - possibleDups;

        // Copy zero twice, and non zero once.
        for (int i = last; i >= 0; i--) {
            if (arr[i] == 0) {
                arr[i + possibleDups] = 0;
                possibleDups--;
                arr[i + possibleDups] = 0;
            } else {
                arr[i + possibleDups] = arr[i];
            }
        }
    }
}
```

### 💡 Approach 2: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution1089_DuplicateZeros_Approach2.java`](./Solution1089_DuplicateZeros_Approach2.java)

#### 📝 Explanation

**Duplicate Zeros**

**🧠 Intuition**

The problem asks us to duplicate every occurrence of `0` in an array while keeping the array's original length.

When a zero is duplicated, the elements to its right shift one position further right. Elements that move beyond the end of the array are discarded.

**Important:** We must modify the original array in place.

For example:

**Input:**

**Output:**

**Explanation:**

- The first `0` is duplicated.
- The second `0` is duplicated.
- The third `0` is duplicated, but the extra elements beyond the array's length are discarded.

Your optimal solution uses a clever technique: **count the zeros first, then traverse the array backward to shift elements into their correct positions.**

Traversing backward prevents us from overwriting elements that we still need to process.

---

**⚙️ Approach 1: Brute Force — Using an Extra Array**

**💡 Intuition**

The simplest approach is to create a new array of the same length.

We traverse the original array from left to right:

- If an element is not zero, copy it into the new array.
- If an element is zero, insert two zeros.
- Stop when the new array is full.

Finally, copy the new array back into the original array.

This approach is easy to understand, but it requires additional memory.

**🔄 Algorithm**

1. Create an auxiliary array `ans` of size `n`.
2. Initialize `k = 0` to track the next position in `ans`.
3. Traverse the original array.
4. If the current element is zero:
   - Insert `0` at `ans[k]`.
   - Increment `k`.
   - If space remains, insert another `0`.
5. Otherwise, copy the current element into `ans`.
6. Stop when the auxiliary array is full.
7. Copy `ans` back into `arr`.

**📌 Step-by-Step Example**

**Input:**

Initially:

| Current Element | Action | Updated `ans` |
|---|---|---|
| `1` | Insert `1` | `[1, 0, 0, 0, 0, 0, 0, 0]` |
| `0` | Insert two zeros | `[1, 0, 0, 0, 0, 0, 0, 0]` |
| `2` | Insert `2` | `[1, 0, 0, 2, 0, 0, 0, 0]` |
| `3` | Insert `3` | `[1, 0, 0, 2, 3, 0, 0, 0]` |
| `0` | Insert two zeros | `[1, 0, 0, 2, 3, 0, 0, 0]` |

The remaining positions are filled with `4` and `5` as space allows. The final zero is beyond the available space.

**Final Output:**

**⏱️ Complexity**

- **Time Complexity:** `O(n)` because we traverse the original array and copy the result back.
- **Space Complexity:** `O(n)` because we create an additional array of size `n`.

**💻 Code**

---

**⚙️ Approach 2: Optimal — Count Zeros and Traverse Backward**

**💡 Intuition**

Your optimal solution avoids creating another array.

Instead, it counts the zeros and calculates where each element would go if the array had enough space to accommodate all duplicated zeros.

Let's understand the important variables in your code:

- `n` stores the original array length.
- `zeros` counts how many zeros are present.

Next:

Here:

- `i` points to the last element of the original array.
- `j` points to the last position of the imaginary expanded array.

We process elements **from right to left** because writing from left to right could overwrite values that we still need.

**🔑 Understanding the Important Parts of Your Code**

**1. Count the Zeros**

We count every zero because each zero requires one additional position in the expanded array.

For example:

The expanded array would conceptually contain seven elements:

But the actual array can hold only five elements.

**2. Initialize Two Pointers**

Suppose:

Then:

The pointer `i` starts at the last actual element, while `j` starts at the last position of the imaginary expanded array.

**3. Copy Elements Backward**

We copy the current element only if `j` is a valid index in the original array.

If `j >= n`, the position lies beyond the array's boundary, so we skip the assignment.

**4. Duplicate Zeros**

When the current element is zero, we need to account for two positions instead of one.

The first assignment copies the original zero. The additional assignment inserts its duplicate.

**5. Move Both Pointers Backward**

After processing the current element, both pointers move one position to the left.

This continues until all required elements have been handled.

**🔄 Algorithm**

1. Find the length of the array, `n`.
2. Count the total number of zeros.
3. Initialize `i = n - 1`.
4. Initialize `j = n + zeros - 1`.
5. While `i < j`:
   - If `j < n`, copy `arr[i]` to `arr[j]`.
   - If `arr[i] == 0`:
     - Decrease `j`.
     - If `j < n`, write another zero at `arr[j]`.
   - Decrease both `i` and `j`.
6. The original array now contains the duplicated zeros, with elements beyond its length discarded.

**📌 Step-by-Step Example**

**Input:**

Initially:

The imaginary expanded array would be:

However, the original array can store only eight elements.

**Step 1: `i = 7`, `arr[i] = 0`**

Since `j = 10`, it is outside the array.

- Skip the first assignment.
- Decrease `j` to `9`.
- `j` is still outside the array, so skip writing the duplicate zero.
- Decrease `i` to `6` and `j` to `8`.

**Step 2: `i = 6`, `arr[i] = 5`**

- `j = 8`, which is outside the array, so skip the assignment.
- Move `i` to `5` and `j` to `7`.

**Step 3: `i = 5`, `arr[i] = 4`**

- `j = 7`, which is valid.
- Copy `4` to `arr[7]`.
- Move `i` to `4` and `j` to `6`.

The array now ends with `4`.

**Step 4: `i = 4`, `arr[i] = 0`**

- Copy `0` to `arr[6]`.
- Decrease `j` to `5`.
- Write the duplicated `0` to `arr[5]`.
- Move `i` to `3` and `j` to `4`.

**Step 5: `i = 3`, `arr[i] = 3`**

- Copy `3` to `arr[4]`.
- Move `i` to `2` and `j` to `3`.

**Step 6: `i = 2`, `arr[i] = 2`**

- Copy `2` to `arr[3]`.
- Move `i` to `1` and `j` to `2`.

**Step 7: `i = 1`, `arr[i] = 0`**

- Copy `0` to `arr[2]`.
- Decrease `j` to `1`.
- Write the duplicated `0` to `arr[1]`.
- Move `i` to `0` and `j` to `0`.

The loop ends because `i < j` is now false.

**Final Output:**

**💻 Code**

---

**⏱️ Complexity Analysis**

Let `n` be the length of the array.

**Time Complexity: `O(n)`**

The algorithm performs two linear traversals:

1. Count the zeros: `O(n)`.
2. Traverse backward to shift elements and duplicate zeros: `O(n)`.

Therefore:

`O(n) + O(n) = O(n)`

**Space Complexity: `O(1)`**

Your solution uses only a few integer variables:

- `n`
- `zeros`
- `i`
- `j`

No additional array or collection is created.

Therefore, the auxiliary space complexity is **`O(1)`**.

---

**🏆 Comparison**

| Approach | Time Complexity | Auxiliary Space | Modifies Original Array? |
|---|---|---|---|
| Brute Force | `O(n)` | `O(n)` | Yes, copies the result back |
| Backward Traversal | `O(n)` | `O(1)` | Yes, directly |

**✅ Key Idea**

Your optimal solution uses **two pointers and backward traversal**.

Remember these three important points:

1. **Count zeros first:** Every zero requires one additional position in the conceptual expanded array.
2. **Start from the end:** Moving backward prevents overwriting elements that have not been processed yet.
3. **Check array boundaries:** Write an element only when `j < n`, because positions beyond the original array must be discarded.

This achieves **`O(n)` time and `O(1)` auxiliary space**, which is optimal for this problem.

_Explanation source: [original post](https://leetcode.com/problems/duplicate-zeros/solutions/8593833/)_

```java
import java.util.*;

public class Solution1089_DuplicateZeros_Approach2 {
    public void duplicateZeros(int[] arr) {
        int[] ans = new int[arr.length];
        int k = 0;

        for (int i = 0; i < arr.length; i++) {
            if (k == arr.length) {
                break;
            }

            if (arr[i] == 0) {
                ans[k++] = 0;

                if (k == arr.length) {
                    break;
                }

                ans[k++] = 0;
            } else {
                ans[k++] = arr[i];
            }
        }

        System.arraycopy(ans, 0, arr, 0, arr.length);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1089_DuplicateZeros_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1089_duplicate_zeros/java/Solution1089_DuplicateZeros_Approach1Test.java)
- [`Solution1089_DuplicateZeros_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1089_duplicate_zeros/java/Solution1089_DuplicateZeros_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
