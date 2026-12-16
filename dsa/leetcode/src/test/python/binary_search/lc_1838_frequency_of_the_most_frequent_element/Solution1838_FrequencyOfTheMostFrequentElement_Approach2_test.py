import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1838_frequency_of_the_most_frequent_element/python'))

import pytest

from Solution1838_FrequencyOfTheMostFrequentElement_Approach2 import Solution1838_FrequencyOfTheMostFrequentElement_Approach2


def test_example1():
    assert Solution1838_FrequencyOfTheMostFrequentElement_Approach2().maxFrequency([1, 2, 4], 5) == 3


def test_example2():
    assert Solution1838_FrequencyOfTheMostFrequentElement_Approach2().maxFrequency([1, 4, 8, 13], 5) == 2


def test_example3():
    assert Solution1838_FrequencyOfTheMostFrequentElement_Approach2().maxFrequency([3, 9, 6], 2) == 1
