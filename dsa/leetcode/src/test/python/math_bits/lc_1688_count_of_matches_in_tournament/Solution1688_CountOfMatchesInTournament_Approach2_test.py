import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1688_count_of_matches_in_tournament/python'))

import pytest

from Solution1688_CountOfMatchesInTournament_Approach2 import Solution1688_CountOfMatchesInTournament_Approach2


def test_example1():
    assert Solution1688_CountOfMatchesInTournament_Approach2().numberOfMatches(7) == 6


def test_example2():
    assert Solution1688_CountOfMatchesInTournament_Approach2().numberOfMatches(14) == 13
