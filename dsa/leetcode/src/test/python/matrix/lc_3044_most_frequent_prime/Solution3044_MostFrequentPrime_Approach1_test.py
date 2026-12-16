import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3044_most_frequent_prime/python'))

import pytest

from Solution3044_MostFrequentPrime_Approach1 import Solution3044_MostFrequentPrime_Approach1


def test_example1():
    assert Solution3044_MostFrequentPrime_Approach1().mostFrequentPrime([[1, 1], [9, 9], [1, 1]]) == 19


def test_example2():
    assert Solution3044_MostFrequentPrime_Approach1().mostFrequentPrime([[7]]) == -1


def test_example3():
    assert Solution3044_MostFrequentPrime_Approach1().mostFrequentPrime([[9, 7, 8], [4, 6, 5], [2, 8, 6]]) == 97
