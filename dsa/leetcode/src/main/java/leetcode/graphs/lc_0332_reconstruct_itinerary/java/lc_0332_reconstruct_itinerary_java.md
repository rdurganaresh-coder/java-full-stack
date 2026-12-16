<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #332 — Reconstruct Itinerary

### *Graphs & Shortest Path · Array, String, Depth-First Search, Graph Theory, Sorting, Heap (Priority Queue), Eulerian Circuit, Eulerian Path, Semi-Eulerian Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#332** | 🔴 Hard | Array, String, Depth-First Search, Graph Theory, Sorting, Heap (Priority Queue), Eulerian Circuit, Eulerian Path, Semi-Eulerian Graph | [`Solution0332_ReconstructItinerary_Approach1.java`](./Solution0332_ReconstructItinerary_Approach1.java) · [`Solution0332_ReconstructItinerary_Approach2.java`](./Solution0332_ReconstructItinerary_Approach2.java) | [Open Problem](https://leetcode.com/problems/reconstruct-itinerary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a list of airline `tickets` where `tickets[i] = [from_i, to_i]` represent the departure and the arrival airports of one flight. Reconstruct the itinerary in order and return it.

All of the tickets belong to a man who departs from `"JFK"`, thus, the itinerary must begin with `"JFK"`. If there are multiple valid itineraries, you should return the itinerary that has the smallest lexical order when read as a single string.

  * For example, the itinerary `["JFK", "LGA"]` has a smaller lexical order than `["JFK", "LGB"]`.



You may assume all tickets form at least one valid itinerary. You must use all the tickets once and only once.

**Example 1:**

![](./images/lc_0332_reconstruct_itinerary_img1.jpg)
    
    
    **Input:** tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
    **Output:** ["JFK","MUC","LHR","SFO","SJC"]
    

**Example 2:**

![](./images/lc_0332_reconstruct_itinerary_img2.jpg)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Visualized Solution - Python, JavaScript, Java, C++ — [`Solution0332_ReconstructItinerary_Approach1.java`](./Solution0332_ReconstructItinerary_Approach1.java)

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

```java
import java.util.*;

public class Solution0332_ReconstructItinerary_Approach1 {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, List<String>> graph = new HashMap<>();

        for (List<String> ticket : tickets) {
            String departure = ticket.get(0);
            String arrival = ticket.get(1);

            graph.computeIfAbsent(departure, k -> new ArrayList<>()).add(arrival);
        }

        for (List<String> destinations : graph.values()) {
            destinations.sort(Collections.reverseOrder());
        }

        List<String> newItinerary = new ArrayList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");

        while (!stack.isEmpty()) {
            String currentAirport = stack.peek();

            if (graph.containsKey(currentAirport) && !graph.get(currentAirport).isEmpty()) {
                stack.push(graph.get(currentAirport).remove(graph.get(currentAirport).size() - 1));
            } else {
                newItinerary.add(stack.pop());
            }
        }

        Collections.reverse(newItinerary);
        return newItinerary;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0332_ReconstructItinerary_Approach2.java`](./Solution0332_ReconstructItinerary_Approach2.java)

```java
import java.util.*;

public class Solution0332_ReconstructItinerary_Approach2 {

    public List<String> findItinerary(List<List<String>> tickets) {
        LinkedList<String> itinerary = new LinkedList<>();
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        Stack<String> stack = new Stack<>();

        for (List<String> ticket : tickets) {
            graph
                .computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>())
                .add(ticket.get(1));
        }

        stack.push("JFK");
        while (!stack.isEmpty()) {
            String nextDestination = stack.peek();

            if (
                !graph
                    .getOrDefault(nextDestination, new PriorityQueue<>())
                    .isEmpty()
            ) {
                stack.push(graph.get(nextDestination).poll());
            } else {
                itinerary.addFirst(stack.pop());
            }
        }
        return itinerary;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0332_ReconstructItinerary_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0332_reconstruct_itinerary/java/Solution0332_ReconstructItinerary_Approach1Test.java)
- [`Solution0332_ReconstructItinerary_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0332_reconstruct_itinerary/java/Solution0332_ReconstructItinerary_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
