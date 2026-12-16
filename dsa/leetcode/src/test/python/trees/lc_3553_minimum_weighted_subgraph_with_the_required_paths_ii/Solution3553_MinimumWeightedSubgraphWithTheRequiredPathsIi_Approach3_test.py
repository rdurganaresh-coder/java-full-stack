import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii/python'))

import pytest

from Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3 import Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3


def test_example1():
    assert Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3().minimumWeight([[0, 1, 2], [1, 2, 3], [1, 3, 5], [1, 4, 4], [2, 5, 6]], [[2, 3, 4], [0, 2, 5]]) == [12, 11]


def test_example2():
    assert Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3().minimumWeight([[1, 0, 8], [0, 2, 7]], [[0, 1, 2]]) == [15]
