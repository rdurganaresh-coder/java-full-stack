<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1238 — Circular Permutation in Binary Representation

### *Backtracking · Math, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1238** | 🟡 Medium | Math, Backtracking, Bit Manipulation | [`Solution1238_CircularPermutationInBinaryRepresentation_Approach1.java`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach1.java) · [`Solution1238_CircularPermutationInBinaryRepresentation_Approach2.java`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach2.java) · [`Solution1238_CircularPermutationInBinaryRepresentation_Approach3.java`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach3.java) | [Open Problem](https://leetcode.com/problems/circular-permutation-in-binary-representation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given 2 integers `n` and `start`. Your task is return **any** permutation `p` of `(0,1,2.....,2^n -1) `such that :

  * `p[0] = start`
  * `p[i]` and `p[i+1]` differ by only one bit in their binary representation.
  * `p[0]` and `p[2^n -1]` must also differ by only one bit in their binary representation.



**Example 1:**
    
    
    **Input:** n = 2, start = 3
    **Output:** [3,2,0,1]
    **Explanation:** The binary representation of the permutation is (11,10,00,01). 
    All the adjacent element differ by one bit. Another valid permutation is [3,1,0,2]
    

**Example 2:**
    
    
    **Input:** n = 3, start = 2
    **Output:** [2,6,7,5,4,0,1,3]
    **Explanation:** The binary representation of the permutation is (010,110,111,101,100,000,001,011).
    

**Constraints:**

  * `1 <= n <= 16`
  * `0 <= start < 2 ^ n`

---

## ☕ Java Solutions

### 💡 Approach 1: GRAY CODE || You need to know this formula to solve this problem — [`Solution1238_CircularPermutationInBinaryRepresentation_Approach1.java`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach1.java)

#### 📝 Explanation

**Intuition**

1️⃣ The problem wants a circular permutation of Gray codes starting at 'start'.
2️⃣ Gray code ensures consecutive numbers differ by only one bit.
3️⃣ Generate all Gray codes for n bits using formula: i ^ (i >> 1).
4️⃣ Find the index where 'start' appears in this sequence.
5️⃣ Rearrange the sequence so that 'start' becomes the first element.
6️⃣ Achieved by reversing two segments: [0..idx] and [idx+1..end].
7️⃣ This rotation ensures the sequence is valid and starts at 'start'.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Compute limit = 2^n → total Gray codes.
2️⃣ Loop i from 0 to limit-1:
   • Compute gray = i ^ (i >> 1).
   • Store in ans, track idx if gray == start.
3️⃣ After building ans, rearrange:
   • Reverse [0..idx] → brings 'start' to front.
   • Reverse [idx+1..end] → keeps circular order intact.
4️⃣ Return ans → circular Gray code sequence starting at 'start'.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(2^n) → generating Gray codes + rearranging

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(2^n) → storing the sequence

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/circular-permutation-in-binary-representation/solutions/8465106/)_

```java
import java.util.*;

public class Solution1238_CircularPermutationInBinaryRepresentation_Approach1 {
    public List<Integer> circularPermutation(int n, int start) {
        List<Integer> ans = new ArrayList<>();
        int limit = 1 << n;
        int idx = -1;
        for (int i = 0; i < limit; i++) {
            int gray = i ^ (i >> 1);
            if (gray == start) idx = i;
            ans.add(gray);
        }
        int ptr1 = 0, ptr2 = idx;
        while (ptr1 < ptr2) {
            Collections.swap(ans, ptr1, ptr2);
            ptr1++; ptr2--;
        }
        ptr1 = idx + 1; ptr2 = ans.size() - 1;
        while (ptr1 < ptr2) {
            Collections.swap(ans, ptr1, ptr2);
            ptr1++; ptr2--;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Easy Solution | Brute Force | JAVA — [`Solution1238_CircularPermutationInBinaryRepresentation_Approach2.java`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach2.java)

```java
import java.util.*;

public class Solution1238_CircularPermutationInBinaryRepresentation_Approach2{
    public List<Integer> circularPermutation(int n,int start){
        List<Integer> arr=new ArrayList<>();
        for(int i=0;i<(1<<n);i++){
            arr.add(start^(i^(i>>1)));
        }
        return arr;
    }
}
```

### 💡 Approach 3: Solution using Gray code sequence formula — [`Solution1238_CircularPermutationInBinaryRepresentation_Approach3.java`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach3.java)

#### 📝 Explanation

**Approach**

W generate a **Gray code sequence** of size 2ⁿ using the formula:
i ^ (i >> 1) which guarantees that adjacent numbers differ by exactly one bit and the sequence is circular.
Then XOR each value with start to rotate the sequence so that it begins with start while preserving the one-bit difference property.

**Complexity**

- Time complexity:
O(2^n)

- Space complexity:
O(2^n)

_Explanation source: [original post](https://leetcode.com/problems/circular-permutation-in-binary-representation/solutions/7549441/)_

```java
import java.util.*;

public class Solution1238_CircularPermutationInBinaryRepresentation_Approach3 {
    public List<Integer> circularPermutation(int n, int start) {
        int size = 1 << n;
        List<Integer> result = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            result.add((i ^ (i >> 1)) ^ start);
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1238_CircularPermutationInBinaryRepresentation_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1238_circular_permutation_in_binary_representation/java/Solution1238_CircularPermutationInBinaryRepresentation_Approach1Test.java)
- [`Solution1238_CircularPermutationInBinaryRepresentation_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1238_circular_permutation_in_binary_representation/java/Solution1238_CircularPermutationInBinaryRepresentation_Approach2Test.java)
- [`Solution1238_CircularPermutationInBinaryRepresentation_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1238_circular_permutation_in_binary_representation/java/Solution1238_CircularPermutationInBinaryRepresentation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
