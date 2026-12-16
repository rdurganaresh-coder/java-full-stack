import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0845_longest_mountain_in_array/python'))

import pytest

from Solution0845_LongestMountainInArray_Approach3 import Solution0845_LongestMountainInArray_Approach3


def test_example1():
    assert Solution0845_LongestMountainInArray_Approach3().longestMountain([2, 1, 4, 7, 3, 2, 5]) == 5


def test_example2():
    assert Solution0845_LongestMountainInArray_Approach3().longestMountain([2, 2, 2]) == 0
