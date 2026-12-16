[← Back to topic](../../competitive_programming_README.md)

# Bfs Using Stl Competitive Coding (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/bfs-using-stl-competitive-coding/](https://www.geeksforgeeks.org/bfs-using-stl-competitive-coding/)

---

A STL based simple implementation of BFS using [queue](https://www.geeksforgeeks.org/cpp/queue-cpp-stl/) and [vector](https://www.geeksforgeeks.org/cpp/vector-in-cpp-stl/) in STL. The adjacency list is represented using vectors of vector. 

> In BFS, we start with a node.
> 
>   1. Create a queue and enqueue source into it. 
>      1. Mark source as visited.
>   2. While queue is not empty, do following
>      1. Dequeue a vertex from queue. Let this be f.
>      2. Print f
>      3. Enqueue all not yet visited adjacent of f and mark them visited.
> 

Below is an example BFS starting from source vertex 1. Note that there can be multiple BFSs possible for a graph (even from a particular vertex).   

![BFS using STL for competitive coding](../java/images/gfg_2271_bfs_using_stl_competitive_coding_diagram_1.png)

For more details of BFS, refer [this post ](https://www.geeksforgeeks.org/dsa/breadth-first-search-or-bfs-for-a-graph/).   
The code here is simplified such that it could be used in competitive coding. 

****Implementation:****
    
    
    Input:  
    8 10  
    0 1  
    0 2  
    0 3  
    0 4  
    1 5  
    2 5  
    3 6  
    4 6  
    5 7  
    6 7  
      
    Output:  
    0 1 2 3 4 5 6 7

****Time Complexity:**** O(V+E) - we traverse all vertices at least once and check every edge.  
****Auxiliary Space:**** O(V) - for using a queue to store vertices.

---

## Python Solutions

### Approach 1 — [`Solution2271_BfsUsingStlCompetitiveCoding.py`](./Solution2271_BfsUsingStlCompetitiveCoding.py)

```python
# A STL based simple implementation of BFS using queue and vector in STL. The adjacency list is
# represented using vectors of vector.
# In BFS, we start with a node.
# Create a queue and enqueue source into it. Mark source as visited.
# While queue is not empty, do followingDequeue a vertex from queue. Let this  be f.Print fEnqueue all
# not yet visited adjacent of f and mark them visited.
# Below is an example BFS starting from source vertex 1. Note that there can be multiple BFSs possible
# for a graph (even from a particular vertex).
# For more details of BFS, refer this post . The code here is simplified such that it could be used in
# competitive coding.
# Implementation:
# Input:8 100 10 20 30 41 52 53 64 65 76 7Output:0 1 2 3 4 5 6 7
# Time Complexity: O(V+E) - we traverse all vertices at least once and check every edge.Auxiliary
# Space: O(V) - for using a queue to store vertices.

from collections import defaultdict, deque


def bfs(graph, root):
    visited = set()
    queue = deque([root])

    while queue:
        # Dequeue a vertex from queue
        vertex = queue.popleft()
        print(vertex, end=" ")

        # If not visited, mark it as visited, and enqueue it
        for neighbour in graph[vertex]:
            if neighbour not in visited:
                queue.append(neighbour)
                visited.add(neighbour)


# Create a dictionary to use as an adjacency list
graph = defaultdict(list)

edges = [(0, 1), (0, 2), (0, 3), (0, 4), (1, 5),
         (2, 5), (3, 6), (4, 6), (5, 7), (6, 7)]

# Create the graph
for edge in edges:
    a, b = edge
    graph[a].append(b)
    graph[b].append(a)

# Perform BFS
print("BFS starting from vertex 0:")
bfs(graph, 0)
```

## Tests

- [`Solution2271_BfsUsingStlCompetitiveCoding_test.py`](../../../../../../test/python/competitive_programming/gfg_2271_bfs_using_stl_competitive_coding/Solution2271_BfsUsingStlCompetitiveCoding_test.py)
