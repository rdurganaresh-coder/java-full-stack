import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1566_detect_pattern_of_length_m_repeated_k_or_more_times/python'))

import pytest

from Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1 import Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1


def test_example1():
    assert Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1().containsPattern([1, 2, 4, 4, 4, 4], 1, 3) == True


def test_example2():
    assert Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1().containsPattern([1, 2, 1, 2, 1, 1, 1, 3], 2, 2) == True


def test_example3():
    assert Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1().containsPattern([1, 2, 1, 2, 1, 3], 2, 3) == False
