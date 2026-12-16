import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0001_two_sum/python'))

import pytest

from Solution0001_TwoSum_Approach1 import Solution0001_TwoSum_Approach1


def test_example1():
    assert sorted(map(repr, Solution0001_TwoSum_Approach1().twoSum([2, 7, 11, 15], 9))) == sorted(map(repr, [0, 1]))


def test_example2():
    assert sorted(map(repr, Solution0001_TwoSum_Approach1().twoSum([3, 2, 4], 6))) == sorted(map(repr, [1, 2]))


def test_example3():
    assert sorted(map(repr, Solution0001_TwoSum_Approach1().twoSum([3, 3], 6))) == sorted(map(repr, [0, 1]))
