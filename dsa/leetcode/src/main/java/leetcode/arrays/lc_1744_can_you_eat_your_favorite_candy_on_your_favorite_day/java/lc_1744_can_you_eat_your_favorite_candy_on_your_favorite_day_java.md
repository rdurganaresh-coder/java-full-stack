<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1744 — Can You Eat Your Favorite Candy on Your Favorite Day?

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1744** | 🟡 Medium | Array, Prefix Sum | [`Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1.java`](./Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1.java) · [`Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2.java`](./Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2.java) | [Open Problem](https://leetcode.com/problems/can-you-eat-your-favorite-candy-on-your-favorite-day/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **(0-indexed)** array of positive integers `candiesCount` where `candiesCount[i]` represents the number of candies of the `i^th` type you have. You are also given a 2D array `queries` where `queries[i] = [favoriteType_i, favoriteDay_i, dailyCap_i]`.

You play a game with the following rules:

  * You start eating candies on day `**0**`.
  * You **cannot** eat **any** candy of type `i` unless you have eaten **all** candies of type `i - 1`.
  * You must eat **at least** **one** candy per day until you have eaten all the candies.



Construct a boolean array `answer` such that `answer.length == queries.length` and `answer[i]` is `true` if you can eat a candy of type `favoriteType_i` on day `favoriteDay_i` without eating **more than** `dailyCap_i` candies on **any** day, and `false` otherwise. Note that you can eat different types of candy on the same day, provided that you follow rule 2.

Return _the constructed array_`answer`.

**Example 1:**
    
    
    **Input:** candiesCount = [7,4,5,3,8], queries = [[0,2,2],[4,2,4],[2,13,1000000000]]
    **Output:** [true,false,true]
    **Explanation:**
    1- If you eat 2 candies (type 0) on day 0 and 2 candies (type 0) on day 1, you will eat a candy of type 0 on day 2.
    2- You can eat at most 4 candies each day.
       If you eat 4 candies every day, you will eat 4 candies (type 0) on day 0 and 4 candies (type 0 and type 1) on day 1.
       On day 2, you can only eat 4 candies (type 1 and type 2), so you cannot eat a candy of type 4 on day 2.
    3- If you eat 1 candy each day, you will eat a candy of type 2 on day 13.
    

**Example 2:**
    
    
    **Input:** candiesCount = [5,2,6,4,1], queries = [[3,1,2],[4,10,3],[3,10,100],[4,100,30],[1,3,1]]
    **Output:** [false,true,true,false,false]
    

**Constraints:**

  * `1 <= candiesCount.length <= 10^5`
  * `1 <= candiesCount[i] <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 3`
  * `0 <= favoriteType_i < candiesCount.length`
  * `0 <= favoriteDay_i <= 10^9`
  * `1 <= dailyCap_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy explanation linear sol — [`Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1.java`](./Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1.java)

#### 📝 Explanation

**Intuition**

Here ask yourself 2 questions, will there be any candies left od type t on day f? and can i finish all candies of type t - 1 before day f?

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/can-you-eat-your-favorite-candy-on-your-favorite-day/solutions/7456848/)_

```java
import java.util.*;

public class Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1 {
    public boolean[] canEat(int[] candiesCount, int[][] queries) {
        int n = candiesCount.length;
        long[] pre = new long[n];
        pre[0] = candiesCount[0];
        for(int i = 1 ; i < n ; i++){
            pre[i] = pre[i - 1] + candiesCount[i];
        }
        int m = queries.length;
        boolean[] res = new boolean[m];
        int count = 0;
        for(int[] q : queries){
            int t = q[0];
            int f = q[1];
            int d = q[2];
            long candiesBeforeToday = t > 0 ? pre[t - 1] : 0;
            long candies = pre[t];
            if(candiesBeforeToday < (long) (f + 1) * (long) d && (long)f < candies){
                res[count] = true;
            }
            count++;
        }
        return res;
    }
}
```

### 💡 Approach 2: Prefix Sum technique || java solution || 2ms — [`Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2.java`](./Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/can-you-eat-your-favorite-candy-on-your-favorite-day/solutions/6830427/)_

```java
import java.util.*;

public class Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2 {
    public boolean[] canEat(int[] candiesCount, int[][] queries) 
    {
        boolean res[]=new boolean[queries.length];
        
        long[] prefixSum = new long[candiesCount.length];
        prefixSum[0] = candiesCount[0];
        for (int i = 1; i < candiesCount.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + candiesCount[i];
        }
        int ind=0;

        for(int q[]:queries)
        {
             int type = q[0];
            int day = q[1];
            int dailyCap = q[2];

            long min = (long) day + 1;
            long max = (long) (day + 1) * dailyCap;

            long prev = type == 0 ? 0 : prefixSum[type - 1];
            long curr = prefixSum[type];

            if (max <= prev || min > curr) {
                res[ind++] = false;
            } else {
                res[ind++] = true;
            }
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1744_can_you_eat_your_favorite_candy_on_your_favorite_day/java/Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach1Test.java)
- [`Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1744_can_you_eat_your_favorite_candy_on_your_favorite_day/java/Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
