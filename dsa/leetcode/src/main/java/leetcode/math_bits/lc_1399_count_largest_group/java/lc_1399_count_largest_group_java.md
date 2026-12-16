<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1399 — Count Largest Group

### *Bit Manipulation & Math · Hash Table, Math, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1399** | 🟢 Easy | Hash Table, Math, Counting | [`Solution1399_CountLargestGroup_Approach1.java`](./Solution1399_CountLargestGroup_Approach1.java) · [`Solution1399_CountLargestGroup_Approach2.java`](./Solution1399_CountLargestGroup_Approach2.java) · [`Solution1399_CountLargestGroup_Approach3.java`](./Solution1399_CountLargestGroup_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-largest-group/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`.

We need to group the numbers from `1` to `n` according to the sum of its digits. For example, the numbers 14 and 5 belong to the **same** group, whereas 13 and 3 belong to **different** groups.

Return the number of groups that have the largest size, i.e. the **maximum** number of elements.

**Example 1:**
    
    
    **Input:** n = 13
    **Output:** 4
    **Explanation:** There are 9 groups in total, they are grouped according sum of its digits of numbers from 1 to 13:
    [1,10], [2,11], [3,12], [4,13], [5], [6], [7], [8], [9].
    There are 4 groups with largest size.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 2
    **Explanation:** There are 2 groups [1], [2] of size 1.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1399_CountLargestGroup_Approach1.java`](./Solution1399_CountLargestGroup_Approach1.java)

```java
import java.util.*;

public class Solution1399_CountLargestGroup_Approach1 {

    public int countLargestGroup(int n) {
        Map<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        int maxValue = 0;
        for (int i = 1; i <= n; ++i) {
            int key = 0, i0 = i;
            while (i0 != 0) {
                key += i0 % 10;
                i0 /= 10;
            }
            hashMap.put(key, hashMap.getOrDefault(key, 0) + 1);
            maxValue = Math.max(maxValue, hashMap.get(key));
        }
        int count = 0;
        for (Map.Entry<Integer, Integer> kvpair : hashMap.entrySet()) {
            if (kvpair.getValue() == maxValue) {
                ++count;
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: Array/Hashmap |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution1399_CountLargestGroup_Approach2.java`](./Solution1399_CountLargestGroup_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We are given an integer `n` and we need to group numbers based on their digit sums. Lastly we need to return the **number of groups** with the **largest size**.
- **For example :** for `n = 14`, the groups are
- `[1, 10]`, `[2, 11]`, `[3, 12]`, `[4, 13]`, `[5,14]`, `[6]`, `[7]`, `[8]`, `[9]`.

- So the largest group size present here is `2`.
- And we need to return the number of groups with largest size so we'll return `5` as there are 5 groups with the size 2, that is,
    - `[1, 10]`, `[2, 11]`, `[3, 12]`, `[4, 13]`, `[5,14]`

---
**🚀 Approach**

**What is the largest possible digit sum?**

- As the constraints are $$1 <= n <= 10^4$$, so the largest possible sum is in the case where all the digits are `9`.
- For 9999, `9999 = 9 + 9 + 9 + 9 = 36`
- Therefore the largest possible digit sum is `36` so we can use a vector / hashmap approach without encountering an out of bounds error.
---
**1️⃣ Step 1 → Map Digit Sums into array**

- Initialise an array of size `37` where each index stores the frequency of numbers with the sum of `i` digits.
- **For example :**
- For `n = 14`, `sums = [2, 2, 2, 2, 2, 1, 1, 1, 1, 1]`
- As the first 5 `i`'s have 2 numbers as `i` digit sum, that is,
- `[1, 10]`, `[2, 11]`, `[3, 12]`, `[4, 13]`, `[5,14]`, `[6]`, `[7]`, `[8]`, `[9]`.
---
**2️⃣ Step 2 → Computing Digit Sum**

- This is used to compute the digit sum of a number.
- An alternative to this using strings is →

- Which also works the same by converting the number into a string then adding the digits.
- And the shortest method for computing digit sums is

---
**3️⃣ Step 3 → Finding number of largest groups**

- Now we traverse through `sums` array and check for the largest group size & the number of indexes having this size.
- **🕒 Time Complexity →** $$O(n \cdot digits)$$ → $$O(n \cdot 4)$$ → $$O(n)$$, as the maximum number of digits within constraints is 4.
- **💾 Space Complexity →** $$O(37)$$ → $$O(1)$$
---
**🛠️ Vector Implementation**

---
**💡 Hashmap Approach**

- This is the same as the array approach discussed above but a tiny more space optimized as when we declare an array of size `37`.
- The array has `37` empty spaces to be filled so the size becomes $$O(37)$$.
- While in the case of hashmaps we do not need to initialize any size and space of not initializing `i` at which no digit sum occurs is saved.
- **For example :** for `n = 1`, The only possible digit sum is `1`.
- So the map would have a size of `1` in this whereas the `sums` array would have a size `37`.
- Therefore overall this is a slightly more space optimized approach.
- **🕒 Time Complexity →** $$O(n \cdot digits)$$ → $$O(n \cdot 4)$$ → $$O(n)$$, as the maximum number of digits within constraints is 4.
- **💾 Space Complexity →** $$O(digitSums)$$ → $$O(1)$$
---
**💻 Hashmap Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-largest-group/solutions/6678696/)_

```java
import java.util.*;

public class Solution1399_CountLargestGroup_Approach2 {
    public int countLargestGroup(int n) {
        int[] sums = new int[37];
        for (int i = 1; i <= n; i++) sums[digsum(i)]++;

        int maxi = 0, count = 0;
        for (int i : sums) {
            if (i > maxi) {
                maxi = i;
                count = 1;
            } else if (i == maxi) {
                count++;
            }
        }
        return count;
    }

    private int digsum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}
```

### 💡 Approach 3: Beat 100% || 🔢 Count Largest Digit Sum Groups 🎯 — [`Solution1399_CountLargestGroup_Approach3.java`](./Solution1399_CountLargestGroup_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

When summing the digits of numbers from `1` to `n`, many numbers will fall into the same digit-sum group. The idea is to group them by this sum and find which group(s) have the most members.

**🔍 Approach**

1. Loop through all numbers from `1` to `n`.
2. Calculate the **digit sum** of each number.
3. Use a hash map to count how many numbers fall into each digit sum group.
4. Track the maximum group size seen.
5. Count how many digit-sum groups have this maximum size.

**📊 Complexity**

- **Time complexity:** $$O(n \cdot \log n)$$
  Since digit sum calculation takes $$O(\log n)$$ for each number.

- **Space complexity:** $$O(n)$$
  In the worst case, all numbers could have a unique digit sum.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-largest-group/solutions/6679082/)_

```java
import java.util.*;

public class Solution1399_CountLargestGroup_Approach3 {
    public int countLargestGroup(int n) {
        Map<Integer, Integer> map = new HashMap<>();
        int maxSize = 0;

        for (int i = 1; i <= n; i++) {
            int sum = 0, num = i;
            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
            maxSize = Math.max(maxSize, map.get(sum));
        }

        int count = 0;
        for (int val : map.values()) {
            if (val == maxSize) count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1399_CountLargestGroup_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1399_count_largest_group/java/Solution1399_CountLargestGroup_Approach1Test.java)
- [`Solution1399_CountLargestGroup_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1399_count_largest_group/java/Solution1399_CountLargestGroup_Approach2Test.java)
- [`Solution1399_CountLargestGroup_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1399_count_largest_group/java/Solution1399_CountLargestGroup_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
