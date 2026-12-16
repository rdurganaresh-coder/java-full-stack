import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2593_find_score_of_an_array_after_marking_all_elements/python'))

import pytest

from Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1 import Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1


def test_example1():
    assert Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1().findScore([2, 1, 3, 4, 5, 2]) == 7


def test_example2():
    assert Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1().findScore([2, 3, 5, 1, 3, 2]) == 5
