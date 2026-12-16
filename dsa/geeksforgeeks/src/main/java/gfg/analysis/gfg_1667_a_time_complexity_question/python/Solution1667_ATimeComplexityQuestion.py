# Problem: A Time Complexity Question
# Source: https://www.geeksforgeeks.org/a-time-complexity-question/

# What is the time complexity of following function fun()? Assume that log(x) returns log value in
# base 2.
# Time Complexity of the above function can be written as ?(log 1) + ?(log 2) + ?(log 3) + . . . . +
# ?(log n) which is ?(log n!)Order of growth of 'log n!' and 'n log n' is same for large values of n,
# i.e., ?(log n!) = ?(n log n). So time complexity of fun() is ?(n log n).The expression ?(log n!) =
# ?(n log n) can be easily derived from following Stirling's approximation (or Stirling's formula).
# Sources: https://en.wikipedia.org/wiki/Stirling%27s_approximation

import math
def fun():
    i = 0
    j = 0
    for i in range(1, n + 1):
        for j in range(1,math.log(i) + 1):
            print("GeeksforGeeks")

# This code is contributed by SHUBHAMSINGH10.
