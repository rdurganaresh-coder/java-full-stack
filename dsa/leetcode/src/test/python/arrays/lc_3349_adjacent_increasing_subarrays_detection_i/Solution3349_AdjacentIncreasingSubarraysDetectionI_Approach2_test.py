import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3349_adjacent_increasing_subarrays_detection_i/python'))

import pytest

from Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2 import Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2


def test_example1():
    assert Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2().hasIncreasingSubarrays([2, 5, 7, 8, 9, 2, 3, 4, 3, 1], 3) == True


def test_example2():
    assert Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2().hasIncreasingSubarrays([1, 2, 3, 4, 4, 4, 4, 5, 6, 7], 5) == False
