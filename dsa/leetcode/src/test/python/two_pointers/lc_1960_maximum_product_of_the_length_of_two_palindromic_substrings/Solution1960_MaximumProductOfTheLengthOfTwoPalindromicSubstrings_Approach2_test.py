import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1960_maximum_product_of_the_length_of_two_palindromic_substrings/python'))

import pytest

from Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2 import Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2


def test_example1():
    assert Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2().maxProduct('ababbb') == 9


def test_example2():
    assert Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings_Approach2().maxProduct('zaaaxbbby') == 9
