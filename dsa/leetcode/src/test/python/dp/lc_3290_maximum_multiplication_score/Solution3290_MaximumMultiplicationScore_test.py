import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3290_maximum_multiplication_score/python'))

import pytest

from Solution3290_MaximumMultiplicationScore import Solution3290_MaximumMultiplicationScore


def test_example1():
    assert Solution3290_MaximumMultiplicationScore().maxScore([3, 2, 5, 6], [2, -6, 4, -5, -3, 2, -7]) == 26


def test_example2():
    assert Solution3290_MaximumMultiplicationScore().maxScore([-1, 4, 5, -2], [-5, -1, -3, -2, -4]) == -1
