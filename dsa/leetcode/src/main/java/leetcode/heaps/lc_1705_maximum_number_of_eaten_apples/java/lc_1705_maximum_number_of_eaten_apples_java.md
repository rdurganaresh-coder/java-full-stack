<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1705 — Maximum Number of Eaten Apples

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1705** | 🟡 Medium | Array, Greedy, Heap (Priority Queue) | [`Solution1705_MaximumNumberOfEatenApples.java`](./Solution1705_MaximumNumberOfEatenApples.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-eaten-apples/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a special kind of apple tree that grows apples every day for `n` days. On the `i^th` day, the tree grows `apples[i]` apples that will rot after `days[i]` days, that is on day `i + days[i]` the apples will be rotten and cannot be eaten. On some days, the apple tree does not grow any apples, which are denoted by `apples[i] == 0` and `days[i] == 0`.

You decided to eat **at most** one apple a day (to keep the doctors away). Note that you can keep eating after the first `n` days.

Given two integer arrays `days` and `apples` of length `n`, return _the maximum number of apples you can eat._

**Example 1:**
    
    
    **Input:** apples = [1,2,3,5,2], days = [3,2,1,4,2]
    **Output:** 7
    **Explanation:** You can eat 7 apples:
    - On the first day, you eat an apple that grew on the first day.
    - On the second day, you eat an apple that grew on the second day.
    - On the third day, you eat an apple that grew on the second day. After this day, the apples that grew on the third day rot.
    - On the fourth to the seventh days, you eat apples that grew on the fourth day.
    

**Example 2:**
    
    
    **Input:** apples = [3,0,0,0,0,2], days = [3,0,0,0,0,2]
    **Output:** 5
    **Explanation:** You can eat 5 apples:
    - On the first to the third day you eat apples that grew on the first day.
    - Do nothing on the fouth and fifth days.
    - On the sixth and seventh days you eat apples that grew on the sixth day.
    

**Constraints:**

  * `n == apples.length == days.length`
  * `1 <= n <= 2 * 10^4`
  * `0 <= apples[i], days[i] <= 2 * 10^4`
  * `days[i] = 0` if and only if `apples[i] = 0`.

---

## ☕ Java Solutions

### 💡 Approach 1: Sorting | Easy & Simple JAVA Solution — [`Solution1705_MaximumNumberOfEatenApples.java`](./Solution1705_MaximumNumberOfEatenApples.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-eaten-apples/solutions/8544591/)_

```java
import java.util.*;

public class Solution1705_MaximumNumberOfEatenApples {
    public int eatenApples(int[] apples, int[] days) {
        int arr[][] = new int[apples.length][3]; // idx, apples, expiry
        int max=0;
        for(int i=0;i<apples.length;i++){
            if(apples[i]==0)continue;
            arr[i][0]=i;
            arr[i][1]=apples[i];
            arr[i][2]=days[i]+i-1;
            max=Math.max(max, days[i]);
        }

        Arrays.sort(arr, (a,b)->{
            if(a[2]==b[2]){
                return a[0]-b[0];
            }
            return a[2]-b[2];
        });


        int tem[] = new int[max+apples.length];
        System.out.println(tem.length);

        Arrays.fill(tem, -1);

        for(int i[] : arr){
            int st = i[0];
            int ed = i[2];
            int curr = i[1];
            for(int j=st;j<=ed && curr>0;j++){
                if(tem[j]==-1){
                    tem[j]=curr-1;
                    curr--;
                }
                else{
                    tem[j]+=curr;
                }
            }
        }

        int ans=0;

        for(int i : tem){
            if(i!=-1){
                ans++;
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1705_MaximumNumberOfEatenApplesTest.java`](../../../../../../test/java/leetcode/heaps/lc_1705_maximum_number_of_eaten_apples/java/Solution1705_MaximumNumberOfEatenApplesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
