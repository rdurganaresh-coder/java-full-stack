[← Back to topic](../../branch_and_bound_README.md)

# Job Assignment Problem Using Branch And Bound (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/job-assignment-problem-using-branch-and-bound/](https://www.geeksforgeeks.org/job-assignment-problem-using-branch-and-bound/)

---

There are ****n**** persons and ****n**** jobs that need to be completed, one job per person. Given an ****n x n**** cost matrix ****mat[][]**** , where mat[i][j] represents the time taken by person i to complete job j.

Assign exactly one distinct job to each person such that every person gets exactly one job, and every job is assigned to exactly one person so that the total time taken across all assignments is minimized.

Return this minimum total time.

****Examples:****

> ****Input:**** n = 2, mat[][] = [[3, 5], [10, 1]]  
> ****Output:**** 4  
> ****Explanation:****  
>  Person 0 takes time 3 for job 0 and 5 for job 1,   
> person 1 takes time 10 for job 0 and 1 for job 1.  
> The optimal assignment is job 0 to person 0 and job 1 to person 1: 3 + 1 = 4.
> 
> ![c](../java/images/gfg_2152_job_assignment_problem_using_branch_and_bound_diagram_1.webp)
> 
> ****Input:**** n = 3, mat[][] = [[2, 1, 2], [9, 8, 1], [1, 1, 1]]  
> ****Output:**** 3  
> ****Explanation:**** The optimal assignment is:  
> job 1 to person 0,   
> job 2 to person 1,  
> job 0 to person 2,   
> giving a total cost of 1 + 1 + 1 = 3.
> 
> ![sss](../java/images/gfg_2152_job_assignment_problem_using_branch_and_bound_diagram_2.webp)

[Try It Yourself![redirect icon](../java/images/gfg_2152_job_assignment_problem_using_branch_and_bound_diagram_3.svg)](https://www.geeksforgeeks.org/problems/assignment-problem3016/1)

Table of Content

  * [Naive Approach] Generate All Assignments - O(n! × n) Time and O(n) Space 
  * [Expected Approach] Hungarian (or Kuhn–Munkres) Algorithm - O(n ^ 3) Time and O(n ^ 2) Space

### [Naive Approach] Generate All Assignments - O(n! × n) Time and O(n) Space 

> The idea is to generate all possible permutations of the n jobs. 
> 
> Each permutation represents an assignment of jobs to employees, where the ith employee is assigned the ith job in that permutation. 
> 
> For every permutation, calculate the total assignment cost and return the minimum among all possible assignments.

Working of Approach:

  * Start with the first person and try assigning every job that has not been assigned yet.
  * After assigning a job, recursively assign jobs to the remaining persons while keeping track of the current total cost.
  * Once all persons have been assigned a unique job, compare the total cost with the current minimum and update the answer if needed.
  * Backtrack by unassigning the current job and try the next available job for the current person.
  * After exploring all possible job assignments, return the minimum total assignment cost found.

  
**Output**

### [Expected Approach] Hungarian (or Kuhn–Munkres) Algorithm - O(n ^ 3) Time and O(n ^ 2) Space

> The idea is to model the problem as a weighted bipartite graph and use the Hungarian Algorithm to repeatedly find and augment optimal matchings until every person is assigned a unique job with minimum total cost.

Why does this approach work?

  * The algorithm maintains valid labels (potentials) so that no assignment can have a cost lower than the current bound.
  * It only matches edges in the equality graph, where the labels exactly match the edge cost.
  * If a complete assignment cannot be formed, it updates the labels to create new equality edges without losing any optimal solution.
  * Each augmentation increases the number of assigned person-job pairs by one.
  * Once every person is matched, the matching satisfies the optimality conditions of the Hungarian Algorithm, so no other assignment can have a smaller total cost.

Therefore, the algorithm always finds the minimum-cost assignment.

Let us understand with an example:  
Input: n = 2, mat[][] = [[3, 5], [10, 1]]

  * Negate all costs to convert the minimization problem into a maximization problem: {{-3, -5}, {-10, -1}}.
  * Initialize the worker labels as the maximum value in each row: lx = {-3, -1} and ly = {0, 0}.
  * The algorithm first matches Worker 0 → Job 0, then Worker 1 → Job 1 by finding augmenting paths in the equality graph.
  * A perfect matching is obtained with total negated cost (-3) + (-1) = -4.
  * Negating the result gives the minimum assignment cost: 4.

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1.py`](./Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1.py)

```python
# There are n persons and n jobs that need to be completed, one job per person. Given an n x n cost
# matrix mat[][], where mat[i][j] represents the time taken by person i to complete job j.
# Assign exactly one distinct job to each person such that every person gets exactly one job, and
# every job is assigned to exactly one person so that the total time taken across all assignments is
# minimized.
# Return this minimum total time.
# Examples:
# Input: n = 2, mat = [[3, 5], [10, 1]]Output: 4Explanation: Person 0 takes time 3 for job 0 and 5 for
# job 1, person 1 takes time 10 for job 0 and 1 for job 1.The optimal assignment is job 0 to person 0
# and job 1 to person 1: 3 + 1 = 4.
# Input: n = 3, mat = [[2, 1, 2], [9, 8, 1], [1, 1, 1]]Output: 3Explanation: The optimal assignment
# is:job 1 to person 0, job 2 to person 1,job 0 to person 2, giving a total cost of 1 + 1 + 1 = 3.
# Table of Content
# [Naive Approach] Generate All Assignments - O(n! x n) Time and O(n) Space
# [Expected Approach] Hungarian (or Kuhn-Munkres) Algorithm - O(n ^ 3) Time and O(n ^ 2) Space

def assignJobs(person, mat, vis, cost):
    n = len(mat)

    # If all persons are assigned jobs
    if person == n:
        global ans
        ans = min(ans, cost)
        return

    # Try assigning every unassigned job
    for job in range(n):
        if not vis[job]:
            vis[job] = True

            # Assign current job to current person
            assignJobs(person + 1, mat, vis, cost + mat[person][job])

            # Backtrack
            vis[job] = False


def assignmentProb(mat):
    global ans
    n = len(mat)

    ans = float('inf')
    vis = [False] * n

    assignJobs(0, mat, vis, 0)

    return ans


def assignmentProb(mat):
    global ans
    n = len(mat)

    ans = float('inf')
    vis = [False] * n

    assignJobs(0, mat, vis, 0)

    return ans

# Driver Code
if __name__ == "__main__":
    mat = [
        [3, 5],
        [10, 1]
    ]

    print(assignmentProb(mat))
```

### Approach 2 — [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2.py`](./Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2.py)

```python
# There are n persons and n jobs that need to be completed, one job per person. Given an n x n cost
# matrix mat[][], where mat[i][j] represents the time taken by person i to complete job j.
# Assign exactly one distinct job to each person such that every person gets exactly one job, and
# every job is assigned to exactly one person so that the total time taken across all assignments is
# minimized.
# Return this minimum total time.
# Examples:
# Input: n = 2, mat = [[3, 5], [10, 1]]Output: 4Explanation: Person 0 takes time 3 for job 0 and 5 for
# job 1, person 1 takes time 10 for job 0 and 1 for job 1.The optimal assignment is job 0 to person 0
# and job 1 to person 1: 3 + 1 = 4.
# Input: n = 3, mat = [[2, 1, 2], [9, 8, 1], [1, 1, 1]]Output: 3Explanation: The optimal assignment
# is:job 1 to person 0, job 2 to person 1,job 0 to person 2, giving a total cost of 1 + 1 + 1 = 3.
# Table of Content
# [Naive Approach] Generate All Assignments - O(n! x n) Time and O(n) Space
# [Expected Approach] Hungarian (or Kuhn-Munkres) Algorithm - O(n ^ 3) Time and O(n ^ 2) Space

def initLabels(n, cost, lx, ly):
    # Initialize labels
    for x in range(n):
        for y in range(n):
            lx[x] = max(lx[x], cost[x][y])


# Update labels when no augmenting path exists
def updateLabels(n, lx, ly, inS, inT, slack):
    delta = float('inf')

    # Find minimum slack
    for y in range(n):
        if not inT[y]:
            delta = min(delta, slack[y])

    # Update labels
    for x in range(n):
        if inS[x]:
            lx[x] -= delta

    for y in range(n):
        if inT[y]:
            ly[y] += delta

    # Update slack values
    for y in range(n):
        if not inT[y]:
            slack[y] -= delta


# Add a worker to the alternating tree
def addToTree(x, parentX, n, lx, ly, cost, inS, par,
              slack, slackFrom):
    inS[x] = True
    par[x] = parentX

    # Update slack values
    for y in range(n):
        if lx[x] + ly[y] - cost[x][y] < slack[y]:
            slack[y] = lx[x] + ly[y] - cost[x][y]
            slackFrom[y] = x


# Find an augmenting path
def augment(n, cost, lx, ly, xy, yx, inS, inT,
            slack, slackFrom, par, matched):

    # Matching is complete
    if matched[0] == n:
        return

    # Reset alternating tree
    inS[:] = [False] * n
    inT[:] = [False] * n
    par[:] = [-1] * n

    x = y = root = -1
    q = [0] * (n + 1)
    wr = rd = 0

    # Start BFS from an unmatched worker
    for x in range(n):
        if xy[x] == -1:
            q[wr] = root = x
            wr += 1
            par[x] = -2
            inS[x] = True
            break

    # Initialize slack values
    for y in range(n):
        slack[y] = lx[root] + ly[y] - cost[root][y]
        slackFrom[y] = root

    while True:
        # BFS on equality graph
        while rd < wr:
            x = q[rd]
            rd += 1

            for y in range(n):
                if cost[x][y] == lx[x] + ly[y] and not inT[y]:
                    # Found an augmenting path
                    if yx[y] == -1:
                        break

                    inT[y] = True
                    q[wr] = yx[y]
                    wr += 1

                    addToTree(yx[y], x, n, lx, ly, cost,
                              inS, par, slack, slackFrom)
            else:
                y = n

            if y < n:
                break

        if y < n:
            break

        # No augmenting path, update labels
        updateLabels(n, lx, ly, inS, inT, slack)

        wr = rd = 0

        for y in range(n):
            if not inT[y] and slack[y] == 0:
                if yx[y] == -1:
                    x = slackFrom[y]
                    break

                inT[y] = True

                if not inS[yx[y]]:
                    q[wr] = yx[y]
                    wr += 1

                    addToTree(yx[y], slackFrom[y], n, lx, ly,
                              cost, inS, par, slack, slackFrom)
        else:
            y = n

        if y < n:
            break

    # Augment the matching
    if y < n:
        matched[0] += 1

        cx, cy = x, y

        while cx != -2:
            ty = xy[cx]
            yx[cy] = cx
            xy[cx] = cy

            cx = par[cx]
            cy = ty

        augment(n, cost, lx, ly, xy, yx, inS, inT,
                slack, slackFrom, par, matched)


# Hungarian Algorithm
def hungarian(n, cost):
    total = 0

    matched = [0]

    xy = [-1] * n
    yx = [-1] * n

    lx = [0] * n
    ly = [0] * n

    inS = [False] * n
    inT = [False] * n

    slack = [0] * n
    slackFrom = [0] * n

    par = [-1] * n

    initLabels(n, cost, lx, ly)
    augment(n, cost, lx, ly, xy, yx, inS, inT,
            slack, slackFrom, par, matched)

    # Calculate maximum matching weight
    for x in range(n):
        total += cost[x][xy[x]]

    return total


# Function to find the minimum assignment cost
def assignmentProb(mat):
    n = len(mat)

    # Negate costs to convert minimization into maximization
    cost = [[-mat[i][j] for j in range(n)] for i in range(n)]

    # Negate the answer to get the minimum cost
    return -hungarian(n, cost)


# Driver code
mat = [[3, 5], [10, 1]]
print(assignmentProb(mat))
```

## Tests

- [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1_test.py`](../../../../../../test/python/branch_and_bound/gfg_2152_job_assignment_problem_using_branch_and_bound/Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1_test.py)
- [`Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2_test.py`](../../../../../../test/python/branch_and_bound/gfg_2152_job_assignment_problem_using_branch_and_bound/Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach2_test.py)
