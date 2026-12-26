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
