<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #149 — Max Points on a Line

### *Bit Manipulation & Math · Array, Hash Table, Math, Geometry, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#149** | 🔴 Hard | Array, Hash Table, Math, Geometry, Euclidean Algorithm, Greatest Common Divisor | [`Solution0149_MaxPointsOnALine.java`](./Solution0149_MaxPointsOnALine.java) | [Open Problem](https://leetcode.com/problems/max-points-on-a-line/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of `points` where `points[i] = [x_i, y_i]` represents a point on the **X-Y** plane, return _the maximum number of points that lie on the same straight line_.

**Example 1:**

![](./images/lc_0149_max_points_on_a_line_img1.jpg)
    
    
    **Input:** points = [[1,1],[2,2],[3,3]]
    **Output:** 3
    

**Example 2:**

![](./images/lc_0149_max_points_on_a_line_img2.jpg)
    
    
    **Input:** points = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
    **Output:** 4
    

**Constraints:**

  * `1 <= points.length <= 300`
  * `points[i].length == 2`
  * `-10^4 <= x_i, y_i <= 10^4`
  * All the `points` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0149_MaxPointsOnALine.java`](./Solution0149_MaxPointsOnALine.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

/*
         *  A line is determined by two factors,say y=ax+b
         *
         *  If two points(x1,y1) (x2,y2) are on the same line(Of course).

         *  Consider the gap between two points.

         *  We have (y2-y1)=a(x2-x1),a=(y2-y1)/(x2-x1) a is a rational, b is canceled since b is a constant

         *  If a third point (x3,y3) are on the same line. So we must have y3=ax3+b

         *  Thus,(y3-y1)/(x3-x1)=(y2-y1)/(x2-x1)=a

         *  Since a is a rational, there exists y0 and x0, y0/x0=(y3-y1)/(x3-x1)=(y2-y1)/(x2-x1)=a

         *  So we can use y0&x0 to track a line;
         */

        public class Solution{
            public int maxPoints(Point[] points) {
            \tif (points==null) return 0;
            \tif (points.length<=2) return points.length;
            \t
            \tMap<Integer,Map<Integer,Integer>> map = new HashMap<Integer,Map<Integer,Integer>>();
            \tint result=0;
            \tfor (int i=0;i<points.length;i++){
            \t\tmap.clear();
            \t\tint overlap=0,max=0;
            \t\tfor (int j=i+1;j<points.length;j++){
            \t\t\tint x=points[j].x-points[i].x;
            \t\t\tint y=points[j].y-points[i].y;
            \t\t\tif (x==0&&y==0){
            \t\t\t\toverlap++;
            \t\t\t\tcontinue;
            \t\t\t}
            \t\t\tint gcd=generateGCD(x,y);
            \t\t\tif (gcd!=0){
            \t\t\t\tx/=gcd;
            \t\t\t\ty/=gcd;
            \t\t\t}
            \t\t\t
            \t\t\tif (map.containsKey(x)){
            \t\t\t\tif (map.get(x).containsKey(y)){
            \t\t\t\t\tmap.get(x).put(y, map.get(x).get(y)+1);
            \t\t\t\t}else{
            \t\t\t\t\tmap.get(x).put(y, 1);
            \t\t\t\t}   \t\t\t\t\t
            \t\t\t}else{
            \t\t\t\tMap<Integer,Integer> m = new HashMap<Integer,Integer>();
            \t\t\t\tm.put(y, 1);
            \t\t\t\tmap.put(x, m);
            \t\t\t}
            \t\t\tmax=Math.max(max, map.get(x).get(y));
            \t\t}
            \t\tresult=Math.max(result, max+overlap+1);
            \t}
            \treturn result;
            \t
            \t
            }
            private int generateGCD(int a,int b){

            \tif (b==0) return a;
            \telse return generateGCD(b,a%b);
            \t
            }
        }

_Explanation source: [original post](https://leetcode.com/problems/max-points-on-a-line/solutions/47113/)_

```java
import java.util.*;

public class Solution0149_MaxPointsOnALine {
    public int maxPoints(int[][] points) {
        int res = 1;
        for (int i = 0; i < points.length; i++) {
            int[] p1 = points[i];
            Map<Double, Integer> counter = new HashMap<>();
            for (int j = i + 1; j < points.length; j++) {
                int[] p2 = points[j];
                double slope;
                if (p1[0] == p2[0]) {
                    slope = Double.MAX_VALUE;
                } else if (p1[1] == p2[1]) {
                    slope = 0;
                } else {
                    slope = (double) (p2[1] - p1[1]) / (double) (p2[0] - p1[0]);
                }
                counter.put(slope, counter.getOrDefault(slope, 0) + 1);
                res = Math.max(res, counter.get(slope) + 1);
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0149_MaxPointsOnALineTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0149_max_points_on_a_line/java/Solution0149_MaxPointsOnALineTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
