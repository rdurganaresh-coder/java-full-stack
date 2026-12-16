import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1503_last_moment_before_all_ants_fall_out_of_a_plank/python'))

import pytest

from Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank import Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank


def test_example1():
    assert Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank().getLastMoment(4, [4, 3], [0, 1]) == 4


def test_example2():
    assert Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank().getLastMoment(7, [], [0, 1, 2, 3, 4, 5, 6, 7]) == 7


def test_example3():
    assert Solution1503_LastMomentBeforeAllAntsFallOutOfAPlank().getLastMoment(7, [0, 1, 2, 3, 4, 5, 6, 7], []) == 7
