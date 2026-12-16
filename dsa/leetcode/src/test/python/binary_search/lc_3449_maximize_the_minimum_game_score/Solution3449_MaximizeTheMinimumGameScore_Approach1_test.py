import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3449_maximize_the_minimum_game_score/python'))

import pytest

from Solution3449_MaximizeTheMinimumGameScore_Approach1 import Solution3449_MaximizeTheMinimumGameScore_Approach1


def test_example1():
    assert Solution3449_MaximizeTheMinimumGameScore_Approach1().maxScore([2, 4], 3) == 4


def test_example2():
    assert Solution3449_MaximizeTheMinimumGameScore_Approach1().maxScore([1, 2, 3], 5) == 2
