[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #904 — Fruit Into Baskets (Python)

## 📖 Problem Statement

You are visiting a farm that has a single row of fruit trees arranged from left to right. The trees are represented by an integer array `fruits` where `fruits[i]` is the **type** of fruit the `i^th` tree produces.

You want to collect as much fruit as possible. However, the owner has some strict rules that you must follow:

  * You only have **two** baskets, and each basket can only hold a **single type** of fruit. There is no limit on the amount of fruit each basket can hold.
  * Starting from any tree of your choice, you must pick **exactly one fruit** from **every** tree (including the start tree) while moving to the right. The picked fruits must fit in one of your baskets.
  * Once you reach a tree with fruit that cannot fit in your baskets, you must stop.



Given the integer array `fruits`, return _the**maximum** number of fruits you can pick_.

**Example 1:**
    
    
    **Input:** fruits = [_1,2,1_]
    **Output:** 3
    **Explanation:** We can pick from all 3 trees.
    

**Example 2:**
    
    
    **Input:** fruits = [0,_1,2,2_]
    **Output:** 3
    **Explanation:** We can pick from trees [1,2,2].
    If we had started at the first tree, we would only pick from trees [0,1].
    

**Example 3:**
    
    
    **Input:** fruits = [1,_2,3,2,2_]
    **Output:** 4
    **Explanation:** We can pick from trees [2,3,2,2].
    If we had started at the first tree, we would only pick from trees [1,2].
    

**Constraints:**

  * `1 <= fruits.length <= 10^5`
  * `0 <= fruits[i] < fruits.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0904_FruitIntoBaskets_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0904_fruit_into_baskets/Solution0904_FruitIntoBaskets_Approach1_test.py) · [`Solution0904_FruitIntoBaskets_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0904_fruit_into_baskets/Solution0904_FruitIntoBaskets_Approach2_test.py) · [`Solution0904_FruitIntoBaskets_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0904_fruit_into_baskets/Solution0904_FruitIntoBaskets_Approach3_test.py)

### 🐍 Python 1: ✅Two Pointer + Sliding Window || Detailed Explanation ||100% Beats || Java || C++ || Python✨ — [`Solution0904_FruitIntoBaskets_Approach1.py`](./Solution0904_FruitIntoBaskets_Approach1.py)

#### 📝 Explanation

**🍇 Problem Description**

- You're walking along a row of fruit trees 🍎🍌🍐... and can pick fruits with only two baskets 🧺🧺.
- Each basket can only carry one type of fruit, but unlimited quantity of that type.

- Starting from any tree, you must pick exactly one fruit per tree, moving only to the right 👉.
- You stop picking when a tree has a fruit type that doesn't fit in your two baskets.

**Your task?**
Return the maximum number of fruits you can collect under these rules.
**💡Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This problem is a variation of the Longest Subarray with at most Two Distinct Elements problem.
We can use the sliding window technique to keep track of the current window of fruit types we can collect, and update the answer accordingly.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. We initialize two pointers: start and end to define our sliding window.

2. A HashMap stores the count of each fruit type in the current window.

3. Expand the window by moving end ➡️ and adding fruits to the map.

4. If the map has more than 2 fruit types, shrink the window from start until we're back to only two types 🍎🍌.

5. Keep updating the maximum length (maxLen) at each valid window.

**🧮 Complexity**

Time complexity: O(n)
👉 Each fruit is added and removed from the map at most once.

Space complexity: O(1)
👉 The map stores at most 3 keys at any point (though 2 is the limit, temporarily it might hold 3 during adjustment).

**🎉 Example**

👉 Input:

_Explanation source: [original post](https://leetcode.com/problems/fruit-into-baskets/solutions/7041237/)_

```python
from collections import defaultdict

class Solution0904_FruitIntoBaskets_Approach1:
    def totalFruit(self, fruits: list[int]) -> int:
        start = 0
        max_len = 0
        fruit_count = defaultdict(int)

        for end in range(len(fruits)):
            fruit_count[fruits[end]] += 1

            while len(fruit_count) > 2:
                fruit_count[fruits[start]] -= 1
                if fruit_count[fruits[start]] == 0:
                    del fruit_count[fruits[start]]
                start += 1

            max_len = max(max_len, end - start + 1)

        return max_len
```

### 🐍 Python 2: Single loop vs Sliding window||C++ beats 100% Py3 — [`Solution0904_FruitIntoBaskets_Approach2.py`](./Solution0904_FruitIntoBaskets_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
2 baskets holds just 2 kinds of fruits.
A single loop with if-if else-else can do the job.

Add a standard sliding window solution which is easily to implement & fast. C++ & Python codes are made.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|fruits|`
2. initialize `ans=0`
3. let `basket[2]={-1, -1}, cnt[2]={0, 0}` denote the types & numbers for fruits for these 2 baskets.
4. let `lastRun=0` denote the consecutive count of the fruits of the current type; the used basket is suppesed to be basket[1].
5. Proceed the single loop

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
sliding window: $O(100000)$
**Code||C++ 0ms**

-----------------
**Standard Sliding Window can also solve many LC questions such as [2106. Maximum Fruits Harvested After at Most K Steps](https://leetcode.com/problems/maximum-fruits-harvested-after-at-most-k-steps/solutions/7037701/binary-search-then-sliding-windowc-beats-vgrg/)**

[LC 2106. Please turn on the English subtitles]
Provide a standard sliding window solution which is really very standard.
1. Due to constraints `1 <= fruits.length <= 10^5`, a C-array can replace the role of hash table played; declare `freq[100001]={0}`
2. declare `ans=0, cnt=0, baskets=0`
3. Proceed the standard sliding window like

4. The C++ code with comments

5.  return `ans`
6. Python code is made in the similar way.
**Sliding window code|C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/fruit-into-baskets/solutions/7041238/)_

```python
class Solution0904_FruitIntoBaskets_Approach2:
    def totalFruit(self, fruits: List[int]) -> int:
        n=len(fruits)
        freq=[0]*(max(fruits)+1)
        ans, cnt, baskets, l=0, 0, 0, 0
        for r, x in enumerate(fruits):
            freq[x]+=1
            if freq[x]==1: baskets+=1
            cnt+=1
            while baskets>2:
                y=fruits[l]
                freq[y]-=1
                if freq[y]==0: baskets-=1
                l+=1
                cnt-=1
            ans=max(ans, cnt)
        return ans
```

### 🐍 Python 3: NeetCode Python — [`Solution0904_FruitIntoBaskets_Approach3.py`](./Solution0904_FruitIntoBaskets_Approach3.py)

```python
import collections

class Solution0904_FruitIntoBaskets_Approach3:
    def totalFruit(self, fruits: List[int]) -> int:
        count = collections.defaultdict(int)
        l, total, res = 0, 0, 0

        for r in range(len(fruits)):
            count[fruits[r]] += 1
            total += 1

            while len(count) > 2:
                f = fruits[l]
                count[f] -= 1
                total -= 1
                l += 1
                if not count[f]:
                    count.pop(f)

            res = max(res, total)

        return res
```
