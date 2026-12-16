# Problem: A Product Array Puzzle
# Source: https://www.geeksforgeeks.org/a-product-array-puzzle/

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
