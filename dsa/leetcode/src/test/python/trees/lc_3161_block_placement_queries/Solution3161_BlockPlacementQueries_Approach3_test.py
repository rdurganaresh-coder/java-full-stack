import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3161_block_placement_queries/python'))

import pytest

from Solution3161_BlockPlacementQueries_Approach3 import Solution3161_BlockPlacementQueries_Approach3


def test_example1():
    assert Solution3161_BlockPlacementQueries_Approach3().getResults([[1, 2], [2, 3, 3], [2, 3, 1], [2, 2, 2]]) == [False, True, True]


def test_example2():
    assert Solution3161_BlockPlacementQueries_Approach3().getResults([[1, 7], [2, 7, 6], [1, 2], [2, 7, 5], [2, 7, 6]]) == [True, True, False]
