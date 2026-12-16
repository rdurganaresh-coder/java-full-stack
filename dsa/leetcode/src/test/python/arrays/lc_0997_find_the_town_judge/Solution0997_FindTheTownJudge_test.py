import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0997_find_the_town_judge/python'))

import pytest

from Solution0997_FindTheTownJudge import Solution0997_FindTheTownJudge


def test_example1():
    assert Solution0997_FindTheTownJudge().findJudge(2, [[1, 2]]) == 2


def test_example2():
    assert Solution0997_FindTheTownJudge().findJudge(3, [[1, 3], [2, 3]]) == 3


def test_example3():
    assert Solution0997_FindTheTownJudge().findJudge(3, [[1, 3], [2, 3], [3, 1]]) == -1
