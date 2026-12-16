import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0319_bulb_switcher/python'))

import pytest

from Solution0319_BulbSwitcher import Solution0319_BulbSwitcher


def test_example1():
    assert Solution0319_BulbSwitcher().bulbSwitch(3) == 1


def test_example2():
    assert Solution0319_BulbSwitcher().bulbSwitch(0) == 0


def test_example3():
    assert Solution0319_BulbSwitcher().bulbSwitch(1) == 1
