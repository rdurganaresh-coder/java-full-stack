import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1191_k_concatenation_maximum_sum/python'))

import pytest

from Solution1191_KConcatenationMaximumSum import Solution1191_KConcatenationMaximumSum


def test_example1():
    assert Solution1191_KConcatenationMaximumSum().kConcatenationMaxSum([1, 2], 3) == 9


def test_example2():
    assert Solution1191_KConcatenationMaximumSum().kConcatenationMaxSum([1, -2, 1], 5) == 2


def test_example3():
    assert Solution1191_KConcatenationMaximumSum().kConcatenationMaxSum([-1, -2], 7) == 0
