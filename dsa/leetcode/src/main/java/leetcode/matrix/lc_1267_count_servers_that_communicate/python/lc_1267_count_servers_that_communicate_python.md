[← Back to Matrices & Grids](../../README.md)

# 🧩 #1267 — Count Servers that Communicate (Python)

## 📖 Problem Statement

You are given a map of a server center, represented as a `m * n` integer matrix `grid`, where 1 means that on that cell there is a server and 0 means that it is no server. Two servers are said to communicate if they are on the same row or on the same column.  
  
Return the number of servers that communicate with any other server.

**Example 1:**

![](../java/images/lc_1267_count_servers_that_communicate_img1.jpg)
    
    
    **Input:** grid = [[1,0],[0,1]]
    **Output:** 0
    **Explanation:** No servers can communicate with others.

**Example 2:**

**![](../java/images/lc_1267_count_servers_that_communicate_img2.jpg)**
    
    
    **Input:** grid = [[1,0],[1,1]]
    **Output:** 3
    **Explanation:** All three servers can communicate with at least one other server.
    

**Example 3:**

![](../java/images/lc_1267_count_servers_that_communicate_img3.jpg)
    
    
    **Input:** grid = [[1,1,0,0],[0,0,1,0],[0,0,1,0],[0,0,0,1]]
    **Output:** 4
    **Explanation:** The two servers in the first row can communicate with each other. The two servers in the third column can communicate with each other. The server at right bottom corner can't communicate with any other server.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m <= 250`
  * `1 <= n <= 250`
  * `grid[i][j] == 0 or 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1267_CountServersThatCommunicate_Approach1_test.py`](../../../../../../test/python/matrix/lc_1267_count_servers_that_communicate/Solution1267_CountServersThatCommunicate_Approach1_test.py) · [`Solution1267_CountServersThatCommunicate_Approach2_test.py`](../../../../../../test/python/matrix/lc_1267_count_servers_that_communicate/Solution1267_CountServersThatCommunicate_Approach2_test.py) · [`Solution1267_CountServersThatCommunicate_Approach3_test.py`](../../../../../../test/python/matrix/lc_1267_count_servers_that_communicate/Solution1267_CountServersThatCommunicate_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1267_CountServersThatCommunicate_Approach1.py`](./Solution1267_CountServersThatCommunicate_Approach1.py)

```python
class Solution1267_CountServersThatCommunicate_Approach1:
    def countServers(self, grid: List[List[int]]) -> int:
        num_rows = len(grid)
        num_cols = len(grid[0]) if num_rows > 0 else 0
        communicable_servers_count = 0

        # Traverse through the grid
        for row in range(num_rows):
            for col in range(num_cols):
                if grid[row][col] == 1:
                    can_communicate = False

                    # Check for communication in the same row
                    for other_col in range(num_cols):
                        if other_col != col and grid[row][other_col] == 1:
                            can_communicate = True
                            break

                    # If a server was found in the same row, increment
                    # communicable_servers_count
                    if can_communicate:
                        communicable_servers_count += 1
                    else:
                        # Check for communication in the same column
                        for other_row in range(num_rows):
                            if other_row != row and grid[other_row][col] == 1:
                                can_communicate = True
                                break

                        # If a server was found in the same column, increment
                        # communicable_servers_count
                        if can_communicate:
                            communicable_servers_count += 1

        return communicable_servers_count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1267_CountServersThatCommunicate_Approach2.py`](./Solution1267_CountServersThatCommunicate_Approach2.py)

```python
class Solution1267_CountServersThatCommunicate_Approach2:
    def countServers(self, grid: List[List[int]]) -> int:
        if not grid:
            return 0

        row_counts = [0] * len(grid[0])
        col_counts = [0] * len(grid)

        # Count servers in each row and each column
        for row in range(len(grid)):
            for col in range(len(grid[0])):
                if grid[row][col]:
                    row_counts[col] += 1
                    col_counts[row] += 1

        communicable_servers_count = 0

        # Count servers that can communicate (in the same row or column)
        for row in range(len(grid)):
            for col in range(len(grid[0])):
                if grid[row][col]:
                    if row_counts[col] > 1 or col_counts[row] > 1:
                        communicable_servers_count += 1

        return communicable_servers_count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1267_CountServersThatCommunicate_Approach3.py`](./Solution1267_CountServersThatCommunicate_Approach3.py)

```python
class Solution1267_CountServersThatCommunicate_Approach3:
    def countServers(self, grid: List[List[int]]) -> int:
        communicable_servers_count = 0
        col_count = [0] * len(grid[0])
        last_server_in_row = [-1] * len(grid)

        # First pass to count servers in each row and column
        for row in range(len(grid)):
            server_count_in_row = 0
            for col in range(len(grid[0])):
                if grid[row][col]:
                    server_count_in_row += 1
                    col_count[col] += 1
                    last_server_in_row[row] = col

            # If there is more than one server in the row, increase the count
            if server_count_in_row != 1:
                communicable_servers_count += server_count_in_row
                last_server_in_row[row] = -1

        # Second pass to check if servers can communicate
        for row in range(len(grid)):
            if (
                last_server_in_row[row] != -1
                and col_count[last_server_in_row[row]] > 1
            ):
                communicable_servers_count += 1
        return communicable_servers_count
```
