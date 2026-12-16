import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3350_adjacent_increasing_subarrays_detection_ii/python'))

import pytest

from Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1 import Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1


def test_example1():
    assert Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1().maxIncreasingSubarrays([2, 5, 7, 8, 9, 2, 3, 4, 3, 1]) == 3


def test_example2():
    assert Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1().maxIncreasingSubarrays([1, 2, 3, 4, 4, 4, 4, 5, 6, 7]) == 2
