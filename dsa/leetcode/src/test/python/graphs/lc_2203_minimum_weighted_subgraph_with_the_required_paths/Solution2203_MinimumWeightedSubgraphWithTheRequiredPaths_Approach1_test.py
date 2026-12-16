import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2203_minimum_weighted_subgraph_with_the_required_paths/python'))

import pytest

from Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1 import Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1


def test_example1():
    assert Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1().minimumWeight(6, [[0, 2, 2], [0, 5, 6], [1, 0, 3], [1, 4, 5], [2, 1, 1], [2, 3, 3], [2, 3, 4], [3, 4, 2], [4, 5, 1]], 0, 1, 5) == 9


def test_example2():
    assert Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1().minimumWeight(3, [[0, 1, 1], [2, 1, 1]], 0, 1, 2) == -1
