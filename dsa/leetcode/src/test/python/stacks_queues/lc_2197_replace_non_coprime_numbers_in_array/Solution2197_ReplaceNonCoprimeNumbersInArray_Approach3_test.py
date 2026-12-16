import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_2197_replace_non_coprime_numbers_in_array/python'))

import pytest

from Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3 import Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3


def test_example1():
    assert Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3().replaceNonCoprimes([6, 4, 3, 2, 7, 6, 2]) == [12, 7, 6]


def test_example2():
    assert Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3().replaceNonCoprimes([2, 2, 1, 1, 3, 3, 3]) == [2, 1, 1, 3]
