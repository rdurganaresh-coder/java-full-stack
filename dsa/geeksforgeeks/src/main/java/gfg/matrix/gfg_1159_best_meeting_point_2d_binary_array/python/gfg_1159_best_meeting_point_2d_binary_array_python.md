[← Back to topic](../../matrix_README.md)

# Best Meeting Point 2d Binary Array (Python)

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

## Python Solutions

### Approach 1 — [`Solution1159_BestMeetingPoint2dBinaryArray.py`](./Solution1159_BestMeetingPoint2dBinaryArray.py)

```python
# You are given a 2D grid of values 0 or 1, where each 1 marks the home of someone in a group. And the
# group of two or more people wants to meet and minimize the total travel distance. They can meet
# anywhere means that there might be a home or not.
# The distance is calculated using Manhattan Distance, where distance(p1, p2) = |p2.x - p1.x| + |p2.y
# - p1.y|.
# Find the total distance that needs to be traveled to reach the best meeting point (Total distance
# traveled is minimum).
# Examples:
# Input : grid = [[1, 0, 0, 0, 1],
#                    {0, 0, 0, 0, 0},
#                    {0, 0, 1, 0, 0}};
# Output : 6
# Best meeting point is (0, 2).
# Total distance traveled is 2 + 2 + 2 = 6
#
# Input : grid[3][5] = [[1, 0, 1, 0, 1],
#                      {0, 1, 0, 0, 0},
#                      {0, 1, 1, 0, 0}};
# Output : 11
# Concept :-
# Let the group of people be present at the coordinates G : (Gx, Gy), H : (Hx, Hy), J : (Jx, Jy), and
# K : (Kx, Ky).
# Let the Best Meeting Point be P : (x, y)
# Distance of every point from P will be given by,
# which can also be written as,
# To minimize D, we should minimize Dx and Dy.
# Steps :-
# Store all horizontal and vertical positions of all group member.
# Now sort it to find minimum middle position, which will be the best meeting point.
# Find the distance of all members from best meeting point.
# For example in above diagram, horizontal positions are {0, 2, 0} and vertical positions are {0, 2,
# 4}. After sorting both, we get {0, 0, 2} and {0, 2, 4}. Middle point is (0, 2).
# Note : Even no. of 1's have two middle points, then also it works. Two middle points means it have
# two best meeting points always. Both cases will give same distance. So we will consider only one
# best meeting point to avoid the more overhead, Because our aim is to find the distance only.
# Implementation:
# In worst case if all the elements of Matrix are set to 1. Then we would have to sort N*M elements.
# Time to sort is (N*M)log(N*M) or 2N^2log(N)
# Time Complexity : O(M*N) Auxiliary Space : O(N)

# Python program to find best meeting point in 2D array
ROW = 3
COL = 5

def minTotalDistance(grid: list) -> int:
    if ROW == 0 or COL == 0:
        return 0

    vertical = []
    horizontal = []

    # Find all members home's position
    for i in range(ROW):
        for j in range(COL):
            if grid[i][j] == 1:
                vertical.append(i)
                horizontal.append(j)

    # Sort positions so we can find most
    # beneficial point
    vertical.sort()
    horizontal.sort()

    # middle position will always beneficial
    # for all group members but it will be
    # sorted which we have already done
    size = len(vertical) // 2
    x = vertical[size]
    y = horizontal[size]

    # Now find total distance from best meeting
    # point (x,y) using Manhattan Distance formula
    distance = 0
    for i in range(ROW):
        for j in range(COL):
            if grid[i][j] == 1:
                distance += abs(x - i) + abs(y - j)

    return distance

# Driver Code
if __name__ == "__main__":

    grid = [[1, 0, 1, 0, 1],
            [0, 1, 0, 0, 0], 
            [0, 1, 1, 0, 0]]
    print(minTotalDistance(grid))

# This code is contributed by
# sanjeev2552
```

## Tests

- [`Solution1159_BestMeetingPoint2dBinaryArray_test.py`](../../../../../../test/python/matrix/gfg_1159_best_meeting_point_2d_binary_array/Solution1159_BestMeetingPoint2dBinaryArray_test.py)
