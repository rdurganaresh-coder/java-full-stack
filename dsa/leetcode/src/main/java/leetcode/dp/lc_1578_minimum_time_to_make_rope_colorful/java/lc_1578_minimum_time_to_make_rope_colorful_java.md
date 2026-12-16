<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1578 — Minimum Time to Make Rope Colorful

### *Dynamic Programming · Array, String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1578** | 🟡 Medium | Array, String, Dynamic Programming, Greedy | [`Solution1578_MinimumTimeToMakeRopeColorful_Approach1.java`](./Solution1578_MinimumTimeToMakeRopeColorful_Approach1.java) · [`Solution1578_MinimumTimeToMakeRopeColorful_Approach2.java`](./Solution1578_MinimumTimeToMakeRopeColorful_Approach2.java) · [`Solution1578_MinimumTimeToMakeRopeColorful_Approach3.java`](./Solution1578_MinimumTimeToMakeRopeColorful_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-make-rope-colorful/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice has `n` balloons arranged on a rope. You are given a **0-indexed** string `colors` where `colors[i]` is the color of the `i^th` balloon.

Alice wants the rope to be **colorful**. She does not want **two consecutive balloons** to be of the same color, so she asks Bob for help. Bob can remove some balloons from the rope to make it **colorful**. You are given a **0-indexed** integer array `neededTime` where `neededTime[i]` is the time (in seconds) that Bob needs to remove the `i^th` balloon from the rope.

Return _the**minimum time** Bob needs to make the rope **colorful**_.

**Example 1:**

![](./images/lc_1578_minimum_time_to_make_rope_colorful_img1.jpg)
    
    
    **Input:** colors = "abaac", neededTime = [1,2,3,4,5]
    **Output:** 3
    **Explanation:** In the above image, 'a' is blue, 'b' is red, and 'c' is green.
    Bob can remove the blue balloon at index 2. This takes 3 seconds.
    There are no longer two consecutive balloons of the same color. Total time = 3.

**Example 2:**

![](./images/lc_1578_minimum_time_to_make_rope_colorful_img2.jpg)
    
    
    **Input:** colors = "abc", neededTime = [1,2,3]
    **Output:** 0
    **Explanation:** The rope is already colorful. Bob does not need to remove any balloons from the rope.
    

**Example 3:**

![](./images/lc_1578_minimum_time_to_make_rope_colorful_img3.jpg)
    
    
    **Input:** colors = "aabaa", neededTime = [1,2,3,4,1]
    **Output:** 2
    **Explanation:** Bob will remove the balloons at indices 0 and 4. Each balloons takes 1 second to remove.
    There are no longer two consecutive balloons of the same color. Total time = 1 + 1 = 2.
    

**Constraints:**

  * `n == colors.length == neededTime.length`
  * `1 <= n <= 10^5`
  * `1 <= neededTime[i] <= 10^4`
  * `colors` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅Short & Clean Greedy O(n) [C++/Python/Java] — [`Solution1578_MinimumTimeToMakeRopeColorful_Approach1.java`](./Solution1578_MinimumTimeToMakeRopeColorful_Approach1.java)

#### 📝 Explanation

**💡 Approach**

- For every adjacent pair of balloons `a` and `b`, we have to **remove atleast one** of them because moving **any other set** of balloons would still have `a` and `b` **adjacent at the end**.
- So we can simply look for substrings which only contain balloons of **one type** and then **remove all the balloons from this substring except one** (this ensures no **adjacent identical** balloons are present).
- Well which balloon should stay in the string?
    - As asked in the problem, we need to **minimize** the `neededTime`,  so we can simply pick the balloon which would **contribute the most** to `neededTime` and not remove it.
    - Or the balloon that stays back is the balloon with the **maximum** `neededTime` value.
    - Like for colours `bbb` and `time = [3, 5, 8]`, we can remove the first two balloons and get the **minimum** `neededTime = 8`.
- So for any substring containing balloons of the **same colour**, we can simply **remove all** the balloons (**sum** their `neededTime`), and then include the one with the largest `neededTime`.
- Which, for every substring of **consecutive identical balloons**, formulates to:
    - **Total** `neededTime` - **Maximum** `neededTime` of a balloon.
---
**🌱 Beginner Friendly O(n) Code**

---
**🔥 One Pass Greedy O(n)**

- This is pretty much the same as the one above, but instead of moving forward in the while loop and performing the operations at the end, we perform the operations on the go and move the `neededTime` array **along** with our `i`.
- For **two adjacent balloons** `a` and `b` of the same color, we pick the one with the lower `neededTime` value and carry the one with the **higher value** forward inorder to compare it later with other balloons from this substring.
- Like for `[5, 3, 12]`, we add `3` to our sum but move `5` forward, as later on comparing `5` with `12` we realize, picking `5` is better for **minimizing total sum**.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-make-rope-colorful/solutions/7322043/)_

```java
import java.util.*;

public class Solution1578_MinimumTimeToMakeRopeColorful_Approach1 {
    public int minCost(String colors, int[] neededTime) {
        int n = colors.length(), sum = 0;
        for (int i = 1; i < n; i++) {
            int maxi = 0;
            while (i < n && colors.charAt(i) == colors.charAt(i - 1)) {
                sum += neededTime[i - 1];
                maxi = Math.max(maxi, neededTime[i - 1]);
                i++;
            }
            sum += neededTime[i - 1];
            maxi = Math.max(maxi, neededTime[i - 1]);
            if (maxi != 0) sum -= maxi;
        }
        return sum;
    }
}
```

### 💡 Approach 2: 2 pointers->branchless|C,C++,Py3,Java|beas 100% — [`Solution1578_MinimumTimeToMakeRopeColorful_Approach2.java`](./Solution1578_MinimumTimeToMakeRopeColorful_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago. Revise the old codes.
Use 2 pointers & Greedy to solve!
Implemented languagues: C++, C, Python, Java.
Thanks to @Kostiantyn Lazukin mentioning his branchless version, I also make one.
**Approach**

<!-- Describe your approach to solving the problem. -->

Consider the consecutive balloons `color[r:l]` with the same color.
Then
`removes += sum(neededTime[l:r])-max(neededTime[l:r])`

Python code is also implemented.

A slight different C++ version without using accumulate, max_element is implemented . Add  C, Java codes.

The branchless code use the trick `z=x & -sameColor`; when `sameColor==true` `z=x` otherwise `z=0`

Let's consider the testcase

The procees is as follows (add some output to 2nd C++ code)

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Codes using  2 pointers with accumulate + max_element**

**code without accumulate, max_element|C++, C 0ms**

**Single loop branchless C++|0ms**

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-make-rope-colorful/solutions/7322071/)_

```java
import java.util.*;

public class Solution1578_MinimumTimeToMakeRopeColorful_Approach2 {
    public int minCost(String colors, int[] neededTime) {
        int l=0, r;
        final int n=colors.length();
        int removes=0, locMax=0;
        for (r=0; r<n; ){
            while (r<n && colors.charAt(r)==colors.charAt(l)) {
                removes+=neededTime[r];
                locMax=Math.max(locMax, neededTime[r]);
                r++;
            }
            removes-= locMax;
            locMax=0;
            l=r; 
        }
        return  removes;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1578_MinimumTimeToMakeRopeColorful_Approach3.java`](./Solution1578_MinimumTimeToMakeRopeColorful_Approach3.java)

```java
import java.util.*;

/*-------------------------------
  Time Complexity: O(n)
  Space Complexity: O(1)
--------------------------------*/  
public class Solution1578_MinimumTimeToMakeRopeColorful_Approach3 {
    public int minCost(String colors, int[] neededTime) {
        int res = 0, l = 0;

        for(int r = 1; r < colors.length(); r++){
            if(colors.charAt(l) == colors.charAt(r)){
                if(neededTime[l] < neededTime[r]){
                    res += neededTime[l];
                    l = r;
                }
                else
                    res += neededTime[r];
            }
            else
                l = r;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1578_MinimumTimeToMakeRopeColorful_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1578_minimum_time_to_make_rope_colorful/java/Solution1578_MinimumTimeToMakeRopeColorful_Approach1Test.java)
- [`Solution1578_MinimumTimeToMakeRopeColorful_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1578_minimum_time_to_make_rope_colorful/java/Solution1578_MinimumTimeToMakeRopeColorful_Approach2Test.java)
- [`Solution1578_MinimumTimeToMakeRopeColorful_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1578_minimum_time_to_make_rope_colorful/java/Solution1578_MinimumTimeToMakeRopeColorful_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
