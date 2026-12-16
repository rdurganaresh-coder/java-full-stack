import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0773_sliding_puzzle/python'))

import pytest

from Solution0773_SlidingPuzzle_Approach3 import Solution0773_SlidingPuzzle_Approach3


def test_example1():
    assert Solution0773_SlidingPuzzle_Approach3().slidingPuzzle([[1, 2, 3], [4, 0, 5]]) == 1


def test_example2():
    assert Solution0773_SlidingPuzzle_Approach3().slidingPuzzle([[1, 2, 3], [5, 4, 0]]) == -1


def test_example3():
    assert Solution0773_SlidingPuzzle_Approach3().slidingPuzzle([[4, 1, 2], [5, 0, 3]]) == 5
