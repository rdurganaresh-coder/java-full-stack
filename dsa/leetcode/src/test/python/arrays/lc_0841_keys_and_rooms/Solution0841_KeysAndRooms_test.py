import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0841_keys_and_rooms/python'))

import pytest

from Solution0841_KeysAndRooms import Solution0841_KeysAndRooms


def test_example1():
    assert Solution0841_KeysAndRooms().canVisitAllRooms([[1], [2], [3], []]) == True


def test_example2():
    assert Solution0841_KeysAndRooms().canVisitAllRooms([[1, 3], [3, 0, 1], [2], [0]]) == False
