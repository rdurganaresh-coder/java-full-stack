<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1946 — Largest Number After Mutating Substring

### *Strings · Array, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1946** | 🟡 Medium | Array, String, Greedy | [`Solution1946_LargestNumberAfterMutatingSubstring_Approach1.java`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach1.java) · [`Solution1946_LargestNumberAfterMutatingSubstring_Approach2.java`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach2.java) · [`Solution1946_LargestNumberAfterMutatingSubstring_Approach3.java`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-number-after-mutating-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `num`, which represents a large integer. You are also given a **0-indexed** integer array `change` of length `10` that maps each digit `0-9` to another digit. More formally, digit `d` maps to digit `change[d]`.

You may **choose** to **mutate a single substring** of `num`. To mutate a substring, replace each digit `num[i]` with the digit it maps to in `change` (i.e. replace `num[i]` with `change[num[i]]`).

Return _a string representing the**largest** possible integer after **mutating** (or choosing not to) a **single substring** of _`num`.

A **substring** is a contiguous sequence of characters within the string.

**Example 1:**
    
    
    **Input:** num = "_1_ 32", change = [9,8,5,0,3,6,4,2,6,8]
    **Output:** "_8_ 32"
    **Explanation:** Replace the substring "1":
    - 1 maps to change[1] = 8.
    Thus, "_1_ 32" becomes "_8_ 32".
    "832" is the largest number that can be created, so return it.
    

**Example 2:**
    
    
    **Input:** num = "_021_ ", change = [9,4,3,5,7,2,1,9,0,6]
    **Output:** "_934_ "
    **Explanation:** Replace the substring "021":
    - 0 maps to change[0] = 9.
    - 2 maps to change[2] = 3.
    - 1 maps to change[1] = 4.
    Thus, "_021_ " becomes "_934_ ".
    "934" is the largest number that can be created, so return it.
    

**Example 3:**
    
    
    **Input:** num = "5", change = [1,4,7,5,3,2,5,6,9,4]
    **Output:** "5"
    **Explanation:** "5" is already the largest number that can be created, so return it.
    

**Constraints:**

  * `1 <= num.length <= 10^5`
  * `num` consists of only digits `0-9`.
  * `change.length == 10`
  * `0 <= change[d] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy and Simple Solution for Beginners — [`Solution1946_LargestNumberAfterMutatingSubstring_Approach1.java`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-number-after-mutating-substring/solutions/7694363/)_

```java
import java.util.*;

public class Solution1946_LargestNumberAfterMutatingSubstring_Approach1 {
    public String maximumNumber(String num, int[] change) {
        char stb[]=num.toCharArray();
        boolean flag=false;
        for(int i=0;i<stb.length;i++){
             if(stb[i]-'0'<change[stb[i]-'0']){
                stb[i]=(char)(change[stb[i]-'0']+'0');
                flag=true;
            }
            else if(stb[i]-'0'==change[stb[i]-'0'] ||!flag){
                continue;
            }
            else{
                break;
            }
        }
        return new String(stb);
       
    }
}
```

### 💡 Approach 2: Solution in Java and C — [`Solution1946_LargestNumberAfterMutatingSubstring_Approach2.java`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach2.java)

```java
import java.util.*;

public class Solution1946_LargestNumberAfterMutatingSubstring_Approach2 {
    public String maximumNumber(String nums, int[] change) {
        int len = nums.length();
        boolean mutated = false;

        char[] num = nums.toCharArray();
        for (int i = 0; i < len; i++) {
            if (num[i] - '0' < change[num[i] - '0']) {
                num[i] = (char) (change[num[i] - '0'] + '0');
                mutated = true;
            } else if (mutated && num[i] - '0' == change[num[i] - '0'])
                continue;
            else if (mutated)
                break;
        }

        return new String(num);
    }
}
```

### 💡 Approach 3: Greedy ~ readable solution O(N) — [`Solution1946_LargestNumberAfterMutatingSubstring_Approach3.java`](./Solution1946_LargestNumberAfterMutatingSubstring_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:

        O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:

        O(1) ~ ignoring the input char array
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-number-after-mutating-substring/solutions/6684219/)_

```java
import java.util.*;

public class Solution1946_LargestNumberAfterMutatingSubstring_Approach3 {
    public String maximumNumber(String num, int[] change) {
        char[] nums = num.toCharArray();
        int n = nums.length;
        int i = 0;

        //skip all the characters at begining where the nums[i] >= chaange[nums[i]]
        //as the nums[i] itself is best for ith position

        while(i<n && nums[i]-'0'>=change[nums[i]-'0']){
            i++;
        }
        
        //once the above condition breaks 
        //modify the next charecters until nums[i]<=change[nums[i]]
        //as modifing the left most substring gives max number

        while(i<n && nums[i]-'0' <= change[nums[i]-'0']){
            nums[i] = (char)(change[nums[i]-'0']+'0');
            i++;
        }
        //return the maximum number
        return new String(nums);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1946_LargestNumberAfterMutatingSubstring_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1946_largest_number_after_mutating_substring/java/Solution1946_LargestNumberAfterMutatingSubstring_Approach1Test.java)
- [`Solution1946_LargestNumberAfterMutatingSubstring_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1946_largest_number_after_mutating_substring/java/Solution1946_LargestNumberAfterMutatingSubstring_Approach2Test.java)
- [`Solution1946_LargestNumberAfterMutatingSubstring_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1946_largest_number_after_mutating_substring/java/Solution1946_LargestNumberAfterMutatingSubstring_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
