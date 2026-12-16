[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #332 — Reconstruct Itinerary (Python)

## 📖 Problem Statement

You are given a list of airline `tickets` where `tickets[i] = [from_i, to_i]` represent the departure and the arrival airports of one flight. Reconstruct the itinerary in order and return it.

All of the tickets belong to a man who departs from `"JFK"`, thus, the itinerary must begin with `"JFK"`. If there are multiple valid itineraries, you should return the itinerary that has the smallest lexical order when read as a single string.

  * For example, the itinerary `["JFK", "LGA"]` has a smaller lexical order than `["JFK", "LGB"]`.



You may assume all tickets form at least one valid itinerary. You must use all the tickets once and only once.

**Example 1:**

![](../java/images/lc_0332_reconstruct_itinerary_img1.jpg)
    
    
    **Input:** tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
    **Output:** ["JFK","MUC","LHR","SFO","SJC"]
    

**Example 2:**

![](../java/images/lc_0332_reconstruct_itinerary_img2.jpg)
    
    
    **Input:** tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
    **Output:** ["JFK","ATL","JFK","SFO","ATL","SFO"]
    **Explanation:** Another possible reconstruction is ["JFK","SFO","ATL","JFK","ATL","SFO"] but it is larger in lexical order.
    

**Constraints:**

  * `1 <= tickets.length <= 300`
  * `tickets[i].length == 2`
  * `from_i.length == 3`
  * `to_i.length == 3`
  * `from_i` and `to_i` consist of uppercase English letters.
  * `from_i != to_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0332_ReconstructItinerary_Approach1_test.py`](../../../../../../test/python/graphs/lc_0332_reconstruct_itinerary/Solution0332_ReconstructItinerary_Approach1_test.py) · [`Solution0332_ReconstructItinerary_Approach2_test.py`](../../../../../../test/python/graphs/lc_0332_reconstruct_itinerary/Solution0332_ReconstructItinerary_Approach2_test.py)

### 🐍 Python 1: 【Video】Visualized Solution - Python, JavaScript, Java, C++ — [`Solution0332_ReconstructItinerary_Approach1.py`](./Solution0332_ReconstructItinerary_Approach1.py)

#### 📝 Explanation

**Intuition**

This code uses airline ticket information to construct a valid itinerary starting from the departure airport "JFK" and organizing destinations into a dictionary-style graph. It manages the routes from departure to arrival using a stack, adding them to a new itinerary when there are no more destinations. The final itinerary is reversed to obtain the correct order.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

1. Creating the Graph and Organizing Ticket Information:
   - Create a dictionary-style graph to store airports and their destinations.
   - Sort the ticket information in reverse order based on arrival airports.

2. Initializing the Stack and New Itinerary:
   - Create a stack initialized with `JFK` as the departure airport.
   - Initialize a list to store the new itinerary.

3. Constructing the Itinerary Using the Stack:
   - Repeat the following process as long as the stack is not empty:
   - Add potential destinations departing from the current airport to the stack.
   - When there are no more destinations, add the current airport to the new itinerary.

4. Reversing the Itinerary:
   - Reverse the new itinerary to obtain the correct order of the itinerary.

5. Returning the Correct Order Itinerary:
   - Return the reversed itinerary as the final result.

**How it works**

**Step 1:** Graph Initialization**

In this step, the graph is initialized. The graph is represented as a dictionary with departure points (airports) as keys and lists of arrival points (other airports) as values. In this initialization, no information has been added yet.

In this step, the provided airline ticket information is sorted in reverse order.

Airline tickets sorted in reverse order for lexical order: `[['SFO', 'ATL'], ['JFK', 'SFO'], ['JFK', 'ATL'], ['ATL', 'SFO'], ['ATL', 'JFK']]`

The reason for performing reverse sorting (reverse order) in this code is to use a stack and find the "lexicographically smallest route" according to the constraints of the problem. There are two key points in the constraints:

1. The departure point must be `JFK.`
2. The lexicographically smallest route needs to be found.

By performing reverse sorting, when the departure point is `JFK` the route will start with the ticket that has the smallest destination in lexicographical order. In other words, the route that starts from `JFK` is chosen as the smallest route initially.

The other important reason is that we can use `pop()` and easily get the smallest destination in lexicographical order with `O(1)`. Therefore, reverse sorting is necessary to meet the constraints of the problem.

The graph has been correctly updated as a result of this step.

**Step 2:** Stack and Itinerary Initialization**

In this step, the stack `st` and an empty itinerary list `new_itinerary` are initialized.

**Step 3:** Building the Itinerary Using the Stack**

In this step, the itinerary is constructed using a stack. The following operations are repeated in each step of stack operation.

1. Check the current airport at the top of the stack. The initial airport is `JFK`.

    - `st`: `["JFK"]`
    - `new_itinerary`: `[]`

2. Find the places reachable from the current airport `JFK`. From the current airport `JFK`, you can go to `SFO` and `ATL`. Add `ATL` to the stack.

    - `st`: `["JFK", "ATL"]`
    - `new_itinerary`: `[]`

Current graph:

4. Add the places reachable from `ATL` to the stack. From the current airport `ATL`, you can go to `SFO` and `JFK`. Add `JFK` to the stack.

    - `st`: `["JFK", "ATL", "JFK"]`
    - `new_itinerary`: `[]`

Current graph:

5. Add the places reachable from `JFK` to the stack. From the current airport `JFK`, you can go to `SFO`. Add `JFK` to the stack.

    - `st`: `["JFK", "ATL", "JFK", "SFO"]`
    - `new_itinerary`: `[""]`

Current graph:

6. Add the places reachable from `SFO` to the stack. From the current airport `SFO`, you can go to `ATL`. Add ATL` to the stack.

    - `st`: `["JFK", "ATL", "JFK", "SFO", "ATL"]`
    - `new_itinerary`: `[""]`

Current graph:

7. Add the places reachable from `ATL` to the stack. From the current airport `ATL`, you can go to `SFO`. Add `SFO` to the stack.

    - `st`: `["JFK", "ATL", "JFK", "SFO", "ATL", "SFO"]`
    - `new_itinerary`: `[""]`

Current graph:

Finally, pop data from `st` and assign it to `new_itinerary`. This operation is necessary to avoid an infinite loop in the outermost `while` loop.

Reverse `new_itinerary` and return it.

**Complexity**

- Time complexity: O(N log N)
    - Let N be the number of tickets. Sorting the tickets in reverse order takes O(N log N) time.
    - Processing each ticket using the stack takes O(N) time.

- Space complexity: O(N)
    - To represent the graph, O(N) space is required.
    - O(N) space is needed for the stack and the new itinerary.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/reconstruct-itinerary/solutions/6280175/)_

```python
class Solution0332_ReconstructItinerary_Approach1:
    def findItinerary(self, tickets: List[List[str]]) -> List[str]:
        # Create a graph represented as a dictionary where each airport is a key, and its destinations are values.
        graph = defaultdict(list)

        for departure, arrival in sorted(tickets, reverse=True):
            graph[departure].append(arrival)

        # Initialize the stack with the starting airport "JFK" and an empty itinerary.
        st = ["JFK"]
        new_itinerary = []

        while st:
            # If there are destinations from the current airport, add the next destination to the stack.
            if graph[st[-1]]:
                st.append(graph[st[-1]].pop())
            else:
                # When there are no more destinations, add the current airport to the new itinerary.
                new_itinerary.append(st.pop())

        # Reverse the new itinerary to get the correct order.
        return new_itinerary[::-1]
```

### 🐍 Python 2: NeetCode Python — [`Solution0332_ReconstructItinerary_Approach2.py`](./Solution0332_ReconstructItinerary_Approach2.py)

```python
class Solution0332_ReconstructItinerary_Approach2:
    def findItinerary(self, tickets: List[List[str]]) -> List[str]:
        adj = {src: [] for src, dst in tickets}
        res = []

        for src, dst in tickets:
            adj[src].append(dst)

        for key in adj:
            adj[key].sort()

        def dfs(adj, src):
            if src in adj:
                destinations = adj[src][:]
                while destinations:
                    dest = destinations[0]
                    adj[src].pop(0)
                    dfs(adj, dest)
                    destinations = adj[src][:]
            res.append(src)

        dfs(adj, "JFK")
        res.reverse()

        if len(res) != len(tickets) + 1:
            return []

        return res
```
