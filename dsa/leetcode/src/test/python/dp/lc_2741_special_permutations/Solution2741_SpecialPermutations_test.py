import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2741_special_permutations/python'))

import pytest

from Solution2741_SpecialPermutations import Solution2741_SpecialPermutations


def test_example1():
    assert Solution2741_SpecialPermutations().specialPerm([2, 3, 6]) == 2


def test_example2():
    assert Solution2741_SpecialPermutations().specialPerm([1, 4, 3]) == 2
