<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1583 — Count Unhappy Friends

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1583** | 🟡 Medium | Array, Simulation | [`Solution1583_CountUnhappyFriends_Approach1.java`](./Solution1583_CountUnhappyFriends_Approach1.java) · [`Solution1583_CountUnhappyFriends_Approach2.java`](./Solution1583_CountUnhappyFriends_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-unhappy-friends/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a list of `preferences` for `n` friends, where `n` is always **even**.

For each person `i`, `preferences[i]` contains a list of friends **sorted** in the **order of preference**. In other words, a friend earlier in the list is more preferred than a friend later in the list. Friends in each list are denoted by integers from `0` to `n-1`.

All the friends are divided into pairs. The pairings are given in a list `pairs`, where `pairs[i] = [x_i, y_i]` denotes `x_i` is paired with `y_i` and `y_i` is paired with `x_i`.

However, this pairing may cause some of the friends to be unhappy. A friend `x` is unhappy if `x` is paired with `y` and there exists a friend `u` who is paired with `v` but:

  * `x` prefers `u` over `y`, and
  * `u` prefers `x` over `v`.



Return _the number of unhappy friends_.

**Example 1:**
    
    
    **Input:** n = 4, preferences = [[1, 2, 3], [3, 2, 0], [3, 1, 0], [1, 2, 0]], pairs = [[0, 1], [2, 3]]
    **Output:** 2
    **Explanation:**
    Friend 1 is unhappy because:
    - 1 is paired with 0 but prefers 3 over 0, and
    - 3 prefers 1 over 2.
    Friend 3 is unhappy because:
    - 3 is paired with 2 but prefers 1 over 2, and
    - 1 prefers 3 over 0.
    Friends 0 and 2 are happy.
    

**Example 2:**
    
    
    **Input:** n = 2, preferences = [[1], [0]], pairs = [[1, 0]]
    **Output:** 0
    **Explanation:** Both friends 0 and 1 are happy.
    

**Example 3:**
    
    
    **Input:** n = 4, preferences = [[1, 3, 2], [2, 3, 0], [1, 3, 0], [0, 2, 1]], pairs = [[1, 3], [0, 2]]
    **Output:** 4
    

**Constraints:**

  * `2 <= n <= 500`
  * `n` is even.
  * `preferences.length == n`
  * `preferences[i].length == n - 1`
  * `0 <= preferences[i][j] <= n - 1`
  * `preferences[i]` does not contain `i`.
  * All values in `preferences[i]` are unique.
  * `pairs.length == n/2`
  * `pairs[i].length == 2`
  * `x_i != y_i`
  * `0 <= x_i, y_i <= n - 1`
  * Each person is contained in **exactly one** pair.

---

## ☕ Java Solutions

### 💡 Approach 1: Logic Decoded || Intuition Explained || Java — [`Solution1583_CountUnhappyFriends_Approach1.java`](./Solution1583_CountUnhappyFriends_Approach1.java)

#### 📝 Explanation

**Intuition**

**The unhappiness condition is not just about whether the most preferred friend is different.**

**A friend x is unhappy if there exists a friend u who is preferred over their assigned partner, and u also prefers x over their assigned partner.**

**Build a rank map**

This helps in quickly checking if one friend prefers another over their paired friend.

**Check unhappiness condition**

For each paired friend (x,y), check if there exists u such that:
- x prefers u over y (from preferences list).
- u prefers x over their paired friend.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

- Store rank of friends in hashmap
- Store pairs also in a HashMap or 2d array
- Initialise count to 0
- iterate all the persons
  - get the pair of present person
  - iterate  preferences of current person
    - if found the pair at starting break since he is happy.
    - else get the current partner of current person.
    - if pref prefer current person over his partner
      - increment count
- return the count
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n^2)$$
  - Building Rank map hm - $$O(n^2)$$
  - Building partner map - $$O(n/2)$$
  - Checking unhappiness - $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n^2)$$
  - Building Rank map hm - $$O(n^2)$$
  - Building partner map - $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-unhappy-friends/solutions/6599617/)_

```java
import java.util.*;

public class Solution1583_CountUnhappyFriends_Approach1 {
    public int unhappyFriends(int n, int[][] preferences, int[][] pairs) {
        //store rank of friends in hashmap 
        HashMap<Integer,HashMap<Integer,Integer>> hm = new HashMap<>();
        for(int i=0;i<n;i++){
            hm.put(i,new HashMap<>());
            for(int j=0;j<preferences[i].length;j++){
                hm.get(i).put(preferences[i][j],j);
            }
        }
        HashMap<Integer,Integer> partner = new HashMap<>();
        for(int i[] :pairs){
            partner.put(i[0],i[1]);
            partner.put(i[1],i[0]);
        }
        int count=0;
        for(int x=0;x<n;x++){//iterate all the persons
            int pair = partner.get(x);//get the pair of present person
            for(int u:preferences[x]){//iterate  preferences of current person
                if(u==pair)break;//if found the pair at starting break since he is happy
                int v= partner.get(u);//else get the current partner of current person
                if(hm.get(u).get(x)<hm.get(u).get(v)){//if pref prefer current person over his partner 
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: Beginner-Friendly Solution to Find Unhappy Friends — [`Solution1583_CountUnhappyFriends_Approach2.java`](./Solution1583_CountUnhappyFriends_Approach2.java)

#### 📝 Explanation

**✅ **Intuition**

Identify unhappy friends by checking if they prefer someone else over their partner, and if that person also prefers them over their own partner.

---

**🔥 **Approach**

1. **Map Partners:** Use an array `partner[]` for quick partner lookup.
2. **Check Preferences:**
   - For each person, iterate through their preferences until reaching their partner.
   - If they prefer someone else (`u`) and `u` prefers them over their own partner, mark them as unhappy.
3. **Count Unhappy Friends:** Count the `true` values in the `unhappy[]` array.

---

**⏱️ **Complexity**

- **Time:** $$O(n^2)$$
- **Space:** $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/count-unhappy-friends/solutions/6588758/)_

```java
import java.util.*;

public class Solution1583_CountUnhappyFriends_Approach2 {
    public int unhappyFriends(int n, int[][] preferences, int[][] pairs) {
        int[] partner = new int[n];
        boolean[] unhappy = new boolean[n];

        // Map each person to their partner
        for (int[] p : pairs) {
            partner[p[0]] = p[1];
            partner[p[1]] = p[0];
        }

        // Iterate over each person
        for (int[] p : pairs) {
            for (int i = 0; i < p.length; i++) {
                int x = p[i];
                int y = partner[x];

                for (int pref : preferences[x]) {
                    if (pref == y) break;  // Stop when reaching the partner

                    int u = pref;
                    int v = partner[u];

                    // Check if x prefers u over y and u prefers x over its partner
                    for (int upref : preferences[u]) {
                        if (upref == x) {
                            unhappy[x] = true;
                            break;
                        }
                        if (upref == v) break;  // Stop if reaching u's partner
                    }
                }
            }
        }

        // Count the unhappy friends
        int count = 0;
        for (boolean u : unhappy) {
            if (u) count++;
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1583_CountUnhappyFriends_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1583_count_unhappy_friends/java/Solution1583_CountUnhappyFriends_Approach1Test.java)
- [`Solution1583_CountUnhappyFriends_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1583_count_unhappy_friends/java/Solution1583_CountUnhappyFriends_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
