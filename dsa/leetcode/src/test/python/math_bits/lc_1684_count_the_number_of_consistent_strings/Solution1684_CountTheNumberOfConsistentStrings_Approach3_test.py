import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1684_count_the_number_of_consistent_strings/python'))

import pytest

from Solution1684_CountTheNumberOfConsistentStrings_Approach3 import Solution1684_CountTheNumberOfConsistentStrings_Approach3


def test_example1():
    assert Solution1684_CountTheNumberOfConsistentStrings_Approach3().countConsistentStrings('ab', ['ad', 'bd', 'aaab', 'baa', 'badab']) == 2


def test_example2():
    assert Solution1684_CountTheNumberOfConsistentStrings_Approach3().countConsistentStrings('abc', ['a', 'b', 'c', 'ab', 'ac', 'bc', 'abc']) == 7


def test_example3():
    assert Solution1684_CountTheNumberOfConsistentStrings_Approach3().countConsistentStrings('cad', ['cc', 'acd', 'b', 'ba', 'bac', 'bad', 'ac', 'd']) == 4
