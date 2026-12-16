[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1776 — Car Fleet II (Python)

## 📖 Problem Statement

There are `n` cars traveling at different speeds in the same direction along a one-lane road. You are given an array `cars` of length `n`, where `cars[i] = [position_i, speed_i]` represents:

  * `position_i` is the distance between the `i^th` car and the beginning of the road in meters. It is guaranteed that `position_i < position_i+1`.
  * `speed_i` is the initial speed of the `i^th` car in meters per second.



For simplicity, cars can be considered as points moving along the number line. Two cars collide when they occupy the same position. Once a car collides with another car, they unite and form a single car fleet. The cars in the formed fleet will have the same position and the same speed, which is the initial speed of the **slowest** car in the fleet.

Return an array `answer`, where `answer[i]` is the time, in seconds, at which the `i^th` car collides with the next car, or `-1` if the car does not collide with the next car. Answers within `10^-5` of the actual answers are accepted.

**Example 1:**
    
    
    **Input:** cars = [[1,2],[2,1],[4,3],[7,2]]
    **Output:** [1.00000,-1.00000,3.00000,-1.00000]
    **Explanation:** After exactly one second, the first car will collide with the second car, and form a car fleet with speed 1 m/s. After exactly 3 seconds, the third car will collide with the fourth car, and form a car fleet with speed 2 m/s.
    

**Example 2:**
    
    
    **Input:** cars = [[3,4],[5,4],[6,3],[9,1]]
    **Output:** [2.00000,1.00000,1.50000,-1.00000]
    

**Constraints:**

  * `1 <= cars.length <= 10^5`
  * `1 <= position_i, speed_i <= 10^6`
  * `position_i < position_i+1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1776_CarFleetIi_Approach1_test.py`](../../../../../../test/python/heaps/lc_1776_car_fleet_ii/Solution1776_CarFleetIi_Approach1_test.py) · [`Solution1776_CarFleetIi_Approach2_test.py`](../../../../../../test/python/heaps/lc_1776_car_fleet_ii/Solution1776_CarFleetIi_Approach2_test.py) · [`Solution1776_CarFleetIi_Approach3_test.py`](../../../../../../test/python/heaps/lc_1776_car_fleet_ii/Solution1776_CarFleetIi_Approach3_test.py)

### 🐍 Python 1: Detailed Explanation  — [`Solution1776_CarFleetIi_Approach1.py`](./Solution1776_CarFleetIi_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/car-fleet-ii/solutions/8347026/)_

```python
# https://leetcode.com/problems/car-fleet-ii/description/?envType=problem-list-v2&envId=monotonic-stack
class Solution1776_CarFleetIi_Approach1:
    def getCollisionTimes(self, nums: List[List[int]]) -> List[float]:
        n=len(nums)
        """
        all the cars are moving towards the right 


        if we want to know where it the next slowest car 


        we should use monotonic stack 


        but heres the catch the monotonic stack is offline 


        what if a new collison happen after some time 



        so we should know the acccidents at the right first 


        because look at our merge step 


        when both collide the both gets merged and coverted into car with minimum speed 


        i.e simply the fastest car is disapperaing 



        """
        right_greater=[-1]*(n)
        ans=[-1]*(n)
        stack=[]
        """
        what should i store in a stack 


        the future cars in increasing order of speed ???  Yes chako

        Whyy seee when the cars are in the increasinmg order of the speed


        they wont collide  hence they are the valid cars 



        Now when we are processing the current cars speed will not get reduced by any other cars to the left of it 

        because if they are collided the car has more speed but the final 

        move will be of the smallest speed 


        OKkk! 


        now the problem arises when the car we are trying to collide had it's speed changed due to collision with another car 




        (3,4) (5,4) (6,3) (9,1) ->0second

        (7,4) (9,4   (9,3) -> merged) (10,1) ->1second

        (9,4) (10.5,3   (10.5,1) -> merged)  ->1.5second

        (11,4) (11,1) -> at 2 second 


        notice one thing our initial lefts are 

        for speed 4 -> speed 3 

        for speed 3 -> speed 1 


        but by the time speed 4 collide 3 -> speed 3 already collides speed  1 


        so now we should check relative time between speed 4 and 1 

        (9-3)/(4-1) -> 2seconds 

        """
        for r in range(n-1,-1,-1):
            while stack and nums[stack[-1]][1]>=nums[r][1]:
                stack.pop()
            if len(stack):
                right_greater[r]=stack[-1]
            stack.append(r)
        # print(right_greater) 
        for r in range(n-1,-1,-1):
            collide_car_id=right_greater[r]
            while collide_car_id!=-1 and ans[collide_car_id]!=-1 and ans[collide_car_id]<(nums[collide_car_id][0]-nums[r][0])/(nums[r][1]-nums[collide_car_id][1]):
                collide_car_id=right_greater[collide_car_id]
            if collide_car_id!=-1:
                ans[r]=(nums[collide_car_id][0]-nums[r][0])/(nums[r][1]-nums[collide_car_id][1])
        return ans
```

### 🐍 Python 2: Python Stack Based Solution — [`Solution1776_CarFleetIi_Approach2.py`](./Solution1776_CarFleetIi_Approach2.py)

```python
class Solution1776_CarFleetIi_Approach2:
    def getCollisionTimes(self, cars: List[List[int]]) -> List[float]:
        n = len(cars)
        res = [-1.0] * n
        stack = []

        for i in range(n - 1, -1, -1):
            pos, speed = cars[i]

            while stack:
                j = stack[-1]
                pos_j, speed_j = cars[j]

                # if current car is slower or equal → never catches
                if speed <= speed_j:
                    stack.pop()
                    continue

                # time to collide with j
                time = (pos_j - pos) / (speed - speed_j)

                # if j collides earlier than this time → j won't be same anymore
                if res[j] > 0 and time > res[j]:
                    stack.pop()
                else:
                    break

            # if stack not empty → collision possible
            if stack:
                j = stack[-1]
                pos_j, speed_j = cars[j]
                res[i] = (pos_j - pos) / (speed - speed_j)

            stack.append(i)

        return res
```

### 🐍 Python 3: 🚗 Fleet Collision Time Calculator: Stack-based Relative Motion 🎯 [O(N) Solution] — [`Solution1776_CarFleetIi_Approach3.py`](./Solution1776_CarFleetIi_Approach3.py)

#### 📝 Explanation

**Intuition**

The key insight lies in understanding that collisions only depend on relative positions and speeds between cars. By processing cars from right to left (back to front), we can determine if and when each car will collide with the car ahead of it, forming a chain of collision events.

Consider this: a car will only collide with another car if it's moving faster than the car in front. Additionally, we need to consider whether the car in front will collide with someone else before our current car reaches it - this creates a domino effect of collisions!

**Approach**

1. We use a stack to maintain a sequence of cars that could potentially be involved in collisions. Each stack element contains:
   - Index of the car
   - Position of the car
   - Speed of the car

2. Process cars from right to left (important because collisions propagate forward in time):
   - For each car i, we check if it will collide with any car ahead (in stack)
   - Calculate collision time using relative motion formula: time = (distance)/(relative speed)

3. Key stack operations:
   - Pop cars from stack if:
     * Current car is slower (no collision possible)
     * Collision would happen after the front car has already collided
   - Push current car onto stack after processing

4. The collision detection has two important conditions:

   - First condition: front car never collides (will be available for collision)
   - Second condition: collision happens before front car's own collision

**Complexity**

- Time complexity: $$O(n)$$
  * Though we have a while loop inside the for loop, each car can only be pushed and popped once from the stack
  * This makes it an amortized O(n) solution

- Space complexity: $$O(n)$$
  * Stack can potentially store all cars in case of non-colliding fleet
  * Result array stores n elements

_Explanation source: [original post](https://leetcode.com/problems/car-fleet-ii/solutions/6462144/)_

```python
class Solution1776_CarFleetIi_Approach3:
    def getCollisionTimes(self, cars: List[List[int]]) -> List[float]:
        n = len(cars)
        stack = []  # [(index, position, speed)]
        res = [-1] * n

        for i in range(n-1, -1, -1):
            pos_i, speed_i = cars[i]
            while stack:
                j, pos_j, speed_j = stack[-1]
                if speed_i > speed_j: # Collision
                    time = (pos_j - pos_i) / (speed_i - speed_j)
                    # res[j] == -1 -> j car never collides and hence i will collide with j based on their relative position and speed
                    # time <= res[j] -> j car will collide later in time but before that i car will collide with j and hence their collision
                    #                   also just depends on their relative position and speed
                    if res[j] == -1 or time <= res[j]:
                        res[i] = time
                        break
                # Only pop off the stack if this car doesn't contribute to collision
                stack.pop()

            stack.append((i, pos_i, speed_i))

        return res
```
