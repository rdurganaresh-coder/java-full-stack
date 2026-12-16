<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1691 — Maximum Height by Stacking Cuboids

### *Dynamic Programming · Array, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1691** | 🔴 Hard | Array, Dynamic Programming, Sorting | [`Solution1691_MaximumHeightByStackingCuboids_Approach1.java`](./Solution1691_MaximumHeightByStackingCuboids_Approach1.java) · [`Solution1691_MaximumHeightByStackingCuboids_Approach2.java`](./Solution1691_MaximumHeightByStackingCuboids_Approach2.java) · [`Solution1691_MaximumHeightByStackingCuboids_Approach3.java`](./Solution1691_MaximumHeightByStackingCuboids_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-height-by-stacking-cuboids/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `n` `cuboids` where the dimensions of the `i^th` cuboid is `cuboids[i] = [width_i, length_i, height_i]` (**0-indexed**). Choose a **subset** of `cuboids` and place them on each other.

You can place cuboid `i` on cuboid `j` if `width_i <= width_j` and `length_i <= length_j` and `height_i <= height_j`. You can rearrange any cuboid's dimensions by rotating it to put it on another cuboid.

Return _the**maximum height** of the stacked_ `cuboids`.

**Example 1:**

**![](./images/lc_1691_maximum_height_by_stacking_cuboids_img1.jpg)**
    
    
    **Input:** cuboids = [[50,45,20],[95,37,53],[45,23,12]]
    **Output:** 190
    **Explanation:**
    Cuboid 1 is placed on the bottom with the 53x37 side facing down with height 95.
    Cuboid 0 is placed next with the 45x20 side facing down with height 50.
    Cuboid 2 is placed next with the 23x12 side facing down with height 45.
    The total height is 95 + 50 + 45 = 190.
    

**Example 2:**
    
    
    **Input:** cuboids = [[38,25,45],[76,35,3]]
    **Output:** 76
    **Explanation:**
    You can't place any of the cuboids on the other.
    We choose cuboid 1 and rotate it so that the 35x3 side is facing down and its height is 76.
    

**Example 3:**
    
    
    **Input:** cuboids = [[7,11,17],[7,17,11],[11,7,17],[11,17,7],[17,7,11],[17,11,7]]
    **Output:** 102
    **Explanation:**
    After rearranging the cuboids, you can see that all cuboids have the same dimension.
    You can place the 11x7 side down on all cuboids so their heights are 17.
    The maximum height of stacked cuboids is 6 * 17 = 102.
    

**Constraints:**

  * `n == cuboids.length`
  * `1 <= n <= 100`
  * `1 <= width_i, length_i, height_i <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 1691. Maximum Height by Stacking Cuboids | Intuition + Approach | Java — [`Solution1691_MaximumHeightByStackingCuboids_Approach1.java`](./Solution1691_MaximumHeightByStackingCuboids_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given several cuboids, and each cuboid has 3 dimensions: width, length, and height. We are allowed to rotate any cuboid — that means we can rearrange the dimensions in any order. So, a cuboid [50, 45, 20] can be treated as [20, 45, 50], or any other permutation.

We are allowed to choose any subset of cuboids and stack them on each other — but with a rule:
For one cuboid to be placed on top of another, all three dimensions of the top one must be less than or equal to those of the bottom one.

So how can we figure out which cuboids can go on top of which? Let’s observe a pattern:

Let’s say we have these three cuboids (after sorting individual dimensions):

- A: [12, 23, 45]
- B: [20, 45, 50]
- C: [37, 53, 95]

Now clearly:
- A can go on B (all dimensions of A ≤ B)
- B can go on C (again, all dimensions ≤)

So a valid stack would be: C → B → A.

Now look closer — what we’re really doing is:
- Picking an order of cuboids such that each one is no bigger than the one below it in all dimensions.
- And among all such orders, we want the maximum total height.

This is very similar to how we pick elements in a sequence where each next item follows some condition relative to the previous one.

If we treat each cuboid like a “step” and want to choose some of them in order such that each step fits on the previous one, we’re essentially forming a chain of compatible cuboids — and maximizing the total height of that chain.

That’s when it clicks — this problem has the same structure as the Longest Increasing Subsequence (LIS), just extended to 3 dimensions and total height instead of length.
Doesn't it sound similar, and more like medium now.
Huh! Isn't it cool that they made 3D version of LIS so that we can feel our brain engine hot without cooling chamber.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort Each Cuboid’s Dimensions Individually
- Since we can rotate each cuboid, we sort its dimensions so that the smallest is first and largest is last.
  For example, [50, 45, 20] → [20, 45, 50].

2. Sort All Cuboids
- Once each cuboid is normalized, we sort the entire list in descending order of dimensions — so bigger cuboids come first. This helps us process possible base cuboids before the ones that could go on top.

3. Use Dynamic Programming to Build the Best Stack
Let’s define:
- dp[i] = maximum height of stack ending at cuboid i.
  For each cuboid i, we:
- Set dp[i] = height of cuboid[i] (base case: it's standing alone).
- Look back at all cuboids j < i:
   If cuboid i can be placed on cuboid j (i.e., all dimensions are ≤), we update:
    dp[i] = max(dp[i], dp[j] + height of cuboid[i])

4. Return the Maximum Value in dp[]
- This will be the maximum height we can achieve by stacking a compatible sequence of cuboids.

Hope you get it, let me know if i have missed something.

**Complexity**

- Time complexity: O(N^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-height-by-stacking-cuboids/solutions/6968659/)_

```java
import java.util.*;

public class Solution1691_MaximumHeightByStackingCuboids_Approach1 {
    public int maxHeight(int[][] cuboids) {
        int n=cuboids.length;
        //as per given qeustion we can rearrange then dimensions of a particular cuboid
        //Step 1:sort dimensions of each cuboid so that we can rotate them freely
        for (int[] cuboid : cuboids) {
            Arrays.sort(cuboid); // sort dimensions of each cuboid
        }
        //since we have to put cuboid stack in a manner that below is bigger in every side of cuboid above it
        //Step 2:sort cuboids based on dimensions for LIS
        Arrays.sort(cuboids, (a,b)->{
            if (a[0] != b[0]) return b[0] - a[0];
            if (a[1] != b[1]) return b[1] - a[1];
            return b[2]-a[2];
        });
        //this matches with behaviour of Longest Increasing Subsequence where we have to find longest subsequence which is increasing, but the case is we have to 3D in place of 1D now
        // Step 3: Apply LIS in 3D based on conditions
        int[] dp=new int[n];
        int max=0;

        for(int i=0; i<n; i++){
            dp[i] = cuboids[i][2]; //at least we can place cuboid i alone:default set if can't change later
            for(int j=0; j<i; j++){
                if (canPlace(cuboids[i], cuboids[j])) {
                    dp[i]=Math.max(dp[i], dp[j]+cuboids[i][2]);
                }
            }
            max = Math.max(max, dp[i]);
        }

        return max;
    }

    //chheck if 'a' can be placed on 'b'
    private boolean canPlace(int[] a, int[] b) {
        return a[0]<=b[0] && a[1]<=b[1] && a[2]<=b[2];
    }
}
```

### 💡 Approach 2: The best I can prove (Took myself serious time to do so)  — [`Solution1691_MaximumHeightByStackingCuboids_Approach2.java`](./Solution1691_MaximumHeightByStackingCuboids_Approach2.java)

```java
import java.util.*;

/**
Key Observation for solving the problem:
1.  If cuboid A is stackable on cuboid B in some arbitirary arangement
    Say (a1, a2, a3) and (b1, b2, b3)
    Then if we arrange both cuboids such that their dimensions are in sorted order
    -> (as, am, al) and (bs, bm, bl), they will be still stackable.

    Proof: 
        Given: A is stackable on B
            Meaning, a1 <= b1, a2 <= b2 and a3 <= b3.
        To Proove : Sorted arrangement of A is still stackable on sorted arrangment of B.
            Meaning, as <= bs, am <= bm and al <= bl.

        Lets Go !
        1. Prooving that as <= bs
            as = Min(a1, a2, a3)
            bs = Min(b1, b2, b3)
            Since for every number x in A, there is a corresponding number y in B,
            such that x <= y.
            So for the smallest number in A, as, there should be a corresponding 
            gte number in B.
            So what about rest of the numbers in B, can they be smaller than as ?
            No, this is because am and al are gte than as, and rest of the two numbers
            in B are both gte than am and al respectively. So they are also gte than as. 

            This prooves that the smallest number in A, as <= bs, smallest in B
        2. Prooving that al <= bl
            al = Max(a1, a2, a3)
            bl = Max(b1, b2, b3)
            For the greatest number in A, there should be a gte number in B. 
            This ensures that there is some number in B, y >= al.
            Then this is obvious that, the greatest number in b, bl >= al.

        3. Prooving that am <= bm
            There are two numbers in A, which are gte am, i.e, am and al.
            am has corresponding number x in B, such that x >= am
            al has a corressponding number y in B, such that y >= al
            This means, that out of 3 numbers in B, there are atleast two numbers
            which are gte to am. The third number in B, say z.
            if z is not gte to am, then sorting xyz will keep z at first, 
            making x or y mid, meaning bm >= am.
            if z it gte to am, then every number in B is gte am. 
            Meaning bm >= am.
*/

public class Solution1691_MaximumHeightByStackingCuboids_Approach2 {
    public int maxHeight(int[][] cuboids) {
        // rearrange each cuboid such that their dimensions are sorted
        int n = cuboids.length;
        for(int i=0; i < n; i++){
            Arrays.sort(cuboids[i]);
        }
        // This is because we want to maximize total height.
        // We will keep height as the largest dimension of each cuboid
        // This also reduces the search space of the problem (as we don't have to try different orientations)
        // Also this doesn't change stackability of two cuboids

        // Now sort cuboids based on each dimension
        Arrays.sort(cuboids, (a, b) -> {
            if(a[0] != b[0]){
                return Integer.compare(b[0], a[0]);
            }
            if(a[1] != b[1]){
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(b[2], a[2]);
        });
        // After doing this, we know that for i < j, 
        // j may or may not be stackable on i, 
        // but we are sure that i cannot be stacked on j.
        // as one of the dimension on of i is greater than that of j 

        // rest is LIS

        int[] dp = new int[n];
        int ans = 0;
        for(int i=n-1; i >= 0; i--){
            dp[i] = cuboids[i][2];
            for(int j=i+1; j < n; j++){
                if( (cuboids[j][0] <= cuboids[i][0])
                && (cuboids[j][1] <= cuboids[i][1]) 
                && (cuboids[j][2] <= cuboids[i][2])){
                    dp[i] = Math.max(dp[i], cuboids[i][2] + dp[j]);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}
```

### 💡 Approach 3: 2/10/26 - Sorting + DP — [`Solution1691_MaximumHeightByStackingCuboids_Approach3.java`](./Solution1691_MaximumHeightByStackingCuboids_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-height-by-stacking-cuboids/solutions/8551695/)_

```java
import java.util.*;

// Why sorting works:
//
// First, we sort the 3 dimensions of every cuboid.
// This gives every cuboid one fixed orientation.
// The dimensions are now ordered from largest to smallest.
//
// This means we don't need to try all 6 rotations of every cuboid.
// If one cuboid can be placed on another, their sorted dimensions
// will also satisfy the same 3-dimensional comparison.
//
// Example:
// [4, 2, 3] -> [4, 3, 2]
// We always use this one representation instead of trying
// [4,2,3], [4,3,2], [2,4,3], etc.
//
// Why sort the cuboids themselves?
//
// We sort cuboids in decreasing order of their dimensions.
// If cuboid A can contain cuboid B, A will appear before B
// in this sorted order.
//
// Example:
// A = [5, 4, 3]
// B = [4, 3, 2]
//
// Since A is larger in every dimension, A comes before B.
//
// Therefore, a valid stack can always be constructed by
// moving from left to right in this sorted array.
//
// We don't need to try every possible ordering of the cuboids.
// The sorting gives us the only order that can contain a valid stack.
//
// We still consider every possible subset using take/skip DP:
//
// Take    -> put the current cuboid on the previous cuboid
// Skip    -> don't use the current cuboid
//
// So:
// Sorting dimensions  -> removes the need to try rotations
// Sorting cuboids     -> removes the need to try permutations
// Take/skip DP        -> considers all possible subsets
public class Solution1691_MaximumHeightByStackingCuboids_Approach3 {
    Integer[][] dp;
    public int maxHeight(int[][] cuboids) {
        int n = cuboids.length;

        dp = new Integer[n+1][n+1];

        for(int i=0;i<n;i++){
            Arrays.sort(cuboids[i]);

            int temp = cuboids[i][0];
            cuboids[i][0] = cuboids[i][2];
            cuboids[i][2] = temp;
        }
        
        Arrays.sort(cuboids,(a,b)->{
            if(a[0] != b[0])
                return b[0] - a[0];
            if(a[1] != b[1])
                return b[1] - a[1];
            return b[2] - a[2];
        });

        return dfs(cuboids,n,-1,0);
    }

    private int dfs(int[][] cuboids,int n,int pI,int i){
        if(i >= n)
            return 0;

        if(dp[pI+1][i] != null)
            return dp[pI+1][i];
        
        int take = 0 , notTake = 0;

        int[] prevA = new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE};
        if(pI != -1)
            prevA = cuboids[pI];
        
        notTake = dfs(cuboids,n,pI,i+1);

        if(prevA[0] >= cuboids[i][0] && prevA[1] >= cuboids[i][1] && prevA[2] >= cuboids[i][2])
            take = cuboids[i][0] + dfs(cuboids,n,i,i+1);
        
        return dp[pI+1][i] = Math.max(take,notTake);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1691_MaximumHeightByStackingCuboids_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1691_maximum_height_by_stacking_cuboids/java/Solution1691_MaximumHeightByStackingCuboids_Approach1Test.java)
- [`Solution1691_MaximumHeightByStackingCuboids_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1691_maximum_height_by_stacking_cuboids/java/Solution1691_MaximumHeightByStackingCuboids_Approach2Test.java)
- [`Solution1691_MaximumHeightByStackingCuboids_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1691_maximum_height_by_stacking_cuboids/java/Solution1691_MaximumHeightByStackingCuboids_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
