import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3522_calculate_score_after_performing_instructions/python'))

import pytest

from Solution3522_CalculateScoreAfterPerformingInstructions_Approach1 import Solution3522_CalculateScoreAfterPerformingInstructions_Approach1


def test_example1():
    assert Solution3522_CalculateScoreAfterPerformingInstructions_Approach1().calculateScore(['jump', 'add', 'add', 'jump', 'add', 'jump'], [2, 1, 3, 1, -2, -3]) == 1


def test_example2():
    assert Solution3522_CalculateScoreAfterPerformingInstructions_Approach1().calculateScore(['jump', 'add', 'add'], [3, 1, 1]) == 0


def test_example3():
    assert Solution3522_CalculateScoreAfterPerformingInstructions_Approach1().calculateScore(['jump'], [0]) == 0
