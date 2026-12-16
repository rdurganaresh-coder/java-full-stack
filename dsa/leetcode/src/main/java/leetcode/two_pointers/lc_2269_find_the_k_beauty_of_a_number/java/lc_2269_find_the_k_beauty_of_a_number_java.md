<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2269 — Find the K-Beauty of a Number

### *Sliding Window & Two Pointers · Math, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2269** | 🟢 Easy | Math, String, Sliding Window | [`Solution2269_FindTheKBeautyOfANumber_Approach1.java`](./Solution2269_FindTheKBeautyOfANumber_Approach1.java) · [`Solution2269_FindTheKBeautyOfANumber_Approach2.java`](./Solution2269_FindTheKBeautyOfANumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-k-beauty-of-a-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **k-beauty** of an integer `num` is defined as the number of **substrings** of `num` when it is read as a string that meet the following conditions:

  * It has a length of `k`.
  * It is a divisor of `num`.



Given integers `num` and `k`, return _the k-beauty of_`num`.

Note:

  * **Leading zeros** are allowed.
  * `0` is not a divisor of any value.



A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** num = 240, k = 2
    **Output:** 2
    **Explanation:** The following are the substrings of num of length k:
    - "24" from "**_24_** 0": 24 is a divisor of 240.
    - "40" from "2 _**40**_ ": 40 is a divisor of 240.
    Therefore, the k-beauty is 2.
    

**Example 2:**
    
    
    **Input:** num = 430043, k = 2
    **Output:** 2
    **Explanation:** The following are the substrings of num of length k:
    - "43" from "_**43**_ 0043": 43 is a divisor of 430043.
    - "30" from "4 _**30**_ 043": 30 is not a divisor of 430043.
    - "00" from "43 _**00**_ 43": 0 is not a divisor of 430043.
    - "04" from "430 _**04**_ 3": 4 is not a divisor of 430043.
    - "43" from "4300 _**43**_ ": 43 is a divisor of 430043.
    Therefore, the k-beauty is 2.
    

**Constraints:**

  * `1 <= num <= 10^9`
  * `1 <= k <= num.length` (taking `num` as a string)

---

## ☕ Java Solutions

### 💡 Approach 1: 0MS 🏆 || 100% BEAT ⛳ || 🌟JAVA ☕ — [`Solution2269_FindTheKBeautyOfANumber_Approach1.java`](./Solution2269_FindTheKBeautyOfANumber_Approach1.java)

```java
import java.util.*;

public class Solution2269_FindTheKBeautyOfANumber_Approach1 {
    public int divisorSubstrings(int num, int k) {
        String str = String.valueOf(num);
        if(str.length() < k) {
            return 0;
        }

        int ans = 0;
        for (int i = 0; i <= str.length() - k; i++) {
            int div = Integer.parseInt(str.substring(i, i + k));
            if (div == 0) {
                continue;
            }
            if (num % div == 0) {
                ans++;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Sliding Window | O(n) | 1ms — [`Solution2269_FindTheKBeautyOfANumber_Approach2.java`](./Solution2269_FindTheKBeautyOfANumber_Approach2.java)

#### 📝 Explanation

**Intuition**

Need to generate all substring then check if they are divisior or not.

**Approach**

Sliding Window can be good approach. we need to generate substring, so maintaing a window and shrinking and expanding can help in efficenet traversal.

**REMEMBER** :
        $$Integer to String : String.valueOf(num)$$
        $$String to Integer : Integer.valueOf(num)$$

- conversion of num is required for traversal.
- then maintain 2 pointers left and right.
- if window size becomes greater than k (which is substring size) then shrink the window by increasing the left pointer.
- take substring from (left, right + 1). {***right + 1 because ending is excluded***}
- check divisor and update k beauty.
- **CHECK** : if substring generate is all 0 then /0 condition may arise
- therefore, if substring is 0 then skip.

**Complexity**

- Time complexity:
O(n . k) -> only traversing num

- Space complexity:
O(k) -> substring cost.

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-beauty-of-a-number/solutions/7408265/)_

```java
import java.util.*;

public class Solution2269_FindTheKBeautyOfANumber_Approach2 {
    public int divisorSubstrings(int num, int k) {
        String str = String.valueOf(num);

        int kbeauty = 0;
        int left = 0;
        for(int right = k-1; right<str.length(); right++) {
            if(right - left + 1 > k) {
                left++;
            }
            String temp = str.substring(left, right + 1);
            int subnum = Integer.valueOf(temp);
            if(subnum == 0) continue;
            if(num % subnum == 0) kbeauty++;
        }
        return kbeauty;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2269_FindTheKBeautyOfANumber_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2269_find_the_k_beauty_of_a_number/java/Solution2269_FindTheKBeautyOfANumber_Approach1Test.java)
- [`Solution2269_FindTheKBeautyOfANumber_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2269_find_the_k_beauty_of_a_number/java/Solution2269_FindTheKBeautyOfANumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
