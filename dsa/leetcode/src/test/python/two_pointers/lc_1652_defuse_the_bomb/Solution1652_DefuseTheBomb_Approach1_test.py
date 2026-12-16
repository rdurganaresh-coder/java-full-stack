import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1652_defuse_the_bomb/python'))

import pytest

from Solution1652_DefuseTheBomb_Approach1 import Solution1652_DefuseTheBomb_Approach1


def test_example1():
    assert Solution1652_DefuseTheBomb_Approach1().decrypt([5, 7, 1, 4], 3) == [12, 10, 16, 13]


def test_example2():
    assert Solution1652_DefuseTheBomb_Approach1().decrypt([1, 2, 3, 4], 0) == [0, 0, 0, 0]


def test_example3():
    assert Solution1652_DefuseTheBomb_Approach1().decrypt([2, 4, 9, 3], -2) == [12, 5, 6, 13]
