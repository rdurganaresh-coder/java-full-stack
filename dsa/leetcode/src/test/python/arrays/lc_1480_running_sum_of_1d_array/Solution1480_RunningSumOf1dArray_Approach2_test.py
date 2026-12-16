import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1480_running_sum_of_1d_array/python'))

import pytest

from Solution1480_RunningSumOf1dArray_Approach2 import Solution1480_RunningSumOf1dArray_Approach2


def test_example1():
    assert Solution1480_RunningSumOf1dArray_Approach2().runningSum([1, 2, 3, 4]) == [1, 3, 6, 10]


def test_example2():
    assert Solution1480_RunningSumOf1dArray_Approach2().runningSum([1, 1, 1, 1, 1]) == [1, 2, 3, 4, 5]


def test_example3():
    assert Solution1480_RunningSumOf1dArray_Approach2().runningSum([3, 1, 2, 10, 1]) == [3, 4, 6, 16, 17]
