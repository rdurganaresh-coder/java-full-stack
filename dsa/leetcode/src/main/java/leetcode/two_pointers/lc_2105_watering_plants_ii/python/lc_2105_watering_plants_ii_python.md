[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2105 — Watering Plants II (Python)

## 📖 Problem Statement

Alice and Bob want to water `n` plants in their garden. The plants are arranged in a row and are labeled from `0` to `n - 1` from left to right where the `i^th` plant is located at `x = i`.

Each plant needs a specific amount of water. Alice and Bob have a watering can each, **initially full**. They water the plants in the following way:

  * Alice waters the plants in order from **left to right** , starting from the `0^th` plant. Bob waters the plants in order from **right to left** , starting from the `(n - 1)^th` plant. They begin watering the plants **simultaneously**.
  * It takes the same amount of time to water each plant regardless of how much water it needs.
  * Alice/Bob **must** water the plant if they have enough in their can to **fully** water it. Otherwise, they **first** refill their can (instantaneously) then water the plant.
  * In case both Alice and Bob reach the same plant, the one with **more** water currently in his/her watering can should water this plant. If they have the same amount of water, then Alice should water this plant.



Given a **0-indexed** integer array `plants` of `n` integers, where `plants[i]` is the amount of water the `i^th` plant needs, and two integers `capacityA` and `capacityB` representing the capacities of Alice's and Bob's watering cans respectively, return _the**number of times** they have to refill to water all the plants_.

**Example 1:**
    
    
    **Input:** plants = [2,2,3,3], capacityA = 5, capacityB = 5
    **Output:** 1
    **Explanation:**
    - Initially, Alice and Bob have 5 units of water each in their watering cans.
    - Alice waters plant 0, Bob waters plant 3.
    - Alice and Bob now have 3 units and 2 units of water respectively.
    - Alice has enough water for plant 1, so she waters it. Bob does not have enough water for plant 2, so he refills his can then waters it.
    So, the total number of times they have to refill to water all the plants is 0 + 0 + 1 + 0 = 1.
    

**Example 2:**
    
    
    **Input:** plants = [2,2,3,3], capacityA = 3, capacityB = 4
    **Output:** 2
    **Explanation:**
    - Initially, Alice and Bob have 3 units and 4 units of water in their watering cans respectively.
    - Alice waters plant 0, Bob waters plant 3.
    - Alice and Bob now have 1 unit of water each, and need to water plants 1 and 2 respectively.
    - Since neither of them have enough water for their current plants, they refill their cans and then water the plants.
    So, the total number of times they have to refill to water all the plants is 0 + 1 + 1 + 0 = 2.
    

**Example 3:**
    
    
    **Input:** plants = [5], capacityA = 10, capacityB = 8
    **Output:** 0
    **Explanation:**
    - There is only one plant.
    - Alice's watering can has 10 units of water, whereas Bob's can has 8 units. Since Alice has more water in her can, she waters this plant.
    So, the total number of times they have to refill is 0.
    

**Constraints:**

  * `n == plants.length`
  * `1 <= n <= 10^5`
  * `1 <= plants[i] <= 10^6`
  * `max(plants[i]) <= capacityA, capacityB <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2105_WateringPlantsIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2105_watering_plants_ii/Solution2105_WateringPlantsIi_Approach1_test.py) · [`Solution2105_WateringPlantsIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2105_watering_plants_ii/Solution2105_WateringPlantsIi_Approach2_test.py) · [`Solution2105_WateringPlantsIi_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2105_watering_plants_ii/Solution2105_WateringPlantsIi_Approach3_test.py)

### 🐍 Python 1: Watering plants using two pointers — [`Solution2105_WateringPlantsIi_Approach1.py`](./Solution2105_WateringPlantsIi_Approach1.py)

#### 📝 Explanation

**Intuition**

Use two pointers, $$a$$ for `Alice` and $$b$$ for `Bob`. Increment $$a$$ and decrement $$b$$ at each iteration and update capacities and refill counts.

**Approach**

At each iteration, check if current capacity of $$a$$ is greater than or equal to $$plants[a]$$, similarly for $$b$$. If current capacity is not sufficient, increment the refill counter and set current capacity to $$capacityA - plants[a]$$ (similarly for $$b$$). Increment $$a$$ by $$1$$ and decrement $$b$$ by $$1$$. If $$a == b$$, then check whether both capacities are less than $$plants[a]$$. If yes, then increase refill by $$1$$ and return refill count.

**Complexity**

- Time complexity: $$O(n)$$ where $n$ is the number of plants.

- Space complexity: $$O(1)$$: constant space required to maintain maximum capacity count and refill counts.

_Explanation source: [original post](https://leetcode.com/problems/watering-plants-ii/solutions/8284382/)_

```python
class Solution2105_WateringPlantsIi_Approach1:
    def minimumRefill(self, plants: List[int], capacityA: int, capacityB: int) -> int:
        n = len(plants)
        a = 0
        b = n-1
        if n==1:
            return 0

        refillcnt = 0
        cA = capacityA
        cB = capacityB
        while a<b:
            if capacityA>=plants[a]:
                capacityA -= plants[a]
            else:
                refillcnt += 1
                capacityA = cA - plants[a]
            a += 1
            if capacityB>=plants[b]:
                capacityB -= plants[b]
            else:
                refillcnt += 1
                capacityB = cB - plants[b]
            b -= 1
        if a==b:
            if capacityA<plants[a] and capacityB<plants[b]:
                refillcnt +=1
        return refillcnt
```

### 🐍 Python 2: Water the plants bud — [`Solution2105_WateringPlantsIi_Approach2.py`](./Solution2105_WateringPlantsIi_Approach2.py)

#### 📝 Explanation

**Intuition**

Two pointer approach it is.
**Approach**

Have two pointers that traverses the array until they do not cross.
Then, have two copy capacities too whenever you find an element which is greater than the capacities just increase the refills 1 and do remember every operation is being performed simultaneously so check from the both sides and the two pointer are coming towards each other. One from the front and one from the end. And when you reach the condition where these two pointers are equal, check if any of the capacity is greater than the current element, if not then increase the refills by 1 and make any of the pointer move so we can come out of the loop.
**Complexity**

- Time complexity:
- O(n)
- Space complexity:
- O(1)

_Explanation source: [original post](https://leetcode.com/problems/watering-plants-ii/solutions/7493694/)_

```python
class Solution2105_WateringPlantsIi_Approach2:
    def minimumRefill(self, plants: List[int], capacityA: int, capacityB: int) -> int:
        i=0
        j= len(plants)-1
        ca= capacityA
        cb= capacityB
        refills=0
        while i<=j:
            if ca<plants[i]:
                ca= capacityA
                refills+=1
            ca-= plants[i]

            if cb<plants[j]:
                cb= capacityB
                refills+=1
            cb-= plants[j]

            i+=1
            j-=1

            if i==j:
                if max(ca,cb)<plants[i]:
                    refills+=1
                    i+=1
                    j-=1
                else:
                    i+=1
                    j-=1
        return refills
```

### 🐍 Python 3: 2 pointers, Neat & clean — [`Solution2105_WateringPlantsIi_Approach3.py`](./Solution2105_WateringPlantsIi_Approach3.py)

```python
class Solution2105_WateringPlantsIi_Approach3:
    def minimumRefill(self, plants: List[int], capacityA: int, capacityB: int) -> int:
        waterA = capacityA
        waterB = capacityB
        i = 0
        total = 0
        j = len(plants) - 1
        flag = True
        while flag:
            if i < j:
                if plants[i] <= waterA:
                    waterA -= plants[i]
                else:
                    total += 1
                    waterA = capacityA - plants[i]
                i += 1

                if plants[j] <= waterB:
                    waterB -= plants[j]

                else:
                    total += 1
                    waterB = capacityB - plants[j]
                j -= 1            
            else:
                if i == j and max(waterA, waterB) < plants[i]:
                    total += 1
                flag = False
        return total
```
