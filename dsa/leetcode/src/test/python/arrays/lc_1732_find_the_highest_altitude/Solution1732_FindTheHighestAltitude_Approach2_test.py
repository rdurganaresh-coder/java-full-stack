import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1732_find_the_highest_altitude/python'))

import pytest

from Solution1732_FindTheHighestAltitude_Approach2 import Solution1732_FindTheHighestAltitude_Approach2


def test_example1():
    assert Solution1732_FindTheHighestAltitude_Approach2().largestAltitude([-5, 1, 5, 0, -7]) == 1


def test_example2():
    assert Solution1732_FindTheHighestAltitude_Approach2().largestAltitude([-4, -3, -2, -1, 4, 3, 2]) == 0
