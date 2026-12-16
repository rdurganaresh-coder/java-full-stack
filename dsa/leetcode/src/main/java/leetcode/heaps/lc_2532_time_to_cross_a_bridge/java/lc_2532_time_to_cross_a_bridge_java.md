<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2532 — Time to Cross a Bridge

### *Heaps & Priority Queues · Array, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2532** | 🔴 Hard | Array, Heap (Priority Queue), Simulation | [`Solution2532_TimeToCrossABridge.java`](./Solution2532_TimeToCrossABridge.java) | [Open Problem](https://leetcode.com/problems/time-to-cross-a-bridge/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `k` workers who want to move `n` boxes from the right (old) warehouse to the left (new) warehouse. You are given the two integers `n` and `k`, and a 2D integer array `time` of size `k x 4` where `time[i] = [right_i, pick_i, left_i, put_i]`.

The warehouses are separated by a river and connected by a bridge. Initially, all `k` workers are waiting on the left side of the bridge. To move the boxes, the `i^th` worker can do the following:

  * Cross the bridge to the right side in `right_i` minutes.
  * Pick a box from the right warehouse in `pick_i` minutes.
  * Cross the bridge to the left side in `left_i` minutes.
  * Put the box into the left warehouse in `put_i` minutes.



The `i^th` worker is **less efficient** than the j`^th` worker if either condition is met:

  * `left_i + right_i > left_j + right_j`
  * `left_i + right_i == left_j + right_j` and `i > j`



The following rules regulate the movement of the workers through the bridge:

  * Only one worker can use the bridge at a time.
  * When the bridge is unused prioritize the **least efficient** worker (who has picked up the box) on the right side to cross. If not, prioritize the **least efficient** worker on the left side to cross.
  * If enough workers have already been dispatched from the left side to pick up all the remaining boxes, **no more** workers will be sent from the left side.



Return the **elapsed minutes** at which the last box reaches the **left side of the bridge**.

**Example 1:**

**Input:** n = 1, k = 3, time = [[1,1,2,1],[1,1,3,1],[1,1,4,1]]

**Output:** 6

**Explanation:**
    
    
    From 0 to 1 minutes: worker 2 crosses the bridge to the right.
    From 1 to 2 minutes: worker 2 picks up a box from the right warehouse.
    From 2 to 6 minutes: worker 2 crosses the bridge to the left.
    From 6 to 7 minutes: worker 2 puts a box at the left warehouse.
    The whole process ends after 7 minutes. We return 6 because the problem asks for the instance of time at which the last worker reaches the left side of the bridge.
    

**Example 2:**

**Input:** n = 3, k = 2, time = [[1,5,1,8],[10,10,10,10]]

**Output:** 37

**Explanation:**
    
    
    ![](./images/lc_2532_time_to_cross_a_bridge_img1.png)
    

The last box reaches the left side at 37 seconds. Notice, how we **do not** put the last boxes down, as that would take more time, and they are already on the left with the workers.

**Constraints:**

  * `1 <= n, k <= 10^4`
  * `time.length == k`
  * `time[i].length == 4`
  * `1 <= left_i, pick_i, right_i, put_i <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: JAVA 55ms (beats 92.59%) with four PriorityQueues — [`Solution2532_TimeToCrossABridge.java`](./Solution2532_TimeToCrossABridge.java)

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

_Explanation source: [original post](https://leetcode.com/problems/time-to-cross-a-bridge/solutions/7849912/)_

```java
import java.util.*;

public class Solution2532_TimeToCrossABridge {
    public int findCrossingTime(int n, int k, int[][] t) {
        int nl=n;
        
        PriorityQueue<int[]> ql=new PriorityQueue<>((o1,o2)->least(o1,o2));
        PriorityQueue<int[]> qu=new PriorityQueue<>((o1,o2)->waiting(o1,o2));
        PriorityQueue<int[]> qr=new PriorityQueue<>((o1,o2)->least(o1,o2));
        PriorityQueue<int[]> qp=new PriorityQueue<>((o1,o2)->waiting(o1,o2));
        for(int i=0; i<k; i++){
            ql.add(new int[]{t[i][0], t[i][1], t[i][2], t[i][3], i, 0});
        }

        int ct=0; int[] x;
        while(n>0){
            while(qp.size()>0 && qp.peek()[5]<=ct){
                qr.add(qp.poll());
            }
            while(qu.size()>0 && qu.peek()[5]<=ct){
                ql.add(qu.poll());
            }

            if(!qr.isEmpty()){
                x=qr.poll();
                ct+=x[2];
                x[5]=ct+x[3];
                qu.add(x);
                n--;
            }else if(nl>0 && !ql.isEmpty()){
                x=ql.poll();
                ct+=x[0];
                x[5]=ct+x[1];
                qp.add(x);
                nl--;
            }else{
                ct=nextTime(qu, qp);
            }
        }
        return ct;
    }
    private int nextTime(PriorityQueue<int[]> qu, PriorityQueue<int[]> qp){
        if(qp.isEmpty())return qu.peek()[5];
        else if(qu.isEmpty())return qp.peek()[5];
        else return Math.min(qu.peek()[5], qp.peek()[5]);
    }
    private int least(int[] o1, int[] o2){
        int v1=o1[0]+o1[2], v2=o2[0]+o2[2];
        if(v1!=v2) return v2-v1;
        return o2[4]-o1[4];
    }
    private int waiting(int[] o1, int[] o2){
        return o1[5]-o2[5];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2532_TimeToCrossABridgeTest.java`](../../../../../../test/java/leetcode/heaps/lc_2532_time_to_cross_a_bridge/java/Solution2532_TimeToCrossABridgeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
