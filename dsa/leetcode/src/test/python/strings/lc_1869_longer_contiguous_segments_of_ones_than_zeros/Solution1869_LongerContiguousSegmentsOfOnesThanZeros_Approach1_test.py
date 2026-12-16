import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1869_longer_contiguous_segments_of_ones_than_zeros/python'))

import pytest

from Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1 import Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1


def test_example1():
    assert Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1().checkZeroOnes('1101') == True


def test_example2():
    assert Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1().checkZeroOnes('111000') == False


def test_example3():
    assert Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1().checkZeroOnes('110100010') == False
