[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3075 — Maximize Happiness of Selected Children (Python)

## 📖 Problem Statement

You are given an array `happiness` of length `n`, and a **positive** integer `k`.

There are `n` children standing in a queue, where the `i^th` child has **happiness value** `happiness[i]`. You want to select `k` children from these `n` children in `k` turns.

In each turn, when you select a child, the **happiness value** of all the children that have **not** been selected till now decreases by `1`. Note that the happiness value **cannot** become negative and gets decremented **only** if it is positive.

Return _the**maximum** sum of the happiness values of the selected children you can achieve by selecting _`k` _children_.

**Example 1:**
    
    
    **Input:** happiness = [1,2,3], k = 2
    **Output:** 4
    **Explanation:** We can pick 2 children in the following way:
    - Pick the child with the happiness value == 3. The happiness value of the remaining children becomes [0,1].
    - Pick the child with the happiness value == 1. The happiness value of the remaining child becomes [0]. Note that the happiness value cannot become less than 0.
    The sum of the happiness values of the selected children is 3 + 1 = 4.
    

**Example 2:**
    
    
    **Input:** happiness = [1,1,1,1], k = 2
    **Output:** 1
    **Explanation:** We can pick 2 children in the following way:
    - Pick any child with the happiness value == 1. The happiness value of the remaining children becomes [0,0,0].
    - Pick the child with the happiness value == 0. The happiness value of the remaining child becomes [0,0].
    The sum of the happiness values of the selected children is 1 + 0 = 1.
    

**Example 3:**
    
    
    **Input:** happiness = [2,3,4,5], k = 1
    **Output:** 5
    **Explanation:** We can pick 1 child in the following way:
    - Pick the child with the happiness value == 5. The happiness value of the remaining children becomes [1,2,3].
    The sum of the happiness values of the selected children is 5.
    

**Constraints:**

  * `1 <= n == happiness.length <= 2 * 10^5`
  * `1 <= happiness[i] <= 10^8`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach1_test.py`](../../../../../../test/python/arrays/lc_3075_maximize_happiness_of_selected_children/Solution3075_MaximizeHappinessOfSelectedChildren_Approach1_test.py) · [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach2_test.py`](../../../../../../test/python/arrays/lc_3075_maximize_happiness_of_selected_children/Solution3075_MaximizeHappinessOfSelectedChildren_Approach2_test.py) · [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach3_test.py`](../../../../../../test/python/arrays/lc_3075_maximize_happiness_of_selected_children/Solution3075_MaximizeHappinessOfSelectedChildren_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach1.py`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach1.py)

```python
class Solution3075_MaximizeHappinessOfSelectedChildren_Approach1:
    def maximumHappinessSum(self, happiness: List[int], k: int) -> int:
        # Sort in descending order
        happiness.sort(reverse=True)

        total_happiness_sum = 0
        turns = 0

        # Calculate the maximum happiness sum
        for i in range(k):
            # Adjust happiness and ensure it's not negative
            total_happiness_sum += max(happiness[i] - turns, 0)

            # Increment turns for the next iteration
            turns += 1

        return total_happiness_sum
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach2.py`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach2.py)

```python
class Solution3075_MaximizeHappinessOfSelectedChildren_Approach2:
    def maximumHappinessSum(self, happiness: List[int], k: int) -> int:
        # Convert the list into a max heap by inverting the happiness values 
        # Python's default heap data structure is a min heap
        max_heap = [-h for h in happiness]
        heapq.heapify(max_heap)

        total_happiness_sum = 0
        turns = 0

        for i in range(k):
            # Invert again to get the original value
            total_happiness_sum += max(-heapq.heappop(max_heap) - turns, 0)

            # Increment turns for the next iteration
            turns += 1

        return total_happiness_sum
```

### 🐍 Python 3: Sorting + Greedy [ Python / C++ ] | Christmas Queue of Joy 🎅🏻  — [`Solution3075_MaximizeHappinessOfSelectedChildren_Approach3.py`](./Solution3075_MaximizeHappinessOfSelectedChildren_Approach3.py)

#### 📝 Explanation

> ### Christmas Queue of Joy (Intuition)  <a href="https://www.animatedimages.org/cat-santa-claus-359.htm"></a>

It’s Christmas morning.

There are `n` children standing in a long queue, each holding a certain amount of **Christmas joy** (their happiness value).
You are Santa 🎅🏻 and you can give gifts to **only `k` children**, one child per turn.

But there’s a twist:

> Every time Santa gives a gift to one child,
> all the **other waiting children lose a little joy**  exactly **1 point**.

Joy can never go below zero.

So time matters.

**What really happens each turn?**

* **First gift** → no one has waited yet → no joy is lost
* **Second gift** → remaining children lose 1 joy
* **Third gift** → remaining children lose 2 joy
* … and so on

If a child originally has joy `h` and receives a gift at turn `i`,
the joy Santa actually collects is:

Santa’s goal is simple:

> **Collect as much total joy as possible from `k` children.**

**Key Christmas Insight**

Children with **more joy** can handle waiting better.

So Santa should:

* Give gifts **first** to the happiest children
* Let smaller joy values wait less (or not at all)

In short:

> **Give gifts to the happiest kids first** 🎄

That’s the greedy magic.

**🎅🏻 Santa’s Plan (step by step) <a href="https://www.animatedimages.org/cat-santa-claus-359.htm"></a>**

1. Sort the joy (happiness) values in **descending order**
2. For each gift turn `i` from `0` to `k − 1`:

   * Add `max(happiness[i] − i, 0)` to the total joy
3. Stop early if joy reaches zero, Christmas cheer is exhausted...

**Example**

After sorting:

`
[3, 2, 1]
`

* 🎁 **Turn 0** → Santa gives a gift to the child with **3 joy**
  → gain = `3 − 0 = 3`

* 🎁 **Turn 1** → Santa gives the next gift to the child with **2 joy**
  → gain = `2 − 1 = 1`

**Total Christmas joy = 3 + 1 = 4**
![New Project 104 \[F256E9B\].png](https://assets.leetcode.com/users/images/9989dbfa-f699-43eb-9334-01ee849e54f3_1766624244.695528.png)

If Santa delayed the happiest child, joy would melt away like snow in sunlight.

**Santa's Code**

**Santa's 1-liner Magic🪄**

**Christmas Logistics**

* **Time Complexity**: `O(n log n)`
* **Extra Space**: `O(1)`

**Closing Note**

This problem teaches something quietly beautiful:

> **Joy fades while waiting  so share it with those who can carry it longest.**

---
<a href="https://www.animatedimages.org/cat-santa-claus-359.htm"></a>

> *May we always choose joy early, protect what matters most and
remember that even when happiness fades with time, thoughtful choices can still make the moment warm.* *Wishing you all a very Merry Christmas 🎄✨*

_Explanation source: [original post](https://leetcode.com/problems/maximize-happiness-of-selected-children/solutions/7436813/)_

```python
class Solution3075_MaximizeHappinessOfSelectedChildren_Approach3:
    def maximumHappinessSum(self, christmasJoy: List[int], gifts: int) -> int:
        # Santa gives gifts to the happiest children first
        christmasJoy.sort(reverse=True)

        totalJoy = 0
        for turn in range(gifts):
            currentJoy = christmasJoy[turn] - turn
            if currentJoy <= 0:
                break
            totalJoy += currentJoy

        return totalJoy
```
