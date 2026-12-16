<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2160 — Minimum Sum of Four Digit Number After Splitting Digits

### *Bit Manipulation & Math · Math, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2160** | 🟢 Easy | Math, Greedy, Sorting | [`Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1.java`](./Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1.java) · [`Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach2.java`](./Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **positive** integer `num` consisting of exactly four digits. Split `num` into two new integers `new1` and `new2` by using the **digits** found in `num`. **Leading zeros** are allowed in `new1` and `new2`, and **all** the digits found in `num` must be used.

  * For example, given `num = 2932`, you have the following digits: two `2`'s, one `9` and one `3`. Some of the possible pairs `[new1, new2]` are `[22, 93]`, `[23, 92]`, `[223, 9]` and `[2, 329]`.



Return _the**minimum** possible sum of _`new1` _and_`new2`.

**Example 1:**
    
    
    **Input:** num = 2932
    **Output:** 52
    **Explanation:** Some possible pairs [new1, new2] are [29, 23], [223, 9], etc.
    The minimum sum can be obtained by the pair [29, 23]: 29 + 23 = 52.
    

**Example 2:**
    
    
    **Input:** num = 4009
    **Output:** 13
    **Explanation:** Some possible pairs [new1, new2] are [0, 49], [490, 0], etc. 
    The minimum sum can be obtained by the pair [4, 9]: 4 + 9 = 13.
    

**Constraints:**

  * `1000 <= num <= 9999`

---

## ☕ Java Solutions

### 💡 Approach 1: [C++/java/C#] - Two plus Two sorted || Straight forward Solutions — [`Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1.java`](./Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1.java)

#### 📝 Explanation

A 2/2 split produce small sums than 1/3 splits. The idea is to sort the digits in an order and then consume (1, 3) and (2, 4) combination and return their result.

_Explanation source: [original post](https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/solutions/2066048/)_

```java
import java.util.*;

public class Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1 {
    public int minimumSum(int num) {
        int[] dig = new int[4];
        int cur = 0;
        while (num > 0) {
            dig[cur++] = num % 10;
            num /= 10;
        }
        Arrays.sort(dig);
        int num1 = dig[0] * 10 + dig[2];
        int num2 = dig[1] * 10 + dig[3];
        return num1 + num2;
    }
}
```

### 💡 Approach 2: 🚀 0ms | Beats 100% | Super Simple O(1) Math Trick — [`Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach2.java`](./Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To minimize the sum of two 2-digit numbers formed by 4 digits, place the **2 smallest digits in the tens places** and the **2 remaining digits in the ones places**:

$$\text{Minimum Sum} = 10 \times (\text{two smallest digits}) + (\text{two largest digits})$$

**Approach**

1. Extract each digit using `% 10` while accumulating the total digit sum into `sum`.
2. Track the two smallest digits (`min1` and `min2`).
3. **`int y = min1 + min2;`** ➜ Sum of the two smallest digits for the **tens place**.
4. **`int z = sum - y;`** ➜ Subtracting `y` from total `sum` leaves the sum of the remaining two digits for the **ones place**.
5. **`return 10 * y + z;`** ➜ Shift `y` to the tens place and add `z`.

**Trace with `num = 2932` (Total Sum = 16)**

* **Tens Place:** Smallest digits `(2, 2)` ➜ `y = 2 + 2 = 4`
* **Ones Place:** Remaining digits `(9, 3)` ➜ `z = 16 - 4 = 12`
* **Final Result:** `10 * 4 + 12 = 52`
<!-- Describe your approach to solving the problem. -->

**Complexity**

- **Time complexity:** $O(1)$ — The loop always runs exactly 4 times for a 4-digit number.
- **Space complexity:** $O(1)$ — Uses constant extra space with fixed variables.

_Explanation source: [original post](https://leetcode.com/problems/minimum-sum-of-four-digit-number-after-splitting-digits/solutions/8505510/)_

```java
import java.util.*;

public class Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach2 {
    public int minimumSum(int num) {
      int min1 =10;
      int min2=10;
      int sum=0;
      while(num!=0){
        int x =num%10;
        sum+=x;
        if(x<min1){
            min2=min1;
            min1=x;
        }
        else if(x<min2){
            min2=x;
        }
        num/=10;
      }
      int y=min1+min2;
      int z=sum-y;
      return 10*y+z; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2160_minimum_sum_of_four_digit_number_after_splitting_digits/java/Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach1Test.java)
- [`Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2160_minimum_sum_of_four_digit_number_after_splitting_digits/java/Solution2160_MinimumSumOfFourDigitNumberAfterSplittingDigits_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
