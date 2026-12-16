import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1784_check_if_binary_string_has_at_most_one_segment_of_ones/python'))

import pytest

from Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2 import Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2


def test_example1():
    assert Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2().checkOnesSegment('1001') == False


def test_example2():
    assert Solution1784_CheckIfBinaryStringHasAtMostOneSegmentOfOnes_Approach2().checkOnesSegment('110') == True
