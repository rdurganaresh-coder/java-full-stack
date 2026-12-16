import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3367_maximize_sum_of_weights_after_edge_removals/python'))

import pytest

from Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3 import Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3


def test_example1():
    assert Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3().maximizeSumOfWeights([[0, 1, 4], [0, 2, 2], [2, 3, 12], [2, 4, 6]], 2) == 22


def test_example2():
    assert Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3().maximizeSumOfWeights([[0, 1, 5], [1, 2, 10], [0, 3, 15], [3, 4, 20], [3, 5, 5], [0, 6, 10]], 3) == 65
