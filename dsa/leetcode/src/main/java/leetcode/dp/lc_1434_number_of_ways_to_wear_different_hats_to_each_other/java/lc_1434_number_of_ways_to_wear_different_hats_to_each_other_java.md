<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1434 — Number of Ways to Wear Different Hats to Each Other

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Bitmask, Bipartite Graph, Matching (Graph), Perfect Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1434** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Bitmask, Bipartite Graph, Matching (Graph), Perfect Matching | [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1.java`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1.java) · [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2.java`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2.java) · [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3.java`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` people and `40` types of hats labeled from `1` to `40`.

Given a 2D integer array `hats`, where `hats[i]` is a list of all hats preferred by the `i^th` person.

Return the number of ways that `n` people can wear **different** hats from each other.

Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** hats = [[3,4],[4,5],[5]]
    **Output:** 1
    **Explanation:** There is only one way to choose hats given the conditions. 
    First person chooses hat 3, Second person chooses hat 4 and last one hat 5.
    

**Example 2:**
    
    
    **Input:** hats = [[3,5,1],[3,5]]
    **Output:** 4
    **Explanation:** There are 4 ways to choose hats:
    (3,5), (5,3), (1,3) and (1,5)
    

**Example 3:**
    
    
    **Input:** hats = [[1,2,3,4],[1,2,3,4],[1,2,3,4],[1,2,3,4]]
    **Output:** 24
    **Explanation:** Each person can choose hats labeled from 1 to 4.
    Number of Permutations of (1,2,3,4) = 24.
    

**Constraints:**

  * `n == hats.length`
  * `1 <= n <= 10`
  * `1 <= hats[i].length <= 40`
  * `1 <= hats[i][j] <= 40`
  * `hats[i]` contains a list of **unique** integers.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1.java`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1.java)

```java
import java.util.*;

public class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1 {
    int[][] memo;
    int done;
    int n;
    int MOD = 1000000007;
    Map<Integer, ArrayList<Integer>> hatsToPeople;
    
    public int numberWays(List<List<Integer>> hats) {
        n = hats.size();
        
        hatsToPeople = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int hat: hats.get(i)) {
                if (!hatsToPeople.containsKey(hat)) {
                    hatsToPeople.put(hat, new ArrayList<>());
                }
                
                hatsToPeople.get(hat).add(i);
            }
        }
        
        done = (int) Math.pow(2, n) - 1;
        memo = new int[41][done];
        
        for (int i = 0; i < memo.length; i++) {
            for (int j = 0; j < memo[i].length; j++) {
                memo[i][j] = -1;
            }
        }
        
        return dp(1, 0);
    }
    
    private int dp(int hat, int mask) {
        if (mask == done) {
            return 1;
        }
        
        if (hat > 40) {
            return 0;
        }
        
        if (memo[hat][mask] != -1) {
            return memo[hat][mask];
        }
        
        int ans = dp(hat + 1, mask);
        
        if (hatsToPeople.containsKey(hat)) {
            for (int person: hatsToPeople.get(hat)) {
                if ((mask & (1 << person)) == 0) {
                    ans = (ans + dp(hat + 1, mask | (1 << person))) % MOD;
                }
            }
        }
        
        memo[hat][mask] = ans;
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2.java`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2.java)

```java
import java.util.*;

public class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2 {
    public int numberWays(List<List<Integer>> hats) {
        int n = hats.size();
        Map<Integer, ArrayList<Integer>> hatsToPeople = new HashMap<>();
        
        hatsToPeople = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int hat: hats.get(i)) {
                if (!hatsToPeople.containsKey(hat)) {
                    hatsToPeople.put(hat, new ArrayList<>());
                }
                
                hatsToPeople.get(hat).add(i);
            }
        }
        
        int done = (int) Math.pow(2, n) - 1;
        int MOD = 1000000007;
        
        int[][] dp = new int[42][done + 1];
        for (int i = 0; i < dp.length; i++) {
            dp[i][done] = 1;
        }
        
        for (int hat = 40; hat > 0; hat--) {
            for (int mask = done; mask >= 0; mask--) {
                int ans = dp[hat + 1][mask];
                if (hatsToPeople.containsKey(hat)) {
                    for (int person: hatsToPeople.get(hat)) {
                        if ((mask & (1 << person)) == 0) {
                            ans = (ans + dp[hat + 1][mask | (1 << person)]) % MOD;
                        }
                    }
                }
                
                dp[hat][mask] = ans;
            }
        }

        return dp[1][0];
    }
}
```

### 💡 Approach 3: JAVA | Easy simple approach | DP+BitMask — [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3.java`](./Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
An intuitive way to solve this problem would be to iterate over the people, and for each person, select one of their preferred hats. We keep track of hats that have already been placed and only select a preferred hat if it is free. If we manage to select a hat for each person, we have found a way to place the hats.

The problem with this approach is that there can be up to 40 hats. Each of the hats can either be taken or free, which means there would be $$2^{40}$$ states regarding the hats, which is over 1 trillion. This is way too big and will certainly TLE.

Notice that the constraints state that while there can be up to $$40$$ hats, there can only be up to $$10$$ people. How can we use this to our advantage?

Instead of tracking which hats are free, let's instead track which people don't have a hat yet. Instead of iterating over the people to select a hat, we will iterate over the hats and select people.

This would change our strategy. In the slow approach, we iterate over each person, and for the current person, select any hat that is preferred and free. In the new approach, we iterate over the hats, and for each hat, place it on any person that prefers it and does not already have a hat. The key difference is that in the slow approach, we need to track which hats are free, and in the new approach, we need to track which people don't already have a hat.
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(k⋅n⋅2n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(k⋅2n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/solutions/6760991/)_

```java
import java.util.*;

public class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3 {
    int mod = 1000000007;
    int dp[][];
    int totalPeople;
    public int numberWays(List<List<Integer>> hats) {
        dp = new int[41][(1<<(hats.size()+1))-1];
        List<Integer>[] people = new List[41];

        totalPeople = hats.size();
        for(int i=0 ; i<=40 ; i++){
            people[i] = new ArrayList<>();
        }
        for(int i=0 ; i<hats.size(); i++){
            for(int j=0 ; j<hats.get(i).size() ; j++){
                people[hats.get(i).get(j)].add(i);
            }
        }
        for(int i=0 ; i<dp.length ; i++){
            for(int j=0 ; j<dp[0].length ; j++){
                dp[i][j] = -1;
            }
        }
        return helper(people,0, 0, 0);
    }
    int helper(List<Integer>[] people, int bitmask, int n, int placed){
        if(placed==totalPeople) return 1;
        if(n== 41){
            return 0;
        }
        if(dp[n][bitmask]!=-1) return dp[n][bitmask];

        int count = helper(people,bitmask, n+1,placed)%mod;
        for(int i=0; i<people[n].size() ; i++){
            int x = people[n].get(i);
            if((bitmask&(1<<x))!=0) continue;

            count = (count+helper(people,(bitmask|(1<<x)), n+1,placed+1)%mod)%mod;
        }
        return dp[n][bitmask] = count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1434_number_of_ways_to_wear_different_hats_to_each_other/java/Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach1Test.java)
- [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1434_number_of_ways_to_wear_different_hats_to_each_other/java/Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2Test.java)
- [`Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1434_number_of_ways_to_wear_different_hats_to_each_other/java/Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
