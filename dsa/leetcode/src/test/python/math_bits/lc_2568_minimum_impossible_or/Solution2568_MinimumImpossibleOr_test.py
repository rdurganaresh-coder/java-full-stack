import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2568_minimum_impossible_or/python'))

import pytest

from Solution2568_MinimumImpossibleOr import Solution2568_MinimumImpossibleOr


def test_example1():
    assert Solution2568_MinimumImpossibleOr().minImpossibleOR([2, 1]) == 4


def test_example2():
    assert Solution2568_MinimumImpossibleOr().minImpossibleOR([5, 3, 2]) == 1
