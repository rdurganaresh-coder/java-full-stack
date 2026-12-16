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
