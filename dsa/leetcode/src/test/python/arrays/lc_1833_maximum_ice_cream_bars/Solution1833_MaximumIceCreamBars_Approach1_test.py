import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1833_maximum_ice_cream_bars/python'))

import pytest

from Solution1833_MaximumIceCreamBars_Approach1 import Solution1833_MaximumIceCreamBars_Approach1


def test_example1():
    assert Solution1833_MaximumIceCreamBars_Approach1().maxIceCream([1, 3, 2, 4, 1], 7) == 4


def test_example2():
    assert Solution1833_MaximumIceCreamBars_Approach1().maxIceCream([10, 6, 8, 7, 7, 8], 5) == 0


def test_example3():
    assert Solution1833_MaximumIceCreamBars_Approach1().maxIceCream([1, 6, 3, 1, 2, 5], 20) == 6
