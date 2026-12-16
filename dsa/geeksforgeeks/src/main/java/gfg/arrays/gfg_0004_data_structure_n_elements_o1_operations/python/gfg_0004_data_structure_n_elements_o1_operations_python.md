[← Back to topic](../../arrays_README.md)

# Data Structure N Elements O1 Operations (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/data-structure-n-elements-o1-operations/](https://www.geeksforgeeks.org/data-structure-n-elements-o1-operations/)

---

Propose a data structure for the following: 

The data structure would hold elements from 0 to n-1. There is no order on the elements (no ascending/descending order requirement) 

The complexity of the operations should be as follows: 

  * Insertion of an element – O(1) 
  * Deletion of an element – O(1) 
  * Finding an element – O(1) 

**We strongly recommend to minimize the browser and try this yourself first.**

A boolean array works here. Array will have value 'true' at ith index if i is present, and 'false' if absent. 

**Initialization:**

We create an array of size n and initialize all elements as absent. 

**Insertion of an element:**

**Deletion of an element:**

**Finding an element:**

As an exercise, change the data structure so that it holds values from 1 to n instead of 0 to n-1.

---

## Python Solutions

### Approach 1 — [`Solution0004_DataStructureNElementsO1Operations_Approach1.py`](./Solution0004_DataStructureNElementsO1Operations_Approach1.py)

```python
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

def initialize(n):
    A = [False] * n

# This code is contributed by akashish__
```

### Approach 2 — [`Solution0004_DataStructureNElementsO1Operations_Approach2.py`](./Solution0004_DataStructureNElementsO1Operations_Approach2.py)

```python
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

def insert(i):
    """Set the value at index i to True."""
    A[i] = True
# This code is contributed by akashish__
```

### Approach 3 — [`Solution0004_DataStructureNElementsO1Operations_Approach3.py`](./Solution0004_DataStructureNElementsO1Operations_Approach3.py)

```python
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
```

### Approach 4 — [`Solution0004_DataStructureNElementsO1Operations_Approach4.py`](./Solution0004_DataStructureNElementsO1Operations_Approach4.py)

```python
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

# code
def Find(i):
  return A[i]
```

## Tests

- [`Solution0004_DataStructureNElementsO1Operations_Approach1_test.py`](../../../../../../test/python/arrays/gfg_0004_data_structure_n_elements_o1_operations/Solution0004_DataStructureNElementsO1Operations_Approach1_test.py)
- [`Solution0004_DataStructureNElementsO1Operations_Approach2_test.py`](../../../../../../test/python/arrays/gfg_0004_data_structure_n_elements_o1_operations/Solution0004_DataStructureNElementsO1Operations_Approach2_test.py)
- [`Solution0004_DataStructureNElementsO1Operations_Approach3_test.py`](../../../../../../test/python/arrays/gfg_0004_data_structure_n_elements_o1_operations/Solution0004_DataStructureNElementsO1Operations_Approach3_test.py)
- [`Solution0004_DataStructureNElementsO1Operations_Approach4_test.py`](../../../../../../test/python/arrays/gfg_0004_data_structure_n_elements_o1_operations/Solution0004_DataStructureNElementsO1Operations_Approach4_test.py)
