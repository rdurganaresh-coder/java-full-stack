<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #217 — Contains Duplicate

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#217** | 🟢 Easy | Array, Hash Table, Sorting | [`Solution0217_ContainsDuplicate_Approach1.java`](./Solution0217_ContainsDuplicate_Approach1.java) · [`Solution0217_ContainsDuplicate_Approach2.java`](./Solution0217_ContainsDuplicate_Approach2.java) | [Open Problem](https://leetcode.com/problems/contains-duplicate/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return `true` if any value appears **at least twice** in the array, and return `false` if every element is distinct.

**Example 1:**

**Input:** nums = [1,2,3,1]

**Output:** true

**Explanation:**

The element 1 occurs at the indices 0 and 3.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** false

**Explanation:**

All elements are distinct.

**Example 3:**

**Input:** nums = [1,1,1,3,3,4,3,2,4,2]

**Output:** true

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】3 solutions with sorting, set and length — [`Solution0217_ContainsDuplicate_Approach1.java`](./Solution0217_ContainsDuplicate_Approach1.java)

#### 📝 Explanation

**Intuition**

There are many ways to solve this question.

---

**Solution Video Link**

**[⭐️ 217. Contains Duplicate video is available from here](https://youtu.be/3iHn7KBuX-0)**

Thank you for your support!

---

**Approach**

If you check all possible pairs, we need two loops which is $$O(n^2)$$.

All possible pairs are

We need to iterate input array `16` times which is `4^2`. `4` is the length of input array.

Looping `16` times is not a big deal. But what if we have `100` or `1000` numbers as an input array. Do we loop `10000` or `1000000` times?

That's why if we can improve the time complexity to $$O(n)$$, we will loop `100` or `1000` at most. It's much much much better right?

I'll show you 3 ways to solve this question. Even if the algorithm is not optimized, I think it's good to have many types of idea for real interviews.

---

**Solution 1 - Sorting**

Simply, if we sort all numbers, we can solve this question easily, because all duplicate numbers will be adjacent numbers.

Then we iterate through the input array from index `1` and check previous index every time.

---

⭐️ Points

We are at index `1`, compare index `1` and index `0`.
We are at index `2`, compare index `2` and index `1`.
We are at index `3`, compare index `3` and index `2`.

---

Easy!😄
Let's see solution code.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
It depends on language you use.

**Step by Step Algorithm**

1. **Sorting the List**:

   - `nums.sort()`: This line sorts the list `nums` in ascending order. Sorting helps in simplifying the detection of duplicates because if any duplicates exist, they will be next to each other in the sorted list.

   **Explanation**:
   - For example, consider the list `nums = [3, 1, 4, 2, 2]`. After sorting, the list will become `nums = [1, 2, 2, 3, 4]`.
   - This makes it easy to check for duplicates since any duplicate values will now be adjacent.

2. **Iterating through the List**:

   - `for i in range(1, len(nums))`: This starts a loop that iterates through the list starting from the second element (index 1) to the last element.

   **Explanation**:
   - The `range(1, len(nums))` generates indices from 1 to `len(nums) - 1`.
   - For the sorted list `[1, 2, 2, 3, 4]`, `range(1, 5)` will generate the sequence `[1, 2, 3, 4]`.
   - The loop variable `i` will take these values in each iteration.

3. **Checking for Duplicates**:

   - `if nums[i] == nums[i - 1]`: This condition checks whether the current element (`nums[i]`) is the same as the previous element (`nums[i - 1]`).

   **Explanation**:
   - For example, with the sorted list `[1, 2, 2, 3, 4]`:
     - When `i = 1`, `nums[1]` (which is 2) is compared with `nums[0]` (which is 1). They are not equal.
     - When `i = 2`, `nums[2]` (which is 2) is compared with `nums[1]` (which is also 2). They are equal, indicating a duplicate.

4. **Returning True if Duplicate is Found**:

   - `return True`: If the condition `nums[i] == nums[i - 1]` is true, it means a duplicate has been found, so the method immediately returns `True`.

   **Explanation**:
   - In the example above, when `i = 2`, the duplicate condition is met, so the method returns `True` without checking the rest of the list.

5. **Returning False if No Duplicates are Found**:

   - `return False`: If the loop completes without finding any duplicates, the method returns `False`.

   **Explanation**:
   - If the loop completes all iterations and no duplicates are found (e.g., for the list `[1, 2, 3, 4, 5]`), the method returns `False`.

---

**Solution 2 - Set**

In the second solution, we use `set`. Every time we find a new number, we will check `set`. And if we have the same number in `set`, we should return `True`.

Easy!😄
Let's see solution codes!

---

◽️ Similar Algorithm

**[⭐️ 1. "Two Sum" video is available from here](https://youtu.be/MlgFhWvxuJk)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
In the worst case, numbers are all unique.

**Step by Step Algorithm**

1. **Set Initialization**:

   - `num_set = set()`: This line initializes an empty set named `num_set`. The set is used to store unique numbers as we iterate through the list.

   **Explanation**:
   - A set is chosen because it provides average \(O(1)\) time complexity for both insertions and membership checks, which makes it efficient for checking duplicates.

2. **Iterating through the List**:

   - `for n in nums`: This line starts a loop that iterates over each element `n` in the list `nums`.

   **Explanation**:
   - This loop will go through each number in the list one by one. For example, if `nums = [1, 2, 3, 1]`, `n` will take on the values 1, 2, 3, and 1 in successive iterations.

3. **Checking for Duplicates**:

   - `if n in num_set`: This line checks if the current number `n` is already in the set `num_set`.

   **Explanation**:
   - If `n` is found in `num_set`, it means that this number has appeared before in the list, indicating a duplicate.

4. **Returning True if Duplicate is Found**:

   - `return True`: If the condition `n in num_set` is true, the method immediately returns `True`.

   **Explanation**:
   - As soon as a duplicate is found, there's no need to continue checking the rest of the list, so the function returns `True` to indicate that a duplicate exists.

5. **Adding the Number to the Set**:

   - `num_set.add(n)`: If `n` is not found in `num_set`, this line adds `n` to the set.

   **Explanation**:
   - This ensures that the set contains all unique numbers seen so far. For example, if `nums = [1, 2, 3, 1]`, after the first iteration, `num_set` will contain `{1}`, after the second iteration `{1, 2}`, and so on.

6. **Returning False if No Duplicates are Found**:

   - `return False`: If the loop completes without finding any duplicates, the method returns `False`.

   **Explanation**:
   - If the loop completes all iterations and no duplicates are found (e.g., for the list `[1, 2, 3, 4]`), the method returns `False` to indicate that there are no duplicate elements in the list.

---

**Solution 3 - Check length**

I have one more idea.

**If the length of the input array created by executing set is shorter than the original input array, it indicates that we have duplicate numbers.**

Easy!😄
Let's see solution codes.

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$

**Step by Step Algorithm**

1. **Convert List to Set**:

   - `set(nums)`: This converts the list `nums` into a set. A set automatically removes any duplicate elements because sets only store unique values.

   **Explanation**:
   - For example, if `nums = [1, 2, 3, 2]`, converting it to a set would result in `{1, 2, 3}`.

2. **Calculate Length of Set**:
   - `len(set(nums))`: This calculates the number of unique elements in the list. It represents the size of the set.

   **Explanation**:
   - Continuing with the example above, `len(set(nums))` would be `3` because the set `{1, 2, 3}` contains three unique elements.

3. **Calculate Length of Original List**:
   - `len(nums)`: This calculates the number of elements in the original list.

   **Explanation**:
   - For the example, `len(nums)` would be `4` because the original list `[1, 2, 3, 2]` contains four elements.

4. **Compare Lengths and Return Result**:
   - `len(set(nums)) < len(nums)`: This compares the length of the set (unique elements) with the length of the original list. If the length of the set is less than the length of the list, it indicates that there are duplicate elements in the list.

   **Explanation**:
   - For the example, `len(set(nums))` is `3`, and `len(nums)` is `4`. Since `3 < 4`, it means there are duplicates in the list.

   - `return True if len(set(nums)) < len(nums) else False`: This conditional expression returns `True` if there are duplicates (i.e., if the length of the set is less than the length of the list). Otherwise, it returns `False`.

   **Explanation**:
   - For the example, since `len(set(nums)) < len(nums)` evaluates to `True`, the method returns `True`.

---

---

**Next Question**

**[⭐️ 141. Linked List Cycle video is available from here](https://youtu.be/cBs5ko1ye4Q)**

_Explanation source: [original post](https://leetcode.com/problems/contains-duplicate/solutions/6075376/)_

```java
import java.util.*;

public class Solution0217_ContainsDuplicate_Approach1 {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
        
        return false;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0217_ContainsDuplicate_Approach2.java`](./Solution0217_ContainsDuplicate_Approach2.java)

```java
import java.util.*;

public class Solution0217_ContainsDuplicate_Approach2 {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> uniques = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (uniques.contains(nums[i])) {
                return true;
            }
            uniques.add(nums[i]);
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0217_ContainsDuplicate_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0217_contains_duplicate/java/Solution0217_ContainsDuplicate_Approach1Test.java)
- [`Solution0217_ContainsDuplicate_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0217_contains_duplicate/java/Solution0217_ContainsDuplicate_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
