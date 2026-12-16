[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1833 — Maximum Ice Cream Bars (Python)

## 📖 Problem Statement

It is a sweltering summer day, and a boy wants to buy some ice cream bars.

At the store, there are `n` ice cream bars. You are given an array `costs` of length `n`, where `costs[i]` is the price of the `i^th` ice cream bar in coins. The boy initially has `coins` coins to spend, and he wants to buy as many ice cream bars as possible. 

**Note:** The boy can buy the ice cream bars in any order.

Return _the**maximum** number of ice cream bars the boy can buy with _`coins` _coins._

You must solve the problem by counting sort.

**Example 1:**
    
    
    **Input:** costs = [1,3,2,4,1], coins = 7
    **Output:** 4
    **Explanation:** The boy can buy ice cream bars at indices 0,1,2,4 for a total price of 1 + 3 + 2 + 1 = 7.
    

**Example 2:**
    
    
    **Input:** costs = [10,6,8,7,7,8], coins = 5
    **Output:** 0
    **Explanation:** The boy cannot afford any of the ice cream bars.
    

**Example 3:**
    
    
    **Input:** costs = [1,6,3,1,2,5], coins = 20
    **Output:** 6
    **Explanation:** The boy can buy all the ice cream bars for a total price of 1 + 6 + 3 + 1 + 2 + 5 = 18.
    

**Constraints:**

  * `costs.length == n`
  * `1 <= n <= 10^5`
  * `1 <= costs[i] <= 10^5`
  * `1 <= coins <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1833_MaximumIceCreamBars_Approach1_test.py`](../../../../../../test/python/arrays/lc_1833_maximum_ice_cream_bars/Solution1833_MaximumIceCreamBars_Approach1_test.py) · [`Solution1833_MaximumIceCreamBars_Approach2_test.py`](../../../../../../test/python/arrays/lc_1833_maximum_ice_cream_bars/Solution1833_MaximumIceCreamBars_Approach2_test.py) · [`Solution1833_MaximumIceCreamBars_Approach3_test.py`](../../../../../../test/python/arrays/lc_1833_maximum_ice_cream_bars/Solution1833_MaximumIceCreamBars_Approach3_test.py)

### 🐍 Python 1: Greedy counting sort|beats 100% — [`Solution1833_MaximumIceCreamBars_Approach1.py`](./Solution1833_MaximumIceCreamBars_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
[This video explains how to implement C++ & Python codes in details. Please turn on the English subtitles or English sound track if necessary]
**📺 Full Video Explanation**

The LC requests:
> You must solve the problem by counting sort.

Just implement it in C++; later in other languagues: C, Py3
**Approach**

<!-- Describe your approach to solving the problem. -->
1. declare the global static array for all testcases: `constexpr int M=1e5+1;
int freq[M];`
2. Let `xMax=0` be given initially
3. Proceed: `freq[x]++;
            xMax=max(xMax, x);` for x in costs
4. Set `cnt=0`
5. Proceed the 2nd loop for counting sort as follows:

6. Since `freq` is global, don't forget to clear `freq` for the next testcases
7. return `cnt`
8. C code is implemented in the similar way
9. Python is also made.
10. Let's format the submit codes for the better viewing
**Counting sort can be applied for many LC questions**

Look at the constraints, when `max(A)<=1e5` & `|A|<=1e5` it's the perfect situation to use it. the variant of counting sort is used in [2294. Partition Array Such That Maximum Difference Is K](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6859518/greedy-counting-sort-vs-sort-binary-search-c-beats-100-py3/)
[Please turn on the English subtitles if necessary]
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+M)$ where $M=\max(costs)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(M)$
**Code C++|0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-ice-cream-bars/solutions/8348036/)_

```python
class Solution1833_MaximumIceCreamBars_Approach1:
    def maxIceCream(self, costs: List[int], coins: int) -> int:
        xMin = xMax = max(costs)
        freq = [0] * (xMax + 1)
        for x in costs:
            freq[x] += 1
            xMin = min(xMin, x)
        cnt = 0
        for x, f in enumerate(freq[xMin:], start=xMin):
            if f == 0:
                continue
            buy = min(coins // x, f)
            if buy == 0:
                break
            cnt += buy
            coins -= buy * x
        return cnt
```

### 🐍 Python 2: Counting Sort Greedy Approach | Explained — [`Solution1833_MaximumIceCreamBars_Approach2.py`](./Solution1833_MaximumIceCreamBars_Approach2.py)

#### 📝 Explanation

**Intuition**

The goal is to buy the maximum number of ice cream bars without exceeding the available coins.

Since cheaper ice creams should always be bought first, we count how many ice creams exist at each cost and process costs in increasing order.

For every cost c:

* We know exactly how many bars cost c.
* We buy as many of them as possible.
* Then move to the next larger cost.

This simulates buying ice creams in sorted order without actually sorting the array.

___

**Approach**

* Count the frequency of each cost using Counter.
* Iterate through all possible costs from smallest to largest.
* For each cost, buy as many bars as possible: min(freq[c], coins // c)
* Update the answer and remaining coins.
* Return the total number of ice creams purchased.

___

**Explanation**

    cnt = Counter(costs)

Stores how many ice creams exist for each cost.

Example:

costs = [1,3,2,1,2]
becomes {1:2, 2:2, 3:1}

    for c in range(1, max(cnt) + 1):

Process costs from cheapest to most expensive.

    buy = min(cnt[c], coins // c)

Determines how many ice creams with cost c can be purchased.

* cnt[c] = available ice creams of cost c
* coins // c = maximum affordable quantity

We take the minimum of the two.

    ans += buy

Adds the purchased ice creams to the answer.

    coins -= buy * c

Removes the spent coins from the remaining budget.

___

**Complexity**

* Time complexity: O(n + M) where M = max(costs). Building the frequency table takes O(n) and iterating through all possible costs takes O(M)

* Space complexity: O(M) for storing the frequency table.

___

_Explanation source: [original post](https://leetcode.com/problems/maximum-ice-cream-bars/solutions/8348031/)_

```python
class Solution1833_MaximumIceCreamBars_Approach2:
    def maxIceCream(self, costs: List[int], coins: int) -> int:
        cnt = Counter(costs); ans = 0
        for c in range(1, max(cnt) + 1):
            buy = min(cnt[c], coins // c)
            ans += buy
            coins -= buy * c
        return ans
```

### 🐍 Python 3: 19ms | Beats 75.68% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1833_MaximumIceCreamBars_Approach3.py`](./Solution1833_MaximumIceCreamBars_Approach3.py)

#### 📝 Explanation

---

**Approach**

1. Create a frequency array where `freq[x]` stores how many ice cream bars cost `x`.
2. Traverse the `costs` array and fill this frequency array.
3. Start checking prices from `1` to `100000`.
4. For every price:

   * If no ice cream bar has that price, skip it.
   * Calculate how many bars of that price I can afford.
   * Buy as many as possible.
   * Update the remaining coins.
5. Keep counting purchased bars.
6. Return the total number of bars bought.

This works because buying cheaper bars first always maximizes the number of bars purchased.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-ice-cream-bars/solutions/8348565/)_

```python
class Solution1833_MaximumIceCreamBars_Approach3:
    def maxIceCream(self, costs: List[int], coins: int) -> int:

        MAX_COST = 100000

        freq = [0] * (MAX_COST + 1)

        for cost in costs:
            freq[cost] += 1

        answer = 0

        for cost in range(1, MAX_COST + 1):

            if freq[cost] == 0:
                continue

            can_buy = min(freq[cost], coins // cost)

            answer += can_buy

            coins -= can_buy * cost

        return answer
```
