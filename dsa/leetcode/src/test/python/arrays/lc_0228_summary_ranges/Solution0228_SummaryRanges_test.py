import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0228_summary_ranges/python'))

import pytest

from Solution0228_SummaryRanges import Solution0228_SummaryRanges


def test_example1():
    assert Solution0228_SummaryRanges().summaryRanges([0, 1, 2, 4, 5, 7]) == ['0->2', '4->5', '7']


def test_example2():
    assert Solution0228_SummaryRanges().summaryRanges([0, 2, 3, 4, 6, 8, 9]) == ['0', '2->4', '6', '8->9']
