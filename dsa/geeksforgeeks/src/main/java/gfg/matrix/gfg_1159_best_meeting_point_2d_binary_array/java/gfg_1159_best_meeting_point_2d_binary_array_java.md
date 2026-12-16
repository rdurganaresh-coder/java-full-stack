[← Back to topic](../../matrix_README.md)

# Best Meeting Point 2d Binary Array (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/best-meeting-point-2d-binary-array/](https://www.geeksforgeeks.org/best-meeting-point-2d-binary-array/)

---

You are given a 2D grid of values 0 or 1, where each 1 marks the home of someone in a group. And the group of two or more people wants to meet and minimize the total travel distance. They can meet anywhere means that there might be a home or not.

  * The distance is calculated using Manhattan Distance, where distance(p1, p2) = |p2.x - p1.x| + |p2.y - p1.y|.
  * Find the total distance that needs to be traveled to reach the best meeting point (Total distance traveled is minimum).

**Examples:**
    
    
    Input : grid[][] = {{1, 0, 0, 0, 1}, 
                       {0, 0, 0, 0, 0},
                       {0, 0, 1, 0, 0}};
    Output : 6
    Best meeting point is (0, 2).
    Total distance traveled is 2 + 2 + 2 = 6
    
    Input : grid[3][5] = {{1, 0, 1, 0, 1},
                         {0, 1, 0, 0, 0}, 
                         {0, 1, 1, 0, 0}};
    Output : 11

**Concept :-**

Let the group of people be present at the coordinates _**G : (Gx, Gy), H : (Hx, Hy), J : (Jx, Jy),** and**K : (Kx, Ky)**_.

Let the Best Meeting Point be _**P : (x, y)**_

**Distance** of every point from _**P**_ will be given by,

which can also be written as,

To minimize **D** , we should minimize **Dx** and **Dy.**

  
**Steps :-**

  1. Store all horizontal and vertical positions of all group member. 
  2. Now sort it to find minimum middle position, which will be the best meeting point. 
  3. Find the distance of all members from best meeting point.

For example in above diagram, horizontal positions are {0, 2, 0} and vertical positions are {0, 2, 4}. After sorting both, we get {0, 0, 2} and {0, 2, 4}. Middle point is (0, 2).

**Note :** Even no. of 1's have two middle points, then also it works. Two middle points means it have two best meeting points always. Both cases will give same distance. So we will consider only one best meeting point to avoid the more overhead, Because our aim is to find the distance only. 

**Implementation:**

  
**Output**

In worst case if all the elements of Matrix are set to 1. Then we would have to sort N*M elements. Time to sort is (N*M)log(N*M) or 2N^2log(N)

**Time Complexity :** **O(M*N)**  
**Auxiliary Space : O(N)**

---

## Java Solutions

### Approach 1 — [`Solution1159_BestMeetingPoint2dBinaryArray.java`](./Solution1159_BestMeetingPoint2dBinaryArray.java)

```java
/* Java program to find best 
meeting point in 2D array*/
import java.util.*;

public class Solution1159_BestMeetingPoint2dBinaryArray 
{

static int minTotalDistance(int grid[][],int ROW , int COL)
{ 
    if (ROW == 0 || COL == 0) 
        return 0; 
    
    List<Integer> vertical = new ArrayList<>(); 
    List<Integer> horizontal = new ArrayList<>();
    
    // Find all members home's position 
    for (int i = 0; i < ROW; i++)
    { 
        for (int j = 0; j < COL; j++) 
        { 
            if (grid[i][j] == 1) 
            { 
                vertical.add(i); 
                horizontal.add(j); 
            } 
        } 
    } 
    
    // Sort positions so we can find most 
    // beneficial point 
    Collections.sort(vertical); 
    Collections.sort(horizontal); 
    
    // middle position will always beneficial 
    // for all group members but it will be 
    // sorted which we have already done 
    int size = vertical.size() / 2; 
    int x = vertical.get(size); 
    int y = horizontal.get(size); 
    
    // Now find total distance from best meeting 
    // point (x,y) using Manhattan Distance formula 
    int distance = 0; 
    for (int i = 0; i < ROW; i++) 
        for (int j = 0; j < COL; j++) 
            if (grid[i][j] == 1) 
                distance += Math.abs(x - i) +
                Math.abs(y - j); 
    
    return distance; 
} 

// Driver code
public static void main(String[] args) 
{
    int grid[][] = {{1, 0, 1, 0, 1}, 
                    {0, 1, 0, 0, 0},
                    {0, 1, 1, 0, 0}};
    System.out.println(minTotalDistance(grid , grid.length , grid[0].length));
}
} 

// This code is contributed by 29AjayKumar
```

## Tests

- [`Solution1159_BestMeetingPoint2dBinaryArrayTest.java`](../../../../../../test/java/gfg/matrix/gfg_1159_best_meeting_point_2d_binary_array/java/Solution1159_BestMeetingPoint2dBinaryArrayTest.java)
