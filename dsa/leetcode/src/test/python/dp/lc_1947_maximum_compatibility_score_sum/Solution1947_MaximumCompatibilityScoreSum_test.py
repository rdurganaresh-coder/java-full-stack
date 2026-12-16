import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1947_maximum_compatibility_score_sum/python'))

import pytest

from Solution1947_MaximumCompatibilityScoreSum import Solution1947_MaximumCompatibilityScoreSum


def test_example1():
    assert Solution1947_MaximumCompatibilityScoreSum().maxCompatibilitySum([[1, 1, 0], [1, 0, 1], [0, 0, 1]], [[1, 0, 0], [0, 0, 1], [1, 1, 0]]) == 8


def test_example2():
    assert Solution1947_MaximumCompatibilityScoreSum().maxCompatibilitySum([[0, 0], [0, 0], [0, 0]], [[1, 1], [1, 1], [1, 1]]) == 0
