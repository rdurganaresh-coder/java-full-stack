import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1758_minimum_changes_to_make_alternating_binary_string/python'))

import pytest

from Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2 import Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2


def test_example1():
    assert Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2().minOperations('0100') == 1


def test_example2():
    assert Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2().minOperations('10') == 0


def test_example3():
    assert Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2().minOperations('1111') == 2
