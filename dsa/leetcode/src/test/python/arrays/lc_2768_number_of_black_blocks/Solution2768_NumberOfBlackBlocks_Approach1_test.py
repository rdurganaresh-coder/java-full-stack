import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2768_number_of_black_blocks/python'))

import pytest

from Solution2768_NumberOfBlackBlocks_Approach1 import Solution2768_NumberOfBlackBlocks_Approach1


def test_example1():
    assert Solution2768_NumberOfBlackBlocks_Approach1().countBlackBlocks(3, 3, [[0, 0]]) == [3, 1, 0, 0, 0]


def test_example2():
    assert Solution2768_NumberOfBlackBlocks_Approach1().countBlackBlocks(3, 3, [[0, 0], [1, 1], [0, 2]]) == [0, 2, 2, 0, 0]
