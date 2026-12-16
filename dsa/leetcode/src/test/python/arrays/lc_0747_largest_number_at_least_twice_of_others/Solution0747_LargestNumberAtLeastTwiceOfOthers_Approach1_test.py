import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0747_largest_number_at_least_twice_of_others/python'))

import pytest

from Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1 import Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1


def test_example1():
    assert Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1().dominantIndex([3, 6, 1, 0]) == 1


def test_example2():
    assert Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1().dominantIndex([1, 2, 3, 4]) == -1
