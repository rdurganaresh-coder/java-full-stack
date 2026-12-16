import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2895_minimum_processing_time/python'))

import pytest

from Solution2895_MinimumProcessingTime import Solution2895_MinimumProcessingTime


def test_example1():
    assert Solution2895_MinimumProcessingTime().minProcessingTime([8, 10], [2, 2, 3, 1, 8, 7, 4, 5]) == 16


def test_example2():
    assert Solution2895_MinimumProcessingTime().minProcessingTime([10, 20], [2, 3, 1, 2, 5, 8, 4, 3]) == 23
