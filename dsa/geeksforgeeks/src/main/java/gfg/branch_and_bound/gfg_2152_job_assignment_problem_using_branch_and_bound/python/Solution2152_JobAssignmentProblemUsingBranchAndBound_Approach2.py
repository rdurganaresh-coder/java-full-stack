# Problem: Job Assignment Problem Using Branch And Bound
# Source: https://www.geeksforgeeks.org/job-assignment-problem-using-branch-and-bound/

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
