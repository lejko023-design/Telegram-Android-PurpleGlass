"""Verify the shipped Material Design 3 baseline in the actual Telegram theme assets."""
import json
from pathlib import Path
from xml.etree import ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "TMessagesProj/src/main/assets"
RES = ROOT / "TMessagesProj/src/main/res"
J = ROOT / "TMessagesProj/src/main/java/org/telegram"
TOKENS = json.loads((ROOT / "Tools/material3_theme.json").read_text())

def rgba(role):
    return int(role if len(role) == 8 else "FF" + role, 16)

def luminance(argb):
    rgb = [(argb >> shift & 255) / 255 for shift in (16, 8, 0)]
    rgb = [v / 12.92 if v <= .04045 else ((v + .055) / 1.055) ** 2.4 for v in rgb]
    return sum(a * b for a, b in zip(rgb, (.2126, .7152, .0722)))

def contrast(a, b):
    a, b = sorted((luminance(a), luminance(b)))
    return (b + .05) / (a + .05)

for name in ("bluebubbles", "day", "arctic", "darkblue", "night"):
    palette = TOKENS["dark" if name in ("darkblue", "night") else "light"]
    values = {}
    for line in (ASSETS / f"{name}.attheme").read_text().splitlines():
        if "=" not in line:
            continue
        key, value = line.split("=", 1)
        if key in TOKENS["telegramRoles"]:
            assert key not in values, f"{name}: duplicate Material 3 color {key}"
            values[key] = int(value[1:], 16) if value.startswith("#") else int(value) & 0xFFFFFFFF
    for key, role in TOKENS["telegramRoles"].items():
        assert values.get(key) == rgba(palette[role]), (name, key, role)
    for fg, bg in (
        ("actionBarDefaultTitle", "actionBarDefault"),
        ("chats_name", "windowBackgroundWhite"),
        ("chats_message", "windowBackgroundWhite"),
        ("dialogTextBlack", "dialogBackground"),
        ("dialogButton", "dialogBackground"),
        ("chat_messageTextIn", "chat_inBubble"),
        ("chat_messageTextOut", "chat_outBubble"),
        ("chat_messagePanelText", "chat_messagePanelBackground"),
        ("chats_actionIcon", "chats_actionBackground"),
        ("glass_tabSelected", "chats_tabletSelectedOverlay"),
        ("glass_tabSelectedText", "glass_targetMainTabs"),
        ("chats_unreadCounterText", "chats_unreadCounter"),
    ):
        assert contrast(values[fg], values[bg]) >= 4.5, (name, fg, bg, contrast(values[fg], values[bg]))
    assert values["chat_inBubble"] >> 24 == 255 and values["chat_outBubble"] >> 24 == 255
    print(f"{name}: {len(values)} semantic keys, opaque messages, 12 accessible color pairs")

for name in ("values", "values-v21", "values-v31", "values-night"):
    ET.parse(RES / name / "styles.xml")
ET.parse(RES / "values/material3_colors.xml")
assert "new PurpleGlassSnowView" not in (J / "ui/LaunchActivity.java").read_text()
assert "Material 3 surfaces replace liquid-glass refraction" in (J / "messenger/LiteMode.java").read_text()
print("Resource XML and removal of the legacy snow overlay checked.")
