import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2223_sum_of_scores_of_built_strings/python'))

import pytest

from Solution2223_SumOfScoresOfBuiltStrings import Solution2223_SumOfScoresOfBuiltStrings


def test_example1():
    assert Solution2223_SumOfScoresOfBuiltStrings().sumScores('babab') == 9


def test_example2():
    assert Solution2223_SumOfScoresOfBuiltStrings().sumScores('azbazbzaz') == 14
