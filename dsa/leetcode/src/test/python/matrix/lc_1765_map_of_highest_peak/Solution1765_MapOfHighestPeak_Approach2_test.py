import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1765_map_of_highest_peak/python'))

import pytest

from Solution1765_MapOfHighestPeak_Approach2 import Solution1765_MapOfHighestPeak_Approach2


def test_example1():
    assert Solution1765_MapOfHighestPeak_Approach2().highestPeak([[0, 1], [0, 0]]) == [[1, 0], [2, 1]]


def test_example2():
    assert Solution1765_MapOfHighestPeak_Approach2().highestPeak([[0, 0, 1], [1, 0, 0], [0, 0, 0]]) == [[1, 1, 0], [0, 1, 1], [1, 2, 2]]
