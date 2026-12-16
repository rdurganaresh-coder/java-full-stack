import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2280_minimum_lines_to_represent_a_line_chart/python'))

import pytest

from Solution2280_MinimumLinesToRepresentALineChart import Solution2280_MinimumLinesToRepresentALineChart


def test_example1():
    assert Solution2280_MinimumLinesToRepresentALineChart().minimumLines([[1, 7], [2, 6], [3, 5], [4, 4], [5, 4], [6, 3], [7, 2], [8, 1]]) == 3


def test_example2():
    assert Solution2280_MinimumLinesToRepresentALineChart().minimumLines([[3, 4], [1, 2], [7, 8], [2, 3]]) == 1
