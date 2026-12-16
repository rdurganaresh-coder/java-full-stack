import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2954_count_the_number_of_infection_sequences/python'))

import pytest

from Solution2954_CountTheNumberOfInfectionSequences import Solution2954_CountTheNumberOfInfectionSequences


def test_example1():
    assert Solution2954_CountTheNumberOfInfectionSequences().numberOfSequence(5, [0, 4]) == 4


def test_example2():
    assert Solution2954_CountTheNumberOfInfectionSequences().numberOfSequence(4, [1]) == 3
