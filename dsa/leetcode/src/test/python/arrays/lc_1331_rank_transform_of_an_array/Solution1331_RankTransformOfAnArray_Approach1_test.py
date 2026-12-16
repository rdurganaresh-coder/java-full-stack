import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1331_rank_transform_of_an_array/python'))

import pytest

from Solution1331_RankTransformOfAnArray_Approach1 import Solution1331_RankTransformOfAnArray_Approach1


def test_example1():
    assert Solution1331_RankTransformOfAnArray_Approach1().arrayRankTransform([40, 10, 20, 30]) == [4, 1, 2, 3]


def test_example2():
    assert Solution1331_RankTransformOfAnArray_Approach1().arrayRankTransform([100, 100, 100]) == [1, 1, 1]


def test_example3():
    assert Solution1331_RankTransformOfAnArray_Approach1().arrayRankTransform([37, 12, 28, 9, 100, 56, 80, 5, 12]) == [5, 3, 4, 2, 8, 6, 7, 1, 3]
