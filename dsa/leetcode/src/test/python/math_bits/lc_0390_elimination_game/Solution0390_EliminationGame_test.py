import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0390_elimination_game/python'))

import pytest

from Solution0390_EliminationGame import Solution0390_EliminationGame


def test_example1():
    assert Solution0390_EliminationGame().lastRemaining(9) == 6


def test_example2():
    assert Solution0390_EliminationGame().lastRemaining(1) == 1
