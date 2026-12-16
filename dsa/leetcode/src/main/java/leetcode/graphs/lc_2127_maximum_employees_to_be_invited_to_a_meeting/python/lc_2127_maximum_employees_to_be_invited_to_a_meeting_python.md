[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2127 — Maximum Employees to Be Invited to a Meeting (Python)

## 📖 Problem Statement

A company is organizing a meeting and has a list of `n` employees, waiting to be invited. They have arranged for a large **circular** table, capable of seating **any number** of employees.

The employees are numbered from `0` to `n - 1`. Each employee has a **favorite** person and they will attend the meeting **only if** they can sit next to their favorite person at the table. The favorite person of an employee is **not** themself.

Given a **0-indexed** integer array `favorite`, where `favorite[i]` denotes the favorite person of the `i^th` employee, return _the**maximum number of employees** that can be invited to the meeting_.

**Example 1:**

![](../java/images/lc_2127_maximum_employees_to_be_invited_to_a_meeting_img1.png)
    
    
    **Input:** favorite = [2,2,1,2]
    **Output:** 3
    **Explanation:**
    The above figure shows how the company can invite employees 0, 1, and 2, and seat them at the round table.
    All employees cannot be invited because employee 2 cannot sit beside employees 0, 1, and 3, simultaneously.
    Note that the company can also invite employees 1, 2, and 3, and give them their desired seats.
    The maximum number of employees that can be invited to the meeting is 3. 
    

**Example 2:**
    
    
    **Input:** favorite = [1,2,0]
    **Output:** 3
    **Explanation:** 
    Each employee is the favorite person of at least one other employee, and the only way the company can invite them is if they invite every employee.
    The seating arrangement will be the same as that in the figure given in example 1:
    - Employee 0 will sit between employees 2 and 1.
    - Employee 1 will sit between employees 0 and 2.
    - Employee 2 will sit between employees 1 and 0.
    The maximum number of employees that can be invited to the meeting is 3.
    

**Example 3:**

![](../java/images/lc_2127_maximum_employees_to_be_invited_to_a_meeting_img2.png)
    
    
    **Input:** favorite = [3,0,1,4,1]
    **Output:** 4
    **Explanation:**
    The above figure shows how the company will invite employees 0, 1, 3, and 4, and seat them at the round table.
    Employee 2 cannot be invited because the two spots next to their favorite employee 1 are taken.
    So the company leaves them out of the meeting.
    The maximum number of employees that can be invited to the meeting is 4.
    

**Constraints:**

  * `n == favorite.length`
  * `2 <= n <= 10^5`
  * `0 <= favorite[i] <= n - 1`
  * `favorite[i] != i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1_test.py`](../../../../../../test/python/graphs/lc_2127_maximum_employees_to_be_invited_to_a_meeting/Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1_test.py) · [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2_test.py`](../../../../../../test/python/graphs/lc_2127_maximum_employees_to_be_invited_to_a_meeting/Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2_test.py) · [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3_test.py`](../../../../../../test/python/graphs/lc_2127_maximum_employees_to_be_invited_to_a_meeting/Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1.py`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1.py)

```python
class Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1:
    def maximumInvitations(self, favorite: List[int]) -> int:
        # Calculate the maximum distance from a given start node
        def _bfs(
            start_node: int, visited_nodes: set, reversed_graph: List[List[int]]
        ) -> int:
            # Queue to store nodes and their distances
            queue = deque([(start_node, 0)])
            max_distance = 0
            while queue:
                current_node, current_distance = queue.popleft()
                for neighbor in reversed_graph[current_node]:
                    if neighbor in visited_nodes:
                        continue  # Skip already visited nodes
                    visited_nodes.add(neighbor)
                    queue.append((neighbor, current_distance + 1))
                    max_distance = max(max_distance, current_distance + 1)
            return max_distance

        num_people = len(favorite)
        reversed_graph = [[] for _ in range(num_people)]

        # Build the reversed graph where each node points to its admirers
        for person in range(num_people):
            reversed_graph[favorite[person]].append(person)

        longest_cycle = 0
        two_cycle_invitations = 0
        visited = [False] * num_people

        # Find all cycles in the graph
        for person in range(num_people):
            if not visited[person]:

                # Track visited persons and their distances
                visited_persons = {}
                current_person = person
                distance = 0
                while True:
                    if visited[current_person]:
                        break
                    visited[current_person] = True
                    visited_persons[current_person] = distance
                    distance += 1
                    next_person = favorite[current_person]

                    # Cycle detected
                    if next_person in visited_persons:
                        cycle_length = distance - visited_persons[next_person]
                        longest_cycle = max(longest_cycle, cycle_length)

                        # Handle cycles of length 2
                        if cycle_length == 2:
                            visited_nodes = {current_person, next_person}
                            two_cycle_invitations += (
                                2
                                + _bfs(
                                    next_person, visited_nodes, reversed_graph
                                )
                                + _bfs(
                                    current_person,
                                    visited_nodes,
                                    reversed_graph,
                                )
                            )
                        break
                    current_person = next_person

        return max(longest_cycle, two_cycle_invitations)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2.py`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2.py)

```python
class Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2:
    def maximumInvitations(self, favorite: List[int]) -> int:
        n = len(favorite)
        in_degree = [0] * n

        # Calculate in-degree for each node
        for person in range(n):
            in_degree[favorite[person]] += 1

        # Topological sorting to remove non-cycle nodes
        q = deque()
        for person in range(n):
            if in_degree[person] == 0:
                q.append(person)
        depth = [1] * n  # Depth of each node

        while q:
            current_node = q.popleft()
            next_node = favorite[current_node]
            depth[next_node] = max(depth[next_node], depth[current_node] + 1)
            in_degree[next_node] -= 1
            if in_degree[next_node] == 0:
                q.append(next_node)

        longest_cycle = 0
        two_cycle_invitations = 0

        # Detect cycles
        for person in range(n):
            if in_degree[person] == 0:  # Already processed
                continue

            cycle_length = 0
            current = person
            while in_degree[current] != 0:
                in_degree[current] = 0  # Mark as visited
                cycle_length += 1
                current = favorite[current]

            if cycle_length == 2:
                # For 2-cycles, add the depth of both nodes
                two_cycle_invitations += depth[person] + depth[favorite[person]]
            else:
                longest_cycle = max(longest_cycle, cycle_length)

        return max(longest_cycle, two_cycle_invitations)
```

### 🐍 Python 3: 🔥🔥||beats 100% in most||with proof||#️⃣🐍C➕➕☕💎||🔥🔥 — [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3.py`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3.py)

#### 📝 Explanation

**Intuition 💡**

The problem essentially asks us to find the maximum number of employees who can be invited to a meeting, where each employee only attends if they can sit next to their favorite employee. This forms a directed graph, where each employee points to exactly one other employee (their favorite).

The challenge is to identify the largest connected group (chain) of employees and cycles within this directed graph. The main idea is that we need to:

1. Identify **chains** of employees, where each employee is connected by their favorite.
1. Detect **cycles** within the graph, where employees form loops of favorite relationships.
1. Maximize the number of employees that can be invited by combining the largest chain(s) with the largest cycle(s).

**Approach 🚀**

1. **Graph Preparation:**

- Build an `inDegree` array to count how many people favor each person.
- Identify nodes with `inDegree == 0` and add them to a queue for processing.
2. **Topological Sorting (Removing Chains):**

- Process nodes with zero incoming edges and propagate chain lengths to their favorite person.
- This helps determine the longest chain leading to each node.
3. **Cycle Detection and Counting:**

- Traverse remaining nodes to detect cycles.
- If a cycle of length 2 is found (mutual pair), add the longest chains leading to both nodes.
- Track the largest cycle found for cases where no mutual pairs exist.
4. **Final Calculation:**

- Return the maximum between the largest cycle size and the total sum of extended mutual pairs.
-
**complexity ⌚**

- **Time Complexity O(n)**

Each node and edge is processed exactly once.

- **Space Complexity O(n)**

Arrays for in-degree, depth, and the BFS queue.

_Explanation source: [original post](https://leetcode.com/problems/maximum-employees-to-be-invited-to-a-meeting/solutions/6329946/)_

```python
from collections import deque

class Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3(object):
    def maximumInvitations(self, favorite):
        n = len(favorite)
        in_deg = [0] * n
        chain_len = [0] * n
        visited = [False] * n
        q = deque()

        # Count how many people favor each employee
        for f in favorite:
            in_deg[f] += 1

        # Start with employees no one favorites (chain starters)
        for i in range(n):
            if in_deg[i] == 0:
                q.append(i)

        # Process chains to calculate max chain lengths
        while q:
            u = q.popleft()
            visited[u] = True
            v = favorite[u]
            chain_len[v] = max(chain_len[v], chain_len[u] + 1)
            in_deg[v] -= 1
            if in_deg[v] == 0:
                q.append(v)

        max_cycle, pair_chains = 0, 0

        # Detect cycles and calculate results
        for i in range(n):
            if visited[i]:
                continue
            cycle_len = 0
            current = i
            # Measure cycle length
            while not visited[current]:
                visited[current] = True
                current = favorite[current]
                cycle_len += 1
            if cycle_len == 2:  # Mutual pair
                pair_chains += 2 + chain_len[i] + chain_len[favorite[i]]
            else:
                max_cycle = max(max_cycle, cycle_len)

        return max(max_cycle, pair_chains)
```
