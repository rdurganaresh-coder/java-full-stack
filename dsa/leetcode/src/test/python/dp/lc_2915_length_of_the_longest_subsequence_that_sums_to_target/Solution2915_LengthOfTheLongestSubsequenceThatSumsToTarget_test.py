import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2915_length_of_the_longest_subsequence_that_sums_to_target/python'))

import pytest

from Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget import Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget


def test_example1():
    assert Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget().lengthOfLongestSubsequence([1, 2, 3, 4, 5], 9) == 3


def test_example2():
    assert Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget().lengthOfLongestSubsequence([4, 1, 3, 2, 1, 5], 7) == 4


def test_example3():
    assert Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget().lengthOfLongestSubsequence([1, 1, 5, 4, 5], 3) == -1
