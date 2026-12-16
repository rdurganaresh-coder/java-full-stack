<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1011 — Capacity To Ship Packages Within D Days

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1011** | 🟡 Medium | Array, Binary Search | [`Solution1011_CapacityToShipPackagesWithinDDays.java`](./Solution1011_CapacityToShipPackagesWithinDDays.java) | [Open Problem](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A conveyor belt has packages that must be shipped from one port to another within `days` days.

The `i^th` package on the conveyor belt has a weight of `weights[i]`. Each day, we load the ship with packages on the conveyor belt (in the order given by `weights`). We may not load more weight than the maximum weight capacity of the ship.

Return the least weight capacity of the ship that will result in all the packages on the conveyor belt being shipped within `days` days.

**Example 1:**
    
    
    **Input:** weights = [1,2,3,4,5,6,7,8,9,10], days = 5
    **Output:** 15
    **Explanation:** A ship capacity of 15 is the minimum to ship all the packages in 5 days like this:
    1st day: 1, 2, 3, 4, 5
    2nd day: 6, 7
    3rd day: 8
    4th day: 9
    5th day: 10
    
    Note that the cargo must be shipped in the order given, so using a ship of capacity 14 and splitting the packages into parts like (2, 3, 4, 5), (1, 6, 7), (8), (9), (10) is not allowed.
    

**Example 2:**
    
    
    **Input:** weights = [3,2,2,4,1,4], days = 3
    **Output:** 6
    **Explanation:** A ship capacity of 6 is the minimum to ship all the packages in 3 days like this:
    1st day: 3, 2
    2nd day: 2, 4
    3rd day: 1, 4
    

**Example 3:**
    
    
    **Input:** weights = [1,2,3,1,1], days = 4
    **Output:** 3
    **Explanation:**
    1st day: 1
    2nd day: 2
    3rd day: 3
    4th day: 1, 1
    

**Constraints:**

  * `1 <= days <= weights.length <= 5 * 10^4`
  * `1 <= weights[i] <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1011_CapacityToShipPackagesWithinDDays.java`](./Solution1011_CapacityToShipPackagesWithinDDays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition of this Problem:\r**

The intuition behind this code is that we want to find the minimum capacity of the ship that can ship all the packages within days days. We can use binary search to efficiently search for this minimum capacity.\r
\r
To perform binary search, we need to define the search range [left, right]. The minimum capacity should be at least as large as the largest package, so we set left to be the maximum weight in weights. The maximum capacity should be the sum of weights, so we set right to be the sum of all weights in weights.\r
\r
For each mid value in the search range [left, right], we simulate the shipping process to see if it can be done within days days using a ship with capacity mid. We start with the first package and add packages to the ship until it is full. When the ship is full, we start a new day and continue adding packages until all packages are shipped. We count the number of days needed to ship all packages with the current mid value.\r
\r
If the number of days needed with the current mid value is greater than days, it means that the ship capacity is too small, and we need to increase the capacity. Therefore, we set left = mid + 1. Otherwise, we can try to reduce the capacity by setting right = mid.\r
\r
We repeat this process until left >= right, at which point left is the minimum capacity of the ship that can ship all the packages within days days. We return left as the answer.\r
<!-- Describe your first thoughts on how to solve this problem. -->\r
**NOTE - PLEASE READ APPROACH FIRST THEN SEE THE CODE. YOU WILL DEFINITELY UNDERSTAND THE CODE LINE BY LINE AFTER SEEING THE APPROACH.**\r
\r
**Approach for this Problem:\r**

1. Initialize maxWeight as -1 and totalWeight as 0\r
2. Iterate through the weights array and update maxWeight to the maximum weight in the array, and update totalWeight to the sum of all weights in the array\r
3. Use binary search to search for the minimum capacity of the ship that can ship all the packages within days days. Set left endpoint as maxWeight and right endpoint as totalWeight\r
4. While left endpoint is less than right endpoint, calculate mid-point as (left+right)/2\r
5. Simulate the shipping process using mid-point as the ship\'s capacity to see how many days are needed to ship all the packages.\r
6. Keep track of the current weight being loaded onto the ship and the number of days needed to complete the shipment. If the current weight plus the weight of the next package exceeds the mid-point, start a new day and reset the current weight. Repeat this until all the packages have been loaded onto the ship.\r
7. If the number of days needed is greater than days, set left endpoint to mid+1. Otherwise, set right endpoint to mid.\r
8. Continue the binary search until left endpoint is greater than or equal to right endpoint. At this point, left endpoint will be the minimum capacity of the ship that can ship all the packages within days days.\r
<!-- Describe your approach to solving the problem. -->\r
\r
**Humble Request:\r**

- Please let me know in comments if there is need to do any improvement in my approach, code....anything.\r
- **Let\'s connect on** https://www.linkedin.com/in/abhinash-singh-1b851b188\r
\r
\r
\r
**Code:\r**

\r
\r
\r
\r
**Time Complexity and Space Complexity:\r**

- Time complexity: **O(N*log(S))**, where N is the number of packages (i.e., size of the weights vector) and S is the total weight of all the packages.\r
\r
The reason for this time complexity is the binary search algorithm that is used to find the least weight capacity of the ship. In the worst case, the binary search algorithm performs log(S) iterations, and for each iteration, it needs to traverse the entire weights vector, which takes O(N) time. Therefore, the overall time complexity of the algorithm is O(N*log(S)).\r
<!-- Add your time complexity here, e.g. $$O(n)$$ -->\r
\r
- Space complexity: **O(1)**\r
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/solutions/3216547/)_

```java
import java.util.*;

public class Solution1011_CapacityToShipPackagesWithinDDays {
    public boolean canShip(int cap, int days, int[] weights){
        int ships=1, currCap=cap;
        for(int w: weights){
            if(currCap - w < 0){
                ships += 1;
                currCap = cap;
            }
            currCap -= w;
        }
        return ships <= days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int l=0, r=0;

        for(int w: weights){
            l = Math.max(l, w);
            r += w;
        }
        //We can improve lower bound by taking max of the average capacity and max weight
        l = Math.max(l,r/days);

        int res = r;

        while(l <= r){
            int cap = (l+r)/2;
            if(canShip(cap, days, weights)){
                res = Math.min(res, cap);
                r = cap-1;
            }else{
                l = cap+1;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1011_CapacityToShipPackagesWithinDDaysTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1011_capacity_to_ship_packages_within_d_days/java/Solution1011_CapacityToShipPackagesWithinDDaysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
