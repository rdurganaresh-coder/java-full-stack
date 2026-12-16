import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0821_shortest_distance_to_a_character/python'))

import pytest

from Solution0821_ShortestDistanceToACharacter import Solution0821_ShortestDistanceToACharacter


def test_example1():
    assert Solution0821_ShortestDistanceToACharacter().shortestToChar('loveleetcode', 'e') == [3, 2, 1, 0, 1, 0, 0, 1, 2, 2, 1, 0]


def test_example2():
    assert Solution0821_ShortestDistanceToACharacter().shortestToChar('aaab', 'b') == [3, 2, 1, 0]
