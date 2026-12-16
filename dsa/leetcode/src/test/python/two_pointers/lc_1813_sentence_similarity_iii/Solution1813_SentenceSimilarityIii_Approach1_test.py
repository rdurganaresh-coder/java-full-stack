import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1813_sentence_similarity_iii/python'))

import pytest

from Solution1813_SentenceSimilarityIii_Approach1 import Solution1813_SentenceSimilarityIii_Approach1


def test_example1():
    assert Solution1813_SentenceSimilarityIii_Approach1().areSentencesSimilar('My name is Haley', 'My Haley') == True


def test_example2():
    assert Solution1813_SentenceSimilarityIii_Approach1().areSentencesSimilar('of', 'A lot of words') == False


def test_example3():
    assert Solution1813_SentenceSimilarityIii_Approach1().areSentencesSimilar('Eating right now', 'Eating') == True
