import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2966_divide_array_into_arrays_with_max_difference/python'))

import pytest

from Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3 import Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3


def test_example1():
    assert Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3().divideArray([1, 3, 4, 8, 7, 9, 3, 5, 1], 2) == [[1, 1, 3], [3, 4, 5], [7, 8, 9]]


def test_example2():
    assert Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3().divideArray([2, 4, 2, 2, 5, 2], 2) == []


def test_example3():
    assert Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3().divideArray([4, 2, 9, 8, 2, 12, 7, 12, 10, 5, 8, 5, 5, 7, 9, 2, 5, 11], 14) == [[2, 2, 2], [4, 5, 5], [5, 5, 7], [7, 8, 8], [9, 9, 10], [11, 12, 12]]
