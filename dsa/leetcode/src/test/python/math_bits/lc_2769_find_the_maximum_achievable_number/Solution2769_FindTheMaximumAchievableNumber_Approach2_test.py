import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2769_find_the_maximum_achievable_number/python'))

import pytest

from Solution2769_FindTheMaximumAchievableNumber_Approach2 import Solution2769_FindTheMaximumAchievableNumber_Approach2


def test_example1():
    assert Solution2769_FindTheMaximumAchievableNumber_Approach2().theMaximumAchievableX(4, 1) == 6


def test_example2():
    assert Solution2769_FindTheMaximumAchievableNumber_Approach2().theMaximumAchievableX(3, 2) == 7
