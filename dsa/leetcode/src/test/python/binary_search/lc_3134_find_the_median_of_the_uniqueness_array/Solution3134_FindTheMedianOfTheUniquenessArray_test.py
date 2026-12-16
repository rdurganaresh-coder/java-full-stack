import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_3134_find_the_median_of_the_uniqueness_array/python'))

import pytest

from Solution3134_FindTheMedianOfTheUniquenessArray import Solution3134_FindTheMedianOfTheUniquenessArray


def test_example1():
    assert Solution3134_FindTheMedianOfTheUniquenessArray().medianOfUniquenessArray([1, 2, 3]) == 1


def test_example2():
    assert Solution3134_FindTheMedianOfTheUniquenessArray().medianOfUniquenessArray([3, 4, 3, 4, 5]) == 2


def test_example3():
    assert Solution3134_FindTheMedianOfTheUniquenessArray().medianOfUniquenessArray([4, 3, 5, 4]) == 2
