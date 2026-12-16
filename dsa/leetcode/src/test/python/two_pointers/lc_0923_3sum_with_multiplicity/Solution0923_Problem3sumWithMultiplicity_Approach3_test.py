import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0923_3sum_with_multiplicity/python'))

import pytest

from Solution0923_Problem3sumWithMultiplicity_Approach3 import Solution0923_Problem3sumWithMultiplicity_Approach3


def test_example1():
    assert Solution0923_Problem3sumWithMultiplicity_Approach3().threeSumMulti([1, 1, 2, 2, 3, 3, 4, 4, 5, 5], 8) == 20


def test_example2():
    assert Solution0923_Problem3sumWithMultiplicity_Approach3().threeSumMulti([1, 1, 2, 2, 2, 2], 5) == 12


def test_example3():
    assert Solution0923_Problem3sumWithMultiplicity_Approach3().threeSumMulti([2, 1, 3], 6) == 1
