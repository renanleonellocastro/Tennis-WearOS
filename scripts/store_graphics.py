"""Builds the Google Play images from the screenshots in docs/images.

Writes into docs/store: the 512 px icon, the 1024 x 500 feature graphic and
the Wear OS screenshots of each language (square, no frame, as Play asks).
Needs the Pillow package. Run from the root of the repository:

    python3 scripts/store_graphics.py
"""

from pathlib import Path

from PIL import Image, ImageDraw, ImageFont

IMAGES = Path("docs/images")
STORE = Path("docs/store")
LANGUAGES = ("en", "pt")
STORE_SCREENS = ("03-match", "04-ending", "08-report", "09-report-serve", "11-share", "13-practice")
FEATURE_SCREENS = ("03-match", "09-report-serve", "13-practice")
COURT = (27, 94, 32)
BALL = (212, 225, 87)
WHITE = (255, 255, 255)
ICON_SIZE = 512
FEATURE_SIZE = (1024, 500)
FEATURE_SCREEN_SIZE = 280
TAGLINES = {"en": "Every point, on your wrist", "pt": "Cada ponto, no seu pulso"}


def tennis_ball(size: int) -> Image.Image:
    image = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    draw = ImageDraw.Draw(image)
    draw.ellipse((0, 0, size - 1, size - 1), fill=COURT)
    inset = size // 8
    draw.ellipse((inset, inset, size - inset, size - inset), fill=BALL)
    seam = size // 20
    draw.arc((-size // 3, inset, size // 3, size - inset), -60, 60, fill=WHITE, width=seam)
    draw.arc((size - size // 3, inset, size + size // 3, size - inset), 120, 240, fill=WHITE, width=seam)
    return image


def round_screen(path: Path, size: int) -> Image.Image:
    screen = Image.open(path).convert("RGBA").resize((size, size))
    mask = Image.new("L", (size, size), 0)
    ImageDraw.Draw(mask).ellipse((0, 0, size - 1, size - 1), fill=255)
    screen.putalpha(mask)
    return screen


def feature_graphic(language: str) -> Image.Image:
    image = Image.new("RGB", FEATURE_SIZE, COURT)
    draw = ImageDraw.Draw(image)
    draw.text((40, 40), "Tennis", fill=BALL, font=ImageFont.load_default(size=64))
    draw.text((40, 120), TAGLINES[language], fill=WHITE, font=ImageFont.load_default(size=30))
    for index, name in enumerate(FEATURE_SCREENS):
        screen = round_screen(IMAGES / language / f"{name}.png", FEATURE_SCREEN_SIZE)
        image.paste(screen, (60 + index * 320, 200 - (index % 2) * 20), screen)
    return image


def copy_screens(language: str) -> None:
    folder = STORE / f"screens-{language}"
    folder.mkdir(parents=True, exist_ok=True)
    for name in STORE_SCREENS:
        Image.open(IMAGES / language / f"{name}.png").convert("RGB").save(folder / f"{name}.png")


def main() -> None:
    STORE.mkdir(parents=True, exist_ok=True)
    tennis_ball(ICON_SIZE).save(STORE / "icon-512.png")
    for language in LANGUAGES:
        feature_graphic(language).save(STORE / f"feature-{language}.png")
        copy_screens(language)


if __name__ == "__main__":
    main()
