[← Back to topic](../../arrays_README.md)

# A Product Array Puzzle (Python)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-product-array-puzzle/](https://www.geeksforgeeks.org/a-product-array-puzzle/)

---

Given an array arr[] of n integers, construct a ****product array**** res[] (of the same size) such that res[i] is equal to the product of all the elements of arr[] except arr[i]. 

****Example:****

> ****Input**** : arr[] = [10, 3, 5, 6, 2]  
> ****Output**** : [180, 600, 360, 300, 900]  
> ****Explanation**** :   
> For i=0, res[i] = 3 * 5 * 6 * 2 is 180.  
> For i = 1, res[i] = 10 * 5 * 6 * 2 is 600.  
> For i = 2, res[i] = 10 * 3 * 6 * 2 is 360.  
> For i = 3, res[i] = 10 * 3 * 5 * 2 is 300.  
> For i = 4, res[i] = 10 * 3 * 5 * 6 is 900.
> 
> ****Input**** : arr[] = [12, 0]  
> ****Output**** : [0, 12]  
> ****Explanation:****  
>  For i = 0, res[i] = 0.  
> For i = 1, res[i] = 12.

[Try It Yourself![redirect icon](../java/images/gfg_0003_a_product_array_puzzle_diagram_1.svg)](https://www.geeksforgeeks.org/problems/product-array-puzzle4525/1)

Table of Content

  * [Naive Approach] Using Nested Loops - O(n^2) Time and O(1) Space
  * [Better approach] Using Prefix and Suffix Array - O(n) Time and O(n) Space
  * [Efficient Approach] Using Product Array - O(n) Time and O(1) Space

### [Naive Approach] Using Nested Loops - O(n^2) Time and O(n) Space

> The idea is to compute the product of all elements except the current one by fixing the index and multiplying all other elements in the array. Doing this for every position generates the required result array.

  
**Output**

### ****[Better approach] Using Prefix and Suffix Array - O(n) Time and O(n) Space****

> The idea is to precompute the prefix and suffix products and store them in two arrays. Now we can find the product of array except i-th element, by using these precomputed arrays in constant time.  
> product of array except i-th element = prefProduct[i] * suffProduct[i]
> 
> prefProduct[i] stores product of all elements before i-th index in the array.  
> suffProduct[i] stores product of all elements after i-th index in the array.

  
**Output**

### ****[Efficient Approach] Using Product Array - O(n) Time and O(1) Space****

> The idea is to handle two special cases of the input array: when it contains zero(s) and when it doesn't. If the array has no zeros, product of array at any index (excluding itself) can be calculated by dividing the total product of all elements by the current element. 

  * However, division by zero is undefined, so if there are zeros in the array, the logic changes. 
  * If there is exactly one zero, the product for that index will be the product of all other non-zero elements, while the elements in rest of the indices will be zero. 
  * If there are more than one zero, the product for all indices will be zero, since multiplying by zero results in zero.

  
**Output**

****Other Mathematical Approaches:**** Please refer [****A product array puzzle****](https://www.geeksforgeeks.org/dsa/product-array-puzzle-set-2-o1-space/) for more approaches that use log and pow to compute the required result without division operator.

****Related Problem:****

  * [ Construct an Array from XOR of all elements of array except element at same index](https://www.geeksforgeeks.org/dsa/construct-an-array-from-xor-of-all-elements-of-array-except-element-at-same-index/)

---

## Python Solutions

### Approach 1 — [`Solution0003_AProductArrayPuzzle_Approach1.py`](./Solution0003_AProductArrayPuzzle_Approach1.py)

```python
# Given an array arr[] of n integers, construct a product array res[] (of the same size) such that
# res[i] is equal to the product of all the elements of arr[] except arr[i].
# Example:
# Input: arr = [10, 3, 5, 6, 2]Output: [180, 600, 360, 300, 900]Explanation: For i=0, res[i] = 3 * 5 *
# 6 * 2 is 180.For i = 1, res[i] = 10 * 5 * 6 * 2 is 600.For i = 2, res[i] = 10 * 3 * 6 * 2 is 360.For
# i = 3, res[i] = 10 * 3 * 5 * 2 is 300.For i = 4, res[i] = 10 * 3 * 5 * 6 is 900.
# Input: arr = [12, 0]Output: [0, 12]Explanation: For i = 0, res[i] = 0.For i = 1, res[i] = 12.
# Table of Content
# [Naive Approach] Using Nested Loops - O(n^2) Time and O(1) Space
# [Better approach] Using Prefix and Suffix Array - O(n) Time and O(n) Space
# [Efficient Approach] Using Product Array - O(n) Time and O(1) Space

def productExceptSelf(arr):
    n = len(arr)

    # Initialize the result list as 1
    res = [1] * n

    for i in range(n):

        # Compute the product of all except arr[i]
        for j in range(n):
            if i != j:
                res[i] *= arr[j]

    return res

if __name__ == "__main__":
    arr = [10, 3, 5, 6, 2]
    res = productExceptSelf(arr)
    print(" ".join(map(str, res)))
```

### Approach 2 — [`Solution0003_AProductArrayPuzzle_Approach2.py`](./Solution0003_AProductArrayPuzzle_Approach2.py)

```python
# Given an array arr[] of n integers, construct a product array res[] (of the same size) such that
# res[i] is equal to the product of all the elements of arr[] except arr[i].
# Example:
# Input: arr = [10, 3, 5, 6, 2]Output: [180, 600, 360, 300, 900]Explanation: For i=0, res[i] = 3 * 5 *
# 6 * 2 is 180.For i = 1, res[i] = 10 * 5 * 6 * 2 is 600.For i = 2, res[i] = 10 * 3 * 6 * 2 is 360.For
# i = 3, res[i] = 10 * 3 * 5 * 2 is 300.For i = 4, res[i] = 10 * 3 * 5 * 6 is 900.
# Input: arr = [12, 0]Output: [0, 12]Explanation: For i = 0, res[i] = 0.For i = 1, res[i] = 12.
# Table of Content
# [Naive Approach] Using Nested Loops - O(n^2) Time and O(1) Space
# [Better approach] Using Prefix and Suffix Array - O(n) Time and O(n) Space
# [Efficient Approach] Using Product Array - O(n) Time and O(1) Space

def productExceptSelf(arr):
    n = len(arr)
    prefProduct = [1] * n
    suffProduct = [1] * n
    res = [0] * n

    # Construct the prefProduct array
    for i in range(1, n):
        prefProduct[i] = arr[i - 1] * prefProduct[i - 1]

    # Construct the suffProduct array
    for j in range(n - 2, -1, -1):
        suffProduct[j] = arr[j + 1] * suffProduct[j + 1]

    # Construct the result array using
    # prefProduct[] and suffProduct[]
    for i in range(n):
        res[i] = prefProduct[i] * suffProduct[i]

    return res

if __name__ == '__main__':
    arr = [10, 3, 5, 6, 2]
    res = productExceptSelf(arr)
    print(res)
```

### Approach 3 — [`Solution0003_AProductArrayPuzzle_Approach3.py`](./Solution0003_AProductArrayPuzzle_Approach3.py)

```python
# Given an array arr[] of n integers, construct a product array res[] (of the same size) such that
# res[i] is equal to the product of all the elements of arr[] except arr[i].
# Example:
# Input: arr = [10, 3, 5, 6, 2]Output: [180, 600, 360, 300, 900]Explanation: For i=0, res[i] = 3 * 5 *
# 6 * 2 is 180.For i = 1, res[i] = 10 * 5 * 6 * 2 is 600.For i = 2, res[i] = 10 * 3 * 6 * 2 is 360.For
# i = 3, res[i] = 10 * 3 * 5 * 2 is 300.For i = 4, res[i] = 10 * 3 * 5 * 6 is 900.
# Input: arr = [12, 0]Output: [0, 12]Explanation: For i = 0, res[i] = 0.For i = 1, res[i] = 12.
# Table of Content
# [Naive Approach] Using Nested Loops - O(n^2) Time and O(1) Space
# [Better approach] Using Prefix and Suffix Array - O(n) Time and O(n) Space
# [Efficient Approach] Using Product Array - O(n) Time and O(1) Space

def productExceptSelf(arr):
    zeros = 0
    idx = -1
    prod = 1

    # Count zeros and track the index of the zero
    for i in range(len(arr)):
        if arr[i] == 0:
            zeros += 1
            idx = i
        else:
            prod *= arr[i]

    res = [0] * len(arr)

    # If no zeros, calculate the product for all elements
    if zeros == 0:
        for i in range(len(arr)):
            res[i] = prod // arr[i]
    # If one zero, set product only at the zero's index
    elif zeros == 1:
        res[idx] = prod

    return res


if __name__ == "__main__":
    arr = [10, 3, 5, 6, 2]
    res = productExceptSelf(arr)
    print(" ".join(map(str, res)))
```

## Tests

- [`Solution0003_AProductArrayPuzzle_Approach1_test.py`](../../../../../../test/python/arrays/gfg_0003_a_product_array_puzzle/Solution0003_AProductArrayPuzzle_Approach1_test.py)
- [`Solution0003_AProductArrayPuzzle_Approach2_test.py`](../../../../../../test/python/arrays/gfg_0003_a_product_array_puzzle/Solution0003_AProductArrayPuzzle_Approach2_test.py)
- [`Solution0003_AProductArrayPuzzle_Approach3_test.py`](../../../../../../test/python/arrays/gfg_0003_a_product_array_puzzle/Solution0003_AProductArrayPuzzle_Approach3_test.py)
