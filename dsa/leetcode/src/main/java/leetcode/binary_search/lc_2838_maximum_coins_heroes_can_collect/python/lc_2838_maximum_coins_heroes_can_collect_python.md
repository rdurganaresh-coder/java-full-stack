[← Back to Binary Search](../../README.md)

# 🧩 #2838 — Maximum Coins Heroes Can Collect (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/maximum-coins-heroes-can-collect/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2838_MaximumCoinsHeroesCanCollect_test.py`](../../../../../../test/python/binary_search/lc_2838_maximum_coins_heroes_can_collect/Solution2838_MaximumCoinsHeroesCanCollect_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2838_MaximumCoinsHeroesCanCollect.py`](./Solution2838_MaximumCoinsHeroesCanCollect.py)

```python
class Solution2838_MaximumCoinsHeroesCanCollect:
    def maximumCoins(self, heroes, monsters, coins):
        ans = [0] * len(heroes)
        monster_and_coin = sorted(zip(monsters, coins), key=lambda x: x[0])
        coins_sum = [0] * len(coins)
        prefix_sum = 0
        for i, (_, coin) in enumerate(monster_and_coin):
            prefix_sum += coin
            coins_sum[i] = prefix_sum

        for i, hero in enumerate(heroes):
            ans[i] = self.findTotalCoins(monster_and_coin, hero, coins_sum)
        return ans

    def findTotalCoins(self, monster_and_coin, hero_power, coins_sum):
        l, r = 0, len(monster_and_coin) - 1
        while l <= r:
            mid = l + (r - l) // 2
            if monster_and_coin[mid][0] > hero_power:
                r = mid - 1
            else:
                l = mid + 1

        if l == 0 and monster_and_coin[l][0] > hero_power:
            return 0
        return coins_sum[r]
```
