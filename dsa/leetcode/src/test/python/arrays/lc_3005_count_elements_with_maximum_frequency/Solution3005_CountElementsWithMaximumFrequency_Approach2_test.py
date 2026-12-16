import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3005_count_elements_with_maximum_frequency/python'))

import pytest

from Solution3005_CountElementsWithMaximumFrequency_Approach2 import Solution3005_CountElementsWithMaximumFrequency_Approach2


def test_example1():
    assert Solution3005_CountElementsWithMaximumFrequency_Approach2().maxFrequencyElements([1, 2, 2, 3, 1, 4]) == 4


def test_example2():
    assert Solution3005_CountElementsWithMaximumFrequency_Approach2().maxFrequencyElements([1, 2, 3, 4, 5]) == 5
