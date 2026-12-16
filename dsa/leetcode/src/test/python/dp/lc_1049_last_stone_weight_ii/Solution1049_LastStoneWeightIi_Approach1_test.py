import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1049_last_stone_weight_ii/python'))

import pytest

from Solution1049_LastStoneWeightIi_Approach1 import Solution1049_LastStoneWeightIi_Approach1


def test_example1():
    assert Solution1049_LastStoneWeightIi_Approach1().lastStoneWeightII([2, 7, 4, 1, 8, 1]) == 1


def test_example2():
    assert Solution1049_LastStoneWeightIi_Approach1().lastStoneWeightII([31, 26, 33, 21, 40]) == 5
