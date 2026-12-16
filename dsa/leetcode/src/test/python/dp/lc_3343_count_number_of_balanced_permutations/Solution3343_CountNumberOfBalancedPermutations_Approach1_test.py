import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3343_count_number_of_balanced_permutations/python'))

import pytest

from Solution3343_CountNumberOfBalancedPermutations_Approach1 import Solution3343_CountNumberOfBalancedPermutations_Approach1


def test_example1():
    assert Solution3343_CountNumberOfBalancedPermutations_Approach1().countBalancedPermutations('123') == 2


def test_example2():
    assert Solution3343_CountNumberOfBalancedPermutations_Approach1().countBalancedPermutations('112') == 1


def test_example3():
    assert Solution3343_CountNumberOfBalancedPermutations_Approach1().countBalancedPermutations('12345') == 0
