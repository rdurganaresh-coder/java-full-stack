import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0477_total_hamming_distance/python'))

import pytest

from Solution0477_TotalHammingDistance import Solution0477_TotalHammingDistance


def test_example1():
    assert Solution0477_TotalHammingDistance().totalHammingDistance([4, 14, 2]) == 6


def test_example2():
    assert Solution0477_TotalHammingDistance().totalHammingDistance([4, 14, 4]) == 4
