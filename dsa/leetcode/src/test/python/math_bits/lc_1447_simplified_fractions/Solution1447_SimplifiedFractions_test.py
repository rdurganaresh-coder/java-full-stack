import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1447_simplified_fractions/python'))

import pytest

from Solution1447_SimplifiedFractions import Solution1447_SimplifiedFractions


def test_example1():
    assert sorted(map(repr, Solution1447_SimplifiedFractions().simplifiedFractions(2))) == sorted(map(repr, ['1/2']))


def test_example2():
    assert sorted(map(repr, Solution1447_SimplifiedFractions().simplifiedFractions(3))) == sorted(map(repr, ['1/2', '1/3', '2/3']))


def test_example3():
    assert sorted(map(repr, Solution1447_SimplifiedFractions().simplifiedFractions(4))) == sorted(map(repr, ['1/2', '1/3', '1/4', '2/3', '3/4']))
