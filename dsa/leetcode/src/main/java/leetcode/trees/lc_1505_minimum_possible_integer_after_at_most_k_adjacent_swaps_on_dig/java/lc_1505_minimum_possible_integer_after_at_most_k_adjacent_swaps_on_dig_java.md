<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1505 — Minimum Possible Integer After at Most K Adjacent Swaps On Digits

### *Trees & Tries · String, Greedy, Binary Indexed Tree, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1505** | 🔴 Hard | String, Greedy, Binary Indexed Tree, Segment Tree | [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1.java`](./Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1.java) · [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2.java`](./Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `num` representing **the digits** of a very large integer and an integer `k`. You are allowed to swap any two adjacent digits of the integer **at most** `k` times.

Return _the minimum integer you can obtain also as a string_.

**Example 1:**

![](./images/lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig_img1.jpg)
    
    
    **Input:** num = "4321", k = 4
    **Output:** "1342"
    **Explanation:** The steps to obtain the minimum integer from 4321 with 4 adjacent swaps are shown.
    

**Example 2:**
    
    
    **Input:** num = "100", k = 1
    **Output:** "010"
    **Explanation:** It's ok for the output to have leading zeros, but the input is guaranteed not to have any leading zeros.
    

**Example 3:**
    
    
    **Input:** num = "36789", k = 1000
    **Output:** "36789"
    **Explanation:** We can keep the number without any swaps.
    

**Constraints:**

  * `1 <= num.length <= 3 * 10^4`
  * `num` consists of only **digits** and does not contain **leading zeros**.
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: For every position i , replace it with smallest element found within k window size. ACCEPTED!! — [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1.java`](./Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1.java)

#### 📝 Explanation

**Intuition**

- For every position i , replace it with smallest element found within k window size.
- Fill ith position by bringing smallest element till ith position using bubble sort technique and decrease k with each swap.

**Complexity**

- Time complexity: O(N^2)

- Space complexity: O(N)

_Explanation source: [original post](https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/solutions/6199960/)_

```java
import java.util.*;

public class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1 {
    public String minInteger(String num, int k) {
        char[] array = num.toCharArray();
        return findNum(array , k);
    }

    public String findNum(char[] array , int k){

        for(int i = 0; i < array.length-1; i++){
            int minIndex = i;
            char min = array[i];
            int j = i+1;
            while(j <= i+k && j < array.length){
                if(array[j] < min){
                    min = array[j];
                    minIndex = j;
                }
                j++;
            }
            
            //bubble swap
            for(j = minIndex; j >= i+1; j--)
                    array[j] = array[j-1];
            
            array[i] = min;
            k = k- ( minIndex -i);
            if(k <= 0)  break;
            
        }

        return new String(array);

    }
}
```

### 💡 Approach 2: Greedy approach  — [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2.java`](./Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2.java)

```java
import java.util.*;

public class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2 {
    public String minInteger(String num, int k) {
        char [] arr=num.toCharArray();
        int n=arr.length;
        for(int i=0;i<n-1&&k>0;i++){
            int pos=i;
            for(int j=i+1;j<n&&j-i<=k;j++){
                if(arr[pos]>arr[j]){
                    pos=j;
                }
            }
            char temp=arr[pos];
            for(int j=pos;j>i;j--){
                arr[j]=arr[j-1];
            }
            arr[i]=temp;
            k-=(pos-i);
        }
        return new String(arr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig/java/Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1Test.java)
- [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig/java/Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
