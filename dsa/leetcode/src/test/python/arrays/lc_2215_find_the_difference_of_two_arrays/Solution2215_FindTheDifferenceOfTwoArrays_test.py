import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2215_find_the_difference_of_two_arrays/python'))

import pytest

from Solution2215_FindTheDifferenceOfTwoArrays import Solution2215_FindTheDifferenceOfTwoArrays


def test_example1():
    assert sorted(map(repr, Solution2215_FindTheDifferenceOfTwoArrays().findDifference([1, 2, 3], [2, 4, 6]))) == sorted(map(repr, [[1, 3], [4, 6]]))


def test_example2():
    assert sorted(map(repr, Solution2215_FindTheDifferenceOfTwoArrays().findDifference([1, 2, 3, 3], [1, 1, 2, 2]))) == sorted(map(repr, [[3], []]))
