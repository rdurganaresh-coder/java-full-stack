import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2101_detonate_the_maximum_bombs/python'))

import pytest

from Solution2101_DetonateTheMaximumBombs import Solution2101_DetonateTheMaximumBombs


def test_example1():
    assert Solution2101_DetonateTheMaximumBombs().maximumDetonation([[2, 1, 3], [6, 1, 4]]) == 2


def test_example2():
    assert Solution2101_DetonateTheMaximumBombs().maximumDetonation([[1, 1, 5], [10, 10, 5]]) == 1


def test_example3():
    assert Solution2101_DetonateTheMaximumBombs().maximumDetonation([[1, 2, 3], [2, 3, 1], [3, 4, 2], [4, 5, 3], [5, 6, 4]]) == 5
