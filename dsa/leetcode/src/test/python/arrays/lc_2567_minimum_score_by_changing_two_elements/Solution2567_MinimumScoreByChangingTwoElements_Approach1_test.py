import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2567_minimum_score_by_changing_two_elements/python'))

import pytest

from Solution2567_MinimumScoreByChangingTwoElements_Approach1 import Solution2567_MinimumScoreByChangingTwoElements_Approach1


def test_example1():
    assert Solution2567_MinimumScoreByChangingTwoElements_Approach1().minimizeSum([1, 4, 7, 8, 5]) == 3


def test_example2():
    assert Solution2567_MinimumScoreByChangingTwoElements_Approach1().minimizeSum([1, 4, 3]) == 0
