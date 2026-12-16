<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2125 — Number of Laser Beams in a Bank

### *Matrices & Grids · Array, Math, String, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2125** | 🟡 Medium | Array, Math, String, Matrix | [`Solution2125_NumberOfLaserBeamsInABank_Approach1.java`](./Solution2125_NumberOfLaserBeamsInABank_Approach1.java) · [`Solution2125_NumberOfLaserBeamsInABank_Approach2.java`](./Solution2125_NumberOfLaserBeamsInABank_Approach2.java) · [`Solution2125_NumberOfLaserBeamsInABank_Approach3.java`](./Solution2125_NumberOfLaserBeamsInABank_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-laser-beams-in-a-bank/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Anti-theft security devices are activated inside a bank. You are given a **0-indexed** binary string array `bank` representing the floor plan of the bank, which is an `m x n` 2D matrix. `bank[i]` represents the `i^th` row, consisting of `'0'`s and `'1'`s. `'0'` means the cell is empty, while`'1'` means the cell has a security device.

There is **one** laser beam between any **two** security devices **if both** conditions are met:

  * The two devices are located on two **different rows** : `r_1` and `r_2`, where `r_1 < r_2`.
  * For **each** row `i` where `r_1 < i < r_2`, there are **no security devices** in the `i^th` row.



Laser beams are independent, i.e., one beam does not interfere nor join with another.

Return _the total number of laser beams in the bank_.

**Example 1:**

![](./images/lc_2125_number_of_laser_beams_in_a_bank_img1.jpg)
    
    
    **Input:** bank = ["011001","000000","010100","001000"]
    **Output:** 8
    **Explanation:** Between each of the following device pairs, there is one beam. In total, there are 8 beams:
     * bank[0][1] -- bank[2][1]
     * bank[0][1] -- bank[2][3]
     * bank[0][2] -- bank[2][1]
     * bank[0][2] -- bank[2][3]
     * bank[0][5] -- bank[2][1]
     * bank[0][5] -- bank[2][3]
     * bank[2][1] -- bank[3][2]
     * bank[2][3] -- bank[3][2]
    Note that there is no beam between any device on the 0^th row with any on the 3^rd row.
    This is because the 2^nd row contains security devices, which breaks the second condition.
    

**Example 2:**

![](./images/lc_2125_number_of_laser_beams_in_a_bank_img2.jpg)
    
    
    **Input:** bank = ["000","111","000"]
    **Output:** 0
    **Explanation:** There does not exist two devices located on two different rows.
    

**Constraints:**

  * `m == bank.length`
  * `n == bank[i].length`
  * `1 <= m, n <= 500`
  * `bank[i][j]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2125_NumberOfLaserBeamsInABank_Approach1.java`](./Solution2125_NumberOfLaserBeamsInABank_Approach1.java)

```java
import java.util.*;

public class Solution2125_NumberOfLaserBeamsInABank_Approach1 {
  public int numberOfBeams(String[] bank) {
    int prev = 0, ans = 0;

    for (String s: bank) {
      int count = 0;
      for (int i = 0; i < s.length(); i++)
        if (s.charAt(i) == '1') {
          count++;
        }

      if (count > 0) {
        ans += prev * count;
        prev = count;
      }
    }

    return ans;
  }
}
```

### 💡 Approach 2: multiplicative principle of counting — [`Solution2125_NumberOfLaserBeamsInABank_Approach2.java`](./Solution2125_NumberOfLaserBeamsInABank_Approach2.java)

#### 📝 Explanation

Done before.
Although it is labeled medium, for those who know the multiplicative principle of counting, the problem is the implementation of the following formula.
$$
sum=\sum_{devices>0}devices*prev
$$
where $prev$ denote the previous devices>0.
**Approach**

<!-- Describe your approach to solving the problem. -->
Implement this formula

[Please turn on English subtitles if necessary]

C++, Python & C codes are implememted.

2nd C++ code, thanks to @wawaroutas pointing out his solution, is using exchange which is more efficient.

2nd Python code is 1-liner.

Add a Java code.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nm)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

**Code|C code 0ms beats 100%**

**C++ using exchange**

**Python 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/number-of-laser-beams-in-a-bank/solutions/7303903/)_

```java
import java.util.*;

public class Solution2125_NumberOfLaserBeamsInABank_Approach2 {
    public int numberOfBeams(String[] bank) {
        int ans=0, prev=0;
        final int n=bank[0].length();
        for(String row : bank){
            int dev=0;
            for(int j=0; j<n; j++)
                dev+=(row.charAt(j)=='1'?1:0);
            if (dev>0){
                ans+=dev*prev;
                prev=dev;
            }   
        }
        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution2125_NumberOfLaserBeamsInABank_Approach3.java`](./Solution2125_NumberOfLaserBeamsInABank_Approach3.java)

```java
import java.util.*;

public class Solution2125_NumberOfLaserBeamsInABank_Approach3 {
    public int numberOfBeams(String[] bank) {
        int prev = countOnes(bank[0]);
        int res = 0;

        for(int i = 1; i < bank.length; i++){
            int curr = countOnes(bank[i]);
            if(curr > 0){
                res += curr*prev;
                prev = curr;
            }
        }
        return res;
    }
    private int countOnes(String str){
        int res = 0;
        for(char c: str.toCharArray())
            res += (c == '1')? 1: 0;
        return res;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2125_NumberOfLaserBeamsInABank_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2125_number_of_laser_beams_in_a_bank/java/Solution2125_NumberOfLaserBeamsInABank_Approach1Test.java)
- [`Solution2125_NumberOfLaserBeamsInABank_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2125_number_of_laser_beams_in_a_bank/java/Solution2125_NumberOfLaserBeamsInABank_Approach2Test.java)
- [`Solution2125_NumberOfLaserBeamsInABank_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2125_number_of_laser_beams_in_a_bank/java/Solution2125_NumberOfLaserBeamsInABank_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
