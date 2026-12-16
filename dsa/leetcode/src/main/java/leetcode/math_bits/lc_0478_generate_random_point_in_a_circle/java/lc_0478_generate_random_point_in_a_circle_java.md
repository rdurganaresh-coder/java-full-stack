<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #478 — Generate Random Point in a Circle

### *Bit Manipulation & Math · Math, Geometry, Rejection Sampling, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#478** | 🟡 Medium | Math, Geometry, Rejection Sampling, Randomized | [`Solution0478_GenerateRandomPointInACircle_Approach1.java`](./Solution0478_GenerateRandomPointInACircle_Approach1.java) · [`Solution0478_GenerateRandomPointInACircle_Approach2.java`](./Solution0478_GenerateRandomPointInACircle_Approach2.java) | [Open Problem](https://leetcode.com/problems/generate-random-point-in-a-circle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the radius and the position of the center of a circle, implement the function `randPoint` which generates a uniform random point inside the circle.

Implement the `Solution` class:

  * `Solution(double radius, double x_center, double y_center)` initializes the object with the radius of the circle `radius` and the position of the center `(x_center, y_center)`.
  * `randPoint()` returns a random point inside the circle. A point on the circumference of the circle is considered to be in the circle. The answer is returned as an array `[x, y]`.



**Example 1:**
    
    
    **Input**
    ["Solution", "randPoint", "randPoint", "randPoint"]
    [[1.0, 0.0, 0.0], [], [], []]
    **Output**
    [null, [-0.02493, -0.38077], [0.82314, 0.38945], [0.36572, 0.17248]]
    
    **Explanation**
    Solution solution = new Solution(1.0, 0.0, 0.0);
    solution.randPoint(); // return [-0.02493, -0.38077]
    solution.randPoint(); // return [0.82314, 0.38945]
    solution.randPoint(); // return [0.36572, 0.17248]
    

**Constraints:**

  * `0 < radius <= 10^8`
  * `-10^7 <= x_center, y_center <= 10^7`
  * At most `3 * 10^4` calls will be made to `randPoint`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution 100% Beats — [`Solution0478_GenerateRandomPointInACircle_Approach1.java`](./Solution0478_GenerateRandomPointInACircle_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

The easiest way to get a random point in a circle is to use **polar notation**. With polar notation, you can define any point in the circle with the polar angle (**ang**) and the length of the hypotenuse (**hyp**).

For both, we can apply a random number generator to give us a value in a usable range. The polar angle will be in the range **[0, 2 * pi]** and the hypotenuse will be in the range **[0, radius]**.

Things can get tricky when we\'re finding a random value for the hypotenuse, however, because if we evenly favor the entire allowable range, the points will tend to be more densely packed towards the center of the circle.

Take, for example, a circle with a radius of **1**. If we divide the radius in half, the area in which the points with a hypotenuse in the smaller half (**[0, 0.5]**) will be scattered is a circle of radius 0.5 whose area is defined as **pi * (0.5)^2**, or **0.25 * pi**. The area in which the points with a hypotenuse in the larger half (**[0.5, 1]**) will be scattered is the remaining difference of the larger circle, defined as **pi * 1^2 - 0.25 * pi**, or **0.75 * pi**.

So even though the two halves are even, the area described by rotating the two halves around the center are drastically different. In order to allow for an even distribution, then, we need to take the square root of the random number *before* multiplying it by the radius to get our hypotenuse, so that we can exponentially favor values farther from the center.

Once we have our values for **ang** and **hyp**, we can simply use sine and cosine to obtain values for the opposite (**opp**) and adjacent (**adj**) legs of our right triangle, which will equal the amount we need to add to/subtract from the x and y coordinates of our center point (**XC**, **YC**).

---

**Implementation**

The code for all four languages is almost identical.

---

**Javascript Code**

The best result for the code below is **160ms / 55.2MB** (beats 100% / 100%).

---

**Python Code**

The best result for the code below is **132ms / 24.3MB** (beats 95% / 89%).

---

**Java Code**

The best result for the code below is **193ms / 48.0MB** (beats 100% / 99%).

---

**C++ Code**

The best result for the code below is **84ms / 27.1MB** (beats 97% / 82%).

_Explanation source: [original post](https://leetcode.com/problems/generate-random-point-in-a-circle/solutions/1113623/)_

```java
import java.util.*;

public class Solution0478_GenerateRandomPointInACircle_Approach1 {
    double RAD, XC, YC;
    public Solution0478_GenerateRandomPointInACircle_Approach1(double radius, double x_center, double y_center) {
        RAD = radius;
        XC = x_center;
        YC = y_center;
    }
    public double[] randPoint() {
        double ang = Math.random() * 2 * Math.PI,
            hyp = Math.sqrt(Math.random()) * RAD,
            adj = Math.cos(ang) * hyp,
            opp = Math.sin(ang) * hyp;
        return new double[]{XC + adj, YC + opp};
    }
}
```

### 💡 Approach 2: Easy Rejection Sampling — [`Solution0478_GenerateRandomPointInACircle_Approach2.java`](./Solution0478_GenerateRandomPointInACircle_Approach2.java)

```java
import java.util.*;

public class Solution0478_GenerateRandomPointInACircle_Approach2 {

    Random ran;
    double cenx,ceny,r;

    public Solution0478_GenerateRandomPointInACircle_Approach2(double radius, double x_center, double y_center) {
        ran = new Random();
        cenx = x_center;
        ceny = y_center;
        r = radius;
    }
    
    public double[] randPoint() {

        double nx = -r+Math.random()*2*r;
        double ny = -r+Math.random()*2*r;

        if(nx*nx + ny*ny <=r*r){
            return new double[]{cenx+nx,ceny+ny};
        }
        return randPoint();
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution0478_GenerateRandomPointInACircle_Approach2(radius, x_center, y_center);
 * double[] param_1 = obj.randPoint();
 */
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0478_GenerateRandomPointInACircle_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0478_generate_random_point_in_a_circle/java/Solution0478_GenerateRandomPointInACircle_Approach1Test.java)
- [`Solution0478_GenerateRandomPointInACircle_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0478_generate_random_point_in_a_circle/java/Solution0478_GenerateRandomPointInACircle_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
