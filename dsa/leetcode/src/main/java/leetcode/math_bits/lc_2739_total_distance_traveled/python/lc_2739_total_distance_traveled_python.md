[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2739 — Total Distance Traveled (Python)

## 📖 Problem Statement

A truck has two fuel tanks. You are given two integers, `mainTank` representing the fuel present in the main tank in liters and `additionalTank` representing the fuel present in the additional tank in liters.

The truck has a mileage of `10` km per liter. Whenever `5` liters of fuel get used up in the main tank, if the additional tank has at least `1` liters of fuel, `1` liters of fuel will be transferred from the additional tank to the main tank.

Return _the maximum distance which can be traveled._

**Note:** Injection from the additional tank is not continuous. It happens suddenly and immediately for every 5 liters consumed.

**Example 1:**
    
    
    **Input:** mainTank = 5, additionalTank = 10
    **Output:** 60
    **Explanation:** 
    After spending 5 litre of fuel, fuel remaining is (5 - 5 + 1) = 1 litre and distance traveled is 50km.
    After spending another 1 litre of fuel, no fuel gets injected in the main tank and the main tank becomes empty.
    Total distance traveled is 60km.
    

**Example 2:**
    
    
    **Input:** mainTank = 1, additionalTank = 2
    **Output:** 10
    **Explanation:** 
    After spending 1 litre of fuel, the main tank becomes empty.
    Total distance traveled is 10km.
    
    

**Constraints:**

  * `1 <= mainTank, additionalTank <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2739_TotalDistanceTraveled_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2739_total_distance_traveled/Solution2739_TotalDistanceTraveled_Approach1_test.py) · [`Solution2739_TotalDistanceTraveled_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2739_total_distance_traveled/Solution2739_TotalDistanceTraveled_Approach2_test.py)

### 🐍 Python 1: C++|| Java || Python || Easy solution ✅ || O(min(mainTank,additionalTank)) || O(1) || — [`Solution2739_TotalDistanceTraveled_Approach1.py`](./Solution2739_TotalDistanceTraveled_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To find the maximum distance that can be travelled, we need to consider the fuel in both the main tank and the additional tank. We know that for every 5 liters consumed from the main tank, 1 liter can be transferred from the additional tank. So, we'll iterate through the process of consuming fuel until either the main tank is empty or there is no fuel left in both tanks.
**Approach**

<!-- Describe your approach to solving the problem. -->
-   Initiate a variable to keep track of the distance travelled
-   The truck can continue traveling if the mainTank has at least 5 liters and the additionalTank has at least 1 liter.
    -   In each iteration of the loop we add 50 km to the distance (because 5 liters of fuel equals 50 km).
    -   Decrease the mainTank by 4 liters (because 5 liters are used, but 1 liter is added from the additionalTank).
    -   Decrease the additionalTank by 1 liter (since 1 liter is transferred to the mainTank).
-   If the loop terminates, there might still be some fuel left in the mainTank. Each remaining liter of fuel in the mainTank will allow the truck to travel 10 km.
-   Add the remaining distance by multiplying the remaining mainTank fuel by 10 and return the total distance travelled.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(min(mainTank, additionalTank))

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(1)
**Upvote please🌞⬆️**

_Explanation source: [original post](https://leetcode.com/problems/total-distance-traveled/solutions/6551493/)_

```python
class Solution2739_TotalDistanceTraveled_Approach1:
    def distanceTraveled(self, mainTank: int, additionalTank: int) -> int:
        distance = 0
        #There must be atleast 5l in mainTank and 1l in additionalTank
        while mainTank >= 5 and additionalTank >= 1:
            #Increment the distance
            distance += 10*5
            #After travelling 50km, 5l of fuel in mainTank empties, so we add one from additionalTank
            mainTank-=4
            #Decrementing additionalTank by 1 since we added 1l to main tank
            additionalTank-=1
        # Add remaining distance traveled using the remaining fuel in the main tank.
        # Every 1 liter in the main tank allows us to travel 10km.
        return distance + (mainTank*10)
```

### 🐍 Python 2: Recurse Four Liters at a Time | C++ Java Python JS — [`Solution2739_TotalDistanceTraveled_Approach2.py`](./Solution2739_TotalDistanceTraveled_Approach2.py)

#### 📝 Explanation

**Intuition**

**Every 5 liters burnt earn 1 liter back, so one round costs the main tank only 4 liters and always gives 50 km.** Peel off one round at a time until a round is no longer possible, then drive the rest of the main tank plainly.

**Approach**

`distanceTraveled(mainTank, additionalTank)` handles one round per call:

- if `mainTank < 5`, the injection can never trigger again, so the answer is `mainTank * 10`;
- if `additionalTank == 0`, there is nothing left to inject, so again `mainTank * 10`;
- otherwise burn 5 liters for 50 km, receive 1 liter, and recurse on `(mainTank - 4, additionalTank - 1)`.

For `mainTank = 25` and `additionalTank = 3`: three rounds take the tanks to `(21, 2)`, `(17, 1)` and `(13, 0)` for 150 km, then the extra tank is empty and `13 * 10 = 130` km remain, so the answer is **280**.

*What about exactly 5 liters?* The truck burns all 5, the injection lands, and 1 liter is left. That is the call `(1, additionalTank - 1)`, which returns 10 km, so `(5, 10)` gives `50 + 10 = 60`, matching the first example.

*Is the recursion deep?* Each call removes 4 liters from a tank of at most 100, so there are at most 25 calls.

**Complexity**

- Time complexity: $O(\min(mainTank, additionalTank))$ -- one call per round, at most 25
- Space complexity: $O(\min(mainTank, additionalTank))$ -- the recursion stack

_Explanation source: [original post](https://leetcode.com/problems/total-distance-traveled/solutions/8601052/)_

```python
class Solution2739_TotalDistanceTraveled_Approach2:
    def distanceTraveled(self, mainTank: int, additionalTank: int) -> int:
        if mainTank < 5:
            return mainTank * 10
        if additionalTank == 0:
            return mainTank * 10
        return self.distanceTraveled(mainTank - 4, additionalTank - 1) + 50
```
