import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1889_minimum_space_wasted_from_packaging/python'))

import pytest

from Solution1889_MinimumSpaceWastedFromPackaging_Approach2 import Solution1889_MinimumSpaceWastedFromPackaging_Approach2


def test_example1():
    assert Solution1889_MinimumSpaceWastedFromPackaging_Approach2().minWastedSpace([2, 3, 5], [[4, 8], [2, 8]]) == 6


def test_example2():
    assert Solution1889_MinimumSpaceWastedFromPackaging_Approach2().minWastedSpace([2, 3, 5], [[1, 4], [2, 3], [3, 4]]) == -1


def test_example3():
    assert Solution1889_MinimumSpaceWastedFromPackaging_Approach2().minWastedSpace([3, 5, 8, 10, 11, 12], [[12], [11, 9], [10, 5, 14]]) == 9
