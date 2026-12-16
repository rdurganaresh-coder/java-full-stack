import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1953_maximum_number_of_weeks_for_which_you_can_work/python'))

import pytest

from Solution1953_MaximumNumberOfWeeksForWhichYouCanWork import Solution1953_MaximumNumberOfWeeksForWhichYouCanWork


def test_example1():
    assert Solution1953_MaximumNumberOfWeeksForWhichYouCanWork().numberOfWeeks([1, 2, 3]) == 6


def test_example2():
    assert Solution1953_MaximumNumberOfWeeksForWhichYouCanWork().numberOfWeeks([5, 2, 1]) == 7
