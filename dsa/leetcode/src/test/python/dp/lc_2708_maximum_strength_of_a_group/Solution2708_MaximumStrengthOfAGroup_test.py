import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2708_maximum_strength_of_a_group/python'))

import pytest

from Solution2708_MaximumStrengthOfAGroup import Solution2708_MaximumStrengthOfAGroup


def test_example1():
    assert Solution2708_MaximumStrengthOfAGroup().maxStrength([3, -1, -5, 2, 5, -9]) == 1350


def test_example2():
    assert Solution2708_MaximumStrengthOfAGroup().maxStrength([-4, -5, -4]) == 20
