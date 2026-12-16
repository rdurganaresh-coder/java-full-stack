import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_1514_path_with_maximum_probability/python'))

import pytest

from Solution1514_PathWithMaximumProbability_Approach2 import Solution1514_PathWithMaximumProbability_Approach2


def test_example1():
    assert Solution1514_PathWithMaximumProbability_Approach2().maxProbability(3, [[0, 1], [1, 2], [0, 2]], [0.5, 0.5, 0.2], 0, 2) == pytest.approx(0.25, abs=1e-5)


def test_example2():
    assert Solution1514_PathWithMaximumProbability_Approach2().maxProbability(3, [[0, 1], [1, 2], [0, 2]], [0.5, 0.5, 0.3], 0, 2) == pytest.approx(0.3, abs=1e-5)


def test_example3():
    assert Solution1514_PathWithMaximumProbability_Approach2().maxProbability(3, [[0, 1]], [0.5], 0, 2) == pytest.approx(0.0, abs=1e-5)
