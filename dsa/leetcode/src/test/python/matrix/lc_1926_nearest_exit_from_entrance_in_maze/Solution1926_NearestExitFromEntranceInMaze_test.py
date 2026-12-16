import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1926_nearest_exit_from_entrance_in_maze/python'))

import pytest

from Solution1926_NearestExitFromEntranceInMaze import Solution1926_NearestExitFromEntranceInMaze


def test_example1():
    assert Solution1926_NearestExitFromEntranceInMaze().nearestExit([['+', '+', '.', '+'], ['.', '.', '.', '+'], ['+', '+', '+', '.']], [1, 2]) == 1


def test_example2():
    assert Solution1926_NearestExitFromEntranceInMaze().nearestExit([['+', '+', '+'], ['.', '.', '.'], ['+', '+', '+']], [1, 0]) == 2


def test_example3():
    assert Solution1926_NearestExitFromEntranceInMaze().nearestExit([['.', '+']], [0, 0]) == -1
