<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2780 — Minimum Index of a Valid Split

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2780** | 🟡 Medium | Array, Hash Table, Sorting | [`Solution2780_MinimumIndexOfAValidSplit_Approach1.java`](./Solution2780_MinimumIndexOfAValidSplit_Approach1.java) · [`Solution2780_MinimumIndexOfAValidSplit_Approach2.java`](./Solution2780_MinimumIndexOfAValidSplit_Approach2.java) · [`Solution2780_MinimumIndexOfAValidSplit_Approach3.java`](./Solution2780_MinimumIndexOfAValidSplit_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-index-of-a-valid-split/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An element `x` of an integer array `arr` of length `m` is **dominant** if **more than half** the elements of `arr` have a value of `x`.

You are given a **0-indexed** integer array `nums` of length `n` with one **dominant** element.

You can split `nums` at an index `i` into two arrays `nums[0, ..., i]` and `nums[i + 1, ..., n - 1]`, but the split is only **valid** if:

  * `0 <= i < n - 1`
  * `nums[0, ..., i]`, and `nums[i + 1, ..., n - 1]` have the same dominant element.



Here, `nums[i, ..., j]` denotes the subarray of `nums` starting at index `i` and ending at index `j`, both ends being inclusive. Particularly, if `j < i` then `nums[i, ..., j]` denotes an empty subarray.

Return _the**minimum** index of a **valid split**_. If no valid split exists, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,2]
    **Output:** 2
    **Explanation:** We can split the array at index 2 to obtain arrays [1,2,2] and [2]. 
    In array [1,2,2], element 2 is dominant since it occurs twice in the array and 2 * 2 > 3. 
    In array [2], element 2 is dominant since it occurs once in the array and 1 * 2 > 1.
    Both [1,2,2] and [2] have the same dominant element as nums, so this is a valid split. 
    It can be shown that index 2 is the minimum index of a valid split. 

**Example 2:**
    
    
    **Input:** nums = [2,1,3,1,1,1,7,1,2,1]
    **Output:** 4
    **Explanation:** We can split the array at index 4 to obtain arrays [2,1,3,1,1] and [1,7,1,2,1].
    In array [2,1,3,1,1], element 1 is dominant since it occurs thrice in the array and 3 * 2 > 5.
    In array [1,7,1,2,1], element 1 is dominant since it occurs thrice in the array and 3 * 2 > 5.
    Both [2,1,3,1,1] and [1,7,1,2,1] have the same dominant element as nums, so this is a valid split.
    It can be shown that index 4 is the minimum index of a valid split.

**Example 3:**
    
    
    **Input:** nums = [3,3,3,3,7,2,2]
    **Output:** -1
    **Explanation:** It can be shown that there is no valid split.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `nums` has exactly one dominant element.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2780_MinimumIndexOfAValidSplit_Approach1.java`](./Solution2780_MinimumIndexOfAValidSplit_Approach1.java)

```java
import java.util.*;

public class Solution2780_MinimumIndexOfAValidSplit_Approach1 {

    public int minimumIndex(List<Integer> nums) {
        Map<Integer, Integer> firstMap = new HashMap<>();
        Map<Integer, Integer> secondMap = new HashMap<>();
        int n = nums.size();

        // Add all elements of nums to secondMap
        for (int num : nums) {
            secondMap.put(num, secondMap.getOrDefault(num, 0) + 1);
        }

        for (int index = 0; index < n; index++) {
            // Create split at current index
            int num = nums.get(index);
            secondMap.put(num, secondMap.get(num) - 1);
            firstMap.put(num, firstMap.getOrDefault(num, 0) + 1);

            // Check if valid split
            if (
                firstMap.get(num) * 2 > index + 1 &&
                secondMap.get(num) * 2 > n - index - 1
            ) {
                return index;
            }
        }

        // No valid split exists
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2780_MinimumIndexOfAValidSplit_Approach2.java`](./Solution2780_MinimumIndexOfAValidSplit_Approach2.java)

```java
import java.util.*;

public class Solution2780_MinimumIndexOfAValidSplit_Approach2 {

    public int minimumIndex(List<Integer> nums) {
        // Find the majority element
        int x = nums.get(0), count = 0, xCount = 0, n = nums.size();

        for (int num : nums) {
            if (num == x) {
                count++;
            } else {
                count--;
            }
            if (count == 0) {
                x = num;
                count = 1;
            }
        }

        // Count frequency of majority element
        for (int num : nums) {
            if (num == x) {
                xCount++;
            }
        }

        // Check if valid split is possible
        count = 0;
        for (int index = 0; index < n; index++) {
            if (nums.get(index) == x) {
                count++;
            }
            int remainingCount = xCount - count;
            // Check if both left and right partitions satisfy the condition
            if (count * 2 > index + 1 && remainingCount * 2 > n - index - 1) {
                return index;
            }
        }

        return -1;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2780_MinimumIndexOfAValidSplit_Approach3.java`](./Solution2780_MinimumIndexOfAValidSplit_Approach3.java)

#### 📝 Explanation

---

**Intuition**

- The problem requires finding an index where we can split the array such that the **dominant element** remains dominant in both halves.
- The **dominant element** is an element that appears more than `n / 2` times in the array.
- We need to track occurrences of this element in both left and right partitions to determine a valid split.

---

**Approach**

1. **Find the dominant element**
   - Count the frequency of each number.
   - Identify the element that occurs more than `n / 2` times.

2. **Traverse and check splits**
   - Maintain a **left count** of the dominant element while iterating.
   - Compute the remaining count in the right partition.
   - If the dominant element remains dominant in both halves, return the index.

3. **If no valid split is found, return `-1`.**

---

**Complexity**

- **Time Complexity:**
  - \( O(n) \) for counting frequencies.
  - \( O(n) \) for iterating and checking splits.
  - **Overall:** \( O(n) \).

- **Space Complexity:**
  - \( O(n) \) for storing frequency counts.

---

---

**Summary**

- **Step 1:** Identify the dominant element (appearing > `n/2` times).
- **Step 2:** Iterate through the array to check possible valid split points.
- **Step 3:** Return the first index that satisfies both left and right partition conditions.
- **Time Complexity:** \( O(n) \)
- **Space Complexity:** \( O(n) \)

This approach ensures an **efficient and optimal solution**. 🚀

-----

**OPTIMISATION**

**Avoiding extra memory space**

**Boyer-Moore's Voting Algorithm* can be used in finding the dominant number**

This algorithm finds the element that appears **more than** ⌊n/2⌋ times in an array in **O(n) time and O(1) space**.

---

**🔹 Boyer-Moore Voting Algorithm**

1. Initialize `count = 0` and `candidate = -1`
2. Iterate through the array:
   - If `count == 0`, set `candidate = currentElement`
   - If `currentElement == candidate`, increment `count`
   - Else, decrement `count`
3. After the loop, `candidate` is the potential majority element.
4. **Final verification**: Count occurrences of `candidate` to confirm if it appears more than `⌊n/2⌋` times.

---

---

**🔹 Why This Works Efficiently?**

✅ **O(n) time complexity** – Single pass to find the candidate and another to verify it.
✅ **O(1) space complexity** – Only two variables (`candidate` and `count`) are used.

---

**🔹 When to Use This Algorithm?**

- If you need to find the **majority element (appears more than n/2 times)**
- When **extra space is not allowed**
- When the array size is **large** and you want an **efficient solution**

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/minimum-index-of-a-valid-split/solutions/6584805/)_

```java
import java.util.*;

public class Solution2780_MinimumIndexOfAValidSplit_Approach3 {
 int minimumIndex(List<int> nums) {
  int dom = 0;
  Map<int, int> freq = {};
  for (int n in nums) {
    freq[n] = (freq[n] ?? 0) + 1;
  }

  int n = nums.length;
  int count = 0;
  freq.forEach((k, v) {
    if (v > (n ~/ 2)) {
      dom = k;
      count = v;
    }
  });

  int leftCount = 0;
  for (int i = 0; i < n - 1; i++) {
    if (nums[i] == dom) leftCount++;
    int leftSize = i + 1;
    int rightSize = n - leftSize;
    int rightCount = count - leftCount;

    if (leftCount > (leftSize ~/ 2) && rightCount > (rightSize ~/ 2)) return i;
  }

  return -1;
}
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2780_MinimumIndexOfAValidSplit_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2780_minimum_index_of_a_valid_split/java/Solution2780_MinimumIndexOfAValidSplit_Approach1Test.java)
- [`Solution2780_MinimumIndexOfAValidSplit_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2780_minimum_index_of_a_valid_split/java/Solution2780_MinimumIndexOfAValidSplit_Approach2Test.java)
- [`Solution2780_MinimumIndexOfAValidSplit_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2780_minimum_index_of_a_valid_split/java/Solution2780_MinimumIndexOfAValidSplit_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
