import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0350_intersection_of_two_arrays_ii/python'))

import pytest

from Solution0350_IntersectionOfTwoArraysIi import Solution0350_IntersectionOfTwoArraysIi


def test_example1():
    assert sorted(map(repr, Solution0350_IntersectionOfTwoArraysIi().intersect([1, 2, 2, 1], [2, 2]))) == sorted(map(repr, [2, 2]))


def test_example2():
    assert sorted(map(repr, Solution0350_IntersectionOfTwoArraysIi().intersect([4, 9, 5], [9, 4, 9, 8, 4]))) == sorted(map(repr, [4, 9]))
