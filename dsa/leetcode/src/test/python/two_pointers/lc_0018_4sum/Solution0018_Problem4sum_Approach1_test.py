import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0018_4sum/python'))

import pytest

from Solution0018_Problem4sum_Approach1 import Solution0018_Problem4sum_Approach1


def test_example1():
    assert sorted(map(repr, Solution0018_Problem4sum_Approach1().fourSum([1, 0, -1, 0, -2, 2], 0))) == sorted(map(repr, [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]))


def test_example2():
    assert sorted(map(repr, Solution0018_Problem4sum_Approach1().fourSum([2, 2, 2, 2, 2], 8))) == sorted(map(repr, [[2, 2, 2, 2]]))
