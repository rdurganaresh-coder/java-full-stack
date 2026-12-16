import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1659_maximize_grid_happiness/python'))

import pytest

from Solution1659_MaximizeGridHappiness_Approach2 import Solution1659_MaximizeGridHappiness_Approach2


def test_example1():
    assert Solution1659_MaximizeGridHappiness_Approach2().getMaxGridHappiness(2, 3, 1, 2) == 240


def test_example2():
    assert Solution1659_MaximizeGridHappiness_Approach2().getMaxGridHappiness(3, 1, 2, 1) == 260


def test_example3():
    assert Solution1659_MaximizeGridHappiness_Approach2().getMaxGridHappiness(2, 2, 4, 0) == 240
