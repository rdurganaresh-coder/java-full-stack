import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2490_circular_sentence/python'))

import pytest

from Solution2490_CircularSentence_Approach2 import Solution2490_CircularSentence_Approach2


def test_example1():
    assert Solution2490_CircularSentence_Approach2().isCircularSentence('leetcode exercises sound delightful') == True


def test_example2():
    assert Solution2490_CircularSentence_Approach2().isCircularSentence('eetcode') == True


def test_example3():
    assert Solution2490_CircularSentence_Approach2().isCircularSentence('Leetcode is cool') == False
