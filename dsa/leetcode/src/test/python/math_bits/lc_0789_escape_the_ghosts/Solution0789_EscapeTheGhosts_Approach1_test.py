import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0789_escape_the_ghosts/python'))

import pytest

from Solution0789_EscapeTheGhosts_Approach1 import Solution0789_EscapeTheGhosts_Approach1


def test_example1():
    assert Solution0789_EscapeTheGhosts_Approach1().escapeGhosts([[1, 0], [0, 3]], [0, 1]) == True


def test_example2():
    assert Solution0789_EscapeTheGhosts_Approach1().escapeGhosts([[1, 0]], [2, 0]) == False


def test_example3():
    assert Solution0789_EscapeTheGhosts_Approach1().escapeGhosts([[2, 0]], [1, 0]) == False
