import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3539_find_sum_of_array_product_of_magical_sequences/python'))

import pytest

from Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1 import Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1


def test_example1():
    assert Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1().magicalSum(5, 5, [1, 10, 100, 10000, 1000000]) == 991600007


def test_example2():
    assert Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1().magicalSum(2, 2, [5, 4, 3, 2, 1]) == 170


def test_example3():
    assert Solution3539_FindSumOfArrayProductOfMagicalSequences_Approach1().magicalSum(1, 1, [28]) == 28
