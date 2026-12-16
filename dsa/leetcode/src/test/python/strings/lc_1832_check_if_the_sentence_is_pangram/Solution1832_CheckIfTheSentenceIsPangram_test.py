import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1832_check_if_the_sentence_is_pangram/python'))

import pytest

from Solution1832_CheckIfTheSentenceIsPangram import Solution1832_CheckIfTheSentenceIsPangram


def test_example1():
    assert Solution1832_CheckIfTheSentenceIsPangram().checkIfPangram('thequickbrownfoxjumpsoverthelazydog') == True


def test_example2():
    assert Solution1832_CheckIfTheSentenceIsPangram().checkIfPangram('leetcode') == False
