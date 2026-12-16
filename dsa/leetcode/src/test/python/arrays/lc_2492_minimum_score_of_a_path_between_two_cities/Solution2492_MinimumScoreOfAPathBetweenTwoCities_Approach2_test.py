import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2492_minimum_score_of_a_path_between_two_cities/python'))

import pytest

from Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2 import Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2


def test_example1():
    assert Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2().minScore(4, [[1, 2, 9], [2, 3, 6], [2, 4, 5], [1, 4, 7]]) == 5


def test_example2():
    assert Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2().minScore(4, [[1, 2, 2], [1, 3, 4], [3, 4, 7]]) == 2
