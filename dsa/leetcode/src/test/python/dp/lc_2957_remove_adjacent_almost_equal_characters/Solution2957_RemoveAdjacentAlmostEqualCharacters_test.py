import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2957_remove_adjacent_almost_equal_characters/python'))

import pytest

from Solution2957_RemoveAdjacentAlmostEqualCharacters import Solution2957_RemoveAdjacentAlmostEqualCharacters


def test_example1():
    assert Solution2957_RemoveAdjacentAlmostEqualCharacters().removeAlmostEqualCharacters('aaaaa') == 2


def test_example2():
    assert Solution2957_RemoveAdjacentAlmostEqualCharacters().removeAlmostEqualCharacters('abddez') == 2


def test_example3():
    assert Solution2957_RemoveAdjacentAlmostEqualCharacters().removeAlmostEqualCharacters('zyxyxyz') == 3
