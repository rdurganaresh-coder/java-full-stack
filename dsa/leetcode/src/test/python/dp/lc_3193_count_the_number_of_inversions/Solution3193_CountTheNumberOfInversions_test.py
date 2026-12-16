import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3193_count_the_number_of_inversions/python'))

import pytest

from Solution3193_CountTheNumberOfInversions import Solution3193_CountTheNumberOfInversions


def test_example1():
    assert Solution3193_CountTheNumberOfInversions().numberOfPermutations(3, [[2, 2], [0, 0]]) == 2


def test_example2():
    assert Solution3193_CountTheNumberOfInversions().numberOfPermutations(3, [[2, 2], [1, 1], [0, 0]]) == 1


def test_example3():
    assert Solution3193_CountTheNumberOfInversions().numberOfPermutations(2, [[0, 0], [1, 0]]) == 1
