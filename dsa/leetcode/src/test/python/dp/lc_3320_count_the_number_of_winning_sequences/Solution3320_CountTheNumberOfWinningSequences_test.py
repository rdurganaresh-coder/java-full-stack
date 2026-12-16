import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3320_count_the_number_of_winning_sequences/python'))

import pytest

from Solution3320_CountTheNumberOfWinningSequences import Solution3320_CountTheNumberOfWinningSequences


def test_example1():
    assert Solution3320_CountTheNumberOfWinningSequences().countWinningSequences('FFF') == 3


def test_example2():
    assert Solution3320_CountTheNumberOfWinningSequences().countWinningSequences('FWEFW') == 18
