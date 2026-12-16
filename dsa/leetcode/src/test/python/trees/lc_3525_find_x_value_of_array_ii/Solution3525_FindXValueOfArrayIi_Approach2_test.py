import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3525_find_x_value_of_array_ii/python'))

import pytest

from Solution3525_FindXValueOfArrayIi_Approach2 import Solution3525_FindXValueOfArrayIi_Approach2


def test_example1():
    assert Solution3525_FindXValueOfArrayIi_Approach2().resultArray([1, 2, 3, 4, 5], 3, [[2, 2, 0, 2], [3, 3, 3, 0], [0, 1, 0, 1]]) == [2, 2, 2]


def test_example2():
    assert Solution3525_FindXValueOfArrayIi_Approach2().resultArray([1, 2, 4, 8, 16, 32], 4, [[0, 2, 0, 2], [0, 2, 0, 1]]) == [1, 0]


def test_example3():
    assert Solution3525_FindXValueOfArrayIi_Approach2().resultArray([1, 1, 2, 1, 1], 2, [[2, 1, 0, 1]]) == [5]
