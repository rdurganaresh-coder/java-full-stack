import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1545_find_kth_bit_in_nth_binary_string/python'))

import pytest

from Solution1545_FindKthBitInNthBinaryString_Approach2 import Solution1545_FindKthBitInNthBinaryString_Approach2


def test_example1():
    assert Solution1545_FindKthBitInNthBinaryString_Approach2().findKthBit(3, 1) == '0'


def test_example2():
    assert Solution1545_FindKthBitInNthBinaryString_Approach2().findKthBit(4, 11) == '1'
