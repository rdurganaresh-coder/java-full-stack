import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3485_longest_common_prefix_of_k_strings_after_removal/python'))

import pytest

from Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2 import Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2


def test_example1():
    assert Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2().longestCommonPrefix(['jump', 'run', 'run', 'jump', 'run'], 2) == [3, 4, 4, 3, 4]


def test_example2():
    assert Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach2().longestCommonPrefix(['dog', 'racer', 'car'], 2) == [0, 0, 0]
