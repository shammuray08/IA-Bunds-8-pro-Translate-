from __future__ import annotations


def translate_text(text: str, vocab: dict[str, str]) -> str:
    """Translate a text by replacing recognized words from a vocabulary dictionary.

    The mapping is applied case-sensitively to whole tokens, while preserving unknown
    words exactly as they appeared in the input.
    """
    translated = []
    for token in text.split():
        cleaned = token.strip(".,!?;:\"'()[]{}")
        replacement = vocab.get(cleaned, token)
        translated.append(replacement)
    return " ".join(translated)
