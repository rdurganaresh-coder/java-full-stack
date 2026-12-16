<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2305 — Fair Distribution of Cookies

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2305** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask | [`Solution2305_FairDistributionOfCookies.java`](./Solution2305_FairDistributionOfCookies.java) | [Open Problem](https://leetcode.com/problems/fair-distribution-of-cookies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `cookies`, where `cookies[i]` denotes the number of cookies in the `i^th` bag. You are also given an integer `k` that denotes the number of children to distribute **all** the bags of cookies to. All the cookies in the same bag must go to the same child and cannot be split up.

The **unfairness** of a distribution is defined as the **maximum** **total** cookies obtained by a single child in the distribution.

Return _the**minimum** unfairness of all distributions_.

**Example 1:**
    
    
    **Input:** cookies = [8,15,10,20,8], k = 2
    **Output:** 31
    **Explanation:** One optimal distribution is [8,15,8] and [10,20]
    - The 1^st child receives [8,15,8] which has a total of 8 + 15 + 8 = 31 cookies.
    - The 2^nd child receives [10,20] which has a total of 10 + 20 = 30 cookies.
    The unfairness of the distribution is max(31,30) = 31.
    It can be shown that there is no distribution with an unfairness less than 31.
    

**Example 2:**
    
    
    **Input:** cookies = [6,1,3,2,2,4,1,2], k = 3
    **Output:** 7
    **Explanation:** One optimal distribution is [6,1], [3,2,2], and [4,1,2]
    - The 1^st child receives [6,1] which has a total of 6 + 1 = 7 cookies.
    - The 2^nd child receives [3,2,2] which has a total of 3 + 2 + 2 = 7 cookies.
    - The 3^rd child receives [4,1,2] which has a total of 4 + 1 + 2 = 7 cookies.
    The unfairness of the distribution is max(7,7,7) = 7.
    It can be shown that there is no distribution with an unfairness less than 7.
    

**Constraints:**

  * `2 <= cookies.length <= 8`
  * `1 <= cookies[i] <= 10^5`
  * `2 <= k <= cookies.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2305_FairDistributionOfCookies.java`](./Solution2305_FairDistributionOfCookies.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The two-pointer technique starts with the widest container and moves the pointers inward based on the comparison of heights.
Increasing the width of the container can only lead to a larger area if the height of the new boundary is greater. By moving the pointers towards the center, we explore containers with the potential for greater areas.

**Explanation**

1. The function `helper` is a recursive function that performs the backtracking. It takes several parameters:
   - `start` represents the index of the current cookie we are considering.
   - `cookies` is a constant reference to the vector of cookies.
   - `temp` is a reference to the vector that stores the current distribution of cookies among the children.
   - `k` represents the number of children.
   - `ans` is a reference to the variable that stores the minimum difference between the maximum and minimum number of cookies among the children.

2. The function starts by checking if we have processed all the cookies (base case). If `start` is equal to the size of the `cookies` vector, it means we have considered all cookies, and we can calculate the maximum number of cookies among the children. We iterate over the `temp` vector and update `maxi` with the maximum value.

3. After obtaining the maximum value, we update `ans` with the minimum between its current value and `maxi`. This ensures that we keep track of the minimum difference between the maximum and minimum number of cookies among the children.

4. Now comes the backtracking part. We iterate over the number of children, `k`, and perform the following steps:
   - Add the current cookie at index `start` to the `i`th child by incrementing `temp[i]` with `cookies[start]`.
   - Recursively call the `helper` function with the updated `start` index and the modified `temp` vector.
   - After the recursive call, we backtrack by subtracting the current cookie from the `i`th child. This is done by decrementing `temp[i]` with `cookies[start]`.

5. Finally, the `distributeCookies` function initializes `ans` with a maximum value and creates a temporary vector `temp` of size `k` initialized with zeros. It then calls the `helper` function with the starting index `0`, the `cookies` vector, the `temp` vector, `k`, and the `ans` variable.

6. Once the `helper` function completes, the `distributeCookies` function returns the calculated `ans`, which represents the minimum difference between the maximum and minimum number of cookies among the children.

**Crucial step**

1. `temp[i] += cookies[start];`: This line adds the `start`-th cookie to the `i`-th child\'s count. It updates the distribution temporarily for the current recursive call. This step represents "taking" the cookie and assigning it to a specific child.
2. `helper(start + 1, cookies, temp, k, ans);`: After adding the current cookie to a child, we make a recursive call to the `helper` function, incrementing the `start` index by 1. This means we move on to the next cookie and continue distributing it among the children. The recursive call explores all possible distributions of cookies by incrementally considering the next cookies.
3. `temp[i] -= cookies[start];`: This line performs backtracking. After the recursive call returns, we need to undo the changes made in step 1 to explore other possibilities. Subtracting `cookies[start]` from `temp[i]` reverts the distribution of the cookie we added to the `i`-th child. This step represents "back-tracking" or "undoing" the previous distribution.

The purpose of backtracking is to explore all possible combinations of cookie distributions among the children. By adding a cookie to a child, recursively exploring further distributions, and then backtracking by removing the cookie, we can systematically try out different scenarios without explicitly generating all permutations.

The backtracking step is crucial because it allows us to backtrack to a previous state and try a different choice. In this case, it enables us to consider different distributions of cookies among the children by undoing the changes made during the recursive call and trying out other possibilities.

_Explanation source: [original post](https://leetcode.com/problems/fair-distribution-of-cookies/solutions/3702398/)_

```java
import java.util.*;

public class Solution2305_FairDistributionOfCookies {
    private int dfs(int i, int[] distribute, int[] cookies, int k, int zeroCount) {
        // If there are not enough cookies remaining, return Integer.MAX_VALUE
        // as it leads to an invalid distribution.
        if (cookies.length - i < zeroCount) {
            return Integer.MAX_VALUE;   
        }

        // After distributing all cookies, return the unfairness of this
        // distribution.
        if (i == cookies.length) {
            int unfairness = Integer.MIN_VALUE;
            for (int value : distribute) {
                unfairness = Math.max(unfairness, value);
            }
            return unfairness;
        }
        
        // Try to distribute the i-th cookie to each child, and update answer
        // as the minimum unfairness in these distributions.
        int answer = Integer.MAX_VALUE;
        for (int j = 0; j < k; ++j) {
            zeroCount -= distribute[j] == 0 ? 1 : 0;
            distribute[j] += cookies[i];
            
            // Recursively distribute the next cookie.
            answer = Math.min(answer, dfs(i + 1, distribute, cookies, k, zeroCount));
            
            distribute[j] -= cookies[i];
            zeroCount += distribute[j] == 0 ? 1 : 0;
        }
        
        return answer;
    }
    
    public int distributeCookies(int[] cookies, int k) {
        int[] distribute = new int[k];
        
        return dfs(0, distribute, cookies, k, k);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2305_FairDistributionOfCookiesTest.java`](../../../../../../test/java/leetcode/dp/lc_2305_fair_distribution_of_cookies/java/Solution2305_FairDistributionOfCookiesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
