<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2838 — Maximum Coins Heroes Can Collect

### *Binary Search · Array, Two Pointers, Binary Search, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2838** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting, Prefix Sum | [`Solution2838_MaximumCoinsHeroesCanCollect.java`](./Solution2838_MaximumCoinsHeroesCanCollect.java) | [Open Problem](https://leetcode.com/problems/maximum-coins-heroes-can-collect/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/maximum-coins-heroes-can-collect/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2838_MaximumCoinsHeroesCanCollect.java`](./Solution2838_MaximumCoinsHeroesCanCollect.java)

```java
import java.util.*;

public class Solution2838_MaximumCoinsHeroesCanCollect {

    public long[] maximumCoins(int[] heroes, int[] monsters, int[] coins) {
        long[] ans = new long[heroes.length];
        int[][] monsterAndCoin = new int[monsters.length][2];
        for (int i = 0; i < monsters.length; i++) {
            monsterAndCoin[i][0] = monsters[i];
            monsterAndCoin[i][1] = coins[i];
        }

        // sort by ascending value of monster power
        Arrays.sort(monsterAndCoin, (a, b) -> a[0] - b[0]);

        long[] coinsSum = new long[coins.length];
        long prefixSum = 0;
        for (int i = 0; i < monsterAndCoin.length; i++) {
            prefixSum += monsterAndCoin[i][1];
            coinsSum[i] = prefixSum;
        }

        for (int i = 0; i < heroes.length; i++) {
            int heroPower = heroes[i];
            ans[i] = findTotalCoins(monsterAndCoin, heroes[i], coinsSum);
        }

        return ans;
    }

    private long findTotalCoins(
        int[][] monsterAndCoin,
        int heroPower,
        long[] coinsSum
    ) {
        int l = 0;
        int r = monsterAndCoin.length - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (monsterAndCoin[mid][0] > heroPower) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        if (l == 0 && monsterAndCoin[l][0] > heroPower) {
            // hero can't defeat any monsters
            return 0;
        }

        return coinsSum[r];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2838_MaximumCoinsHeroesCanCollectTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2838_maximum_coins_heroes_can_collect/java/Solution2838_MaximumCoinsHeroesCanCollectTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
