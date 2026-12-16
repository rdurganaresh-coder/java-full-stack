import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1301_number_of_paths_with_max_score/python'))

import pytest

from Solution1301_NumberOfPathsWithMaxScore_Approach2 import Solution1301_NumberOfPathsWithMaxScore_Approach2


def test_example1():
    assert Solution1301_NumberOfPathsWithMaxScore_Approach2().pathsWithMaxScore(['E23', '2X2', '12S']) == [7, 1]


def test_example2():
    assert Solution1301_NumberOfPathsWithMaxScore_Approach2().pathsWithMaxScore(['E12', '1X1', '21S']) == [4, 2]


def test_example3():
    assert Solution1301_NumberOfPathsWithMaxScore_Approach2().pathsWithMaxScore(['E11', 'XXX', '11S']) == [0, 0]
