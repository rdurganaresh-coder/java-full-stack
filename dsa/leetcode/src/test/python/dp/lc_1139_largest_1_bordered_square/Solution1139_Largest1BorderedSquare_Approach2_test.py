import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1139_largest_1_bordered_square/python'))

import pytest

from Solution1139_Largest1BorderedSquare_Approach2 import Solution1139_Largest1BorderedSquare_Approach2


def test_example1():
    assert Solution1139_Largest1BorderedSquare_Approach2().largest1BorderedSquare([[1, 1, 1], [1, 0, 1], [1, 1, 1]]) == 9


def test_example2():
    assert Solution1139_Largest1BorderedSquare_Approach2().largest1BorderedSquare([[1, 1, 0, 0]]) == 1
