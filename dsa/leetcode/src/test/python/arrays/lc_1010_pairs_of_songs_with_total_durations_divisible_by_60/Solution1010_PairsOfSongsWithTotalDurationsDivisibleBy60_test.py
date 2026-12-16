import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1010_pairs_of_songs_with_total_durations_divisible_by_60/python'))

import pytest

from Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60 import Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60


def test_example1():
    assert Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60().numPairsDivisibleBy60([30, 20, 150, 100, 40]) == 3


def test_example2():
    assert Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60().numPairsDivisibleBy60([60, 60, 60]) == 3
