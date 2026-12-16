import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1927_sum_game/python'))

import pytest

from Solution1927_SumGame_Approach3 import Solution1927_SumGame_Approach3


def test_example1():
    assert Solution1927_SumGame_Approach3().sumGame('5023') == False


def test_example2():
    assert Solution1927_SumGame_Approach3().sumGame('25??') == True


def test_example3():
    assert Solution1927_SumGame_Approach3().sumGame('?3295???') == False
