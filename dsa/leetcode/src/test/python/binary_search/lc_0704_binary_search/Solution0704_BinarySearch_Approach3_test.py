import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0704_binary_search/python'))

import pytest

from Solution0704_BinarySearch_Approach3 import Solution0704_BinarySearch_Approach3


def test_example1():
    assert Solution0704_BinarySearch_Approach3().search([-1, 0, 3, 5, 9, 12], 9) == 4


def test_example2():
    assert Solution0704_BinarySearch_Approach3().search([-1, 0, 3, 5, 9, 12], 2) == -1
