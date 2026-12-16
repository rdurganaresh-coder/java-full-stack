import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2322_minimum_score_after_removals_on_a_tree/python'))

import pytest

from Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2 import Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2


def test_example1():
    assert Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2().minimumScore([1, 5, 5, 4, 11], [[0, 1], [1, 2], [1, 3], [3, 4]]) == 9


def test_example2():
    assert Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2().minimumScore([5, 5, 2, 4, 4, 2], [[0, 1], [1, 2], [5, 2], [4, 3], [1, 3]]) == 0
