import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3577_count_the_number_of_computer_unlocking_permutations/python'))

import pytest

from Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1 import Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1


def test_example1():
    assert Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1().countPermutations([1, 2, 3]) == 2


def test_example2():
    assert Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1().countPermutations([3, 3, 3, 4, 4, 4]) == 0
