<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1018 — Binary Prefix Divisible By 5

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1018** | 🟢 Easy | Array, Bit Manipulation | [`Solution1018_BinaryPrefixDivisibleBy5_Approach1.java`](./Solution1018_BinaryPrefixDivisibleBy5_Approach1.java) · [`Solution1018_BinaryPrefixDivisibleBy5_Approach2.java`](./Solution1018_BinaryPrefixDivisibleBy5_Approach2.java) · [`Solution1018_BinaryPrefixDivisibleBy5_Approach3.java`](./Solution1018_BinaryPrefixDivisibleBy5_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-prefix-divisible-by-5/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary array `nums` (**0-indexed**).

We define `x_i` as the number whose binary representation is the subarray `nums[0..i]` (from most-significant-bit to least-significant-bit).

  * For example, if `nums = [1,0,1]`, then `x_0 = 1`, `x_1 = 2`, and `x_2 = 5`.



Return _an array of booleans_`answer` _where_`answer[i]`_is_`true` _if_`x_i` _is divisible by_`5`.

**Example 1:**
    
    
    **Input:** nums = [0,1,1]
    **Output:** [true,false,false]
    **Explanation:** The input numbers in binary are 0, 01, 011; which are 0, 1, and 3 in base-10.
    Only the first number is divisible by 5, so answer[0] is true.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** [false,false,false]
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1018_BinaryPrefixDivisibleBy5_Approach1.java`](./Solution1018_BinaryPrefixDivisibleBy5_Approach1.java)

```java
import java.util.*;

public class Solution1018_BinaryPrefixDivisibleBy5_Approach1 {

    public List<Boolean> prefixesDivBy5(int[] nums) {
        List<Boolean> answer = new ArrayList<Boolean>();
        int prefix = 0;
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            prefix = ((prefix << 1) + nums[i]) % 5;
            answer.add(prefix == 0);
        }
        return answer;
    }
}
```

### 💡 Approach 2: ☠️Super Easy Solution☠️Beats 99.20% 🔥🔥 — [`Solution1018_BinaryPrefixDivisibleBy5_Approach2.java`](./Solution1018_BinaryPrefixDivisibleBy5_Approach2.java)

#### 📝 Explanation

**Intuition**

We are basically forming a binary number one bit at a time.
Whenever a new bit comes in, the value of the number becomes:

value = value * 2 + bit

But this number keeps growing, and we don’t actually need the full number.
We only need to know whether the current prefix is divisible by 5.

To avoid overflow :

Instead of storing the whole binary number, we just keep track of its remainder mod 5.
If the remainder becomes 0, that prefix is divisible by 5.

(value * 2 + bit) % 5

keeps the remainder correct even if the number becomes huge.

**Why multiplying by 2 = left shift**

Binary is base-2.
So every digit’s place value is a power of 2.

If we have a binary number like:

1011 (which is 11 in decimal)
It means: 1 * 8 + 0 * 4 + 1 * 2 + 1 * 1

Now multiply by 2:
11 * 2 = 22

Binary of 22 is:
10110
Notice we just added a 0 at the end — the whole number shifted left.

After we shift left by multiplying by 2,
we simply add the new bit (ele) to attach it at the end.

**Approach**

Maintain a val = 0, which stores the current remainder of the prefix mod 5.

For each bit:

Update the prefix: val = (val * 2 + ele) % 5

If val == 0, prefix is divisible by 5 → add true
Else → add false

Return the boolean list.
**Complexity**

- Time complexity: O(n)
- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/binary-prefix-divisible-by-5/solutions/7370868/)_

```java
import java.util.*;

public class Solution1018_BinaryPrefixDivisibleBy5_Approach2 {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        List<Boolean> ans = new ArrayList<>();
        int val = 0;
        for(int ele : nums){
            val = ((val*2)+ele)%5;
            ans.add(val==0);
        }
        return  ans;
    }
}
```

### 💡 Approach 3:  most-significant-bit first->1 line->NO %5|beats 100% — [`Solution1018_BinaryPrefixDivisibleBy5_Approach3.java`](./Solution1018_BinaryPrefixDivisibleBy5_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Very typical  most-significant-bit first algorithm.

Py3 code is 1-liner.
Implementations: C,C++,Py3,Java,Rust
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `msb=0` `n=|nums|`
2. declare `vector<bool> ans(n)`
3. Proceed the loop for most-significant-bit first algorithm as follow:

4. Add Python 1-liner.
5. Add a `std::for_each` solution
6. Add a version without any mod 5 (%5) operations.
7. Add a C code.
8. Add a Java code with %5 which is much faster than the version without %5's.
9. Add a Rust code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra: $O(1)$
**Code |C C++ Rust 0ms|Java 3ms**

**Python 1-liner**

**C++ std::for_each|0ms**

_Explanation source: [original post](https://leetcode.com/problems/binary-prefix-divisible-by-5/solutions/7370379/)_

```java
import java.util.*;

public class Solution1018_BinaryPrefixDivisibleBy5_Approach3 {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        List<Boolean> ans=new ArrayList<>();
        int msb=0;
        for(int x: nums){
            msb=((msb<<1)+x)%5;
            ans.add(msb==0);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1018_BinaryPrefixDivisibleBy5_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1018_binary_prefix_divisible_by_5/java/Solution1018_BinaryPrefixDivisibleBy5_Approach1Test.java)
- [`Solution1018_BinaryPrefixDivisibleBy5_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1018_binary_prefix_divisible_by_5/java/Solution1018_BinaryPrefixDivisibleBy5_Approach2Test.java)
- [`Solution1018_BinaryPrefixDivisibleBy5_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1018_binary_prefix_divisible_by_5/java/Solution1018_BinaryPrefixDivisibleBy5_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
