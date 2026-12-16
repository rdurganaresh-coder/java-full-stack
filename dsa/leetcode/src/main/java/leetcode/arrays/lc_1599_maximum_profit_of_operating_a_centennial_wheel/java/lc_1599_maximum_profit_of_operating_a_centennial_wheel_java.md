<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1599 — Maximum Profit of Operating a Centennial Wheel

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1599** | 🟡 Medium | Array, Simulation | [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach1.java`](./Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach1.java) · [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2.java`](./Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2.java) · [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach3.java`](./Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-profit-of-operating-a-centennial-wheel/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are the operator of a Centennial Wheel that has **four gondolas** , and each gondola has room for **up** **to** **four people**. You have the ability to rotate the gondolas **counterclockwise** , which costs you `runningCost` dollars.

You are given an array `customers` of length `n` where `customers[i]` is the number of new customers arriving just before the `i^th` rotation (0-indexed). This means you **must rotate the wheel**`i`**times before the**`customers[i]`**customers arrive**. **You cannot make customers wait if there is room in the gondola**. Each customer pays `boardingCost` dollars when they board on the gondola closest to the ground and will exit once that gondola reaches the ground again.

You can stop the wheel at any time, including **before** **serving** **all** **customers**. If you decide to stop serving customers, **all subsequent rotations are free** in order to get all the customers down safely. Note that if there are currently more than four customers waiting at the wheel, only four will board the gondola, and the rest will wait **for the next rotation**.

Return _the minimum number of rotations you need to perform to maximize your profit._ If there is **no scenario** where the profit is positive, return `-1`.

**Example 1:**

![](./images/lc_1599_maximum_profit_of_operating_a_centennial_wheel_img1.png)
    
    
    **Input:** customers = [8,3], boardingCost = 5, runningCost = 6
    **Output:** 3
    **Explanation:** The numbers written on the gondolas are the number of people currently there.
    1. 8 customers arrive, 4 board and 4 wait for the next gondola, the wheel rotates. Current profit is 4 * $5 - 1 * $6 = $14.
    2. 3 customers arrive, the 4 waiting board the wheel and the other 3 wait, the wheel rotates. Current profit is 8 * $5 - 2 * $6 = $28.
    3. The final 3 customers board the gondola, the wheel rotates. Current profit is 11 * $5 - 3 * $6 = $37.
    The highest profit was $37 after rotating the wheel 3 times.
    

**Example 2:**
    
    
    **Input:** customers = [10,9,6], boardingCost = 6, runningCost = 4
    **Output:** 7
    **Explanation:**
    1. 10 customers arrive, 4 board and 6 wait for the next gondola, the wheel rotates. Current profit is 4 * $6 - 1 * $4 = $20.
    2. 9 customers arrive, 4 board and 11 wait (2 originally waiting, 9 newly waiting), the wheel rotates. Current profit is 8 * $6 - 2 * $4 = $40.
    3. The final 6 customers arrive, 4 board and 13 wait, the wheel rotates. Current profit is 12 * $6 - 3 * $4 = $60.
    4. 4 board and 9 wait, the wheel rotates. Current profit is 16 * $6 - 4 * $4 = $80.
    5. 4 board and 5 wait, the wheel rotates. Current profit is 20 * $6 - 5 * $4 = $100.
    6. 4 board and 1 waits, the wheel rotates. Current profit is 24 * $6 - 6 * $4 = $120.
    7. 1 boards, the wheel rotates. Current profit is 25 * $6 - 7 * $4 = $122.
    The highest profit was $122 after rotating the wheel 7 times.
    

**Example 3:**
    
    
    **Input:** customers = [3,4,0,5,1], boardingCost = 1, runningCost = 92
    **Output:** -1
    **Explanation:**
    1. 3 customers arrive, 3 board and 0 wait, the wheel rotates. Current profit is 3 * $1 - 1 * $92 = -$89.
    2. 4 customers arrive, 4 board and 0 wait, the wheel rotates. Current profit is 7 * $1 - 2 * $92 = -$177.
    3. 0 customers arrive, 0 board and 0 wait, the wheel rotates. Current profit is 7 * $1 - 3 * $92 = -$269.
    4. 5 customers arrive, 4 board and 1 waits, the wheel rotates. Current profit is 11 * $1 - 4 * $92 = -$357.
    5. 1 customer arrives, 2 board and 0 wait, the wheel rotates. Current profit is 13 * $1 - 5 * $92 = -$447.
    The profit was never positive, so return -1.
    

**Constraints:**

  * `n == customers.length`
  * `1 <= n <= 10^5`
  * `0 <= customers[i] <= 50`
  * `1 <= boardingCost, runningCost <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: My java 3ms solution 100% faster — [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach1.java`](./Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-of-operating-a-centennial-wheel/solutions/7928015/)_

```java
import java.util.*;

public class Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach1 {
    public int minOperationsMaxProfit(int[] customers, int boardingCost, int runningCost) {
        if(4 * boardingCost < runningCost){
            return -1;
        }
        int sum = 0;
        int mp = Integer.MIN_VALUE;
        int p = -1;
        int res = -1;
        for(int i = 0; i < customers.length; i++){
            sum += customers[i];
            int curr = Math.min(4, sum);
            sum -= curr;
            p += curr * boardingCost - runningCost;
            if(p > 0 && p > mp){
                mp = p;
                res = i + 1;
            }
        }
        int m = sum % 4;
        int rem = sum / 4;
        if(sum * boardingCost - (rem * runningCost) > 0){
            res = customers.length + rem;
            
        }
        if(m > 0 && m * boardingCost - runningCost > 0){
            res = res == -1 ? 1 : res + 1;
        }
        return res;
    }
}
```

### 💡 Approach 2: brute force as asked — [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2.java`](./Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-of-operating-a-centennial-wheel/solutions/7402666/)_

```java
import java.util.*;

public class Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2 {
        public int minOperationsMaxProfit(int[] customers, int boardingCost, int runningCost) {


		int maxProfit = -1;

		int totalcustomers = 0;
		int waiting = 0, served = 0, rotation = 0;
		int rotations=0;
		for (int i = 0; i < customers.length; i++) {

			waiting += customers[i];
			if (waiting >= 4) {
				waiting -= 4;
				served = 4;
			} else {
				served = waiting;
                waiting=0;
			}
			totalcustomers += served;

			int profit = totalcustomers * boardingCost - runningCost * (rotation + 1);
			if (profit > maxProfit) {
				maxProfit = profit;
				rotations=rotation+1;
			}
			rotation++;
		}

		while (waiting > 0) {

			if (waiting >= 4) {
				waiting -= 4;
				served = 4;
			} else {
				served = waiting;
				waiting = 0;
			}
			totalcustomers += served;

			int profit = totalcustomers * boardingCost - runningCost * (rotation + 1);
			if (profit > maxProfit) {
				maxProfit = profit;
				rotations=rotation+1;
			}

			rotation++;
		}
		return maxProfit >0 ? rotations: -1;
		            
        }
}
```

### 💡 Approach 3: Solution — [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach3.java`](./Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-of-operating-a-centennial-wheel/solutions/6213848/)_

```java
import java.util.*;

public class Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach3 {
    public int minOperationsMaxProfit(int[] customers, int boardingCost, int runningCost) {
        int totalCustomers = 0;  // Total customers who board the gondola
        int waitingCustomers = 0;  // Number of customers waiting to board
        int maxProfit = Integer.MIN_VALUE;  // To store the maximum profit
        int bestRotation = -1;  // Store the rotation where max profit occurs
        int currentProfit = 0;  // Track current profit
        int rotations = 0;  // Track the number of rotations made

        // Process each customer arrival
        for (int i = 0; i < customers.length; i++) {
            // Add newly arriving customers to the waiting queue
            waitingCustomers += customers[i];
            
            // Calculate how many customers can board
            int boarding = Math.min(4, waitingCustomers);
            totalCustomers += boarding;
            waitingCustomers -= boarding;
            
            // Calculate the current profit
            currentProfit = totalCustomers * boardingCost - (rotations + 1) * runningCost;
            
            // If the current profit is higher, update maxProfit and bestRotation
            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                bestRotation = rotations + 1;
            }
            
            // Increment the number of rotations
            rotations++;
        }
        
        // After processing all customers, check if stopping before serving all customers is optimal
        while (waitingCustomers > 0) {
            // Customers will board the gondola
            int boarding = Math.min(4, waitingCustomers);
            totalCustomers += boarding;
            waitingCustomers -= boarding;
            
            // Calculate the current profit
            currentProfit = totalCustomers * boardingCost - (rotations + 1) * runningCost;
            
            // If the current profit is higher, update maxProfit and bestRotation
            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                bestRotation = rotations + 1;
            }
            
            // Increment the number of rotations
            rotations++;
        }
        
        // If max profit is less than or equal to 0, return -1
        return maxProfit > 0 ? bestRotation : -1;
    }

    public static void main(String[] args) {
        Solution sol = new Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach3();
        
        // Test cases
        System.out.println(sol.minOperationsMaxProfit(new int[]{8, 3}, 5, 6)); // Output: 3
        System.out.println(sol.minOperationsMaxProfit(new int[]{10, 9, 6}, 6, 4)); // Output: 7
        System.out.println(sol.minOperationsMaxProfit(new int[]{3, 4, 0, 5, 1}, 1, 92)); // Output: -1
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1599_maximum_profit_of_operating_a_centennial_wheel/java/Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach1Test.java)
- [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1599_maximum_profit_of_operating_a_centennial_wheel/java/Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach2Test.java)
- [`Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1599_maximum_profit_of_operating_a_centennial_wheel/java/Solution1599_MaximumProfitOfOperatingACentennialWheel_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
