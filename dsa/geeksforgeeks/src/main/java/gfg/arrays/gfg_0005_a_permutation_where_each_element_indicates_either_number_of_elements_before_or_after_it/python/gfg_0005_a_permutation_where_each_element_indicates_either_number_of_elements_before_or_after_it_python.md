[← Back to topic](../../arrays_README.md)

# A Permutation Where Each Element Indicates Either Number Of Elements Before Or After It (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-permutation-where-each-element-indicates-either-number-of-elements-before-or-after-it/](https://www.geeksforgeeks.org/a-permutation-where-each-element-indicates-either-number-of-elements-before-or-after-it/)

---

Given an array of **n** elements. The task is to check whether a permutation of given array exists, such that each element indicate number of element present before or after it. Print "Yes" if exists, else print "No".

**Examples :**
    
    
    Input : arr[] = {1, 3, 3, 2}
    Output : Yes
    {3, 1, 2, 3} is a permutation in which each element 
    indicate number of element present before or after it.
    There is one more permutation {3, 2, 1, 3}
    
    Input : arr[] = {4, 1, 2, 3, 0}
    Output : Yes
    There are two permutations {0, 1, 2, 3, 4} or
    {4, 3, 2, 1, 0}

The idea is to use hashing. Observe, for each index i in the array, arr[i] can have value i or n - i. We traverse the given array and find the frequency of each element present in the array. Now, for each index i, check availability of value i and n-i and accordingly decrement the frequency. Note that an item with value i can either go to index i or n-i-1. Similarly, an item with value n-i-1 can go to either index i or n-i-1.

Below is the implementation of this approach: 

  
**Output**

**Time Complexity: O(n).**

---

## Python Solutions

_No Python solution was found on the page._
