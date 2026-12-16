<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2605 — Form Smallest Number From Two Digit Arrays

### *Arrays, Hashing & Greedy · Array, Hash Table, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2605** | 🟢 Easy | Array, Hash Table, Enumeration | [`Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach1.java`](./Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach1.java) · [`Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2.java`](./Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2.java) | [Open Problem](https://leetcode.com/problems/form-smallest-number-from-two-digit-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two arrays of **unique** digits `nums1` and `nums2`, return _the**smallest** number that contains **at least** one digit from each array_. 

**Example 1:**
    
    
    **Input:** nums1 = [4,1,3], nums2 = [5,7]
    **Output:** 15
    **Explanation:** The number 15 contains the digit 1 from nums1 and the digit 5 from nums2. It can be proven that 15 is the smallest number we can have.
    

**Example 2:**
    
    
    **Input:** nums1 = [3,5,2,6], nums2 = [3,1,7]
    **Output:** 3
    **Explanation:** The number 3 contains the digit 3 which exists in both arrays.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 9`
  * `1 <= nums1[i], nums2[i] <= 9`
  * All digits in each array are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Java✅ || HashSet || 1ms🫡 — [`Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach1.java`](./Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to form the smallest possible number that includes at least one digit from both arrays. If a digit appears in both, that’s the smallest valid one-digit answer.
Otherwise, we combine the smallest digits from each array to form a two-digit number.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Store all digits from nums1 in a HashSet.

2. Check for any common digit with nums2; track the smallest common one if found.

3. If no intersection exists, take the smallest digits from both arrays and form the two-digit number with smaller digit first.
**Complexity**

- Time complexity: O(n+m) where n = length of nums1, m = length of nums2
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n) for storing in HashSet.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/form-smallest-number-from-two-digit-arrays/solutions/6800891/)_

```java
import java.util.*;

public class Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach1 {
    public int minNumber(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        boolean inter = false;
        int min1 = 10;
        int min2 = 10;
        for(int x : nums1){
            set.add(x);
            min1 = Math.min(min1,x);
        }
        int min = 10;
        for(int y : nums2){
            if(set.contains(y)){
                inter = true;
                min = Math.min(min,y);
            }
            min2 = Math.min(min2,y);
        }
        if(inter){
            return min;
        }
        return min1<min2?(min1*10)+min2:(min2*10)+min1;
    }
}
```

### 💡 Approach 2: 2 Solutions | Brute | Optimal [constant space] | — [`Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2.java`](./Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n log n)
- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Complexity**

- Time complexity: O(n)
- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/form-smallest-number-from-two-digit-arrays/solutions/7556053/)_

```java
import java.util.*;

public class Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2 {
    public int minNumber(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        
        String sb = String.valueOf(nums1[0]) + String.valueOf(nums2[0]);

        int len1 = nums1.length;
        int len2 = nums2.length;
        if(len1 > len2) {
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        Set<Integer> set = new HashSet<>();
        for(int element : nums1) {
            set.add(element);
        }

        ArrayList<Integer> dups = new ArrayList<>();
        for(int element : nums2) {
            if(set.contains(element)) {
                return element;
            }
        }

        return sb.charAt(0) > sb.charAt(1) ? helperMethod_swap(sb.charAt(0), sb.charAt(1)) :
               Integer.parseInt(sb);
    }

    public int helperMethod_swap(char c1, char c2) {
        String temp = String.valueOf(c2) + String.valueOf(c1);
        return Integer.parseInt(temp);
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2605_form_smallest_number_from_two_digit_arrays/java/Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach1Test.java)
- [`Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2605_form_smallest_number_from_two_digit_arrays/java/Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
