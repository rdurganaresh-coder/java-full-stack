<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1642 — Furthest Building You Can Reach

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1642** | 🟡 Medium | Array, Greedy, Heap (Priority Queue) | [`Solution1642_FurthestBuildingYouCanReach_Approach1.java`](./Solution1642_FurthestBuildingYouCanReach_Approach1.java) · [`Solution1642_FurthestBuildingYouCanReach_Approach2.java`](./Solution1642_FurthestBuildingYouCanReach_Approach2.java) | [Open Problem](https://leetcode.com/problems/furthest-building-you-can-reach/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `heights` representing the heights of buildings, some `bricks`, and some `ladders`.

You start your journey from building `0` and move to the next building by possibly using bricks or ladders.

While moving from building `i` to building `i+1` (**0-indexed**),

  * If the current building's height is **greater than or equal** to the next building's height, you do **not** need a ladder or bricks.
  * If the current building's height is **less than** the next building's height, you can either use **one ladder** or `(h[i+1] - h[i])` **bricks**.



_Return the furthest building index (0-indexed) you can reach if you use the given ladders and bricks optimally._

**Example 1:**

![](./images/lc_1642_furthest_building_you_can_reach_img1.gif)
    
    
    **Input:** heights = [4,2,7,6,9,14,12], bricks = 5, ladders = 1
    **Output:** 4
    **Explanation:** Starting at building 0, you can follow these steps:
    - Go to building 1 without using ladders nor bricks since 4 >= 2.
    - Go to building 2 using 5 bricks. You must use either bricks or ladders because 2 < 7.
    - Go to building 3 without using ladders nor bricks since 7 >= 6.
    - Go to building 4 using your only ladder. You must use either bricks or ladders because 6 < 9.
    It is impossible to go beyond building 4 because you do not have any more bricks or ladders.
    

**Example 2:**
    
    
    **Input:** heights = [4,12,2,7,3,18,20,3,19], bricks = 10, ladders = 2
    **Output:** 7
    

**Example 3:**
    
    
    **Input:** heights = [14,3,19,3], bricks = 17, ladders = 0
    **Output:** 3
    

**Constraints:**

  * `1 <= heights.length <= 10^5`
  * `1 <= heights[i] <= 10^6`
  * `0 <= bricks <= 10^9`
  * `0 <= ladders <= heights.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Why DP fails here ! Greedy Approach - Min Heap — [`Solution1642_FurthestBuildingYouCanReach_Approach1.java`](./Solution1642_FurthestBuildingYouCanReach_Approach1.java)

#### 📝 Explanation

**Approach**

If you are the DP lover, you might be co-relating this problem with knapsack like we have two choice either we can use ladder or we can use bricks.
And some of you might have started writing recursion and when you went for memoization you got to know that you will need 3D DP for sure. But the size is so large that you will get `Memory Limit Exceeded`. Although I am sharing code for this just for your info.

It will give TLE. Because we haven't done memoization. Let's do memoization

Although I have checked the input size that it would give me Memory Limit, I thought of giving it a try.

And yes, I got `Memory Limit Exceeded` .

So Now you need to remember one thing for rest of your life

Here it's not like I have choice either I can pick ladder or brick, I also need to make sure I reach the maximum index.

So let's say you have to climb 8 and 2, and you have 5 bricks and 1 ladder.

What will you do ?
Obviously you will try to climb the highest using ladder else you will waste too many bricks.

Now here comes the best part
How will you manage this, like for the highest climb you are using ladders and for other you are using bricks.

1. First of all as we climb one by one, we will use ladders till we are out of ladders.
2. Now when we have consumed our all ladders, now it's our turn to use bricks. Now let's say previously we have use ladders to climb [4, 10, 6] and now we have to climb 5, so now I know that for 5 I should use ladder, and the previously I have used ladder for 4 I will use brick there.
3. So now ladders will be used to climb [10, 6, 5] and bricks for [4].
4. Now let's say I have to climb 2, then obviously I can't use ladders because they are already being used to climb high. SO I will use bricks here. But let's say I have one 1 brick left then I won't be able to climb further.

Now if you have read all 4 points clearly, you got to know that if the climb is lower or equal to the climb made by ladders then we can use brick.
but if we found high climb where previously we have used ladders for the lower climb, I will use ladders here and bricks there.

So now every time I need to remove minimum so I can use min-heap here of size ladders.

Let's code now

**Complexity**

- Time complexity: O(n*logk) where k = ladders because heap size would always be k.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

Now we have optimised our code and there is no further optimisation I can see

So now I will work on making this code more cleaner.

So let's write clean code for it ( If you have understood previous solution, it won't be hard to figure this out )

Time & Space Complexity would be same as previous.

Now one more thing before I close this post, in above approach we have take heap to store minimum in heap because we will use ladders for maximum.
You can take maximum heap which will store bricks because we want minimum bricks to be used.

Now for beginners, who don't know what is priority queue, you can use an array of size k ( ladders ) and it should be sorted. So that your first element is always minimum. So if you want to insert new element either you can update it at first index and again sort it. But if you know binary search than you can find the position to insert in array and then shift elements so that it is still sorted. ( But I would recommend you read about priority queue, It's not a rocket science. )

That's all from my side ...

Now I've one tip for you guys

If you have come so far, just smile !!

_Explanation source: [original post](https://leetcode.com/problems/furthest-building-you-can-reach/solutions/4739509/)_

```java
import java.util.*;

public class Solution1642_FurthestBuildingYouCanReach_Approach1 {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        int n = heights.length;
        return solve(heights, 0, bricks, ladders);
    }

    public int solve(int[] heights, int i, int bricks, int ladders) {
        if(i == heights.length-1) return i;
        int diff = heights[i+1] - heights[i];
        if(diff > 0) {
            int ans = i;
            if(bricks >= diff) {
                ans = Math.max(ans, solve(heights, i+1, bricks - diff, ladders));
            }
            if(ladders > 0) {
                ans = Math.max(ans, solve(heights, i+1, bricks, ladders-1));
            }
            return ans;
        } else {
            return solve(heights, i+1, bricks, ladders);
        }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1642_FurthestBuildingYouCanReach_Approach2.java`](./Solution1642_FurthestBuildingYouCanReach_Approach2.java)

```java
import java.util.*;

/*            Max Heap Method
  ----------------------------------------*/
public class Solution1642_FurthestBuildingYouCanReach_Approach2 {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int i = 0; i < heights.length - 1; i++) {
            int diff = heights[i + 1] - heights[i];
            
            if (diff <= 0)
                continue;

            bricks -= diff;
            pq.add(diff);

            if(bricks < 0){
                if(ladders == 0)
                    return i;
                ladders -= 1; 
                bricks += pq.poll();   
            }
        }
        return heights.length - 1;
    }
}

/*                Min Heap Method
  -----------------------------------------------*/
class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i < heights.length-1; i++){
            int diff = heights[i + 1] - heights[i];
            if(diff < 0)
                continue;
            pq.add(diff);
            if(pq.size() > ladders)
                bricks -= pq.poll();
            if(bricks < 0)
                return i;        
        }
        return heights.length - 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1642_FurthestBuildingYouCanReach_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1642_furthest_building_you_can_reach/java/Solution1642_FurthestBuildingYouCanReach_Approach1Test.java)
- [`Solution1642_FurthestBuildingYouCanReach_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1642_furthest_building_you_can_reach/java/Solution1642_FurthestBuildingYouCanReach_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
