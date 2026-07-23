import unittest

from garnet_translate import translate_text


class TranslateTextTests(unittest.TestCase):
    def test_translate_text_replaces_known_words(self):
        text = "hello world"
        self.assertEqual(
            translate_text(text, {"hello": "hola", "world": "mundo"}),
            "hola mundo",
        )

    def test_translate_text_leaves_unknown_words_unchanged(self):
        text = "hello unknown"
        self.assertEqual(
            translate_text(text, {"hello": "hola"}),
            "hola unknown",
        )


if __name__ == "__main__":
    unittest.main()
