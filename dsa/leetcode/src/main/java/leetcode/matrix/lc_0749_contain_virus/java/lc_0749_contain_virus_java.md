<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #749 — Contain Virus

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#749** | 🔴 Hard | Array, Depth-First Search, Breadth-First Search, Matrix, Simulation | [`Solution0749_ContainVirus_Approach1.java`](./Solution0749_ContainVirus_Approach1.java) · [`Solution0749_ContainVirus_Approach2.java`](./Solution0749_ContainVirus_Approach2.java) | [Open Problem](https://leetcode.com/problems/contain-virus/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A virus is spreading rapidly, and your task is to quarantine the infected area by installing walls.

The world is modeled as an `m x n` binary grid `isInfected`, where `isInfected[i][j] == 0` represents uninfected cells, and `isInfected[i][j] == 1` represents cells contaminated with the virus. A wall (and only one wall) can be installed between any two **4-directionally** adjacent cells, on the shared boundary.

Every night, the virus spreads to all neighboring cells in all four directions unless blocked by a wall. Resources are limited. Each day, you can install walls around only one region (i.e., the affected area (continuous block of infected cells) that threatens the most uninfected cells the following night). There **will never be a tie**.

Return _the number of walls used to quarantine all the infected regions_. If the world will become fully infected, return the number of walls used.

**Example 1:**

![](./images/lc_0749_contain_virus_img1.jpg)
    
    
    **Input:** isInfected = [[0,1,0,0,0,0,0,1],[0,1,0,0,0,0,0,1],[0,0,0,0,0,0,0,1],[0,0,0,0,0,0,0,0]]
    **Output:** 10
    **Explanation:** There are 2 contaminated regions.
    On the first day, add 5 walls to quarantine the viral region on the left. The board after the virus spreads is:
    ![](./images/lc_0749_contain_virus_img2.jpg)
    On the second day, add 5 walls to quarantine the viral region on the right. The virus is fully contained.
    ![](./images/lc_0749_contain_virus_img3.jpg)
    

**Example 2:**

![](./images/lc_0749_contain_virus_img4.jpg)
    
    
    **Input:** isInfected = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** 4
    **Explanation:** Even though there is only one cell saved, there are 4 walls built.
    Notice that walls are only built on the shared boundary of two different cells.
    

**Example 3:**
    
    
    **Input:** isInfected = [[1,1,1,0,0,0,0,0,0],[1,0,1,0,1,1,1,1,1],[1,1,1,0,0,0,0,0,0]]
    **Output:** 13
    **Explanation:** The region on the left only builds two new walls.
    

**Constraints:**

  * `m == isInfected.length`
  * `n == isInfected[i].length`
  * `1 <= m, n <= 50`
  * `isInfected[i][j]` is either `0` or `1`.
  * There is always a contiguous viral region throughout the described process that will **infect strictly more uncontaminated squares** in the next round.

---

## ☕ Java Solutions

### 💡 Approach 1: Solved LeetCode Hard – Contain Virus | DFS + Simulation Approach — [`Solution0749_ContainVirus_Approach1.java`](./Solution0749_ContainVirus_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
 - The virus spreads day by day.

 - On each day, multiple infected regions may exist.

 - We can build walls around only one region per day.

- To minimize total spread, we must quarantine the region that threatens the maximum number of uninfected cells.

- After quarantining that region, the virus from the remaining regions spreads.

- Repeat this process until no further infection is possible.

**Approach**

<!-- Describe your approach to solving the problem. -->
 - Use a while(true) loop to simulate each day.

   **For each day:**

   - Create a visited matrix.

   - Traverse the grid.

   - For every unvisited infected cell (1), perform DFS to:

   - Collect all cells of that component.

   - Count the number of walls required to quarantine it.

   - Find all uninfected neighboring cells it can infect (threatened cells).

   **Store:**

   - List of components.

   - List of threatened cells for each component.

   - Walls required for each component.

 - If no components exist → break.

- Find the component that threatens the maximum number of cells.

- If no component can spread further → break.

 - Add the required walls of that component to the answer.

 - Mark its cells as -1 (quarantined).

 - Spread the virus from all other components by infecting their threatened cells.

- Continue the simulation.

**To avoid duplicate counting of threatened cells, each cell is encoded as**

    cell = r * n + c

   and stored inside a Set<Integer>.
***
**Complexity**

 - Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O((m * n)^2)

  In the worst case, we scan the entire grid for multiple simulation rounds.

 - Space Complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
      O(m × n)

For visited matrix and storing components/threat sets.

_Explanation source: [original post](https://leetcode.com/problems/contain-virus/solutions/7607728/)_

```java
import java.util.*;

public class Solution0749_ContainVirus_Approach1 {
    int ans=0;
    int [] dr={-1,1,0,0};
    int[] dc={0,0,-1,1};
    int m;
    int n;
    public int containVirus(int[][] isIn) {

        this.m=isIn.length;
        this.n=isIn[0].length;
        while(true){
            boolean [][] visited=new boolean[m][n];
            List<Set<Integer>> components=new ArrayList<>();
            List<Set<Integer>> threats=new ArrayList<>();
            List<Integer> walls=new ArrayList<>();
            for(int i=0;i<m;i++){
                    for(int j=0;j<n;j++){
                        if(!visited[i][j]&& isIn[i][j]==1){
                            Set<Integer> set=new HashSet<>();
                            
                            dfs(i,j,visited,isIn,set);// collect the components
                            components.add(set);
                            walls.add(Walls(set,isIn));// get number of walls need to block them
                            Set<Integer> aff=futureAffect(set,isIn);//get the area they would affect in future
                            threats.add(aff);
                        }
                    }
                }
                if(components.size()==0) break;// no components are there (all blocked)
                int ind=-1;
                int count=0;

                for(int i=0;i<threats.size();i++){
                    Set<Integer> threat=threats.get(i);
                    if(count<threat.size()){
                        count=threat.size();
                        ind=i;
                    }

                }  
                if(count==0) break; // the surroundings of the blocked area (area which has more threats)has no unaffected area (all are affected or blocked)
                
                ans+=walls.get(ind);// add the walls of the area which will affect more

                for(int area:components.get(ind)){
                int nr=area/n;
                int nc=area%n;
                    isIn[nr][nc]=-1; 
                }// block the area which affects more with -1 so we wont use this component again

                for(int i=0;i<threats.size();i++){
                    if(i==ind) continue;
                    Set<Integer> threat=threats.get(i);
                    for(int area:threat){
                        int nr=area/n;
                        int nc=area%n;
                        isIn[nr][nc]=1; 
                    }
                }// make the virus spread 
                
        
        }
       

    return ans;

        
    }

    public int Walls(Set<Integer> set,int[][] isIn){
       int w=0;

       for(int cell:set){
          int r=cell/n;
          int c=cell%n;
           for(int i=0;i<4;i++){
              int nr=r+dr[i];
              int nc=c+dc[i];

              if(nr>=0&&nr<m&&nc>=0&&nc<n&&isIn[nr][nc]==0){
                w++;
              }
           }
       } 
       return w;
    }

    public Set<Integer> futureAffect(Set<Integer> set,int[][] isIn){
    
     Set<Integer> affect=new HashSet<>();
       for(int cell:set){
          int r=cell/n;
          int c=cell%n;
           for(int i=0;i<4;i++){
              int nr=r+dr[i];
              int nc=c+dc[i];

              if(nr>=0&&nr<m&&nc>=0&&nc<n&&isIn[nr][nc]==0){
                 affect.add(nr*n+nc);
              }
           }
       } 
       return affect;
    }

    public void dfs(int i,int j, boolean [][] visited,int[][] isIn, Set<Integer> set){
            visited[i][j]=true;
            set.add(i*n+j);
             for(int r=0;r<4;r++){
                int nr=i+dr[r];
                int nc=j+dc[r];
                if(nr>=0&&nr<m&&nc>=0&&nc<n&&!visited[nr][nc]&&isIn[nr][nc]==1){
                    dfs(nr,nc,visited,isIn,set);
                }
             }        
    }

    
}
```

### 💡 Approach 2: Tedious Question, but Clear Explanation with Visualized Example — [`Solution0749_ContainVirus_Approach2.java`](./Solution0749_ContainVirus_Approach2.java)

#### 📝 Explanation

**Approach: Simulate Virus Regions with Quarantine, Infection, and Merging**

This problem can be solved by directly simulating the spread of the virus day by day.

At the beginning of each day:

1. Find the virus region that threatens the largest number of healthy cells.
2. Build walls around that region and quarantine it.
3. Allow every other virus region to infect its neighboring healthy cells.
4. Merge virus regions that become connected after spreading.

The important detail is that virus regions must be merged after every round. Two previously separate regions may infect neighboring cells and become one connected region.

---

**Modeling the Grid**

Each cell has one of three states:

A quarantined cell remains infected, but it can no longer spread the virus.

Each active connected component of infected cells is represented by a `Virus` object:

The `area` set stores all cells belonging to that virus region.

Instead of storing coordinates as `int[]`, each coordinate is encoded as one integer:

It can later be decoded using:

Using integers makes cells easier to store in `HashSet` and `HashMap`.

---

**Controller Design**

The solution separates the virus data from the simulation logic.

The `Virus` class only stores the cells belonging to one region, while `VirusController` manages:

* The grid
* All active virus regions
* The relationship between cells and regions
* Wall construction
* Virus spreading
* Region merging

The following map allows us to quickly find which region owns an infected cell:

This becomes especially useful when two regions become adjacent and need to be merged.

---

**Step 1: Initialize Virus Regions**

Before starting the simulation, we use DFS to find every connected component of infected cells.

For each infected cell that has not already been assigned to a region:

1. Create a new `Virus`.
2. Run DFS from that cell.
3. Add every connected infected cell to the virus region.
4. Record the region in `cellToVirusBlock`.

After initialization, `virusBlocks` contains all active virus regions.

---

**Step 2: Find the Most Dangerous Region**

For each virus region, we calculate how many distinct healthy cells it could infect during the next round.

A healthy cell must only be counted once, even when it is adjacent to multiple infected cells. Therefore, a `HashSet` is used:

The region with the largest threatened area is quarantined.

---

**Step 3: Build Walls**

For the selected virus region, we build one wall for every boundary between an infected cell and a healthy cell.

This is different from counting threatened cells.

A single healthy cell may touch multiple infected cells:

The healthy cell is only one threatened cell, but it requires two walls because it shares two edges with the infected region.

Therefore, `buildWall` counts infected-to-healthy edges rather than distinct healthy cells.

After counting the walls, every cell in the selected region is marked as quarantined:

The quarantined region is then removed from `virusBlocks`, so it will no longer participate in future infection rounds.

---

**Step 4: Spread the Remaining Virus Regions**

Every non-quarantined region infects all adjacent healthy cells.

New cells are collected separately because modifying `virus.area` while iterating over it would cause a `ConcurrentModificationException`.

The regions are processed sequentially, although the infection conceptually happens simultaneously.

When two regions threaten the same healthy cell, the first processed region claims that cell. The regions will then become adjacent and will be combined during the merge phase.

---

**Step 5: Merge Connected Virus Regions**

After spreading, two regions that were previously separate may now be connected.

For example:

The two original regions must now be treated as one virus region.

We can view every `Virus` object as a node in another graph. Two virus objects are neighbors when cells from the two regions are adjacent in the grid.

DFS is then used on this region graph to find every group of connected virus objects:

All regions in the same connected group are merged into one representative region:

Updating `cellToVirusBlock` is essential. After merging, every cell must point to the surviving representative region.

---

**Complete Simulation**

Each round follows the same order:

The order matters.

In particular, merging must happen after infection because spreading may create new connections between regions.

---

**Correctness Argument**

We maintain the following invariant:

> At the beginning of every round, each active connected component of infected cells is represented by exactly one `Virus` object.

**Initialization**

DFS finds every connected component of infected cells and creates one `Virus` object for each component. Therefore, the invariant is true before the first round.

**Quarantine**

The algorithm calculates the number of distinct healthy cells threatened by every region and selects the region with the largest threatened area, exactly as required by the problem.

For every infected-to-healthy boundary edge of that region, one wall is added. The region is then marked as quarantined and removed from the active region list, so it cannot spread again.

**Infection**

Every remaining active infected cell infects each adjacent healthy cell. Therefore, all cells that should become infected during the round are infected.

No cell outside the four-directional neighborhood of an active infected cell is changed.

**Merging**

After spreading, regions that are connected through infected cells belong to the same connected component. The region-level DFS finds all such connected regions, and `merge` combines their cells into one `Virus` object.

Therefore, the invariant is restored before the next round.

By induction, every simulation round behaves exactly according to the problem rules. Consequently, the accumulated wall count is the number of walls required to contain the virus.

---

**Example**

Input:

Initial state:

First day state, quarantine -> infect -> merge:

Second day state:

Third day state:

---

**Complexity Analysis**

Let:

be the total number of cells.

During one round, the algorithm may scan all active infected cells several times to:

* Calculate threatened areas
* Build walls
* Spread the virus
* Find neighboring regions
* Merge connected regions

Therefore, one round takes `O(N)` time.

At least one virus region is quarantined during each round. In the worst case, there may be `O(N)` rounds.

The space is used by the grid, virus regions, cell-to-region map, DFS sets, and newly infected cell sets.

_Explanation source: [original post](https://leetcode.com/problems/contain-virus/solutions/8415139/)_

```java
import java.util.*;

public class Solution0749_ContainVirus_Approach2 {
    public void init() {
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int cell = encode(i, j);
    
                if (infection[i][j] == INFECTED
                        && !cellToVirusBlock.containsKey(cell)) {
                    Virus virus = new Virus(ID++);
                    dfs(i, j, virus);
                virusBlocks.add(virus);
                }
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0749_ContainVirus_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0749_contain_virus/java/Solution0749_ContainVirus_Approach1Test.java)
- [`Solution0749_ContainVirus_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0749_contain_virus/java/Solution0749_ContainVirus_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
