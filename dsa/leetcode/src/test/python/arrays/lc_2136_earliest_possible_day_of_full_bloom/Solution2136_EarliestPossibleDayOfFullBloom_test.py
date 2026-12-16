import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2136_earliest_possible_day_of_full_bloom/python'))

import pytest

from Solution2136_EarliestPossibleDayOfFullBloom import Solution2136_EarliestPossibleDayOfFullBloom


def test_example1():
    assert Solution2136_EarliestPossibleDayOfFullBloom().earliestFullBloom([1, 4, 3], [2, 3, 1]) == 9


def test_example2():
    assert Solution2136_EarliestPossibleDayOfFullBloom().earliestFullBloom([1, 2, 3, 2], [2, 1, 2, 1]) == 9


def test_example3():
    assert Solution2136_EarliestPossibleDayOfFullBloom().earliestFullBloom([1], [1]) == 2
