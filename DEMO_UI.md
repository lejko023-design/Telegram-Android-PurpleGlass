# SCAM/DEMO profile panel

This fork contains a **visual-only local demo** in `ProfileActivity`:

- the username row visibly appends `• SCAM/DEMO`;
- a `Demo Wallet & Gifts` panel immediately follows the username;
- the panel displays editable local values for TON, Stars, and gifts;
- a decorative 🎁 badge is always visible;
- tapping the panel opens a local dialog; values are stored in Android `SharedPreferences` under `profile_demo_values`.

The panel never calls Telegram payment APIs, TON, Stars, Premium, wallet services, or external network endpoints. It does not create transactions or change server/account data. Values are intentionally labeled `DEMO` and should not be presented as real balances.

Defaults:

- TON: `12.5000`
- Stars: `2500`
- Gifts: `🎁 3   ✨ 5   🪙 1`

Change the values by tapping the panel in the profile screen and pressing Save.

## SCAM/DEMO-магазин

Кнопка `Открыть SCAM/DEMO-магазин` показывает локальный магазин тестовых предметов: Gift, Purple Theme и Demo Badge. Покупки списывают только `demo_stars_balance` из `SharedPreferences`, добавляют ID предмета в `demo_inventory` и никогда не вызывают Telegram, TON, Stars или платёжные API. При недостатке локального баланса кнопка недоступна, а проверка дополнительно возвращает понятное сообщение. `Reset DEMO data` восстанавливает тестовый баланс и очищает инвентарь.
