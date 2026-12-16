import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2321_maximum_score_of_spliced_array/python'))

import pytest

from Solution2321_MaximumScoreOfSplicedArray import Solution2321_MaximumScoreOfSplicedArray


def test_example1():
    assert Solution2321_MaximumScoreOfSplicedArray().maximumsSplicedArray([60, 60, 60], [10, 90, 10]) == 210


def test_example2():
    assert Solution2321_MaximumScoreOfSplicedArray().maximumsSplicedArray([20, 40, 20, 70, 30], [50, 20, 50, 40, 20]) == 220


def test_example3():
    assert Solution2321_MaximumScoreOfSplicedArray().maximumsSplicedArray([7, 11, 13], [1, 1, 1]) == 31
