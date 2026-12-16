import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2404_most_frequent_even_element/python'))

import pytest

from Solution2404_MostFrequentEvenElement import Solution2404_MostFrequentEvenElement


def test_example1():
    assert Solution2404_MostFrequentEvenElement().mostFrequentEven([0, 1, 2, 2, 4, 4, 1]) == 2


def test_example2():
    assert Solution2404_MostFrequentEvenElement().mostFrequentEven([4, 4, 4, 9, 2, 4]) == 4


def test_example3():
    assert Solution2404_MostFrequentEvenElement().mostFrequentEven([29, 47, 21, 41, 13, 37, 25, 7]) == -1
