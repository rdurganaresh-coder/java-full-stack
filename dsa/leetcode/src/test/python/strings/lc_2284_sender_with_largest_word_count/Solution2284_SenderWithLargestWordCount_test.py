import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2284_sender_with_largest_word_count/python'))

import pytest

from Solution2284_SenderWithLargestWordCount import Solution2284_SenderWithLargestWordCount


def test_example1():
    assert Solution2284_SenderWithLargestWordCount().largestWordCount(['Hello userTwooo', 'Hi userThree', 'Wonderful day Alice', 'Nice day userThree'], ['Alice', 'userTwo', 'userThree', 'Alice']) == 'Alice'


def test_example2():
    assert Solution2284_SenderWithLargestWordCount().largestWordCount(['How is leetcode for everyone', 'Leetcode is useful for practice'], ['Bob', 'Charlie']) == 'Charlie'
