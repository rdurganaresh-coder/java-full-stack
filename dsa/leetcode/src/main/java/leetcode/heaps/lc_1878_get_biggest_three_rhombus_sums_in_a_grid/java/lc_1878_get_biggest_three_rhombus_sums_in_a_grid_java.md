<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1878 — Get Biggest Three Rhombus Sums in a Grid

### *Heaps & Priority Queues · Array, Math, Sorting, Heap (Priority Queue), Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1878** | 🟡 Medium | Array, Math, Sorting, Heap (Priority Queue), Matrix, Prefix Sum | [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1.java`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1.java) · [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2.java`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2.java) · [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3.java`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/get-biggest-three-rhombus-sums-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid`​​​.

A **rhombus sum** is the sum of the elements that form **the** **border** of a regular rhombus shape in `grid`​​​. The rhombus must have the shape of a square rotated 45 degrees with each of the corners centered in a grid cell. Below is an image of four valid rhombus shapes with the corresponding colored cells that should be included in each **rhombus sum** :

![](./images/lc_1878_get_biggest_three_rhombus_sums_in_a_grid_img1.png)

Note that the rhombus can have an area of 0, which is depicted by the purple rhombus in the bottom right corner.

Return _the biggest three**distinct rhombus sums** in the _`grid` _in**descending order**_ _. If there are less than three distinct values, return all of them_.

**Example 1:**

![](./images/lc_1878_get_biggest_three_rhombus_sums_in_a_grid_img2.png)
    
    
    **Input:** grid = [[3,4,5,1,3],[3,3,4,2,3],[20,30,200,40,10],[1,5,5,4,1],[4,3,2,2,5]]
    **Output:** [228,216,211]
    **Explanation:** The rhombus shapes for the three biggest distinct rhombus sums are depicted above.
    - Blue: 20 + 3 + 200 + 5 = 228
    - Red: 200 + 2 + 10 + 4 = 216
    - Green: 5 + 200 + 4 + 2 = 211
    

**Example 2:**

![](./images/lc_1878_get_biggest_three_rhombus_sums_in_a_grid_img3.png)
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [20,9,8]
    **Explanation:** The rhombus shapes for the three biggest distinct rhombus sums are depicted above.
    - Blue: 4 + 2 + 6 + 8 = 20
    - Red: 9 (area 0 rhombus in the bottom right corner)
    - Green: 8 (area 0 rhombus in the bottom middle)
    

**Example 3:**
    
    
    **Input:** grid = [[7,7,7]]
    **Output:** [7]
    **Explanation:** All three possible rhombus sums are the same, so return [7].
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `1 <= grid[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1.java`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1.java)

```java
import java.util.*;

class Answer {

    int[] ans;

    public Answer() {
        ans = new int[3];
    }

    void put(int x) {
        if (x > ans[0]) {
            ans[2] = ans[1];
            ans[1] = ans[0];
            ans[0] = x;
        } else if (x != ans[0] && x > ans[1]) {
            ans[2] = ans[1];
            ans[1] = x;
        } else if (x != ans[0] && x != ans[1] && x > ans[2]) {
            ans[2] = x;
        }
    }

    List<Integer> get() {
        List<Integer> ret = new ArrayList<>();
        for (int num : ans) {
            if (num != 0) {
                ret.add(num);
            }
        }
        return ret;
    }
}

public class Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1 {

    public int[] getBiggestThree(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] sum1 = new int[m + 1][n + 2];
        int[][] sum2 = new int[m + 1][n + 2];

        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                sum1[i][j] = sum1[i - 1][j - 1] + grid[i - 1][j - 1];
                sum2[i][j] = sum2[i - 1][j + 1] + grid[i - 1][j - 1];
            }
        }

        Answer ans = new Answer();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // a single cell is also a rhombus
                ans.put(grid[i][j]);
                for (int k = i + 2; k < m; k += 2) {
                    int ux = i;
                    int uy = j;
                    int dx = k;
                    int dy = j;
                    int lx = (i + k) / 2;
                    int ly = j - (k - i) / 2;
                    int rx = (i + k) / 2;
                    int ry = j + (k - i) / 2;
                    if (ly < 0 || ry >= n) {
                        break;
                    }
                    int sum =
                        (sum2[lx + 1][ly + 1] - sum2[ux][uy + 2]) +
                        (sum1[rx + 1][ry + 1] - sum1[ux][uy]) +
                        (sum1[dx + 1][dy + 1] - sum1[lx][ly]) +
                        (sum2[dx + 1][dy + 1] - sum2[rx][ry + 2]) -
                        (grid[ux][uy] +
                            grid[dx][dy] +
                            grid[lx][ly] +
                            grid[rx][ry]);
                    ans.put(sum);
                }
            }
        }

        List<Integer> resultList = ans.get();
        int[] result = new int[resultList.size()];
        for (int i = 0; i < resultList.size(); i++) {
            result[i] = resultList.get(i);
        }
        return result;
    }
}
```

### 💡 Approach 2: Enumerate All Rhombus Borders with Diagonal Traversal — [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2.java`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2.java)

#### 📝 Explanation

**Intuition**

A rhombus in the grid can be defined by a center cell and a radius k. The four corners of the rhombus are at distance k in the vertical and horizontal directions from the center. When k = 0, the rhombus is simply a single cell.

To compute rhombus sums, we iterate over every possible center in the grid and expand the radius as long as the rhombus stays inside the grid. For each valid rhombus, we sum only the border elements by traversing the four diagonal edges of the rhombus.

To keep only distinct sums and easily extract the largest values, we store all rhombus sums in a set. Finally, we take the largest three values from the set.

**Approach**

1. Let m and n be the number of rows and columns.
2. Use a set to store distinct rhombus sums.
3. Iterate through every cell (i, j) as the center of the rhombus.
4. Insert the radius 0 rhombus (single cell).
5. Expand radius k from 1 until the rhombus goes out of bounds.
6. For each radius:

   * Traverse the four borders:

     * Top to right
     * Right to bottom
     * Bottom to left
     * Left to top
   * Add the border elements to compute the rhombus sum.
7. Insert the sum into the set.
8. After processing all rhombuses, extract the largest three distinct values from the set.

**Complexity**

Time complexity:
O(m * n * min(m,n)^2)

Space complexity:
O(K) where K is the number of distinct rhombus sums stored in the set.

**Dry Run**

Example:

grid =

1 2 3
4 5 6
7 8 9

Center = (1,1)
Radius = 1

Cells on border:
Top = (0,1) -> 2
Right = (1,2) -> 6
Bottom = (2,1) -> 8
Left = (1,0) -> 4

Rhombus Sum =

2 + 6 + 8 + 4 = 20

All radius 0 rhombuses:

1,2,3,4,5,6,7,8,9

Distinct sums collected:

{1,2,3,4,5,6,7,8,9,20}

Largest three:

[20, 9, 8]

_Explanation source: [original post](https://leetcode.com/problems/get-biggest-three-rhombus-sums-in-a-grid/solutions/7650974/)_

```java
import java.util.*;

public class Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2 {
    public int[] getBiggestThree(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        TreeSet<Integer> set = new TreeSet<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){

                set.add(grid[i][j]);

                for(int k=1;;k++){
                    if(i-k<0 || i+k>=m || j-k<0 || j+k>=n) break;

                    int sum = 0;

                    int r=i-k, c=j;
                    for(int t=0;t<k;t++) sum += grid[r+t][c+t];

                    r=i; c=j+k;
                    for(int t=0;t<k;t++) sum += grid[r+t][c-t];

                    r=i+k; c=j;
                    for(int t=0;t<k;t++) sum += grid[r-t][c-t];

                    r=i; c=j-k;
                    for(int t=0;t<k;t++) sum += grid[r-t][c+t];

                    set.add(sum);
                }
            }
        }

        int size = Math.min(3, set.size());
        int[] ans = new int[size];

        for(int i=size-1;i>=0;i--){
            ans[i] = set.pollLast();
        }

        return ans;
    }
}
```

### 💡 Approach 3: 1878. Get Biggest Three Rhombus Sums in a Grid in JAVA || Brute force — [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3.java`](./Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3.java)

#### 📝 Explanation

**Intuition**

generate all Rhombuses as the given constraints are small, Even an $$O(n^3)$$ solution gets accepted

**Approach**

1. Go to each index in the grid and calculate sum for all the possible sizes of Rhombuses.
2. store all these sizes in a treeset.
3. return top `3` elements in the treeset if the treeset's size $$\ge$$ 3. else return all the elements in the treeset.

**Complexity**

- Time complexity:
$$O(n^3)$$

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/get-biggest-three-rhombus-sums-in-a-grid/solutions/7650972/)_

```java
import java.util.*;

public class Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3 {
    public int[] getBiggestThree(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        TreeSet<Integer> ts=new TreeSet<>((a,b)->Integer.compare(b,a));
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                ts.add(grid[i][j]);
                for(int size=1;size<=Math.min(m,n);size++){
                    int sum=0;
                    boolean valid=true;
                    int x1=i,y1=j,x2=i,y2=j;
                    int dir1=-1,dir2=1;
                    int temp=0;
                    while(temp<=2*size){
                        if(Math.min(x1,x2)<0||Math.max(x1,x2)>=m||Math.min(y1,y2)<0||Math.max(y1,y2)>=n){
                            valid=false;
                            break;
                        }
                        if(x1==x2&&y1==y2){
                            sum+=grid[x1][y1];
                        }else{
                            sum+=grid[x1][y1];
                            sum+=grid[x2][y2];
                        }
                        if(temp==size){
                            dir2=dir2*dir1;
                            dir1=dir2*dir1;
                        }
                        x1--;
                        x2--;
                        y1=y1+dir1;
                        y2=y2+dir2;
                        temp++;
                    }
                    if(valid){
                        ts.add(sum);
                    }
                }
            }
        }
        List<Integer> lst=new ArrayList<>();
        while(!ts.isEmpty()&&lst.size()<3){
            lst.add(ts.getFirst());
            ts.removeFirst();
        }
        return lst.stream().mapToInt(Integer::intValue).toArray();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1878_get_biggest_three_rhombus_sums_in_a_grid/java/Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach1Test.java)
- [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1878_get_biggest_three_rhombus_sums_in_a_grid/java/Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach2Test.java)
- [`Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1878_get_biggest_three_rhombus_sums_in_a_grid/java/Solution1878_GetBiggestThreeRhombusSumsInAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
