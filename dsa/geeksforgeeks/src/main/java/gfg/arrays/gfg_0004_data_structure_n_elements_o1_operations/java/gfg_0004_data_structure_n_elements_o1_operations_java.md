[← Back to topic](../../arrays_README.md)

# Data Structure N Elements O1 Operations (Java)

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

## Java Solutions

### Approach 1 — [`Solution0004_DataStructureNElementsO1Operations.java`](./Solution0004_DataStructureNElementsO1Operations.java)

```java
import java.util.*;
public class Solution0004_DataStructureNElementsO1Operations {

    void initialize(int n)

    {

        bool A[n];

        for (int i = 0; i < n; i++)

            A[i] = false;

    }

    void initialize(int n)

    {

        bool A[n];

        for (int i = 0; i < n; i++)

            A[i] = false;

    }

    void initialize(int n)

    {

      bool A[n];

      for (int i = 0; i<n; i++)

        A[i] = {0}; // or A[n] = {false};

    }

    void initialize(int n)

    {

      bool A[n];

      for (int i = 0; i<n; i++)

        A[i] = {0}; // or A[n] = {false};

    }

    void initialize(int n)

    {

      boolean A[n];

      for (int i = 0; i<n; i++)

        A[i] = false;

    }

    

    // This code is contributed by aadityaburujwale.

    void initialize(int n)

    {

      boolean A[n];

      for (int i = 0; i<n; i++)

        A[i] = false;

    }

    

    // This code is contributed by aadityaburujwale.

    void initialize(int n)

    {

        bool[] A = new bool[n];

        for (int i = 0; i < n; i++)

            A[i] = false;

    }

    

    // This code is contributed by akashish__

    void initialize(int n)

    {

        bool[] A = new bool[n];

        for (int i = 0; i < n; i++)

            A[i] = false;

    }

    

    // This code is contributed by akashish__

    void insert(unsigned i)

    {

       /* set the value at index i to true */

       A[i] = 1; // Or A[i] = true;

    }

    void insert(unsigned i)

    {

       /* set the value at index i to true */

       A[i] = 1; // Or A[i] = true;

    }

    void insert(int i)

    {

       /* set the value at index i to true */

       A[i] = true;

    }

    void insert(int i)

    {

       /* set the value at index i to true */

       A[i] = true;

    }

    void insert(int i)

    {

       /* set the value at index i to true */

       A[i] = true;

    }

    

    // This code is contributed by aadityaburujwale.

    void insert(int i)

    {

       /* set the value at index i to true */

       A[i] = true;

    }

    

    // This code is contributed by aadityaburujwale.

    void insert(int i)

    {

       /* set the value at index i to true */

       A[i] = true;

    }

    

    // This code is contributed by akashish__

    void insert(int i)

    {

       /* set the value at index i to true */

       A[i] = true;

    }

    

    // This code is contributed by akashish__

    void insert(unsigned i)

    {

       /* set the value at index i to true */

       A[i] = true;

    }

    // This code is contributed by akashish__

    void insert(unsigned i)

    {

       /* set the value at index i to true */

       A[i] = true;

    }

    // This code is contributed by akashish__

    void delete(int i)

    {

        /* make the value at index i to false */

        A[i] = false;

    }

    void delete(int i)

    {

        /* make the value at index i to false */

        A[i] = false;

    }

    void delete(unsigned i)

    {

      /* make the value at index i to 0 */

      A[i] = 0;  // Or A[i] = false;

    }

    void delete(unsigned i)

    {

      /* make the value at index i to 0 */

      A[i] = 0;  // Or A[i] = false;

    }

    void delete(int i)

    {

      /* make the value at index i to false */

      A[i] =  false;

    }

    

    // This code is contributed by aadityaburujwale.

    void delete(int i)

    {

      /* make the value at index i to false */

      A[i] =  false;

    }

    

    // This code is contributed by aadityaburujwale.

    void delete(int i)

    {

        /* make the value at index i to false */

        A[i] = false;

    }

    

    // This code is contributed by Akshay Tripathi(akshaytripathi19410)

    void delete(int i)

    {

        /* make the value at index i to false */

        A[i] = false;

    }

    

    // This code is contributed by Akshay Tripathi(akshaytripathi19410)

    // Returns true if 'i' is present, else false

    boolean find(int i)

    {

        return A[i];

    }

    

    // This code is contributed by aadityaburujwale.

    // Returns true if 'i' is present, else false

    boolean find(int i)

    {

        return A[i];

    }

    

    // This code is contributed by aadityaburujwale.
}
```

## Tests

- [`Solution0004_DataStructureNElementsO1OperationsTest.java`](../../../../../../test/java/gfg/arrays/gfg_0004_data_structure_n_elements_o1_operations/java/Solution0004_DataStructureNElementsO1OperationsTest.java)
