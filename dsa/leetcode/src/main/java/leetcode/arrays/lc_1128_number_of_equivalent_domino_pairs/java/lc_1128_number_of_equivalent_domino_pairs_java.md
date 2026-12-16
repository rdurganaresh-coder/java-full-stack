<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1128 — Number of Equivalent Domino Pairs

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1128** | 🟢 Easy | Array, Hash Table, Counting | [`Solution1128_NumberOfEquivalentDominoPairs_Approach1.java`](./Solution1128_NumberOfEquivalentDominoPairs_Approach1.java) · [`Solution1128_NumberOfEquivalentDominoPairs_Approach2.java`](./Solution1128_NumberOfEquivalentDominoPairs_Approach2.java) · [`Solution1128_NumberOfEquivalentDominoPairs_Approach3.java`](./Solution1128_NumberOfEquivalentDominoPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-equivalent-domino-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a list of `dominoes`, `dominoes[i] = [a, b]` is **equivalent to** `dominoes[j] = [c, d]` if and only if either (`a == c` and `b == d`), or (`a == d` and `b == c`) - that is, one domino can be rotated to be equal to another domino.

Return _the number of pairs_`(i, j)`_for which_`0 <= i < j < dominoes.length` _, and_`dominoes[i]`_is**equivalent to** _`dominoes[j]`.

**Example 1:**
    
    
    **Input:** dominoes = [[1,2],[2,1],[3,4],[5,6]]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** dominoes = [[1,2],[1,2],[1,1],[1,2],[2,2]]
    **Output:** 3
    

**Constraints:**

  * `1 <= dominoes.length <= 4 * 10^4`
  * `dominoes[i].length == 2`
  * `1 <= dominoes[i][j] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1128_NumberOfEquivalentDominoPairs_Approach1.java`](./Solution1128_NumberOfEquivalentDominoPairs_Approach1.java)

```java
import java.util.*;

public class Solution1128_NumberOfEquivalentDominoPairs_Approach1 {

    public int numEquivDominoPairs(int[][] dominoes) {
        int[] num = new int[100];
        int ret = 0;
        for (int[] domino : dominoes) {
            int val = domino[0] < domino[1]
                ? domino[0] * 10 + domino[1]
                : domino[1] * 10 + domino[0];
            ret += num[val];
            num[val]++;
        }
        return ret;
    }
}
```

### 💡 Approach 2: O(n²) ➜ O(n log n) ➜ O(n) | Hashmap [C++/Python/Java] — [`Solution1128_NumberOfEquivalentDominoPairs_Approach2.java`](./Solution1128_NumberOfEquivalentDominoPairs_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an array `dominoes` which consists of a pairs of dominoes and we need to find the number of pairs `a, b` and `c, d` such that `a == c && b == d` or `a == d && b == c`.
- **For example :** Some valid pairs are `[1, 2], [2, 1], [1, 2]`.
- These are all valid as either they're the same as each other or the mirror of each other.
---
**💡 Approach 1 → Using Two Pointers [TLE]**

- This is the brute force approach where we simply run two loops and check the condition provided in the problem statement.
- Due to the constraints being upto `4 * 1e5`, this approach gives **Time Limit Exceeded** as its verdict.
- **🕒 Time Complexity →** $$O(n^2)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🛠️ Brute Force Implementation**

---
**🚀 Approach 2 → Using Pair Map**

- This approach is simple where we simply **store all the pairs in the same format** in a pair map and then count the frequencies at the end.
**What does storing pairs in the same format mean?**

- We store all the pairs in increasing order of the values, that is, for the pair `(a, b)` if `(a < b)` then we store it as `(b, a)`.
- This is because it stores all the identical pairs at one place, which means all pairs containing `(a, b)` or `(b, a)` will be counted together.
- **🕒 Time Complexity (C++) →** $$O(n \ log \ n)$$, as insertion takes $$log \ n$$ time in a map
- **🕒 Time Complexity (Python & Java) →** $$O(n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**🔧 Pair Map Implementation**

---
**🚀 Approach 3 → Using Pair Hashmap [C++]**

- We define a **custom structure of hashmap** here and then use it for storing the numbers in the form of pairs, similar to how we did above.
- **🕒 Time Complexity →** $$O(n)$$, insertions are $$O(1)$$ in umap
- **💾 Space Complexity →** $$O(n)$$
---
**💻 Pair Hashmap Implementation**

_Explanation source: [original post](https://leetcode.com/problems/number-of-equivalent-domino-pairs/solutions/6712147/)_

```java
import java.util.*;

public class Solution1128_NumberOfEquivalentDominoPairs_Approach2 {
    public int numEquivDominoPairs(int[][] dominoes) {
        int count = 0;
        for (int i = 0; i < dominoes.length(); i++) {
            for (int j = i + 1; j < n; j++) {
                int a = dominoes[i][0], b = dominoes[i][1];
                int c = dominoes[j][0], d = dominoes[j][1];
                if ((a == c && b == d) || (a == d && b == c)) {
                    count++;
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: [Java/Python 3] O(n) code with brief explanation and analysis. — [`Solution1128_NumberOfEquivalentDominoPairs_Approach3.java`](./Solution1128_NumberOfEquivalentDominoPairs_Approach3.java)

#### 📝 Explanation

**Explanation of `cnt += pairs`** credit to **@wunanpty**
I want to explain why here we accumulate count like: cnt += pairs;
for example our map is

map: <23, 1> <24, 1>
current key = 23, so pair = 1, count += 1 -> count = 1 (which means we have 2 dominoes has same key, 2 dominoes is 1 pair)
map become: <23, 2><24, 1>

current key = 23, so pair = 2, count += 2 -> count = 3 (which means we have 3 dominoes has same key, 3 dominoes is 3 pair -> (a, b)(a,c)(b,c))
map become :<23, 3><24, 1>

current key = 23, so pair = 3, count += 3 -> count = 6 (4 dominoes has same key, 4 dominoes is 6 pair ->(a,b)(a,c)(a,d)(b,c)(b,d)(c,d))
map become :<23, 4><24, 1>

**End**

**Q & A:**
**Q:**
1. Why do we use this for min * 10 + max, encoding?  how to decide on encoding?
2. what if the maximum is infinite?

**A:**
1. We do NOT have to use `10`, as long as the number `m` > `max(dominoes)`, there will be no collision; In addition, the corresponding decoding is `encoded / m`, `encoded % m`;
2. .If the size of the number is limited, we can convert it to a String.

**End of Q & A**

----
1. Encode each domino as min * 10 + max, where min and max are the smaller and bigger values of each domino, respectively;
2. Use a HashMap to store the number of dominoes with same encoding, and for each encoding (key), count the newly found pairs;

**Java:**

**Analysis:**

Since `1 <= dominoes[i][j] <= 9`, there are at most `9 * (9 + 1) / 2 = 45` encodings.
Time: `O(n)`, space: `O(45)`, where `n = dominoes.length`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-equivalent-domino-pairs/solutions/339969/)_

```java
import java.util.*;

public class Solution1128_NumberOfEquivalentDominoPairs_Approach3 {
    public int numEquivDominoPairs(int[][] dominoes) {
            int cnt = 0;
            Map<Integer, Integer> map = new HashMap<>();
            for (int[] a : dominoes) {
                int max = Math.max(a[0], a[1]), min = Math.min(a[0], a[1]);
                int key = min * 10 + max;
                int pairs = map.getOrDefault(key, 0); // the number of dominoes already in the map is the number of the newly found pairs.
                cnt += pairs;
                map.put(key, 1 + pairs);                     
            }
            return cnt;
        }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1128_NumberOfEquivalentDominoPairs_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1128_number_of_equivalent_domino_pairs/java/Solution1128_NumberOfEquivalentDominoPairs_Approach1Test.java)
- [`Solution1128_NumberOfEquivalentDominoPairs_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1128_number_of_equivalent_domino_pairs/java/Solution1128_NumberOfEquivalentDominoPairs_Approach2Test.java)
- [`Solution1128_NumberOfEquivalentDominoPairs_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1128_number_of_equivalent_domino_pairs/java/Solution1128_NumberOfEquivalentDominoPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
