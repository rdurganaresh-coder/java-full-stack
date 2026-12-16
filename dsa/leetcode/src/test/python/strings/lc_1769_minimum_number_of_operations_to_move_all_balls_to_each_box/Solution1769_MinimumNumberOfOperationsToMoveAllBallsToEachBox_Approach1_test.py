import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1769_minimum_number_of_operations_to_move_all_balls_to_each_box/python'))

import pytest

from Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1 import Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1


def test_example1():
    assert Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1().minOperations('110') == [1, 1, 3]


def test_example2():
    assert Solution1769_MinimumNumberOfOperationsToMoveAllBallsToEachBox_Approach1().minOperations('001011') == [11, 8, 5, 4, 3, 4]
