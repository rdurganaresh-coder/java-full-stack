import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1399_count_largest_group/python'))

import pytest

from Solution1399_CountLargestGroup_Approach3 import Solution1399_CountLargestGroup_Approach3


def test_example1():
    assert Solution1399_CountLargestGroup_Approach3().countLargestGroup(13) == 4


def test_example2():
    assert Solution1399_CountLargestGroup_Approach3().countLargestGroup(2) == 2
