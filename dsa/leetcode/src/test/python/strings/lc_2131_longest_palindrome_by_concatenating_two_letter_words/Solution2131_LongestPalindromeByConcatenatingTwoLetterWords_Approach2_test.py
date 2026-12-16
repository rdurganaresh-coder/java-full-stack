import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2131_longest_palindrome_by_concatenating_two_letter_words/python'))

import pytest

from Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2 import Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2


def test_example1():
    assert Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2().longestPalindrome(['lc', 'cl', 'gg']) == 6


def test_example2():
    assert Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2().longestPalindrome(['ab', 'ty', 'yt', 'lc', 'cl', 'ab']) == 8


def test_example3():
    assert Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2().longestPalindrome(['cc', 'll', 'xx']) == 2
