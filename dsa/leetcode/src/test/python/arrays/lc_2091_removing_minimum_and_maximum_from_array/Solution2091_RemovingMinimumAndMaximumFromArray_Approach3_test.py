import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2091_removing_minimum_and_maximum_from_array/python'))

import pytest

from Solution2091_RemovingMinimumAndMaximumFromArray_Approach3 import Solution2091_RemovingMinimumAndMaximumFromArray_Approach3


def test_example1():
    assert Solution2091_RemovingMinimumAndMaximumFromArray_Approach3().minimumDeletions([2, 10, 7, 5, 4, 1, 8, 6]) == 5


def test_example2():
    assert Solution2091_RemovingMinimumAndMaximumFromArray_Approach3().minimumDeletions([0, -4, 19, 1, 8, -2, -3, 5]) == 3


def test_example3():
    assert Solution2091_RemovingMinimumAndMaximumFromArray_Approach3().minimumDeletions([101]) == 1
