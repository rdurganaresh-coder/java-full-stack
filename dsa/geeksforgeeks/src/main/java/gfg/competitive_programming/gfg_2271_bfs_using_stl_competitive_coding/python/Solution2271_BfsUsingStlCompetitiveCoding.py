# Problem: Bfs Using Stl Competitive Coding
# Source: https://www.geeksforgeeks.org/bfs-using-stl-competitive-coding/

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
