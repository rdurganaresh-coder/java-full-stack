import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1925_count_square_sum_triples/python'))

import pytest

from Solution1925_CountSquareSumTriples_Approach1 import Solution1925_CountSquareSumTriples_Approach1


def test_example1():
    assert Solution1925_CountSquareSumTriples_Approach1().countTriples(5) == 2


def test_example2():
    assert Solution1925_CountSquareSumTriples_Approach1().countTriples(10) == 4
