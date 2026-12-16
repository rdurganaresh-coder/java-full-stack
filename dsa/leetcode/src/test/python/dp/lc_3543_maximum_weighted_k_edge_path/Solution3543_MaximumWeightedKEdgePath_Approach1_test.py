import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3543_maximum_weighted_k_edge_path/python'))

import pytest

from Solution3543_MaximumWeightedKEdgePath_Approach1 import Solution3543_MaximumWeightedKEdgePath_Approach1


def test_example1():
    assert Solution3543_MaximumWeightedKEdgePath_Approach1().maxWeight(3, [[0, 1, 1], [1, 2, 2]], 2, 4) == 3


def test_example2():
    assert Solution3543_MaximumWeightedKEdgePath_Approach1().maxWeight(3, [[0, 1, 2], [0, 2, 3]], 1, 3) == 2


def test_example3():
    assert Solution3543_MaximumWeightedKEdgePath_Approach1().maxWeight(3, [[0, 1, 6], [1, 2, 8]], 1, 6) == -1
