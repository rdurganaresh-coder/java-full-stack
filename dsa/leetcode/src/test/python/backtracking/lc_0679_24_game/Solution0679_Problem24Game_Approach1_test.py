import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0679_24_game/python'))

import pytest

from Solution0679_Problem24Game_Approach1 import Solution0679_Problem24Game_Approach1


def test_example1():
    assert Solution0679_Problem24Game_Approach1().judgePoint24([4, 1, 8, 7]) == True


def test_example2():
    assert Solution0679_Problem24Game_Approach1().judgePoint24([1, 2, 1, 2]) == False
