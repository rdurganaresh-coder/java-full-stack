<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2857 — Count Pairs of Points With Distance k

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2857** | 🟡 Medium | Array, Hash Table, Bit Manipulation | [`Solution2857_CountPairsOfPointsWithDistanceK_Approach1.java`](./Solution2857_CountPairsOfPointsWithDistanceK_Approach1.java) · [`Solution2857_CountPairsOfPointsWithDistanceK_Approach2.java`](./Solution2857_CountPairsOfPointsWithDistanceK_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-pairs-of-points-with-distance-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **2D** integer array `coordinates` and an integer `k`, where `coordinates[i] = [x_i, y_i]` are the coordinates of the `i^th` point in a 2D plane.

We define the **distance** between two points `(x_1, y_1)` and `(x_2, y_2)` as `(x1 XOR x2) + (y1 XOR y2)` where `XOR` is the bitwise `XOR` operation.

Return _the number of pairs_`(i, j)`_such that_`i < j` _and the distance between points_`i` _and_`j` _is equal to_`k`.

**Example 1:**
    
    
    **Input:** coordinates = [[1,2],[4,2],[1,3],[5,2]], k = 5
    **Output:** 2
    **Explanation:** We can choose the following pairs:
    - (0,1): Because we have (1 XOR 4) + (2 XOR 2) = 5.
    - (2,3): Because we have (1 XOR 5) + (3 XOR 2) = 5.
    

**Example 2:**
    
    
    **Input:** coordinates = [[1,3],[1,3],[1,3],[1,3],[1,3]], k = 0
    **Output:** 10
    **Explanation:** Any two chosen pairs will have a distance of 0. There are 10 ways to choose two pairs.
    

**Constraints:**

  * `2 <= coordinates.length <= 50000`
  * `0 <= x_i, y_i <= 10^6`
  * `0 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 2857. Count Pairs of Points With Distance k || Java || With Explanation — [`Solution2857_CountPairsOfPointsWithDistanceK_Approach1.java`](./Solution2857_CountPairsOfPointsWithDistanceK_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n*k)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-points-with-distance-k/solutions/8347246/)_

```java
import java.util.*;

public class Solution2857_CountPairsOfPointsWithDistanceK_Approach1 {

    class Pair {
        int x;
        int y;

        Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if(this == o) return true;
            if(!(o instanceof Pair)) return false;
            Pair p = (Pair)o;
            return (p.x == x && p.y == y);
        }

        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public int countPairs(List<List<Integer>> coordinates, int k) {
        HashMap<Pair, Integer> count = new HashMap<>();

        int cnt = 0;
        for(int i = 0; i < coordinates.size(); i++) {
            int x = coordinates.get(i).get(0);
            int y = coordinates.get(i).get(1);

            // x ^ x1 + y ^ y1 = k
            // let x^x1 = j , so y ^ y1 = k-j (taking xor of x & y both sides for 1 and 2 respectively)
            // x1 = j^x; y1 = (k-j) ^ y -- this is the required pair to obtain a sum of k;

            for(int j = 0; j <= k; j++) {
                if(count.containsKey(new Pair(j ^x, (k-j)^y))) {
                    cnt += count.get(new Pair(j ^x, (k-j)^y));
                }
            }

            count.put(new Pair(x, y), count.getOrDefault(new Pair(x, y), 0) + 1);
        }

        return cnt;
    }
}
```

### 💡 Approach 2: O(N*K) time and O(N) space using Map<Long,Integer>  — [`Solution2857_CountPairsOfPointsWithDistanceK_Approach2.java`](./Solution2857_CountPairsOfPointsWithDistanceK_Approach2.java)

#### 📝 Explanation

**Intuition**

**Approach**

**Complexity**

- Time complexity:
O(N*K)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-points-with-distance-k/solutions/6873369/)_

```java
import java.util.*;

public class Solution2857_CountPairsOfPointsWithDistanceK_Approach2 {
    public long cantorFormula(long a,long b){
        return (a+b)*(a+b+1)/2+b;
    }
    public int countPairs(List<List<Integer>> points, int k) {
        int count=0;

        HashMap<Long,Integer> map=new HashMap<>();
        map.put(cantorFormula(points.get(0).get(0),points.get(0).get(1)),1);

        long curr;
        for(int i=1;i<points.size();i++){
            int x2=points.get(i).get(0);
            int y2=points.get(i).get(1);

            for(int xor1=0;xor1<=k;xor1++){
                int xor2=k-xor1;

                int x1=x2^xor1;
                int y1=y2^xor2;

                curr=cantorFormula(x1,y1);
                if(map.containsKey(curr)){
                    count=count+map.get(curr);
                }
            }
            curr=cantorFormula(x2,y2);
            map.put(curr,map.getOrDefault(curr,0)+1);
        }

        return count;
        /*
        int count=0;
        for(int i=1;i<points.size();i++){
            int x2=points.get(i).get(0);
            int y2=points.get(i).get(1);

            for(int xor1=0;xor1<=k;xor1++){
                int xor2=k-xor1;

                int x1=x2^xor1;
                int y1=y2^xor2;

                for(int j=i-1;j>=0;j--){
                    if(points.get(j).get(0)==x1&&points.get(j).get(1)==y1){
                        count++;
                    }
                }
            }
        }

        return count;
        */
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2857_CountPairsOfPointsWithDistanceK_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2857_count_pairs_of_points_with_distance_k/java/Solution2857_CountPairsOfPointsWithDistanceK_Approach1Test.java)
- [`Solution2857_CountPairsOfPointsWithDistanceK_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2857_count_pairs_of_points_with_distance_k/java/Solution2857_CountPairsOfPointsWithDistanceK_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
