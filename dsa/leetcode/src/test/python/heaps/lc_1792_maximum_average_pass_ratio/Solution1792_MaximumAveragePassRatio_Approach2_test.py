import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1792_maximum_average_pass_ratio/python'))

import pytest

from Solution1792_MaximumAveragePassRatio_Approach2 import Solution1792_MaximumAveragePassRatio_Approach2


def test_example1():
    assert Solution1792_MaximumAveragePassRatio_Approach2().maxAverageRatio([[1, 2], [3, 5], [2, 2]], 2) == pytest.approx(0.78333, abs=1e-5)


def test_example2():
    assert Solution1792_MaximumAveragePassRatio_Approach2().maxAverageRatio([[2, 4], [3, 9], [4, 5], [2, 10]], 4) == pytest.approx(0.53485, abs=1e-5)
