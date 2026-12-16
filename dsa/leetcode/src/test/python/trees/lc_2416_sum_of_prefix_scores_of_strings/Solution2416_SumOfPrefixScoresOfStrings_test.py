import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2416_sum_of_prefix_scores_of_strings/python'))

import pytest

from Solution2416_SumOfPrefixScoresOfStrings import Solution2416_SumOfPrefixScoresOfStrings


def test_example1():
    assert Solution2416_SumOfPrefixScoresOfStrings().sumPrefixScores(['abc', 'ab', 'bc', 'b']) == [5, 4, 3, 2]


def test_example2():
    assert Solution2416_SumOfPrefixScoresOfStrings().sumPrefixScores(['abcd']) == [4]
