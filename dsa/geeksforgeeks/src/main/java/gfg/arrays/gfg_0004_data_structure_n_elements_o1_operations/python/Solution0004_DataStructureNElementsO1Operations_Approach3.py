# Problem: Data Structure N Elements O1 Operations
# Source: https://www.geeksforgeeks.org/data-structure-n-elements-o1-operations/

# Propose a data structure for the following:
# The data structure would hold elements from 0 to n-1. There is no order on the elements (no
# ascending/descending order requirement)
# The complexity of the operations should be as follows:
# Insertion of an element - O(1)
# Deletion of an element - O(1)
# Finding an element - O(1)
# We strongly recommend to minimize the browser and try this yourself first.
# A boolean array works here. Array will have value 'true' at ith index if i is present, and 'false'
# if absent.
# Initialization:
# We create an array of size n and initialize all elements as absent.
# Insertion of an element:
# Deletion of an element:
# Finding an element:
# As an exercise, change the data structure so that it holds values from 1 to n instead of 0 to n-1.

#Python equivalent of the code
def delete(i):
  """ make the value at index i to false """
  A[i] = False
