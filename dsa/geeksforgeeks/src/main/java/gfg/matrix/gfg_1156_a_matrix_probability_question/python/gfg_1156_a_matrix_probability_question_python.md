[← Back to topic](../../matrix_README.md)

# A Matrix Probability Question (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-matrix-probability-question/](https://www.geeksforgeeks.org/a-matrix-probability-question/)

---

Given a rectangular matrix, we can move from current cell in 4 directions with equal probability. The 4 directions are right, left, top or bottom. Calculate the Probability that after N moves from a given position (i, j) in the matrix, we will not cross boundaries of the matrix at any point.

**We strongly recommend you to minimize your browser and try this yourself first.**

The idea is to perform something similar to DFS. We recursively traverse in each of the 4 allowed direction and for each cell encountered, we calculate the required probability with one less move. As each direction has equal probability, each direction will contribute to 1/4 of total probability of that cell i.e. 0.25. We return 0 if we step outside the matrix and return 1 if N steps are completed without crossing matrix boundaries.

Below is the implementation of above idea : 

  
**Output**

---

## Python Solutions

### Approach 1 — [`Solution1156_AMatrixProbabilityQuestion.py`](./Solution1156_AMatrixProbabilityQuestion.py)

```python
# Given a rectangular matrix, we can move from current cell in 4 directions with equal probability.
# The 4 directions are right, left, top or bottom. Calculate the Probability that after N moves from a
# given position (i, j) in the matrix, we will not cross boundaries of the matrix at any point.
# We strongly recommend you to minimize your browser and try this yourself first.
# The idea is to perform something similar to DFS. We recursively traverse in each of the 4 allowed
# direction and for each cell encountered, we calculate the required probability with one less move.
# As each direction has equal probability, each direction will contribute to 1/4 of total probability
# of that cell i.e. 0.25. We return 0 if we step outside the matrix and return 1 if N steps are
# completed without crossing matrix boundaries.
# Below is the implementation of above idea :

# Python3 program to find the probability 
# that we do not cross boundary of a 
# matrix after N moves. 

# check if (x, y) is valid matrix coordinate 
def isSafe(x, y, m, n):
    return (x >= 0 and x < m and
            y >= 0 and y < n)

# Function to calculate probability 
# that after N moves from a given 
# position (x, y) in m x n matrix, 
# boundaries of the matrix will 
# not be crossed. 
def findProbability(m, n, x, y, N):

    # boundary crossed 
    if (not isSafe(x, y, m, n)): 
        return 0.0

    # N steps taken 
    if (N == 0): 
        return 1.0

    # Initialize result 
    prob = 0.0

    # move up 
    prob += findProbability(m, n, x - 1, 
                            y, N - 1) * 0.25

    # move right 
    prob += findProbability(m, n, x, 
                            y + 1, N - 1) * 0.25

    # move down 
    prob += findProbability(m, n, x + 1,
                            y, N - 1) * 0.25

    # move left 
    prob += findProbability(m, n, x, 
                            y - 1, N - 1) * 0.25

    return prob

# Driver code 
if __name__ == '__main__':

    # matrix size 
    m = 5
    n = 5

    # coordinates of starting po
    i = 1
    j = 1

    # Number of steps 
    N = 2

    print("Probability is", 
           findProbability(m, n, i, j, N))

# This code is contributed by PranchalK
```

## Tests

- [`Solution1156_AMatrixProbabilityQuestion_test.py`](../../../../../../test/python/matrix/gfg_1156_a_matrix_probability_question/Solution1156_AMatrixProbabilityQuestion_test.py)
