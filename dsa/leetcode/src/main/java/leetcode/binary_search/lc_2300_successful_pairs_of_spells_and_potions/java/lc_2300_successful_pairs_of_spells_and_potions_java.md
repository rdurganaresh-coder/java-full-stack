<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2300 — Successful Pairs of Spells and Potions

### *Binary Search · Array, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2300** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting | [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1.java`](./Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1.java) · [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2.java`](./Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2.java) | [Open Problem](https://leetcode.com/problems/successful-pairs-of-spells-and-potions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integer arrays `spells` and `potions`, of length `n` and `m` respectively, where `spells[i]` represents the strength of the `i^th` spell and `potions[j]` represents the strength of the `j^th` potion.

You are also given an integer `success`. A spell and potion pair is considered **successful** if the **product** of their strengths is **at least** `success`.

Return _an integer array_`pairs` _of length_`n` _where_`pairs[i]`_is the number of**potions** that will form a successful pair with the _`i^th` _spell._

**Example 1:**
    
    
    **Input:** spells = [5,1,3], potions = [1,2,3,4,5], success = 7
    **Output:** [4,0,3]
    **Explanation:**
    - 0^th spell: 5 * [1,2,3,4,5] = [5,_**10**_ ,_**15**_ ,_**20**_ ,_**25**_]. 4 pairs are successful.
    - 1^st spell: 1 * [1,2,3,4,5] = [1,2,3,4,5]. 0 pairs are successful.
    - 2^nd spell: 3 * [1,2,3,4,5] = [3,6,_**9**_ ,_**12**_ ,_**15**_]. 3 pairs are successful.
    Thus, [4,0,3] is returned.
    

**Example 2:**
    
    
    **Input:** spells = [3,1,2], potions = [8,5,8], success = 16
    **Output:** [2,0,2]
    **Explanation:**
    - 0^th spell: 3 * [8,5,8] = [_**24**_ ,15,_**24**_]. 2 pairs are successful.
    - 1^st spell: 1 * [8,5,8] = [8,5,8]. 0 pairs are successful. 
    - 2^nd spell: 2 * [8,5,8] = [**_16_** ,10,_**16**_]. 2 pairs are successful. 
    Thus, [2,0,2] is returned.
    

**Constraints:**

  * `n == spells.length`
  * `m == potions.length`
  * `1 <= n, m <= 10^5`
  * `1 <= spells[i], potions[i] <= 10^5`
  * `1 <= success <= 10^10`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Explanation || Binary Search+Sorting || JAVA,C++,PYTHON — [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1.java`](./Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1.java)

#### 📝 Explanation

**Intuition**

We are given two arrays — `spells` and `potions` — and we must find for each spell how many potions can form a *successful pair* such that:
\[
spell \times potion \geq success
\]
A brute-force approach would take \(O(n \times m)\) time since it compares each spell with every potion.
To optimize, we can **sort the potions** and use **binary search** for each spell to find the first potion that forms a successful pair.

---

**Approach**

1. Sort the `potions` array.
2. For each spell:
   - Use **binary search** to find the smallest index `i` where
     \[
     spells[k] \times potions[i] \geq success
     \]
   - The number of successful pairs is `potions.length - i`.
3. If no potion satisfies the condition, return `0` for that spell.
4. Return the final result array.

---

**Complexity**

- **Time Complexity:** \(O((n + m) \log m)\)
  - Sorting potions: \(O(m \log m)\)
  - Binary search for each spell: \(O(n \log m)\)
- **Space Complexity:** \(O(1)\)

---

_Explanation source: [original post](https://leetcode.com/problems/successful-pairs-of-spells-and-potions/solutions/7257716/)_

```java
import java.util.*;

public class Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1 {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int n = spells.length;
        int ans[] = new int[n];

        for (int i = 0; i < n; i++) {
            int idx = bs(potions, spells[i], success);
            if (idx != -1) ans[i] = potions.length - idx;
        }

        return ans;
    }

    int bs(int potions[], long strength, long success) {
        int low = 0, high = potions.length - 1, idx = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if ((long) potions[mid] * strength >= success) {
                idx = mid;
                high = mid - 1; // find smaller index
            } else {
                low = mid + 1;
            }
        }
        return idx;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2.java`](./Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2.java)

```java
import java.util.*;

public class Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2 {
    public int[] successfulPairs(
        int[] spells, int[] potions, long success) {
        int [] res = new int[spells.length];
        Arrays.sort(potions);
        for(int i=0;i<spells.length;i++){
            int spell = spells[i];
            int l = 0, r = potions.length-1;
            while(l<=r){
                int m = l+(r-l)/2;
                if((long)spell*potions[m]>=success) r=m-1;
                else l=m+1;
            }
            res[i] = (l<potions.length)?potions.length-l:0;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2300_successful_pairs_of_spells_and_potions/java/Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1Test.java)
- [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2300_successful_pairs_of_spells_and_potions/java/Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
