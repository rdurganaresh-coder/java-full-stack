import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2190_most_frequent_number_following_key_in_an_array/python'))

import pytest

from Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1 import Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1


def test_example1():
    assert Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1().mostFrequent([1, 100, 200, 1, 100], 1) == 100


def test_example2():
    assert Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1().mostFrequent([2, 2, 2, 2, 3], 2) == 2
