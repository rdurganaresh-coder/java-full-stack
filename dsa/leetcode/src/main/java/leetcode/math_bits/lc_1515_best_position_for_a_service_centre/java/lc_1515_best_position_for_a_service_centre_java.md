<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1515 — Best Position for a Service Centre

### *Bit Manipulation & Math · Array, Math, Geometry, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1515** | 🔴 Hard | Array, Math, Geometry, Randomized | [`Solution1515_BestPositionForAServiceCentre_Approach1.java`](./Solution1515_BestPositionForAServiceCentre_Approach1.java) · [`Solution1515_BestPositionForAServiceCentre_Approach2.java`](./Solution1515_BestPositionForAServiceCentre_Approach2.java) · [`Solution1515_BestPositionForAServiceCentre_Approach3.java`](./Solution1515_BestPositionForAServiceCentre_Approach3.java) | [Open Problem](https://leetcode.com/problems/best-position-for-a-service-centre/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A delivery company wants to build a new service center in a new city. The company knows the positions of all the customers in this city on a 2D-Map and wants to build the new center in a position such that **the sum of the euclidean distances to all customers is minimum**.

Given an array `positions` where `positions[i] = [x_i, y_i]` is the position of the `ith` customer on the map, return _the minimum sum of the euclidean distances_ to all customers.

In other words, you need to choose the position of the service center `[x_centre, y_centre]` such that the following formula is minimized:

![](./images/lc_1515_best_position_for_a_service_centre_img1.jpg)

Answers within `10^-5` of the actual value will be accepted.

**Example 1:**

![](./images/lc_1515_best_position_for_a_service_centre_img2.jpg)
    
    
    **Input:** positions = [[0,1],[1,0],[1,2],[2,1]]
    **Output:** 4.00000
    **Explanation:** As shown, you can see that choosing [x_centre, y_centre] = [1, 1] will make the distance to each customer = 1, the sum of all distances is 4 which is the minimum possible we can achieve.
    

**Example 2:**

![](./images/lc_1515_best_position_for_a_service_centre_img3.jpg)
    
    
    **Input:** positions = [[1,1],[3,3]]
    **Output:** 2.82843
    **Explanation:** The minimum possible sum of distances = sqrt(2) + sqrt(2) = 2.82843
    

**Constraints:**

  * `1 <= positions.length <= 50`
  * `positions[i].length == 2`
  * `0 <= x_i, y_i <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Keep moving towards center aka Simulated Annealing — [`Solution1515_BestPositionForAServiceCentre_Approach1.java`](./Solution1515_BestPositionForAServiceCentre_Approach1.java)

#### 📝 Explanation

Intuition similar to Simulated Annealing:
Keep looking for the better center until precision is good enough

_Explanation source: [original post](https://leetcode.com/problems/best-position-for-a-service-centre/solutions/731621/)_

```java
import java.util.*;

public class Solution1515_BestPositionForAServiceCentre_Approach1 {
    public double getMinDistSum(int[][] positions) {
    	double x = 0;
    	double y = 0;
    
    	double res = distanceSum(x, y, positions);
    	double step = 50;
    
    	// Keep looking for the better center until precision is good enough
    	OUT: while (step > 0.0000001) {
    		for (int[] direction : new int[][] { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } }) {
    			double nx = x + step * direction[0];
    			double ny = y + step * direction[1];
    
    			double distance = distanceSum(nx, ny, positions);
    
    			if (distance < res) {
    				res = distance;
    				x = nx;
    				y = ny;
    				continue OUT;
    			}
    		}
    		step /= 2;
    	}
    
    	return res;
    }
    
    private double distanceSum(double x, double y, int[][] positions) {
    	double res = 0;
    	for (int[] p : positions) {
    		res += Math.sqrt((p[0] - x) * (p[0] - x) + (p[1] - y) * (p[1] - y));
    	}
    	return res;
    }
}
```

### 💡 Approach 2: 🚀🚀🚀Easy and Optimal Solution!!! — [`Solution1515_BestPositionForAServiceCentre_Approach2.java`](./Solution1515_BestPositionForAServiceCentre_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Search surrounding space and keep shrinking search space as you get closer.
**Approach**

<!-- Describe your approach to solving the problem. -->
Search surrounding directions starting from the centroid.
Update the position iteratuvely.
Keep shrinking search space as you get closer every iteration.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n*K)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(m)

_Explanation source: [original post](https://leetcode.com/problems/best-position-for-a-service-centre/solutions/8645793/)_

```java
import java.util.*;

public class Solution1515_BestPositionForAServiceCentre_Approach2 
{
    public double getTotDistSum(int[][] positions, double x, double y) 
    {
        int i, n = positions.length;
        double d = 0.0, dx, dy;
        for(i = 0; i < n; i++)
        {
            dx = Math.abs(x - positions[i][0]);
            dy = Math.abs(y - positions[i][1]);
            d += Math.hypot(dx, dy);
        }
        return d;
    }
    public double getMinDistSum(int[][] positions) 
    {
        int i, n = positions.length;
        double x = 0.0, y = 0.0;

        for(i = 0; i < n; i++)
        {
            x += positions[i][0];
            y += positions[i][1];
        }

        x = x/n;
        y = y/n;

        double d = getTotDistSum(positions, x, y);

        double step = 1.0;
        double diff = 1e-7;

        int[][] directions = 
        {{1,0}, {-1,0}, {0,1}, {0,-1}, {1,1}, {1,-1}, {-1,1}, {-1,-1}};

        while(step > diff)
        {
            double bestd = d;
            double bestx = x;
            double besty = y;

            for(i = 0; i < 8; i++)
            {
                double d1 = getTotDistSum(positions, x + directions[i][0]*step, y + directions[i][1]*step);

                if(d1 < bestd)
                {
                    bestd = d1;
                    bestx = x + directions[i][0]*step;
                    besty = y + directions[i][1]*step;
                }
            }
            if(bestd < d)
            {
                d = bestd;
                x = bestx;
                y = besty;
            }
            else
            {
                step = step/2;
            }
        }
        return d;
    }
}
```

### 💡 Approach 3: 4-Direction Greedy Approach + Simulation — [`Solution1515_BestPositionForAServiceCentre_Approach3.java`](./Solution1515_BestPositionForAServiceCentre_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
I started with the service centre at (0, 0) and used diff = 1.

For every iteration, I check what happens if I move the centre by diff in all four directions:

(x, y + diff)
(x, y - diff)
(x - diff, y)
(x + diff, y)

If one of these movements gives a smaller total distance, I move the centre in that direction.

Initially, diff = 1, so I search using movements of size 1. Once I reach a point where none of the four movements improves the answer, the actual optimal point may be somewhere between the current point and the points I just checked.

For example, the optimal position might require a movement of:

0.5
0.05
0.005
0.0005
...

So instead of continuing with a movement of 1, I reduce the movement size by 10:

diff /= 10;

Now I search the same area with more precision.

The search therefore becomes:

    diff = 1
    ↓
    search
    ↓
    diff = 0.1
    ↓
    search
    ↓
    diff = 0.01
    ↓
    search
    ↓
    diff = 0.001
   ↓
...

So I first move quickly toward the optimal region with larger steps, and then gradually reduce the step size to find the answer with higher decimal precision.
**Approach**

<!-- Describe your approach to solving the problem. -->
For the current centre (x, y), calculate the sum of Euclidean distances to all customer positions.

At every iteration:

Calculate the current total distance.
Calculate the total distance after moving diff units in each of the four directions.
If one direction gives a smaller distance, move the centre in that direction.
If none of the directions improves the current position, reduce diff by 10.
Repeat the process for 1000 iterations.
Keep the smallest total distance encountered as the answer.

The total distance for a centre (x,y) is:
    $$sum =  ∑ (​ ( x − xi​ ) ^2 +( y − yi ​) ^2 ) ^(1/2)$$

​	​

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
 $$O(1000n)= O(n) $$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
 $$O(1) $$

_Explanation source: [original post](https://leetcode.com/problems/best-position-for-a-service-centre/solutions/8479003/)_

```java
import java.util.*;

public class Solution1515_BestPositionForAServiceCentre_Approach3 {
    public double distance ( double  x , double y , double x1 , double y1 )  
    {
        double xdif = Math.abs( x-x1 )  ;
        double ydif = Math.abs( y- y1 ) ; 
        return Math.sqrt( xdif* xdif + ydif* ydif )  ; 
    }
    public double getMinDistSum(int[][] positions) {
        double   x  =0 , y  = 0 ; 
        double ans  = 100000 ; 
        double  diff = 1  ; 
        int n = positions.length ; 
        for ( int i = 0 ; i < 1000 ; i++ )  
        {
            double up  = 0  , down =  0 , left = 0 , right = 0 , cur = 0   ; 
            for ( int j = 0 ; j < n ; j++  ) 
            {
                double x1 = positions[j][0]  , y1 = positions[j][1] ; 
                cur += distance ( x , y , x1 , y1 ) ; 
                //  up 
                up += distance ( x , y+diff , x1  , y1 ) ;

                //  down 
                down += distance( x , y-diff , x1 , y1 )  ; 
                
                //  left 
                left += distance ( x-diff , y , x1 , y1 )  ; 

                //  right 
                right += distance ( x+diff , y , x1 , y1 )  ; 

            }
            ans = Math.min ( ans , Math.min ( up , Math.min ( down , Math.min ( left , right ))))  ;
            // System.out.println ( cur + " " + ans ) ; 
            // System.out.println ( x + " " + y + " " + diff ) ;
            if ( cur <= ans   ) 
            {
                diff = diff/10 ; 
                
                // if (  cur-ans  > 0.0000001 ) break ; 
            }
            else if( up <= down && up <= left && up <= right )  
            {
                y = y+diff ; 
            }
            else if ( down <= up && down <= left && down <= right )
                y = y-diff; 
            else if ( left <= right && left <= up && left <= down ) 
                x = x-diff  ; 
            else if ( right <= left && right <= down && right <= up )
                x = x +diff ; 
        }
        // System.out.println ( x + " " + y + " " + diff ) ;
        return ans ; 

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1515_BestPositionForAServiceCentre_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1515_best_position_for_a_service_centre/java/Solution1515_BestPositionForAServiceCentre_Approach1Test.java)
- [`Solution1515_BestPositionForAServiceCentre_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1515_best_position_for_a_service_centre/java/Solution1515_BestPositionForAServiceCentre_Approach2Test.java)
- [`Solution1515_BestPositionForAServiceCentre_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1515_best_position_for_a_service_centre/java/Solution1515_BestPositionForAServiceCentre_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
