import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0672_bulb_switcher_ii/python'))

import pytest

from Solution0672_BulbSwitcherIi_Approach1 import Solution0672_BulbSwitcherIi_Approach1


def test_example1():
    assert Solution0672_BulbSwitcherIi_Approach1().flipLights(1, 1) == 2


def test_example2():
    assert Solution0672_BulbSwitcherIi_Approach1().flipLights(2, 1) == 3


def test_example3():
    assert Solution0672_BulbSwitcherIi_Approach1().flipLights(3, 1) == 4
