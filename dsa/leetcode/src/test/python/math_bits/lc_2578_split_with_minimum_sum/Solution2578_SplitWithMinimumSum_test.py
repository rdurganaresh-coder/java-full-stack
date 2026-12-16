import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2578_split_with_minimum_sum/python'))

import pytest

from Solution2578_SplitWithMinimumSum import Solution2578_SplitWithMinimumSum


def test_example1():
    assert Solution2578_SplitWithMinimumSum().splitNum(4325) == 59


def test_example2():
    assert Solution2578_SplitWithMinimumSum().splitNum(687) == 75
