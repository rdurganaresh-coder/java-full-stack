[← Back to topic](../../combinatorial_README.md)

# Alexander Bogomolnys Unordered Permutation Algorithm (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/alexander-bogomolnys-unordered-permutation-algorithm/](https://www.geeksforgeeks.org/alexander-bogomolnys-unordered-permutation-algorithm/)

---

Alexander Bogomolny's algorithm is used to permute first N natural numbers.   
Given the value of N, we have to output all the permutations of numbers from 1 to N.  
**Examples:**   

    
    
    Input : 2
    Output : 1 2
             2 1
    
    Input : 3
    Output : 1 2 3
             1 3 2
             2 1 3
             3 1 2
             2 3 1
             3 2 1

  
The idea is to maintain an array to store the current permutation. A static integer level variable is used to define these permutations.   

  1. It initializes the value of the current level and permutes the remaining values to higher levels.
  2. As the assigning action of the values reaches the highest level, it prints the permutation obtained.
  3. This approach is recursively implemented to obtain all possible permutations.

  

  

  
**Output**

**Time Complexity:** O(N*N!), where N is the given integer.   
**Auxiliary Space:** O(N*N!), for storing all the permutations of the first N natural numbers.

---

## Python Solutions

### Approach 1 — [`Solution2155_AlexanderBogomolnysUnorderedPermutationAlgorithm.py`](./Solution2155_AlexanderBogomolnysUnorderedPermutationAlgorithm.py)

```python
# Alexander Bogomolny's algorithm is used to permute first N natural numbers. Given the value of N, we
# have to output all the permutations of numbers from 1 to N.Examples:
# Input : 2
# Output : 1 2
#          2 1
#
# Input : 3
# Output : 1 2 3
#          1 3 2
#          2 1 3
#          3 1 2
#          2 3 1
#          3 2 1
# The idea is to maintain an array to store the current permutation. A static integer level variable
# is used to define these permutations.
# It initializes the value of the current level and permutes the remaining values to higher levels.
# As the assigning action of the values reaches the highest level, it prints the permutation obtained.
# This approach is recursively implemented to obtain all possible permutations.
# Time Complexity: O(N*N!), where N is the given integer. Auxiliary Space: O(N*N!), for storing all
# the permutations of the first N natural numbers.

# Python3 program to implement Alexander 
# Bogomolny’s UnOrdered Permutation Algorithm 

# A function to print permutation. 
def printn(perm, N):
    for i in range(N):
        print(" ",perm[i], sep = "", end = "")
    print()

# A function implementing Alexander Bogomolny 
# algorithm. 
level = [-1] 
def AlexanderBogomolyn(perm, N, k):

    # Assign level to zero at start. 
    level[0] = level[0] + 1
    perm[k] = level[0] 
    if (level[0] == N):
        printn(perm, N) 
    else:
        for i in range(N):

            # Assign values to the array 
            # if it is zero. 
            if (perm[i] == 0):
                AlexanderBogomolyn(perm, N, i) 

    # Decrement the level after all possible 
    # permutation after that level. 
    level[0] = level[0] - 1

    perm[k] = 0
    return

# Driver code 
N = 3
perm = [0]*N
AlexanderBogomolyn(perm, N, 0) 

# This code is contributed by SHUBHAMSINGH10
```

## Tests

- [`Solution2155_AlexanderBogomolnysUnorderedPermutationAlgorithm_test.py`](../../../../../../test/python/combinatorial/gfg_2155_alexander_bogomolnys_unordered_permutation_algorithm/Solution2155_AlexanderBogomolnysUnorderedPermutationAlgorithm_test.py)
