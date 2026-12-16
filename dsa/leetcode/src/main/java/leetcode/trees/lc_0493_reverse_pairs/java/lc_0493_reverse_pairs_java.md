<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #493 — Reverse Pairs

### *Trees & Tries · Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set, Treap*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#493** | 🔴 Hard | Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set, Treap | [`Solution0493_ReversePairs_Approach1.java`](./Solution0493_ReversePairs_Approach1.java) · [`Solution0493_ReversePairs_Approach2.java`](./Solution0493_ReversePairs_Approach2.java) · [`Solution0493_ReversePairs_Approach3.java`](./Solution0493_ReversePairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the number of**reverse pairs** in the array_.

A **reverse pair** is a pair `(i, j)` where:

  * `0 <= i < j < nums.length` and
  * `nums[i] > 2 * nums[j]`.



**Example 1:**
    
    
    **Input:** nums = [1,3,2,3,1]
    **Output:** 2
    **Explanation:** The reverse pairs are:
    (1, 4) --> nums[1] = 3, nums[4] = 1, 3 > 2 * 1
    (3, 4) --> nums[3] = 3, nums[4] = 1, 3 > 2 * 1
    

**Example 2:**
    
    
    **Input:** nums = [2,4,3,5,1]
    **Output:** 3
    **Explanation:** The reverse pairs are:
    (1, 4) --> nums[1] = 4, nums[4] = 1, 4 > 2 * 1
    (2, 4) --> nums[2] = 3, nums[4] = 1, 3 > 2 * 1
    (3, 4) --> nums[3] = 5, nums[4] = 1, 5 > 2 * 1
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `-2^31 <= nums[i] <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Optimal Solution✅|| Merge Sort🔀 + Two Pointer Technique✌️||⏱TC -O(n log n) && 🗂SC - O(n) — [`Solution0493_ReversePairs_Approach1.java`](./Solution0493_ReversePairs_Approach1.java)

#### 📝 Explanation

**Reverse Pairs Solution**

**Intuition**

The problem asks us to find the number of reverse pairs in an array, where a reverse pair is defined as `(i, j)` such that `i < j` and `nums[i] > 2 * nums[j]`.

My first thought is to use a modified merge sort approach. During the merge process, we can count how many elements in the left half are greater than twice the elements in the right half. This leverages the divide-and-conquer nature of merge sort while maintaining the relative order information we need.

**Approach**

1. **Divide and Conquer with Merge Sort**: Use merge sort to recursively divide the array into smaller subarrays.

2. **Count Pairs During Merge**: Before merging two sorted halves, count the reverse pairs between them:
     - For each element in the left half, find how many elements in the right half satisfy the condition `nums[i] > 2 * nums[j]`
    - Since both halves are sorted, we can use two pointers to efficiently count pairs

3. **Merge Process**: After counting pairs, perform the standard merge operation to maintain the sorted order for subsequent recursive calls.

4. **Combine Results**: The total count is the sum of:
   - Pairs from the left half (recursive call)
   - Pairs from the right half (recursive call)
   - Pairs between left and right halves (counted during merge)

**Complexity**

- **Time complexity**: $$O(n \log n)$$
   - The merge sort has $$O(n \log n)$$ time complexity
   - The counting operation in each merge step takes $$O(n)$$ time
   - Overall: $$O(n \log n)$$

- **Space complexity**: $$O(n)$$
   - $$O(n)$$ space for the temporary array used in merging
   - $$O(\log n)$$ space for the recursion stack
   - Overall: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/reverse-pairs/solutions/7170591/)_

```java
import java.util.*;

public class Solution0493_ReversePairs_Approach1 {
   public int reversePairs(int[] nums) {
       return mergeSort(nums, 0, nums.length - 1);
   }
   
   private static void merge(int[] nums, int low, int mid, int high) {
       ArrayList<Integer> temp = new ArrayList<>();
       int left = low;
       int right = mid + 1;
       
       while (left <= mid && right <= high) {
           if (nums[left] <= nums[right]) {
               temp.add(nums[left++]);
           } else {
               temp.add(nums[right++]);
           }
       }
       while (left <= mid) temp.add(nums[left++]);
       while (right <= high) temp.add(nums[right++]);
       
       for (int i = low; i <= high; i++) {
           nums[i] = temp.get(i - low);
       }
   }
   
   private static int CountPairs(int[] nums, int low, int mid, int high) {
       int cnt = 0;
       int right = mid + 1;
       for (int i = low; i <= mid; i++) {
           while (right <= high && (long) nums[i] > 2L * nums[right]) {
               right++;
           }
           cnt += (right - (mid + 1));
       }
       return cnt;
   }
   
   private static int mergeSort(int[] nums, int low, int high) {
       if (low >= high) return 0;
       int mid = (low + high) / 2;
       int cnt = mergeSort(nums, low, mid);
       cnt += mergeSort(nums, mid + 1, high);
       cnt += CountPairs(nums, low, mid, high);
       merge(nums, low, mid, high);
       return cnt;
   }
}
```

### 💡 Approach 2: Optimal Solution✅| Merge-Sort Logic & 2 Pointer's Approach🚀| JAVA/C++/Python/JS | O(n log n) Time   — [`Solution0493_ReversePairs_Approach2.java`](./Solution0493_ReversePairs_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

A reverse pair is a pair of indices `(i, j)` where:

    i < j
    nums[i] > 2 * nums[j]

The brute-force approach checks every pair, which takes `O(n²)` time.

To optimize this, we use Merge Sort.

Merge Sort divides the array into two halves and recursively sorts them.

Once both halves are sorted, we can efficiently count reverse pairs between them using two pointers.

For every element in the left half, we move `temp` through the right half while:

    nums[i] > 2 * nums[temp]

Because the right half is already sorted, `temp` never needs to move backwards.

After counting the reverse pairs, we merge both halves into one sorted range.

Therefore, we can count all reverse pairs while performing Merge Sort in `O(n log n)` time.

**🚀 Approach**

1. 🔪 Divide the array into two halves using Merge Sort.

2. 🔍 Recursively solve the left half:

       mergeSort(nums, left, mid)

3. 🔍 Recursively solve the right half:

       mergeSort(nums, mid + 1, right)

4. 🔢 Count reverse pairs between the two sorted halves using `countPairs()`.

5. In `countPairs()`:
   - `i` traverses the left half.
   - `temp` starts from `mid + 1`, the beginning of the right half.
   - For every `nums[i]`, move `temp` while:

       nums[i] > 2 * nums[temp]

   - Every element before `temp` forms a valid reverse pair.
   - So we add:

       temp - (mid + 1)

6. ➕ Add all three types of reverse pairs:

       Reverse pairs in left half
     + Reverse pairs in right half
     + Reverse pairs between both halves

7. 🔄 Merge the two sorted halves using the `merge()` function.

8. In `merge()`:
   - Create a temporary array.
   - Compare elements from both sorted halves.
   - Put the smaller element into `temp`.
   - Add any remaining elements.
   - Copy the sorted elements back into `nums`.

9. 🎯 Finally, return the total count of reverse pairs.

**⏱️ Complexity**

- Time complexity:
$$O(n \log n)$$

At every level of Merge Sort, we:
- Count reverse pairs in `O(n)`.
- Merge the two halves in `O(n)`.

There are `O(log n)` levels.

Therefore:

$$O(n \log n)$$

- Space complexity:
$$O(n)$$

The `merge()` function creates a temporary array of size `O(n)` in total.

The recursion stack uses `O(log n)` space, but the dominant extra space is the temporary array.

Therefore:

$$O(n)
$$
`

_Explanation source: [original post](https://leetcode.com/problems/reverse-pairs/solutions/8500235/)_

```java
import java.util.*;

public class Solution0493_ReversePairs_Approach2 {
    public int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }
    private int countPairs(int[] nums, int left, int mid, int right){
        int count = 0;
        int temp = mid + 1;
        for(int i = left; i <= mid; i++){
            while(temp <= right && (long) nums[i] > (long) 2 * nums[temp]){
                temp++;
            }
            count += (temp - (mid + 1));
        }

        return count;
    }

    private int mergeSort(int[] nums, int left, int right){
        if(left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        int count = 0;

        count += mergeSort(nums, left, mid);
        count += mergeSort(nums, mid + 1, right);
        count += countPairs(nums, left, mid, right);
        merge(nums, left, mid, right);

        return count;
    }

    private void merge(int[] nums, int left, int mid, int right){
        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while(i <= mid && j <= right){
            if(nums[i] <= nums[j]){
                temp[k] = nums[i];
                i++;
            }
            else {
                temp[k] = nums[j];
                j++;
            }
            k++;
        }
        while(i <= mid){
            temp[k] = nums[i];
            i++;
            k++;
        }
        while(j <= right){
            temp[k] = nums[j];
            j++;
            k++;
        }

        for(int x = 0; x < temp.length; x++){
            nums[left + x] = temp[x];
        }
    }
}
```

### 💡 Approach 3: 💡Easyyyy Solution 😊|| Efficient Merge Sort Approach💥|| Java / C++ / Python — [`Solution0493_ReversePairs_Approach3.java`](./Solution0493_ReversePairs_Approach3.java)

#### 📝 Explanation

**✨ If you found this explanation helpful, please leave an upvote! It motivates me to contribute more. 🙌❤️**

---

**🔧 Approach: Modified Merge Sort**

- 🧠 Goal: Count the number of reverse pairs
A pair (i, j) is a reverse pair if:
➤ i < j and
➤ nums[i] > 2 * nums[j]

- 🔀 Divide & Conquer (like Merge Sort):
Divide the array into two halves recursively
Count reverse pairs in:
Left half 🫱
Right half 🫲
Across halves (left-to-right)

- 🔍 Counting Step:
For each element in the left half
Move a pointer in the right half until nums[i] <= 2 * nums[j] is no longer true
Every valid j you pass is a reverse pair! 🎯

- 🧩 Merging Step:
After counting, merge the two sorted halves
This ensures the array stays sorted for future counting.

- 🧠 Why It Works Efficiently:
Counting during merge sort avoids brute force O(n^2)
Final time complexity is O(n log n) ⏱
Efficient even for large inputs (up to 10⁵)

---

**Complexity**

- ⏱ Time complexity: O(n log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n), (due to temp array), not in-place
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**Happy to help! 😊**

---

_Explanation source: [original post](https://leetcode.com/problems/reverse-pairs/solutions/6918737/)_

```java
import java.util.*;

public class Solution0493_ReversePairs_Approach3 {
    public int reversePairs(int[] nums) {
        return sortAndCount(nums, 0, nums.length - 1);
    }

    // Sorts the array and counts reverse pairs recursively
    private int sortAndCount(int[] nums, int start, int end) {
        if (start >= end) return 0;

        int mid = start + (end - start) / 2;
        int count = 0;

        // Count reverse pairs in left and right halves
        count += sortAndCount(nums, start, mid);
        count += sortAndCount(nums, mid + 1, end);

        // Count cross reverse pairs where i < j and nums[i] > 2 * nums[j]
        count += countReversePairs(nums, start, mid, end);

        // Merge the two sorted halves
        merge(nums, start, mid, end);

        return count;
    }

    // Count reverse pairs across two halves [start..mid] and [mid+1..end]
    private int countReversePairs(int[] nums, int start, int mid, int end) {
        int count = 0;
        int j = mid + 1;

        for (int i = start; i <= mid; i++) {
            while (j <= end && nums[i] > (long) 2 * nums[j]) {
                j++;
            }
            count += (j - (mid + 1));
        }

        return count;
    }

    // Standard merge function for merge sort
    private void merge(int[] nums, int start, int mid, int end) {
        int left = start, right = mid + 1, k = 0;
        long[] temp = new long[end - start + 1];

        // Merge sorted halves into temp
        while (left <= mid && right <= end) {
            if (nums[left] <= nums[right]) {
                temp[k++] = nums[left++];
            } else {
                temp[k++] = nums[right++];
            }
        }

        // Copy remaining elements
        while (left <= mid) {
            temp[k++] = nums[left++];
        }
        while (right <= end) {
            temp[k++] = nums[right++];
        }

        // Copy sorted elements back into original array
        for (int i = 0; i < temp.length; i++) {
            nums[start + i] = (int) temp[i];
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0493_ReversePairs_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0493_reverse_pairs/java/Solution0493_ReversePairs_Approach1Test.java)
- [`Solution0493_ReversePairs_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0493_reverse_pairs/java/Solution0493_ReversePairs_Approach2Test.java)
- [`Solution0493_ReversePairs_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0493_reverse_pairs/java/Solution0493_ReversePairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
