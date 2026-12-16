import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3068_find_the_maximum_sum_of_node_values/python'))

import pytest

from Solution3068_FindTheMaximumSumOfNodeValues_Approach3 import Solution3068_FindTheMaximumSumOfNodeValues_Approach3


def test_example1():
    assert Solution3068_FindTheMaximumSumOfNodeValues_Approach3().maximumValueSum([1, 2, 1], 3, [[0, 1], [0, 2]]) == 6


def test_example2():
    assert Solution3068_FindTheMaximumSumOfNodeValues_Approach3().maximumValueSum([2, 3], 7, [[0, 1]]) == 9


def test_example3():
    assert Solution3068_FindTheMaximumSumOfNodeValues_Approach3().maximumValueSum([7, 7, 7, 7, 7, 7], 3, [[0, 1], [0, 2], [0, 3], [0, 4], [0, 5]]) == 42
