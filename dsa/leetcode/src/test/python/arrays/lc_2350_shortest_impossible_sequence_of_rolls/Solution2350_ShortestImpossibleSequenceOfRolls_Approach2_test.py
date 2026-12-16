import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2350_shortest_impossible_sequence_of_rolls/python'))

import pytest

from Solution2350_ShortestImpossibleSequenceOfRolls_Approach2 import Solution2350_ShortestImpossibleSequenceOfRolls_Approach2


def test_example1():
    assert Solution2350_ShortestImpossibleSequenceOfRolls_Approach2().shortestSequence([4, 2, 1, 2, 3, 3, 2, 4, 1], 4) == 3


def test_example2():
    assert Solution2350_ShortestImpossibleSequenceOfRolls_Approach2().shortestSequence([1, 1, 2, 2], 2) == 2


def test_example3():
    assert Solution2350_ShortestImpossibleSequenceOfRolls_Approach2().shortestSequence([1, 1, 3, 2, 2, 2, 3, 3], 4) == 1
