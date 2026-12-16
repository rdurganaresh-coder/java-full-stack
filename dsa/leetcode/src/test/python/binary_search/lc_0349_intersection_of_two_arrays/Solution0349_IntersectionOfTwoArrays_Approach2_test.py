import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0349_intersection_of_two_arrays/python'))

import pytest

from Solution0349_IntersectionOfTwoArrays_Approach2 import Solution0349_IntersectionOfTwoArrays_Approach2


def test_example1():
    assert sorted(map(repr, Solution0349_IntersectionOfTwoArrays_Approach2().intersection([1, 2, 2, 1], [2, 2]))) == sorted(map(repr, [2]))


def test_example2():
    assert sorted(map(repr, Solution0349_IntersectionOfTwoArrays_Approach2().intersection([4, 9, 5], [9, 4, 9, 8, 4]))) == sorted(map(repr, [9, 4]))
