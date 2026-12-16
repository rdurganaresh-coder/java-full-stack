import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst/python'))

import pytest

from Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3 import Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3


def test_example1():
    assert Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3().numOfWays([2, 1, 3]) == 1


def test_example2():
    assert Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3().numOfWays([3, 4, 5, 1, 2]) == 5


def test_example3():
    assert Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3().numOfWays([1, 2, 3]) == 0
