# MY BUDGET - Complete UI Text Inventory

Extraction only. English text is recorded as rendered/source text; HTML entities and whitespace are normalized. Interpolation tokens are retained where captured. Hidden modal/dialog text that can be shown to users is included.

## Summary

- Unique strings: **1278** distinct text values, including the approved non-English app-name resource.
- Repeated/shared strings: **147** distinct text values occurring on multiple screens.
- Dynamic messages/templates: **181** distinct text values containing interpolation or format placeholders; conditional fixed-string variants are inventoried but not included in this count.
- HTML: **1084** distinct strings across **1618** screen/source entries.
- Native Android: **272** distinct strings across **408** screen/source entries.
- Inspected all 11 HTML pages and their inline JavaScript. No standalone application-owned JavaScript files were found; the discovered `.js` file is a generated Gradle test report.
- Inspected Compose screens, receipt OCR UI, duplicate-payment notifications, relevant backup/restore validation text, and Android XML string resources.
- Runtime-only user data, OCR output, platform permission dialogs, and arbitrary system exception text are not fixed source strings and cannot be exhaustively enumerated.

## Shared strings

Exact text values appearing on more than one screen:

- **${label} · MVR** - Bills & Rent; Budget Settings
- **${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')}** - Bank & Savings; Bills & Rent; Family Budget; Plan to Do; Report; Scan Receipt; Settings; Shopping List
- **${String(now.getHours()).padStart(2, '0')}:${String(now.getMinutes()).padStart(2, '0')}** - Budget Settings; Home Dashboard
- **+MVR 0.00** - Bills & Rent; Home Dashboard
- **0 Items** - Prices; Report; Scan Receipt
- **0.00 MVR** - Bank & Savings; Home Dashboard; Prices; Report; Scan Receipt; Shopping List
- **Add** - Budget Settings; Home Dashboard; Shopping List
- **Add Item** - Home Dashboard; Scan Receipt; Shared Android UI; Shopping List
- **Add plan** - Plan to Do; Plan To Do
- **Add spend** - Bank & Savings; Bills & Rent; Budget Settings; Family Budget; Home Dashboard; Plan to Do; Prices; Report; Scan Receipt; Settings; Shopping List
- **All** - Plan to Do; Prices; Shopping List
- **Allow receipt camera?** - Scan Receipt; Shared Android UI
- **Also record the reviewed total as an expense** - Scan Receipt; Shared Android UI
- **Amount (MVR)** - Bank & Savings; Home Dashboard; Shared financial input
- **bag** - Prices; Shopping List
- **Bank** - Bank & Savings; Report
- **Bank & Savings** - Bank & Savings; Home Dashboard; Navigation / shared dialogs; Settings; Shared Android UI
- **Bank SMS Auto-Track** - Budget Settings; Home Dashboard
- **Bank transaction history** - Bank & Savings; Settings
- **Bills** - Home Dashboard; Scan Receipt; Shared Android UI; Shopping List
- **Bills & Rent** - Bills & Rent; Home Dashboard; Navigation / shared dialogs; Shared Android UI
- **Bills & Rent SMS** - Bills & Rent; Budget Settings; Home Dashboard
- **Bills and Rent SMS Detection** - Bills & Rent; Budget Settings
- **bottle** - Prices; Shopping List
- **box** - Prices; Shopping List
- **Budget Amount (MVR)** - Bank & Savings; Budget Settings
- **Budget Settings** - Budget Settings; Navigation / shared dialogs; Settings; Shared Android UI
- **Camera access is used only when you choose to scan a receipt. Gallery selection does not require storage access.** - Scan Receipt; Shared Android UI
- **Camera capture failed.** - Scan Receipt; Shared Android UI
- **Camera permission was denied. You can still select a receipt image from the gallery.** - Scan Receipt; Shared Android UI
- **Camera returned no image. Try again or choose a gallery image.** - Scan Receipt; Shared Android UI
- **Cancel** - Bank & Savings; Budget Settings; Family Budget; Home Dashboard; Plan to Do; Prices; Scan Receipt; Settings; Shared Android UI; Shopping List
- **Capture and read** - Scan Receipt; Shared Android UI
- **case** - Prices; Shopping List
- **CASH** - Home Dashboard; Report
- **Category** - Bills & Rent; Home Dashboard; Prices; Scan Receipt; Shopping List
- **Category name** - Budget Settings; Home Dashboard
- **Choose image** - Scan Receipt; Shared Android UI
- **Close** - Bank & Savings; Bills & Rent; Family Budget; Home Dashboard; Navigation / shared dialogs; Plan to Do; Prices; Scan Receipt; Shopping List
- **Confirm & Save** - Scan Receipt; Shopping List
- **Confirm Action** - Family Budget; Settings
- **Continue** - Scan Receipt; Settings; Shared Android UI
- **Correct each line item amount or remove that item.** - Scan Receipt; Shared Android UI
- **Custom...** - Scan Receipt; Settings; Shopping List
- **Daily Average** - Home Dashboard; Report
- **Date** - Bank & Savings; Home Dashboard; Scan Receipt
- **Date (YYYY-MM-DD, optional)** - Scan Receipt; Shared Android UI
- **December 2026** - Bank & Savings; Home Dashboard
- **Delete** - Bank & Savings; Home Dashboard; Shared Android UI
- **Delete ${cat.name}** - Budget Settings; Home Dashboard
- **Delete category** - Budget Settings; Home Dashboard
- **Delete Transaction?** - Bank & Savings; Home Dashboard
- **Description** - Bank & Savings; Family Budget; Home Dashboard
- **dozen** - Prices; Shopping List
- **Edit** - Home Dashboard; Shared Android UI
- **Edit Transaction** - Bank & Savings; Home Dashboard
- **Enter a valid final total.** - Scan Receipt; Shared Android UI
- **Enter a valid subtotal or leave it blank.** - Scan Receipt; Shared Android UI
- **Enter a valid tax amount or leave it blank.** - Scan Receipt; Shared Android UI
- **Family** - Budget Settings; Family Budget; Home Dashboard; Scan Receipt; Settings; Shopping List
- **FAMILY BUDGET** - Family Budget; Home Dashboard; Navigation / shared dialogs; Report; Settings; Shared Android UI
- **Family members** - Family Budget; Settings
- **Final total (MVR)** - Scan Receipt; Shared Android UI
- **Food** - Budget Settings; Home Dashboard; Scan Receipt; Shared Android UI; Shopping List
- **g** - Prices; Shopping List
- **GST / tax (MVR, optional)** - Scan Receipt; Shared Android UI
- **Health** - Home Dashboard; Scan Receipt; Shared Android UI; Shopping List
- **Home** - Bank & Savings; Bills & Rent; Budget Settings; Family Budget; Home Dashboard; Plan to Do; Prices; Report; Scan Receipt; Settings; Shopping List
- **Home Dashboard** - Navigation / shared dialogs; Shared Android UI
- **I reviewed the receipt tax details** - Scan Receipt; Shared Android UI
- **image/*** - Scan Receipt; Shared Android UI
- **Income** - Bank & Savings; Home Dashboard
- **Item** - Family Budget; Home Dashboard; Prices; Scan Receipt; Shopping List
- **Item description** - Scan Receipt; Shared Android UI
- **Items** - Prices; Scan Receipt
- **kg** - Prices; Shopping List
- **Line items** - Scan Receipt; Shared Android UI
- **Line total (MVR)** - Scan Receipt; Shared Android UI
- **litre (L)** - Prices; Shopping List
- **Manual** - Bank & Savings; Bills & Rent; Family Budget; Home Dashboard; Report
- **Merchant** - Scan Receipt; Shared Android UI
- **ml** - Prices; Shopping List
- **MONTHLY** - Bills & Rent; Budget Settings; Plan to Do
- **Multi-Photo** - Home Dashboard; Scan Receipt
- **MVR** - Prices; Scan Receipt; Settings
- **MVR ${formatMvr(remainingLaari)}** - Family Budget; Home Dashboard
- **MVR ${formatMvr(spentLaari)}** - Bank & Savings; Home Dashboard
- **MVR 0.00** - Bank & Savings; Bills & Rent; Budget Settings; Family Budget; Home Dashboard; Plan to Do
- **Next Month Budget** - Bills & Rent; Plan to Do
- **No receipts saved.** - Scan Receipt; Shared Android UI
- **Open** - Bills & Rent; Home Dashboard
- **Other** - Home Dashboard; Shared Android UI; Shopping List
- **pack** - Prices; Shopping List
- **packet** - Prices; Shopping List
- **Panorama** - Home Dashboard; Scan Receipt
- **PERSONAL** - Budget Settings; Home Dashboard; Report; Scan Receipt; Settings; Shared Android UI; Shopping List
- **PERSONAL BUDGET** - Family Budget; Home Dashboard
- **piece** - Prices; Shopping List
- **Plan to Do** - Home Dashboard; Navigation / shared dialogs; Plan to Do; Plan To Do; Shared Android UI
- **Please enter a category name.** - Budget Settings; Home Dashboard
- **Possible Repeat Payment** - Navigation / shared dialogs; Smart Duplicate Payment Alert
- **Prices** - Bank & Savings; Bills & Rent; Budget Settings; Family Budget; Home Dashboard; Plan to Do; Prices; Report; Scan Receipt; Settings; Shared Android UI; Shopping List
- **Primary navigation** - Bank & Savings; Bills & Rent; Budget Settings; Family Budget; Home Dashboard; Plan to Do; Prices; Report; Scan Receipt; Settings; Shopping List
- **Product Name** - Prices; Shopping List
- **Qty** - Home Dashboard; Shopping List
- **Reading receipt on this device…** - Scan Receipt; Shared Android UI
- **Receipt could not be saved.** - Scan Receipt; Shared Android UI
- **Receipt text could not be recognized.** - Scan Receipt; Shared Android UI
- **Remove item** - Home Dashboard; Scan Receipt
- **Report** - Home Dashboard; Shared Android UI
- **Reset** - Budget Settings; Settings
- **Reset Monthly Budget?** - Budget Settings; Settings
- **Save** - Bills & Rent; Home Dashboard
- **Save Budget** - Budget Settings; Family Budget
- **Save Changes** - Bank & Savings; Home Dashboard
- **Save reviewed receipt** - Scan Receipt; Shared Android UI
- **Saved** - Bank & Savings; Family Budget
- **Saving...** - Home Dashboard; Prices; Scan Receipt
- **Savings goals** - Bank & Savings; Settings
- **Scan Bill** - Home Dashboard; Scan Receipt
- **Scan Receipt** - Home Dashboard; Navigation / shared dialogs; Scan Receipt; Shared Android UI
- **Setting** - Bank & Savings; Bills & Rent; Budget Settings; Family Budget; Home Dashboard; Plan to Do; Prices; Report; Scan Receipt; Settings; Shopping List
- **Settings** - Settings; Shared Android UI
- **Shop** - Prices; Scan Receipt; Shopping List
- **Shop Name** - Home Dashboard; Prices; Scan Receipt
- **Shopping** - Bank & Savings; Bills & Rent; Budget Settings; Family Budget; Home Dashboard; Plan to Do; Prices; Report; Scan Receipt; Settings; Shared Android UI; Shopping List
- **Shopping List** - Home Dashboard; Navigation / shared dialogs; Shared Android UI; Shopping List
- **Single** - Home Dashboard; Scan Receipt
- **Spent** - Bank & Savings; Home Dashboard
- **Start Date** - Budget Settings; Home Dashboard
- **Subtotal (MVR, optional)** - Scan Receipt; Shared Android UI
- **Switched to Personal Budget** - Family Budget; Home Dashboard
- **Tax needs review** - Scan Receipt; Shared Android UI
- **Tax reviewed** - Scan Receipt; Shared Android UI
- **Text recognition runs on-device. Review every field before saving; uncertain tax is never inferred.** - Scan Receipt; Shared Android UI
- **That category already exists.** - Budget Settings; Home Dashboard
- **This Month** - Home Dashboard; Report
- **Transport** - Home Dashboard; Scan Receipt; Shared Android UI
- **tray** - Prices; Shopping List
- **Unit** - Prices; Shopping List
- **Upcoming list** - Plan to Do; Plan To Do
- **Update Budget** - Family Budget; Home Dashboard
- **Updated** - Bills & Rent; Plan to Do
- **Use camera** - Scan Receipt; Shared Android UI
- **Use YYYY-MM-DD or leave the date blank.** - Scan Receipt; Shared Android UI
- **YYYY-MM-DD** - Settings; Shared Android UI
- **ހަރަދު** - Application identity; Navigation / shared dialogs

## Inventory by screen

### Application identity

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-0001 | ހަރަދު | app/src/main/res/values/strings.xml | Application label/resource | Launcher and Android system application name. |

### Bank & Savings

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-0002 | $label: $selected | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Button/action label | Button action or dismissal label. Source line 479. |
| UI-0003 | Account name | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 398. |
| UI-0004 | Account type | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 399. |
| UI-0005 | Goal name | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 437. |
| UI-0006 | Transfer note | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 421. |
| UI-0007 | ${goal.name} · ${Laari.format(goal.savedLaari)} of ${Laari.format(goal.targetLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 452). |
| UI-0008 | Account transfer | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 426). |
| UI-0009 | Add account | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 412). |
| UI-0010 | Add an account to track local balances and transfers. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 396). |
| UI-0011 | Add at least two accounts before recording a transfer. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 416). |
| UI-0012 | Bank | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 382). |
| UI-0013 | Create goal | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 450). |
| UI-0014 | From | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 418). |
| UI-0015 | Opening balance (MVR) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 400). |
| UI-0016 | Record transfer | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 433). |
| UI-0017 | Savings goals | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 436). |
| UI-0018 | Target (MVR) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 438). |
| UI-0019 | The transfer could not be completed; check the account balance. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 427). |
| UI-0020 | To | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 419). |
| UI-0021 | Transfer between accounts | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 414). |
| UI-0022 | Your accounts | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BankScreen() (source line 395). |
| UI-0023 | Choose two different accounts. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 425. |
| UI-0024 | Enter a goal name. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 442. |
| UI-0025 | Enter an account name. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 404. |
| UI-0026 | ${goal.name} · ${Laari.format(goal.savedLaari)} of ${Laari.format(goal.targetLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BankScreen(). Source line 452. |
| UI-0027 | Add account | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BankScreen(). Source line 412. |
| UI-0028 | Add an account to track local balances and transfers. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BankScreen(). Source line 396. |
| UI-0029 | Add at least two accounts before recording a transfer. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BankScreen(). Source line 416. |
| UI-0030 | Create goal | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BankScreen(). Source line 450. |
| UI-0031 | Record transfer | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BankScreen(). Source line 433. |
| UI-0032 | Accounts list | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0033 | Add spend | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0034 | All accounts summary | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. Element id: card-elevated. |
| UI-0035 | Bank account vault | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. Element id: card-elevated. |
| UI-0036 | Bank transaction history | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0037 | Close | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. Element id: close-add-account-btn. Accessible name for the associated element. Element id: close-delete-account-btn. Accessible name for the associated element. Element id: close-delete-goal-btn. Accessible name for the associated element. Element id: close-delete-tx-btn. Accessible name for the associated element. Element id: close-edit-tx-btn. Accessible name for the associated element. Element id: close-fund-modal-btn. Accessible name for the associated element. Element id: close-goal-btn. Accessible name for the associated element. Element id: close-goal-fund-btn. Accessible name for the associated element. Element id: close-income-modal-btn. Accessible name for the associated element. Element id: close-reconcile-modal-btn. Accessible name for the associated element. Element id: close-return-modal-btn. Accessible name for the associated element. Element id: close-transfer-btn. Accessible name for the associated element. Element id: close-withdraw-modal-btn. |
| UI-0038 | Filter transactions by month | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. Element id: tx-month-filter. |
| UI-0039 | Financial overview | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0040 | Home | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0041 | Monthly budget integration and month-end return | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0042 | Personal Vault privacy notice | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. Element id: personal-vault-notice. |
| UI-0043 | Prices | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0044 | Primary navigation | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0045 | Savings goals | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0046 | Search transactions | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. Element id: tx-search-input. |
| UI-0047 | Setting | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0048 | Shopping | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0049 | Vanishing cent detection | pages/bank_savings.html | Accessibility label | Accessible name for the associated element. |
| UI-0050 | Add Account | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0051 | Add Income | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0052 | All Accounts | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0053 | Cancel | pages/bank_savings.html | Button/action label | Visible text in element id 'cancel-add-account-btn' on this screen. Visible text in element id 'cancel-delete-account-btn' on this screen. Visible text in element id 'cancel-delete-goal-btn' on this screen. Visible text in element id 'cancel-delete-tx-btn' on this screen. Visible text in element id 'cancel-edit-tx-btn' on this screen. Visible text in element id 'cancel-fund-modal-btn' on this screen. Visible text in element id 'cancel-income-modal-btn' on this screen. Visible text in element id 'cancel-reconcile-modal-btn' on this screen. Visible text in element id 'cancel-return-modal-btn' on this screen. Visible text in element id 'cancel-withdraw-modal-btn' on this screen. |
| UI-0054 | Check | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0055 | Confirm Transfer | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0056 | Create Account | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0057 | Delete | pages/bank_savings.html | Button/action label | Visible text in element id 'confirm-delete-account-btn' on this screen. Visible text in element id 'confirm-delete-goal-btn' on this screen. Visible text in element id 'confirm-delete-tx-btn' on this screen. |
| UI-0058 | Income | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0059 | Investigate & Record Adjustment | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0060 | Move to Budget | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0061 | Move to Monthly Budget | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0062 | New Goal | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0063 | Record Adjustment | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0064 | Record Withdrawal | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0065 | Return to Account | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0066 | Return to Bank | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0067 | Save & Recalculate | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0068 | Save Goal | pages/bank_savings.html | Button/action label | Visible text in element id 'goal-submit-btn' on this screen. |
| UI-0069 | To Budget | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0070 | Transfer Between Accounts | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0071 | Update Saved Amount | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0072 | Withdraw | pages/bank_savings.html | Button/action label | Visible action label on a button. |
| UI-0073 | Account removed (transaction history kept) | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0074 | Add Account | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0075 | Add at least two accounts to transfer funds | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0076 | Adjustment cannot make the account balance negative. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0077 | Amount exceeds budget funded from this account. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0078 | Amount exceeds unspent monthly budget. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0079 | Balance adjustment recorded | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0080 | Balance is too large | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0081 | Balance is too large. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0082 | Bank | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0083 | Bank & Savings | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0084 | Bank balance check saved | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0085 | Bank data updated in another tab | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0086 | Cannot make account balance negative | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0087 | Cannot make linked account balance negative | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0088 | Create Account | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0089 | Current Account | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0090 | Current saved amount cannot be negative. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0091 | Direct withdrawal recorded | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0092 | Duplicate transfer prevented. Please wait a moment before repeating. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0093 | Edit Account | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0094 | Edit Savings Goal | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0095 | Enter a goal name. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0096 | Enter a reconciliation note | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0097 | Enter a target amount greater than 0. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0098 | Enter a valid amount | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0099 | Enter a valid amount and note | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0100 | Enter a valid amount greater than 0. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0101 | Enter a valid bank balance | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0102 | Enter a valid budget amount greater than 0. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0103 | Enter a valid description and amount | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0104 | Enter a valid description. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0105 | Enter a valid non-negative bank balance. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0106 | Enter a valid starting balance (0 or more). | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0107 | Enter a valid transfer amount greater than 0. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0108 | Enter a valid withdrawal amount greater than 0. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0109 | Enter a withdrawal note. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0110 | Enter account name, account number, and balance | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0111 | Enter an account name. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0112 | Enter an account number. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0113 | Enter bank name for Manual option | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0114 | Enter bank name for Manual option. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0115 | Enter the actual bank balance first | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0116 | Exceeds amount funded from this account | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0117 | Exceeds unspent budget | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0118 | Funded | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0119 | Income added | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0120 | Insufficient account balance | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0121 | Insufficient account balance for this transfer. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0122 | Insufficient account balance for this withdrawal. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0123 | Linked transfer deleted & both accounts recalculated | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0124 | Linked transfer updated & both accounts recalculated | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0125 | Moved to Monthly Budget | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0126 | New Savings Goal | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0127 | No accounts yet. Tap Add Account to create one. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0128 | No unspent budget left to return | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0129 | Not Funded | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0130 | Please enter a reconciliation note. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0131 | Returned to account | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0132 | Save Changes | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0133 | Savings Goal | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0134 | Savings goal created | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0135 | Savings goal deleted | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0136 | Savings goal updated | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0137 | Select both source and destination accounts. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0138 | Selected account not found. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0139 | Source and destination accounts must be different. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0140 | Starting balance is too low for existing transactions (would make balance negative). | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0141 | This account has no funded budget to return | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0142 | Transaction deleted & balances recalculated | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0143 | Transaction updated & recalculated | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0144 | Unable to delete goal. Changes were rolled back. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0145 | Unable to save goal update. Changes were rolled back. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0146 | Unable to save goal. Changes were rolled back. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0147 | Unable to save transfer. Changes were rolled back. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0148 | Unable to save. Check device storage. | pages/bank_savings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0149 | All Months | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0150 | Allowance | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0151 | ATM withdrawal | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0152 | Bank transfer | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0153 | BML (Bank of Maldives) | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0154 | Bonus | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0155 | Correction for manual entry | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0156 | Current Account | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0157 | Current Account (Business) | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0158 | Debit | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0159 | December 2026 | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0160 | Emergency payment | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0161 | Forgotten withdrawal | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0162 | Freelance Income | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0163 | Manual | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0164 | MIB (Maldives Islamic Bank) | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0165 | Monthly Salary | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0166 | November 2026 | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0167 | Other Income | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0168 | Overtime | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0169 | Personal purchase | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0170 | Saving Account | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0171 | Unaccounted / missing money | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0172 | Unrecorded bank charge (SMS / card fee) | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0173 | Wadiah Retail Current Account | pages/bank_savings.html | Dropdown option | Selectable dropdown option. |
| UI-0174 | ${isComplete ? 'Completed' : pct + '%'} MVR ${formatMvr(saved)} of MVR ${formatMvr(target)} ${isComplete ? 'Goal reached' : 'Remaining: MVR ' + formatMvr(remaining)} Add Edit Delete | pages/bank_savings.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0175 | ${isPositive ? '+' : '-'}MVR ${formatMvr(Math.abs(tx.deltaLaari))} Bal: MVR ${formatMvr(tx.balanceAfterLaari)} ${(tx.type === 'budget_fund' \|\| tx.type === 'budget_return') ? ' Budget Synced ' : ' Edit '} Delete | pages/bank_savings.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0176 | MVR ${formatMvr(bal)} ${(acc.transactions \|\| []).length} tx Open Vault Edit Delete | pages/bank_savings.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0177 | ${bankName} · ${name} added | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0178 | ${bankName} · ${name} updated | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0179 | Add at least two accounts to transfer funds | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0180 | Added MVR ${formatMvr(addLaari)} to ${goal.name} | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0181 | Balance adjustment recorded | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0182 | Balance is too large | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0183 | Bank balance check saved | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0184 | Bank data updated in another tab | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0185 | Cannot make account balance negative | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0186 | Cannot make linked account balance negative | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0187 | Direct withdrawal recorded | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0188 | Enter a reconciliation note | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0189 | Enter a valid amount | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0190 | Enter a valid amount and note | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0191 | Enter a valid bank balance | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0192 | Enter a valid description and amount | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0193 | Enter account name, account number, and balance | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0194 | Enter bank name for Manual option | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0195 | Enter the actual bank balance first | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0196 | Exceeds amount funded from this account | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0197 | Exceeds unspent budget | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0198 | Income added | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0199 | Insufficient account balance | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0200 | Moved to Monthly Budget | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0201 | No unspent budget left to return | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0202 | Returned to account | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0203 | Savings goal deleted | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0204 | This account has no funded budget to return | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0205 | Transferred MVR ${formatMvr(amountLaari)} to ${destAcc.name} | pages/bank_savings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0206 | ${acc.name} Balance | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0207 | ${accounts.length} Account${accounts.length === 1 ? '' : 's'} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0208 | ${accounts.length} account${accounts.length === 1 ? '' : 's'} · tap one to manage | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0209 | ${activeAcc.accountType} · vault & cent check | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0210 | ${activeMonthLabel} Budget | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0211 | ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0212 | ${tx.timestamp} · ${tx.subType} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0213 | +${formatMvr(monthIncome)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0214 | Add Account | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0215 | Add to ${goal.name} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0216 | Adjustment cannot make the account balance negative. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0217 | Allocating a budget transfers money from this account once for ${activeMonthLabel}. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0218 | Amount exceeds budget funded from this account. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0219 | Amount exceeds unspent monthly budget. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0220 | App: MVR ${formatMvr(bankBalanceLaari)} · Bank: MVR ${formatMvr(acc.actualBankCheckLaari)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0221 | Available to return to this account: MVR ${formatMvr(maxReturnableLaari)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0222 | Balance is too large. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0223 | Bank & Savings | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0224 | Bank Balance Mismatch: MVR ${formatMvr(Math.abs(diff))} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0225 | Create Account | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0226 | Current saved amount cannot be negative. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0227 | Delete "${goal.name}" (MVR ${formatMvr(saved)} saved)? Your bank account balances will not be affected. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0228 | Delete "${tx.description}" (${sign}MVR ${formatMvr(Math.abs(tx.deltaLaari))})? Your vault balance will be recalculated. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0229 | Delete linked transfer "${tx.description}" (${sign}MVR ${formatMvr(Math.abs(tx.deltaLaari))})? Both sides (${acc.name} and ${pairCheck.account.name}) will be removed and recalculated. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0230 | Difference: ${diff < 0 ? '-' : '+'}MVR ${formatMvr(Math.abs(diff))} (App: MVR ${formatMvr(calcBal)} vs Bank: MVR ${formatMvr(acc.actualBankCheckLaari)}) | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0231 | Duplicate transfer prevented. Please wait a moment before repeating. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0232 | Edit Account | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0233 | Edit Savings Goal | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0234 | Enter a goal name. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0235 | Enter a target amount greater than 0. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0236 | Enter a valid amount greater than 0. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0237 | Enter a valid budget amount greater than 0. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0238 | Enter a valid description. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0239 | Enter a valid non-negative bank balance. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0240 | Enter a valid starting balance (0 or more). | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0241 | Enter a valid transfer amount greater than 0. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0242 | Enter a valid withdrawal amount greater than 0. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0243 | Enter a withdrawal note. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0244 | Enter an account name. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0245 | Enter an account number. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0246 | Enter bank name for Manual option. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0247 | Funded | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0248 | Insufficient account balance for this transfer. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0249 | Insufficient account balance for this withdrawal. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0250 | MVR ${formatMvr(bankBalanceLaari)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0251 | MVR ${formatMvr(monthFunded)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0252 | MVR ${formatMvr(monthIncome)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0253 | MVR ${formatMvr(monthReturned)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0254 | MVR ${formatMvr(monthWithdrawn)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0255 | MVR ${formatMvr(netBudgetLaari)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0256 | MVR ${formatMvr(spentLaari)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0257 | MVR ${formatMvr(totalAll)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0258 | MVR ${formatMvr(unspentBudgetLaari)} | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0259 | New Savings Goal | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0260 | No accounts yet. Tap Add Account to create one. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0261 | Not Funded | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0262 | Please enter a reconciliation note. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0263 | Save Changes | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0264 | Select both source and destination accounts. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0265 | Selected account not found. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0266 | Source and destination accounts must be different. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0267 | Starting balance is too low for existing transactions (would make balance negative). | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0268 | Unable to delete goal. Changes were rolled back. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0269 | Unable to save goal update. Changes were rolled back. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0270 | Unable to save goal. Changes were rolled back. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0271 | Unable to save transfer. Changes were rolled back. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0272 | Unable to save. Check device storage. | pages/bank_savings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0273 | Account Name | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0274 | Account Number | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0275 | Account Type | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0276 | Actual Account Balance (MVR) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0277 | Amount (MVR) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0278 | Amount to Add (MVR) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0279 | Amount to Return (MVR) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0280 | Bank | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0281 | Bank Name (Manual) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0282 | Budget Amount (MVR) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0283 | Current Saved (MVR) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0284 | Date | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0285 | Description | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0286 | Description (optional) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0287 | From Account | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0288 | Goal Name | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0289 | Income Type | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0290 | Likely Cause | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0291 | Note | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0292 | Note (optional) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0293 | Starting Balance (MVR) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0294 | Target (MVR) | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0295 | To Account | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0296 | Withdrawal Reason | pages/bank_savings.html | Form label | Label identifying a form field. |
| UI-0297 | Account name | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: account-name-input. |
| UI-0298 | e.g. 7720475828001 | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: account-number-input. |
| UI-0299 | e.g. Clinic emergency bill | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: withdraw-desc-input. |
| UI-0300 | e.g. December salary deposit | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: income-desc-input. |
| UI-0301 | e.g. Emergency Fund | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: goal-name-input. |
| UI-0302 | e.g. Kept in BML Emergency Savings | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: goal-note-input. |
| UI-0303 | e.g. Monthly savings transfer | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: transfer-desc-input. |
| UI-0304 | e.g. Monthly SMS alert fee | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: reconcile-note-input. |
| UI-0305 | e.g. SBI, MCB, Cash Wallet | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: account-bank-manual-input. |
| UI-0306 | Search income, withdrawal, adjustment... | pages/bank_savings.html | Input placeholder | Hint shown inside a form control before input. Element id: tx-search-input. |
| UI-0307 | Home | pages/bank_savings.html | Navigation/link label | Visible navigation/link label. |
| UI-0308 | Prices | pages/bank_savings.html | Navigation/link label | Visible navigation/link label. |
| UI-0309 | Setting | pages/bank_savings.html | Navigation/link label | Visible navigation/link label. |
| UI-0310 | Shopping | pages/bank_savings.html | Navigation/link label | Visible navigation/link label. |
| UI-0311 | My Budget — Bank & Savings | pages/bank_savings.html | Page title | Browser/document title for this screen. |
| UI-0312 | Add Account | pages/bank_savings.html | Screen/section heading | Visible text in element id 'add-account-modal-title' on this screen. |
| UI-0313 | Add Income to Account | pages/bank_savings.html | Screen/section heading | Visible text in element id 'income-modal-title' on this screen. |
| UI-0314 | Add to Goal | pages/bank_savings.html | Screen/section heading | Visible text in element id 'goal-fund-modal-title' on this screen. |
| UI-0315 | Bank & Savings | pages/bank_savings.html | Screen/section heading | Visible text in element id 'page-header-title' on this screen. |
| UI-0316 | December 2026 Budget | pages/bank_savings.html | Screen/section heading | Visible text in element id 'monthly-budget-heading' on this screen. |
| UI-0317 | Delete Account? | pages/bank_savings.html | Screen/section heading | Visible text in element id 'delete-account-modal-title' on this screen. |
| UI-0318 | Delete Savings Goal? | pages/bank_savings.html | Screen/section heading | Visible text in element id 'delete-goal-modal-title' on this screen. |
| UI-0319 | Delete Transaction? | pages/bank_savings.html | Screen/section heading | Visible text in element id 'delete-tx-modal-title' on this screen. |
| UI-0320 | Direct Withdrawal | pages/bank_savings.html | Screen/section heading | Visible text in element id 'withdraw-modal-title' on this screen. |
| UI-0321 | Edit Transaction | pages/bank_savings.html | Screen/section heading | Visible text in element id 'edit-tx-modal-title' on this screen. |
| UI-0322 | Financial Overview | pages/bank_savings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0323 | Move to Monthly Budget | pages/bank_savings.html | Screen/section heading | Visible text in element id 'fund-modal-title' on this screen. |
| UI-0324 | New Savings Goal | pages/bank_savings.html | Screen/section heading | Visible text in element id 'goal-modal-title' on this screen. |
| UI-0325 | Record Balance Adjustment | pages/bank_savings.html | Screen/section heading | Visible text in element id 'reconcile-modal-title' on this screen. |
| UI-0326 | Return Unspent to Account | pages/bank_savings.html | Screen/section heading | Visible text in element id 'return-modal-title' on this screen. |
| UI-0327 | Savings Goals | pages/bank_savings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0328 | Transaction History | pages/bank_savings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0329 | Transfer Between Accounts | pages/bank_savings.html | Screen/section heading | Visible text in element id 'transfer-modal-title' on this screen. |
| UI-0330 | Vanishing-Cent Check | pages/bank_savings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0331 | Your Accounts | pages/bank_savings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0332 | No accounts yet. Tap Add Account to create one. | pages/bank_savings.html | Status/validation/empty-state message | Visible text in element id 'accounts-empty-state' on this screen. |
| UI-0333 | No matching transactions for this account. | pages/bank_savings.html | Status/validation/empty-state message | Visible text in element id 'tx-empty-state' on this screen. |
| UI-0334 | No savings goals yet. Tap New Goal to set a target. | pages/bank_savings.html | Status/validation/empty-state message | Visible text in element id 'goals-empty-state' on this screen. |
| UI-0335 | Saved | pages/bank_savings.html | Status/validation/empty-state message | Visible text in element id 'toast-text' on this screen. |
| UI-0336 | 4 accounts · tap one to manage | pages/bank_savings.html | Subtitle/message | Visible text in element id 'page-header-subtitle' on this screen. |
| UI-0337 | Allocate saved funds toward this goal (does not count as new income). | pages/bank_savings.html | Subtitle/message | Visible text in element id 'goal-fund-subtitle' on this screen. |
| UI-0338 | Allocating a budget transfers money from this account once for December 2026. | pages/bank_savings.html | Subtitle/message | Visible text in element id 'fund-modal-hint' on this screen. |
| UI-0339 | Are you sure you want to delete this account? The account will be removed, while its transaction history will be kept. | pages/bank_savings.html | Subtitle/message | Visible text in element id 'delete-account-message' on this screen. |
| UI-0340 | Are you sure you want to delete this savings goal? Your bank account balances will not be affected. | pages/bank_savings.html | Subtitle/message | Visible text in element id 'delete-goal-message' on this screen. |
| UI-0341 | Are you sure you want to delete this transaction? | pages/bank_savings.html | Subtitle/message | Visible text in element id 'delete-tx-message' on this screen. |
| UI-0342 | Available unspent budget: MVR 0.00 | pages/bank_savings.html | Subtitle/message | Visible text in element id 'return-available-label' on this screen. |
| UI-0343 | Family Mode is active, but your bank accounts and transfers remain private on this device and never sync to Family Budget. | pages/bank_savings.html | Subtitle/message | Visible text within <p> on the Bank & Savings screen. |
| UI-0344 | MVR 0.00 | pages/bank_savings.html | Subtitle/message | Visible text in element id 'all-accounts-total' on this screen. Visible text in element id 'vault-bank-balance' on this screen. |
| UI-0345 | Personal Vault Only: | pages/bank_savings.html | Subtitle/message | Visible text within <strong> on the Bank & Savings screen. |
| UI-0346 | 0 Accounts | pages/bank_savings.html | Visible UI text | Visible text in element id 'all-accounts-count-badge' on this screen. |
| UI-0347 | 0.00 MVR | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0348 | App: MVR 0.00 · Bank: MVR 0.00 | pages/bank_savings.html | Visible UI text | Visible text in element id 'cent-mismatch-detail' on this screen. |
| UI-0349 | Bank | pages/bank_savings.html | Visible UI text | Visible text in element id 'detail-account-type-badge' on this screen. Visible text within <span> on the Bank & Savings screen. |
| UI-0350 | Bank · Saving · Debit | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0351 | Bank Balance Mismatch: MVR 0.00 | pages/bank_savings.html | Visible UI text | Visible text in element id 'cent-mismatch-title' on this screen. |
| UI-0352 | Compare calculated balance with real bank app | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0353 | Current Balance | pages/bank_savings.html | Visible UI text | Visible text in element id 'detail-account-name-label' on this screen. |
| UI-0354 | Debit | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0355 | Exact Match · No missing cents | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0356 | Funded | pages/bank_savings.html | Visible UI text | Visible text in element id 'budget-funded-badge' on this screen. Visible text within <span> on the Bank & Savings screen. |
| UI-0357 | Funded from This Account | pages/bank_savings.html | Visible UI text | Visible text within <dt> on the Bank & Savings screen. |
| UI-0358 | Funded once from account · Spending stays in budget | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0359 | Income | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0360 | MVR 0.00 | pages/bank_savings.html | Visible UI text | Visible text in element id 'ov-global-funded' on this screen. Visible text in element id 'ov-remaining-budget' on this screen. Visible text in element id 'ov-total-funded' on this screen. Visible text in element id 'ov-total-income' on this screen. Visible text in element id 'ov-total-returned' on this screen. Visible text in element id 'ov-total-spent' on this screen. Visible text in element id 'ov-total-withdrawals' on this screen. Visible text in element id 'ov-untouched-savings' on this screen. Visible text in element id 'vault-untouched-savings' on this screen. |
| UI-0361 | Remaining Monthly Budget | pages/bank_savings.html | Visible UI text | Visible text within <dt> on the Bank & Savings screen. |
| UI-0362 | Saving | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0363 | Spent | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0364 | To Budget | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0365 | Total Across All Accounts | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0366 | Total Actual Spending | pages/bank_savings.html | Visible UI text | Visible text within <dt> on the Bank & Savings screen. |
| UI-0367 | Total Budget Funded (All Accounts) | pages/bank_savings.html | Visible UI text | Visible text within <dt> on the Bank & Savings screen. |
| UI-0368 | Total Direct Withdrawals | pages/bank_savings.html | Visible UI text | Visible text within <dt> on the Bank & Savings screen. |
| UI-0369 | Total Income | pages/bank_savings.html | Visible UI text | Visible text within <dt> on the Bank & Savings screen. |
| UI-0370 | Total Returned Savings | pages/bank_savings.html | Visible UI text | Visible text within <dt> on the Bank & Savings screen. |
| UI-0371 | Track targets without counting as new income | pages/bank_savings.html | Visible UI text | Visible text in element id 'goals-summary-subtitle' on this screen. |
| UI-0372 | Unspent | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0373 | Untouched Account Savings | pages/bank_savings.html | Visible UI text | Visible text within <dt> on the Bank & Savings screen. |
| UI-0374 | Untouched Savings | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0375 | Vault | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |
| UI-0376 | Withdrawn | pages/bank_savings.html | Visible UI text | Visible text within <span> on the Bank & Savings screen. |

### Bills & Rent

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-0377 | ${bill.category} · MVR ${Laari.format(bill.amountLaari)} · ${if (bill.paid) "Paid" else "Due"} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Dynamic bill/status row | Shows bill category, amount, and Paid or Due state. |
| UI-0378 | Bill or provider | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 684. |
| UI-0379 | Category | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 685. |
| UI-0380 |  else  | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 707). |
| UI-0381 | ${bill.category} · MVR ${Laari.format(bill.amountLaari)} · ${if (bill.paid)  | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 707). |
| UI-0382 | Add bill | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 683). |
| UI-0383 | Bills & payment history | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 701). |
| UI-0384 | MANUAL | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 717). |
| UI-0385 | Mark paid | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 723). |
| UI-0386 | MONTHLY | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 693). |
| UI-0387 | MVR ${Laari.format(it.amountLaari)} · ${formatDate(it.paidAt)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 730). |
| UI-0388 | No bills recorded. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 702). |
| UI-0389 | Payments recorded: ${payments.size} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 728). |
| UI-0390 | Save bill | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 699). |
| UI-0391 | Utilities | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BillsScreen() (source line 680). |
| UI-0392 | Enter a bill name. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 691. |
| UI-0393 | ${bill.category} · MVR ${Laari.format(bill.amountLaari)} · ${if (bill.paid) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BillsScreen(). Source line 707. |
| UI-0394 | Mark paid | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BillsScreen(). Source line 723. |
| UI-0395 | MVR ${Laari.format(it.amountLaari)} · ${formatDate(it.paidAt)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BillsScreen(). Source line 730. |
| UI-0396 | No bills recorded. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BillsScreen(). Source line 702. |
| UI-0397 | Payments recorded: ${payments.size} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BillsScreen(). Source line 728. |
| UI-0398 | Save bill | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BillsScreen(). Source line 699. |
| UI-0399 | Add spend | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0400 | Bills and rent categories | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0401 | Bills and Rent SMS Detection | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. Element id: utility-sms-toggle. |
| UI-0402 | Bills and rent summary | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. Element id: card-elevated. |
| UI-0403 | Close | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. Element id: close-modal-btn. |
| UI-0404 | Filter bills and rent | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0405 | Fixed Monthly Bill | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. Element id: modal-fixed-toggle. |
| UI-0406 | Home | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0407 | Prices | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0408 | Primary navigation | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0409 | Setting | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0410 | Shopping | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0411 | SMS Bill Alert | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. Element id: modal-sms-toggle. |
| UI-0412 | SMS bill detection | pages/bills_rent.html | Accessibility label | Accessible name for the associated element. |
| UI-0413 | All (6) | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0414 | Manual | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0415 | Mark Paid | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0416 | Paid | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0417 | Pend | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0418 | Pended | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0419 | Ready | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0420 | Refresh | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0421 | Save | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0422 | Waiting | pages/bills_rent.html | Button/action label | Visible action label on a button. |
| UI-0423 | Could not save bill payment. Please try again. | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0424 | Could not save bill settings. Check device storage. | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0425 | Could not save SMS preference. | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0426 | Enter a valid bill amount. | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0427 | Portal refresh is not connected yet. Open a provider link to check your bill. | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0428 | SMS alerts preference off | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0429 | SMS alerts preference on · Android access required | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0430 | SMS preference disabled | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0431 | SMS preference enabled. Android integration is still required. | pages/bills_rent.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0432 | Bill Ready | pages/bills_rent.html | Dropdown option | Selectable dropdown option. |
| UI-0433 | Next Month (Pended) | pages/bills_rent.html | Dropdown option | Selectable dropdown option. |
| UI-0434 | Paid | pages/bills_rent.html | Dropdown option | Selectable dropdown option. |
| UI-0435 | Waiting | pages/bills_rent.html | Dropdown option | Selectable dropdown option. |
| UI-0436 | ${item.title} marked ${item.status.toLowerCase()} | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0437 | ${item.title} marked paid & synced | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0438 | ${item.title} moved back to this month | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0439 | ${item.title} moved to next month | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0440 | ${item.title} saved | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0441 | Could not save bill settings. Check device storage. | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0442 | Could not save SMS preference. | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0443 | Enter a valid bill amount. | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0444 | Portal refresh is not connected yet. Open a provider link to check your bill. | pages/bills_rent.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0445 | ${label} · MVR | pages/bills_rent.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0446 | ${paidCount} paid · ${readyCount} bills ready · ${waitingCount} waiting${pendedSuffix} | pages/bills_rent.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0447 | ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')} | pages/bills_rent.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0448 | +MVR ${pendedTotal.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })} | pages/bills_rent.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0449 | MVR ${amt.toFixed(2)} | pages/bills_rent.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0450 | MVR ${due.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })} | pages/bills_rent.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0451 | MVR ${total.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })} | pages/bills_rent.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0452 | Account / Meter # | pages/bills_rent.html | Form label | Label identifying a form field. |
| UI-0453 | Bill Amount (MVR) | pages/bills_rent.html | Form label | Label identifying a form field. |
| UI-0454 | Provider | pages/bills_rent.html | Form label | Label identifying a form field. |
| UI-0455 | Provider Website / App Link | pages/bills_rent.html | Form label | Label identifying a form field. |
| UI-0456 | Status | pages/bills_rent.html | Form label | Label identifying a form field. |
| UI-0457 | https://... | pages/bills_rent.html | Input placeholder | Hint shown inside a form control before input. Element id: modal-url-input. |
| UI-0458 | Optional | pages/bills_rent.html | Input placeholder | Hint shown inside a form control before input. Element id: modal-account-input. |
| UI-0459 | Home | pages/bills_rent.html | Navigation/link label | Visible navigation/link label. |
| UI-0460 | Open | pages/bills_rent.html | Navigation/link label | Visible navigation/link label. |
| UI-0461 | Prices | pages/bills_rent.html | Navigation/link label | Visible navigation/link label. |
| UI-0462 | Setting | pages/bills_rent.html | Navigation/link label | Visible navigation/link label. |
| UI-0463 | Shopping | pages/bills_rent.html | Navigation/link label | Visible navigation/link label. |
| UI-0464 | My Budget — Bills & Rent | pages/bills_rent.html | Page title | Browser/document title for this screen. |
| UI-0465 | Bills & Rent | pages/bills_rent.html | Screen/section heading | Heading naming the screen or section. |
| UI-0466 | Categories & Providers | pages/bills_rent.html | Screen/section heading | Heading naming the screen or section. |
| UI-0467 | Water | pages/bills_rent.html | Screen/section heading | Visible text in element id 'modal-title' on this screen. |
| UI-0468 | Updated | pages/bills_rent.html | Status/validation/empty-state message | Visible text in element id 'toast-text' on this screen. |
| UI-0469 | Current Month · MVR | pages/bills_rent.html | Subtitle/message | Visible text in element id 'utilities-month-subtitle' on this screen. |
| UI-0470 | MVR 0.00 | pages/bills_rent.html | Subtitle/message | Visible text in element id 'utilities-due-val' on this screen. Visible text in element id 'utilities-total-val' on this screen. |
| UI-0471 | +MVR 0.00 | pages/bills_rent.html | Visible UI text | Visible text in element id 'utilities-next-month-val' on this screen. |
| UI-0472 | 0 paid · 0 bills ready · 6 waiting | pages/bills_rent.html | Visible UI text | Visible text in element id 'utilities-progress-label' on this screen. |
| UI-0473 | Add, link or mark paid | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0474 | Auto-update when provider SMS arrives | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0475 | Bills & Rent SMS | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0476 | Connect provider portal & bill status | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0477 | Due now | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0478 | Electricity | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0479 | Fixed | pages/bills_rent.html | Visible UI text | Visible text in element id 'row-fixed-electricity' on this screen. Visible text in element id 'row-fixed-internet' on this screen. Visible text in element id 'row-fixed-others' on this screen. Visible text in element id 'row-fixed-phone' on this screen. Visible text in element id 'row-fixed-rent' on this screen. Visible text in element id 'row-fixed-water' on this screen. |
| UI-0480 | Fixed Monthly Bill | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0481 | Internet | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0482 | Keep same amount each month | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0483 | Next Month Budget | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0484 | Others | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0485 | Phone Bill | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0486 | Rent | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0487 | SMS alerts preference · Android access required | pages/bills_rent.html | Visible UI text | Visible text in element id 'utility-sms-subtitle' on this screen. |
| UI-0488 | SMS Bill Alert | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0489 | This Month Bills & Rent | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |
| UI-0490 | Waiting | pages/bills_rent.html | Visible UI text | Visible text in element id 'row-badge-electricity' on this screen. Visible text in element id 'row-badge-internet' on this screen. Visible text in element id 'row-badge-others' on this screen. Visible text in element id 'row-badge-phone' on this screen. Visible text in element id 'row-badge-rent' on this screen. Visible text in element id 'row-badge-water' on this screen. |
| UI-0491 | Water | pages/bills_rent.html | Visible UI text | Visible text within <span> on the Bills & Rent screen. |

### Budget Settings

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-0492 | Category name | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 349. |
| UI-0493 | ${currentMonth} · MVR | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 329). |
| UI-0494 | ${it.monthKey} · ${Laari.format(it.spentLaari)} spent / ${Laari.format(it.budgetLimitLaari)} limit | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 371). |
| UI-0495 | ${it.name} · limit ${Laari.format(it.monthlyLimitLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 364). |
| UI-0496 | Add / update category | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 362). |
| UI-0497 | Category limit (MVR) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 350). |
| UI-0498 | Category limits | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 348). |
| UI-0499 | Changing this month’s limit never removes transactions or resets past months. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 369). |
| UI-0500 | History is preserved | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 368). |
| UI-0501 | Monthly budget limit (MVR) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 330). |
| UI-0502 | Monthly limit | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 328). |
| UI-0503 | PERSONAL | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 314). |
| UI-0504 | Save monthly limit | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 346). |
| UI-0505 | Spent ${Laari.format(spent)} · Remaining ${Laari.format(remaining)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in BudgetScreen() (source line 331). |
| UI-0506 | Enter a category name. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 354. |
| UI-0507 | ${currentMonth} · MVR | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BudgetScreen(). Source line 329. |
| UI-0508 | ${it.monthKey} · ${Laari.format(it.spentLaari)} spent / ${Laari.format(it.budgetLimitLaari)} limit | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BudgetScreen(). Source line 371. |
| UI-0509 | ${it.name} · limit ${Laari.format(it.monthlyLimitLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BudgetScreen(). Source line 364. |
| UI-0510 | Add / update category | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BudgetScreen(). Source line 362. |
| UI-0511 | Changing this month’s limit never removes transactions or resets past months. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BudgetScreen(). Source line 369. |
| UI-0512 | Monthly budget limit (MVR) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BudgetScreen(). Source line 330. |
| UI-0513 | Save monthly limit | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BudgetScreen(). Source line 346. |
| UI-0514 | Spent ${Laari.format(spent)} · Remaining ${Laari.format(remaining)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in BudgetScreen(). Source line 331. |
| UI-0515 | 80% Budget Alert | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0516 | Add spend | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0517 | Alerts and automation | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0518 | Bank SMS Auto-Track | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. Element id: bank-sms-switch. |
| UI-0519 | Bills and Rent SMS Detection | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. Element id: bills-sms-switch. |
| UI-0520 | Cancel | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. Element id: inline-cancel-cat-btn. |
| UI-0521 | Category limits | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. Element id: category-limits. |
| UI-0522 | Daily Pace Warning | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0523 | Home | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0524 | Monthly budget limit | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. Element id: card-elevated. |
| UI-0525 | Notification Access | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. Element id: android-perm-notif. |
| UI-0526 | Prices | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0527 | Primary navigation | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0528 | Reset month | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0529 | Rollover Unspent Balance | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0530 | Setting | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0531 | Shopping | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. |
| UI-0532 | SMS Permission | pages/budget_settings.html | Accessibility label | Accessible name for the associated element. Element id: android-perm-sms. |
| UI-0533 | Add | pages/budget_settings.html | Button/action label | Visible action label on a button. Visible text in element id 'inline-save-cat-btn' on this screen. |
| UI-0534 | Allow & Enable | pages/budget_settings.html | Button/action label | Visible text in element id 'android-sms-allow-btn' on this screen. |
| UI-0535 | Android SMS Permissions | pages/budget_settings.html | Button/action label | Visible action label on a button. |
| UI-0536 | Cancel | pages/budget_settings.html | Button/action label | Visible text in element id 'android-sms-cancel-btn' on this screen. Visible text in element id 'reset-cancel-btn' on this screen. |
| UI-0537 | Reset | pages/budget_settings.html | Button/action label | Visible action label on a button. |
| UI-0538 | Reset Month | pages/budget_settings.html | Button/action label | Visible text in element id 'reset-confirm-btn' on this screen. |
| UI-0539 | Save Budget | pages/budget_settings.html | Button/action label | Visible action label on a button. |
| UI-0540 | Detect BML & MIB payment alerts offline | pages/budget_settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0541 | Family | pages/budget_settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0542 | Personal | pages/budget_settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0543 | Please enter a category name. | pages/budget_settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0544 | That category already exists. | pages/budget_settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0545 | Delete ${cat.name} | pages/budget_settings.html | Dynamic accessibility label | Accessible name assigned by JavaScript to a generated control. |
| UI-0546 | Delete category | pages/budget_settings.html | Dynamic accessibility label | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-0547 | ${formatMvr(spentLaari)} MVR spent ${isCustomCat ? ' ' : ''} | pages/budget_settings.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0548 | ${cat.name} limit in MVR | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0549 | ${label} · MVR | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0550 | ${pct}% used · ${formatMvr(remaining)} MVR remaining | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0551 | ${String(now.getHours()).padStart(2, '0')}:${String(now.getMinutes()).padStart(2, '0')} | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0552 | Daily Target (${days}d) | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0553 | Detect BML & MIB payment alerts offline | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0554 | MVR ${formatMvr(daily)} | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0555 | Personal | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0556 | Please enter a category name. | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0557 | That category already exists. | pages/budget_settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0558 | Budget Amount (MVR) | pages/budget_settings.html | Form label | Label identifying a form field. |
| UI-0559 | End Date | pages/budget_settings.html | Form label | Label identifying a form field. |
| UI-0560 | Food limit in MVR | pages/budget_settings.html | Form label | Label identifying a form field. |
| UI-0561 | Start Date | pages/budget_settings.html | Form label | Label identifying a form field. |
| UI-0562 | New category name | pages/budget_settings.html | Input placeholder | Hint shown inside a form control before input. Element id: inline-new-cat-name. |
| UI-0563 | 0.00 MVR spent | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0564 | 80% Budget Alert | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0565 | Alert when daily spend passes your daily target | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0566 | Auto-detect STELCO, MWSC, Dhiraagu & Ooredoo SMS | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0567 | Bank SMS Auto-Track | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0568 | Bills & Rent SMS | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0569 | Carry remaining MVR into January 2027 | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0570 | Daily Pace Warning | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0571 | Detect BML & MIB app alerts | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0572 | Detect BML & MIB payment alerts offline | pages/budget_settings.html | List item/status | Visible text in element id 'bank-sms-subtitle' on this screen. |
| UI-0573 | Food | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0574 | Notification Access | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0575 | READ_SMS · RECEIVE_SMS | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0576 | Rollover Unspent Balance | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0577 | SMS Permission | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0578 | Warn when spending reaches 80% of budget | pages/budget_settings.html | List item/status | Visible text within <span> on the Budget Settings screen. |
| UI-0579 | Home | pages/budget_settings.html | Navigation/link label | Visible navigation/link label. |
| UI-0580 | Prices | pages/budget_settings.html | Navigation/link label | Visible navigation/link label. |
| UI-0581 | Setting | pages/budget_settings.html | Navigation/link label | Visible navigation/link label. |
| UI-0582 | Shopping | pages/budget_settings.html | Navigation/link label | Visible navigation/link label. |
| UI-0583 | My Budget — Budget Settings | pages/budget_settings.html | Page title | Browser/document title for this screen. |
| UI-0584 | Alerts & Tracking | pages/budget_settings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0585 | Budget Settings | pages/budget_settings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0586 | Category Limits | pages/budget_settings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0587 | Monthly Limit | pages/budget_settings.html | Screen/section heading | Heading naming the screen or section. |
| UI-0588 | Reset Monthly Budget? | pages/budget_settings.html | Screen/section heading | Visible text in element id 'reset-confirm-title' on this screen. |
| UI-0589 | SMS & Alert Access | pages/budget_settings.html | Screen/section heading | Visible text in element id 'android-sms-modal-title' on this screen. |
| UI-0590 | Monthly budget updated for December 2026. | pages/budget_settings.html | Status/validation/empty-state message | Visible text in element id 'save-status-msg' on this screen. |
| UI-0591 | Allow My Budget to read offline bank alert messages locally on your Android device. No SMS data leaves your phone. | pages/budget_settings.html | Subtitle/message | Visible text within <p> on the Budget Settings screen. |
| UI-0592 | December 2026 · MVR | pages/budget_settings.html | Subtitle/message | Visible text in element id 'budget-header-subtitle' on this screen. |
| UI-0593 | Soft caps for each spending group | pages/budget_settings.html | Subtitle/message | Visible text within <p> on the Budget Settings screen. |
| UI-0594 | This starts a fresh budget period for the active month and resets the monthly spent counter to MVR 0.00. All saved transactions and bank records are preserved indefinitely. | pages/budget_settings.html | Subtitle/message | Visible text within <p> on the Budget Settings screen. |
| UI-0595 | Total spending cap for December | pages/budget_settings.html | Subtitle/message | Visible text within <p> on the Budget Settings screen. |
| UI-0596 | 0% used · 0.00 MVR remaining | pages/budget_settings.html | Visible UI text | Visible text in element id 'pace-progress-label' on this screen. |
| UI-0597 | Android Settings › App Permissions | pages/budget_settings.html | Visible UI text | Visible text within <span> on the Budget Settings screen. |
| UI-0598 | Bi-Weekly | pages/budget_settings.html | Visible UI text | Visible text within <span> on the Budget Settings screen. |
| UI-0599 | BML (4666) | pages/budget_settings.html | Visible UI text | Visible text within <span> on the Budget Settings screen. |
| UI-0600 | Daily Target (31d) | pages/budget_settings.html | Visible UI text | Visible text in element id 'daily-target-days' on this screen. |
| UI-0601 | MIB Alerts | pages/budget_settings.html | Visible UI text | Visible text within <span> on the Budget Settings screen. |
| UI-0602 | Monthly | pages/budget_settings.html | Visible UI text | Visible text within <span> on the Budget Settings screen. |
| UI-0603 | MVR 0.00 | pages/budget_settings.html | Visible UI text | Visible text in element id 'daily-target-preview' on this screen. |
| UI-0604 | Personal | pages/budget_settings.html | Visible UI text | Visible text in element id 'budget-mode-badge' on this screen. |
| UI-0605 | Reset Month | pages/budget_settings.html | Visible UI text | Visible text within <span> on the Budget Settings screen. |
| UI-0606 | Start a new budget period (preserves all transactions) | pages/budget_settings.html | Visible UI text | Visible text within <span> on the Budget Settings screen. |
| UI-0607 | Weekly | pages/budget_settings.html | Visible UI text | Visible text within <span> on the Budget Settings screen. |

### Family Budget

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-0608 | Description | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 531. |
| UI-0609 | Household name | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 512. |
| UI-0610 | Add household transaction | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 529). |
| UI-0611 | Close local household | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 525). |
| UI-0612 | Create local household | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 518). |
| UI-0613 | FAMILY | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 504). |
| UI-0614 | Household | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 539). |
| UI-0615 | Household budget · stored on this device | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 509). |
| UI-0616 | Household history | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 550). |
| UI-0617 | Local household ID: ${familyId!!.take(8)}… | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 521). |
| UI-0618 | MANUAL | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 541). |
| UI-0619 | My household | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 516). |
| UI-0620 | No google-services.json or Firebase project configuration is present. No household data is uploaded and QR invitations or cloud member synchronization are unavailable until Firebase is configured and security rules are deployed. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 556). |
| UI-0621 | No household transactions yet. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 552). |
| UI-0622 | Personal records remain in a separate Room mode. Cloud sharing is not active. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 510). |
| UI-0623 | Save locally | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 548). |
| UI-0624 | Sync setup required | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in FamilyBudgetScreen() (source line 555). |
| UI-0625 | Close local household | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in FamilyBudgetScreen(). Source line 525. |
| UI-0626 | Create local household | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in FamilyBudgetScreen(). Source line 518. |
| UI-0627 | Local household ID: ${familyId!!.take(8)}… | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in FamilyBudgetScreen(). Source line 521. |
| UI-0628 | My household | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in FamilyBudgetScreen(). Source line 520. |
| UI-0629 | No google-services.json or Firebase project configuration is present. No household data is uploaded and QR invitations or cloud member synchronization are unavailable until Firebase is configured and security rules are deployed. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in FamilyBudgetScreen(). Source line 556. |
| UI-0630 | No household transactions yet. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in FamilyBudgetScreen(). Source line 552. |
| UI-0631 | Personal records remain in a separate Room mode. Cloud sharing is not active. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in FamilyBudgetScreen(). Source line 510. |
| UI-0632 | Save locally | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in FamilyBudgetScreen(). Source line 548. |
| UI-0633 | Add spend | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0634 | Close | pages/family_budget.html | Accessibility label | Accessible name for the associated element. Element id: close-confirm-family-btn. Accessible name for the associated element. Element id: close-create-family-btn. Accessible name for the associated element. Element id: close-join-family-btn. Accessible name for the associated element. Element id: close-qr-display-btn. Accessible name for the associated element. Element id: close-shared-budget-btn. |
| UI-0635 | Family actions | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0636 | Family budget overview | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0637 | Family members | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0638 | Get started with family budget | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0639 | Home | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0640 | Household details | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0641 | Invitation management | pages/family_budget.html | Accessibility label | Accessible name for the associated element. Element id: owner-invite-section. |
| UI-0642 | Prices | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0643 | Primary navigation | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0644 | Setting | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0645 | Shared shopping summary | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0646 | Shopping | pages/family_budget.html | Accessibility label | Accessible name for the associated element. |
| UI-0647 | Single-use family invitation QR code | pages/family_budget.html | Accessibility label | Accessible name for the associated element. Element id: qr-svg-preview. |
| UI-0648 | Cancel | pages/family_budget.html | Button/action label | Visible text in element id 'cancel-confirm-family-btn' on this screen. Visible text in element id 'cancel-create-family-btn' on this screen. Visible text in element id 'cancel-join-confirm-btn' on this screen. Visible text in element id 'cancel-shared-budget-btn' on this screen. |
| UI-0649 | Confirm | pages/family_budget.html | Button/action label | Visible text in element id 'execute-confirm-family-btn' on this screen. |
| UI-0650 | Copy Token | pages/family_budget.html | Button/action label | Visible text in element id 'btn-copy-invite-token' on this screen. |
| UI-0651 | Create Family | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0652 | Create Family Budget | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0653 | Delete Family Budget | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0654 | Generate QR | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0655 | Join Family | pages/family_budget.html | Button/action label | Visible text in element id 'confirm-join-family-btn' on this screen. |
| UI-0656 | Join Family Budget | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0657 | Leave Family Budget | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0658 | Save Budget | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0659 | Scan an owner's QR invitation code | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0660 | Simulate Member Join | pages/family_budget.html | Button/action label | Visible text in element id 'btn-simulate-member-join' on this screen. |
| UI-0661 | Simulated Demo Scan | pages/family_budget.html | Button/action label | Visible text in element id 'btn-demo-scan-qr' on this screen. |
| UI-0662 | Start a new household & invite via QR | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0663 | Switch Mode | pages/family_budget.html | Button/action label | Visible text in element id 'mgmt-toggle-mode-label' on this screen. |
| UI-0664 | Update Budget | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0665 | Validate Token | pages/family_budget.html | Button/action label | Visible action label on a button. |
| UI-0666 | (This Phone) | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0667 | Already connected to a family | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0668 | Create Family | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0669 | Creating... | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0670 | Delete Family Budget? | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0671 | FAMILY BUDGET | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0672 | Family Budget deleted | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0673 | Family Member | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0674 | Family Owner | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0675 | Invalid or expired QR token | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0676 | Invitation already used or revoked | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0677 | Invitation revoked | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0678 | Invite token copied | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0679 | Item | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0680 | Leave Family Budget? | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0681 | Left Family Budget | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0682 | PERSONAL BUDGET | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0683 | Phone | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0684 | Remove Member? | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0685 | Shared budget updated | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0686 | Single-use · Expires in 15 min | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0687 | Switched to Family Budget | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0688 | Switched to Personal Budget | pages/family_budget.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0689 | Owner | pages/family_budget.html | Default field/action value | Pre-filled value visible in an input control. Element id: create-owner-label. |
| UI-0690 | Wife | pages/family_budget.html | Default field/action value | Pre-filled value visible in an input control. Element id: join-member-label. |
| UI-0691 | ${inv.token} Single-use · Expires ${inv.expiresAtLabel} QR Revoke | pages/family_budget.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0692 | ${isPurchased ? 'Purchased' : 'Pending'} | pages/family_budget.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0693 | ${m.deviceId} · ${m.status} ${m.role === 'owner' ? 'Owner' : 'Member'} ${canRemove ? ' Remove ' : ''} | pages/family_budget.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0694 | ${name} created | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0695 | ${nextName} joined via QR | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0696 | ${pendingConfirmAction.label} removed | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0697 | Already connected to a family | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0698 | Invalid or expired QR token | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0699 | Invitation already used or revoked | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0700 | Invitation revoked | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0701 | Invite token copied | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0702 | Joined ${familyState.familyName} | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0703 | Shared budget updated | pages/family_budget.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0704 | ${familyState.members.length} Member${familyState.members.length === 1 ? '' : 's'} | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0705 | ${it.name \|\| 'Item'} · ${unitStr} | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0706 | ${m.label}${isMe ? ' (This Phone)' : ''} | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0707 | ${pendingShop.length} pending · ${purchasedShop.length} purchased | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0708 | ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')} | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0709 | Create Family | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0710 | Creating... | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0711 | Delete Family Budget? | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0712 | Device: ${me ? me.label : 'Phone'} (${deviceId}) · Anonymous Auth | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0713 | Family ID: ${pendingJoinPreview.familyId} · Owner: ${pendingJoinPreview.ownerLabel} | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0714 | Leave Family Budget? | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0715 | MVR ${formatMvr(budgetLaari)} | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0716 | MVR ${formatMvr(remainingLaari)} | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0717 | Remove "${m.label}" (${m.deviceId})? Their access to shared family data will be revoked immediately without deleting household history. | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0718 | Remove Member? | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0719 | Single-use · Expires ${inv.expiresAtLabel} | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0720 | Single-use · Expires in 15 min | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0721 | This disconnects your phone from the shared household. Your Personal Budget remains intact. | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0722 | This removes all shared family records, invalidates invitations, and revokes member access. Your Personal Budget stays private and untouched. | pages/family_budget.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0723 | Household / Family Name | pages/family_budget.html | Form label | Label identifying a form field. |
| UI-0724 | Initial Shared Monthly Budget (MVR) | pages/family_budget.html | Form label | Label identifying a form field. |
| UI-0725 | Monthly Family Budget (MVR) | pages/family_budget.html | Form label | Label identifying a form field. |
| UI-0726 | Or Paste Invitation Token | pages/family_budget.html | Form label | Label identifying a form field. |
| UI-0727 | Your Label in This Family | pages/family_budget.html | Form label | Label identifying a form field. |
| UI-0728 | Your Label on This Phone | pages/family_budget.html | Form label | Label identifying a form field. |
| UI-0729 | e.g. Ali Household | pages/family_budget.html | Input placeholder | Hint shown inside a form control before input. Element id: create-family-name. |
| UI-0730 | e.g. Husband, Mom, Owner | pages/family_budget.html | Input placeholder | Hint shown inside a form control before input. Element id: create-owner-label. |
| UI-0731 | e.g. INV-8492-X9K2 | pages/family_budget.html | Input placeholder | Hint shown inside a form control before input. Element id: join-token-input. |
| UI-0732 | e.g. Wife, Son, Partner | pages/family_budget.html | Input placeholder | Hint shown inside a form control before input. Element id: join-member-label. |
| UI-0733 | Home | pages/family_budget.html | Navigation/link label | Visible navigation/link label. |
| UI-0734 | Open Dashboard | pages/family_budget.html | Navigation/link label | Visible navigation/link label. |
| UI-0735 | Open List | pages/family_budget.html | Navigation/link label | Visible navigation/link label. |
| UI-0736 | Prices | pages/family_budget.html | Navigation/link label | Visible navigation/link label. |
| UI-0737 | Setting | pages/family_budget.html | Navigation/link label | Visible navigation/link label. |
| UI-0738 | Shopping | pages/family_budget.html | Navigation/link label | Visible navigation/link label. |
| UI-0739 | My Budget — Family Budget | pages/family_budget.html | Page title | Browser/document title for this screen. |
| UI-0740 | Ali Household | pages/family_budget.html | Screen/section heading | Visible text in element id 'join-preview-family-name' on this screen. |
| UI-0741 | Confirm Action | pages/family_budget.html | Screen/section heading | Visible text in element id 'confirm-family-title' on this screen. |
| UI-0742 | Create Family Budget | pages/family_budget.html | Screen/section heading | Visible text in element id 'create-family-title' on this screen. |
| UI-0743 | Family Access | pages/family_budget.html | Screen/section heading | Heading naming the screen or section. |
| UI-0744 | Family Budget | pages/family_budget.html | Screen/section heading | Heading naming the screen or section. |
| UI-0745 | Family Members | pages/family_budget.html | Screen/section heading | Heading naming the screen or section. |
| UI-0746 | Invitation QR Code | pages/family_budget.html | Screen/section heading | Visible text in element id 'qr-display-title' on this screen. |
| UI-0747 | Invite Member | pages/family_budget.html | Screen/section heading | Heading naming the screen or section. |
| UI-0748 | Join Family Budget | pages/family_budget.html | Screen/section heading | Visible text in element id 'join-family-title' on this screen. |
| UI-0749 | One Household, Separate Phones | pages/family_budget.html | Screen/section heading | Heading naming the screen or section. |
| UI-0750 | Our Household | pages/family_budget.html | Screen/section heading | Visible text in element id 'mgmt-family-name' on this screen. |
| UI-0751 | Shared Shopping List | pages/family_budget.html | Screen/section heading | Heading naming the screen or section. |
| UI-0752 | Update Shared Budget | pages/family_budget.html | Screen/section heading | Visible text in element id 'shared-budget-title' on this screen. |
| UI-0753 | No active invitations. Tap Generate QR to invite a family member. | pages/family_budget.html | Status/validation/empty-state message | Visible text in element id 'invitations-empty' on this screen. |
| UI-0754 | No shared shopping items yet. Switch to Family mode and add items in Shopping List. | pages/family_budget.html | Status/validation/empty-state message | Visible text in element id 'mgmt-shopping-empty' on this screen. |
| UI-0755 | Saved | pages/family_budget.html | Status/validation/empty-state message | Visible text in element id 'toast-text' on this screen. |
| UI-0756 | and Bank Vault stay private on this phone. | pages/family_budget.html | Subtitle/message | Visible text within <p> on the Family Budget screen. |
| UI-0757 | Deleting Family Budget removes shared household data, revokes all members, and keeps your Personal Budget intact. | pages/family_budget.html | Subtitle/message | Visible text in element id 'danger-zone-desc' on this screen. |
| UI-0758 | Device: Owner Phone · Anonymous Auth | pages/family_budget.html | Subtitle/message | Visible text in element id 'mgmt-device-info' on this screen. |
| UI-0759 | Family ID: FAM-8492 · Owner: Owner | pages/family_budget.html | Subtitle/message | Visible text in element id 'join-preview-meta' on this screen. |
| UI-0760 | Personal Budget | pages/family_budget.html | Subtitle/message | Visible text within <strong> on the Family Budget screen. |
| UI-0761 | Scans single-use invitation tokens without storing credentials. | pages/family_budget.html | Subtitle/message | Visible text within <p> on the Family Budget screen. |
| UI-0762 | Share a monthly budget, expenses, and shopping list in real time without creating accounts or passwords. | pages/family_budget.html | Subtitle/message | Visible text within <p> on the Family Budget screen. |
| UI-0763 | Single-use, expiring QR tokens | pages/family_budget.html | Subtitle/message | Visible text within <p> on the Family Budget screen. |
| UI-0764 | Your | pages/family_budget.html | Subtitle/message | Visible text within <p> on the Family Budget screen. |
| UI-0765 | 0 pending · 0 purchased | pages/family_budget.html | Visible UI text | Visible text in element id 'mgmt-shopping-counts' on this screen. |
| UI-0766 | 1 Member | pages/family_budget.html | Visible UI text | Visible text in element id 'members-count-badge' on this screen. |
| UI-0767 | FAM-0000 | pages/family_budget.html | Visible UI text | Visible text in element id 'mgmt-family-id' on this screen. |
| UI-0768 | FAMILY BUDGET | pages/family_budget.html | Visible UI text | Visible text in element id 'mgmt-active-mode-text' on this screen. |
| UI-0769 | Family Owner | pages/family_budget.html | Visible UI text | Visible text in element id 'mgmt-role-badge' on this screen. |
| UI-0770 | INV-0000-0000 | pages/family_budget.html | Visible UI text | Visible text in element id 'qr-token-text' on this screen. |
| UI-0771 | MVR 0.00 | pages/family_budget.html | Visible UI text | Visible text in element id 'mgmt-shared-budget' on this screen. Visible text in element id 'mgmt-shared-remaining' on this screen. |
| UI-0772 | Point at Owner QR | pages/family_budget.html | Visible UI text | Visible text within <span> on the Family Budget screen. |
| UI-0773 | Shared Budget | pages/family_budget.html | Visible UI text | Visible text within <span> on the Family Budget screen. |
| UI-0774 | Shared Remaining | pages/family_budget.html | Visible UI text | Visible text within <span> on the Family Budget screen. |
| UI-0775 | Single-use · Expires in 15 min | pages/family_budget.html | Visible UI text | Visible text in element id 'qr-expiry-text' on this screen. |
| UI-0776 | This Phone's Active Mode | pages/family_budget.html | Visible UI text | Visible text within <span> on the Family Budget screen. |
| UI-0777 | Valid Invitation Found | pages/family_budget.html | Visible UI text | Visible text within <span> on the Family Budget screen. |

### Home Dashboard

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-0778 | Cancel | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Button/action label | Button action or dismissal label. Source line 252. Button action or dismissal label. Source line 270. |
| UI-0779 | Delete transaction? | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Dialog/screen title | Title of a dialog or screen. Source line 258. |
| UI-0780 | Edit transaction | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Dialog/screen title | Title of a dialog or screen. Source line 227. |
| UI-0781 | Category | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 178. Label identifying an input field. Source line 232. |
| UI-0782 | Description | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 231. |
| UI-0783 | Description / merchant | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 171. |
| UI-0784 | Add a transaction | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 160). |
| UI-0785 | Archive | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 268). |
| UI-0786 | Budget  ${Laari.format(limit)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 153). |
| UI-0787 | Expense | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 163). |
| UI-0788 | Income | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 165). |
| UI-0789 | Income  ${Laari.format(incomeLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 152). |
| UI-0790 | MANUAL | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 192). |
| UI-0791 | Monthly overview · MVR | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 150). |
| UI-0792 | No transactions recorded yet. Enter one manually; records stay on this device. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 207). |
| UI-0793 | PERSONAL | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 129). |
| UI-0794 | Recent transactions | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 205). |
| UI-0795 | Remaining  ${Laari.format(limit - spentLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 154). |
| UI-0796 | Save | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 250). |
| UI-0797 | Save Expense | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 202). |
| UI-0798 | Save Income | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 202). |
| UI-0799 | Spent  ${Laari.format(spentLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 151). |
| UI-0800 | The transaction will be archived and excluded from current totals. Its history will remain in the database. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 259). |
| UI-0801 | Transaction was not deleted. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 264). |
| UI-0802 | Transaction was not updated. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in HomeScreen() (source line 246). |
| UI-0803 | Archive | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 268. |
| UI-0804 | Budget ${Laari.format(limit)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 153. |
| UI-0805 | Expense | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 163. |
| UI-0806 | Income | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 165. |
| UI-0807 | Income ${Laari.format(incomeLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 152. |
| UI-0808 | No transactions recorded yet. Enter one manually; records stay on this device. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 207. |
| UI-0809 | Remaining ${Laari.format(limit - spentLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 154. |
| UI-0810 | Save | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 250. |
| UI-0811 | Save Expense | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 202. |
| UI-0812 | Save Income | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 202. |
| UI-0813 | Spent ${Laari.format(spentLaari)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 151. |
| UI-0814 | The transaction will be archived and excluded from current totals. Its history will remain in the database. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in HomeScreen(). Source line 259. |
| UI-0815 | Add spend | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. Element id: fab-add-spend. |
| UI-0816 | Bank SMS Auto-Track | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. Element id: dash-bank-sms-switch. |
| UI-0817 | Bills and Rent SMS | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. Element id: dash-utility-sms-switch. |
| UI-0818 | Budget mode | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0819 | Budget mode switcher | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0820 | Cafe | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0821 | Category | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. Accessible name for the associated element. Element id: edit-tx-category-input. Accessible name for the associated element. Element id: spend-category-input. |
| UI-0822 | Close | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. Element id: close-add-category-modal-btn. Accessible name for the associated element. Element id: close-budget-btn. Accessible name for the associated element. Element id: close-carryover-modal-btn. Accessible name for the associated element. Element id: close-edit-tx-btn. Accessible name for the associated element. Element id: close-sms-btn. Accessible name for the associated element. Element id: close-spend-btn. Accessible name for the associated element. Element id: close-tx-details-btn. |
| UI-0823 | Daily statistics | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0824 | Education | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0825 | Food | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0826 | Health | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0827 | Home | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0828 | Monthly budget summary | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. Element id: card-elevated. |
| UI-0829 | Monthly budget used | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0830 | Monthly cumulative spending and forecast trend chart | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. Element id: trend-chart-svg. |
| UI-0831 | Open budget settings | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. Element id: budget-chip-btn. |
| UI-0832 | Prices | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0833 | Primary navigation | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0834 | Quick actions | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0835 | Recent spending | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0836 | Savings | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0837 | Scan receipt mode | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0838 | Setting | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0839 | Shopping | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0840 | Spending by category | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0841 | Transport | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0842 | Travel | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0843 | Trend view | pages/home_dashboard.html | Accessibility label | Accessible name for the associated element. |
| UI-0844 | +MVR 0.00 | pages/home_dashboard.html | Button/action label | Visible text in element id 'pended-carryover-val' on this screen. |
| UI-0845 | 7 Days | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0846 | Add | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0847 | Add Item | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0848 | Add Spend | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0849 | Cancel | pages/home_dashboard.html | Button/action label | Visible action label on a button. Visible text in element id 'cancel-delete-tx-btn' on this screen. Visible text in element id 'cancel-edit-tx-btn' on this screen. |
| UI-0850 | Delete | pages/home_dashboard.html | Button/action label | Visible action label on a button. Visible text in element id 'confirm-delete-tx-btn' on this screen. |
| UI-0851 | Edit | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0852 | FAMILY | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0853 | Forecast | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0854 | Lavender | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0855 | Mint | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0856 | New Category | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0857 | Paid SMS | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0858 | Pended to next month | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0859 | PERSONAL | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0860 | Pink | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0861 | Save Category | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0862 | Save Changes | pages/home_dashboard.html | Button/action label | Visible text in element id 'save-edit-tx-btn' on this screen. |
| UI-0863 | Save Spend | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0864 | Sky | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0865 | This Month | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0866 | Update Budget | pages/home_dashboard.html | Button/action label | Visible action label on a button. |
| UI-0867 | ${cat.name} | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0868 | ${rawName} | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0869 | Added | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0870 | Budget updated | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0871 | Could not delete transaction. Storage may be unavailable. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0872 | Could not save category. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0873 | Could not save SMS setting. Storage may be unavailable. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0874 | Could not save spend. Storage may be full or unavailable. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0875 | Could not save transaction changes. Storage may be full or unavailable. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0876 | Could not update bank account balance. Storage may be full. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0877 | Could not update budget. Storage may be full or unavailable. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0878 | Could not update Family Budget. Storage may be full or unavailable. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0879 | Enter a valid description, amount, category and date. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0880 | FAMILY BUDGET | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0881 | Family Monthly Budget | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0882 | Family spend saved | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0883 | Item | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0884 | Last 7 Days | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0885 | Monthly Budget | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0886 | Next Month Forecast | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0887 | No bank deduction — sets budget limit only | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0888 | No transactions recorded yet. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0889 | Other | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0890 | PERSONAL BUDGET | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0891 | Personal spend saved | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0892 | Please enter a category name. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0893 | Please enter a valid amount (up to 2 decimals), shop name, and category. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0894 | Please enter a valid positive budget amount (up to 2 decimals). | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0895 | Please select a valid budget month and start date. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0896 | Remains | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0897 | Save Spend | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0898 | Saving... | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0899 | Selected bank account not found | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0900 | Spend | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0901 | Spent | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0902 | Switched to Personal Budget | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0903 | Tap PERSONAL BUDGET pill or Family Budget tile to set up | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0904 | That category already exists. | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0905 | Today | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0906 | Transaction deleted | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0907 | Transaction updated | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0908 | Update Budget | pages/home_dashboard.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-0909 | Bills | pages/home_dashboard.html | Dropdown option | Selectable dropdown option. |
| UI-0910 | Food | pages/home_dashboard.html | Dropdown option | Selectable dropdown option. |
| UI-0911 | Health | pages/home_dashboard.html | Dropdown option | Selectable dropdown option. |
| UI-0912 | Manual / Cash (No bank deduction) | pages/home_dashboard.html | Dropdown option | Selectable dropdown option. |
| UI-0913 | Other | pages/home_dashboard.html | Dropdown option | Selectable dropdown option. |
| UI-0914 | Shopping | pages/home_dashboard.html | Dropdown option | Selectable dropdown option. |
| UI-0915 | Transport | pages/home_dashboard.html | Dropdown option | Selectable dropdown option. |
| UI-0916 | ${currentMonthLabel} cumulative spending and forecast trend chart | pages/home_dashboard.html | Dynamic accessibility label | Accessible name assigned by JavaScript to a generated control. |
| UI-0917 | Bill linked | pages/home_dashboard.html | Dynamic accessibility label | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-0918 | Delete ${cat.name} | pages/home_dashboard.html | Dynamic accessibility label | Accessible name assigned by JavaScript to a generated control. |
| UI-0919 | Delete ${tx.shop \|\| 'transaction'}, MVR ${formatMvr(tx.amountLaari \|\| 0)} | pages/home_dashboard.html | Dynamic accessibility label | Accessible name assigned by JavaScript to a generated control. |
| UI-0920 | Delete category | pages/home_dashboard.html | Dynamic accessibility label | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-0921 | Delete transaction | pages/home_dashboard.html | Dynamic accessibility label | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-0922 | Remove item | pages/home_dashboard.html | Dynamic accessibility label | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-0923 | Item name (e.g. Eggs) | pages/home_dashboard.html | Dynamic input placeholder | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-0924 | Qty | pages/home_dashboard.html | Dynamic input placeholder | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-0925 | ${formatMvr(catSpentLaari)} MVR ${isCustomCat ? ' ' : ''} | pages/home_dashboard.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0926 | ${lineLaari > 0 ? | pages/home_dashboard.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0927 | ${STANDARD_UNITS.map((u) => | pages/home_dashboard.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0928 | ${tx.billLinked ? ' ' : ''} ${previewText ? ' ' : ''} -${formatMvr(tx.amountLaari \|\| 0)} MVR | pages/home_dashboard.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0929 | +MVR ${formatMvr(item.amountLaari)} | pages/home_dashboard.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-0930 | ${label} ${isOn ? 'enabled' : 'paused'} | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0931 | Category "${cat.name}" removed | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0932 | Category "${rawName}" added | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0933 | Could not save SMS setting. Storage may be unavailable. | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0934 | Switched to ${familyState.familyName} | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0935 | Switched to Personal Budget | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0936 | Tap PERSONAL BUDGET pill or Family Budget tile to set up | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0937 | Transaction deleted | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0938 | Transaction updated | pages/home_dashboard.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-0939 | Bill linked | pages/home_dashboard.html | Dynamic tooltip/title | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-0940 | ${bankPrefix}${acc.name \|\| acc.id}${typeSuffix} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0941 | ${currentMonthLabel} Budget (MVR) | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0942 | ${daysLeft} day${daysLeft === 1 ? '' : 's'} left | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0943 | -${formatMvr(tx.amountLaari \|\| 0)} MVR | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0944 | ${formatQty(qty)} ${unit}${pkg}${unitLaari > 0 ? | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0945 | ${remPct}% Overspent | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0946 | ${remPct}% Remaining | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0947 | ${selectedTransaction.shop \|\| 'Transaction'} — MVR ${formatMvr(selectedTransaction.amountLaari \|\| 0)} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0948 | ${String(now.getHours()).padStart(2, '0')}:${String(now.getMinutes()).padStart(2, '0')} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0949 | ${tx.date \|\| 'Today'} · ${tx.category \|\| 'Other'} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0950 | ${tx.shop \|\| 'Transaction'} — MVR ${formatMvr(tx.amountLaari \|\| 0)} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0951 | ${usedPct}% of monthly cap used | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0952 | +MVR ${formatMvr(forecastAddedLaari)} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0953 | +MVR ${formatMvr(pendedLaari)} freed | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0954 | +MVR ${formatMvr(totalLaari)} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0955 | Added | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0956 | Budget: ${formatMvr(budgetLaari)} MVR | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0957 | By ${tx.who} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0958 | Could not delete transaction. Storage may be unavailable. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0959 | Could not save category. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0960 | Could not save spend. Storage may be full or unavailable. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0961 | Could not save transaction changes. Storage may be full or unavailable. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0962 | Could not update bank account balance. Storage may be full. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0963 | Could not update budget. Storage may be full or unavailable. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0964 | Could not update Family Budget. Storage may be full or unavailable. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0965 | Deducts from ${bankPrefix}${acc.name \|\| acc.id} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0966 | Enter a valid description, amount, category and date. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0967 | Insufficient balance in ${selectedAccName} (${formatMvr(availableLaari)} MVR available). | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0968 | Last 7 Days | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0969 | MVR ${formatMvr(computeSevenDaysLaari())} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0970 | MVR ${formatMvr(forecastTotalLaari)} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0971 | MVR ${formatMvr(Math.max(0, Math.round(remainingLaari / daysLeft)))} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0972 | MVR ${formatMvr(Math.round(spentLaari / daysPassed))} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0973 | MVR ${formatMvr(remainingLaari)} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0974 | MVR ${formatMvr(spentLaari)} | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0975 | Next Month Forecast | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0976 | No bank deduction — sets budget limit only | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0977 | No transactions recorded yet. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0978 | Pended to next month (${pendedCount}) | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0979 | Please enter a category name. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0980 | Please enter a valid amount (up to 2 decimals), shop name, and category. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0981 | Please enter a valid positive budget amount (up to 2 decimals). | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0982 | Please select a valid budget month and start date. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0983 | Remains | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0984 | Save Spend | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0985 | Saving... | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0986 | Selected bank account not found | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0987 | Spent | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0988 | That category already exists. | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0989 | Update Budget | pages/home_dashboard.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-0990 | Amount (MVR) | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-0991 | Auto-summed from items | pages/home_dashboard.html | Form label | Visible text in element id 'spend-amount-auto-hint' on this screen. |
| UI-0992 | Budget Month | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-0993 | Category | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-0994 | Category Name | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-0995 | Date | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-0996 | Description | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-0997 | Monthly Budget (MVR) | pages/home_dashboard.html | Form label | Visible text in element id 'budget-modal-label' on this screen. |
| UI-0998 | No bank deduction — sets budget limit only | pages/home_dashboard.html | Form label | Visible text in element id 'budget-account-balance' on this screen. |
| UI-0999 | Shop Name | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-1000 | Start Date | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-1001 | Take Money From (Account) | pages/home_dashboard.html | Form label | Label identifying a form field. |
| UI-1002 | e.g. Coffee, Kids, Fuel | pages/home_dashboard.html | Input placeholder | Hint shown inside a form control before input. Element id: new-category-name. |
| UI-1003 | Enter shop or merchant | pages/home_dashboard.html | Input placeholder | Hint shown inside a form control before input. Element id: spend-shop-input. |
| UI-1004 | 0.00 MVR | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1005 | Bank SMS Auto-Track | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1006 | Bills | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1007 | Bills & Rent SMS | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1008 | Detect MWSC, STELCO, Dhiraagu & Ooredoo | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1009 | Food | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1010 | Health | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1011 | Log BML & MIB card/transfer SMS | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1012 | No transactions recorded yet. | pages/home_dashboard.html | List item/status | Visible text within <li> on the Home Dashboard screen. |
| UI-1013 | Transport | pages/home_dashboard.html | List item/status | Visible text within <span> on the Home Dashboard screen. |
| UI-1014 | Bank & Savings | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1015 | Bills & Rent | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1016 | Budget | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1017 | Budget: 0.00 MVR | pages/home_dashboard.html | Navigation/link label | Visible text in element id 'budget-chip-label' on this screen. |
| UI-1018 | Family Budget | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1019 | Home | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1020 | Multi-Photo | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1021 | Open | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1022 | Open Bills & Rent | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1023 | Panorama | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1024 | Plan to Do | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1025 | Price Search | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1026 | Prices | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1027 | Report | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1028 | Scan Bill | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1029 | Scan Receipt | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1030 | Setting | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1031 | Shopping | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1032 | Shopping List | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1033 | Single | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1034 | SMS Settings | pages/home_dashboard.html | Navigation/link label | Visible navigation/link label. |
| UI-1035 | My Budget — Home Dashboard | pages/home_dashboard.html | Page title | Browser/document title for this screen. |
| UI-1036 | Add Spend | pages/home_dashboard.html | Screen/section heading | Visible text in element id 'add-spend-modal-title' on this screen. |
| UI-1037 | Carryover & Plans | pages/home_dashboard.html | Screen/section heading | Visible text in element id 'carryover-modal-title' on this screen. |
| UI-1038 | Daily Average | pages/home_dashboard.html | Screen/section heading | Heading naming the screen or section. |
| UI-1039 | Daily Recommended | pages/home_dashboard.html | Screen/section heading | Heading naming the screen or section. |
| UI-1040 | Delete Transaction? | pages/home_dashboard.html | Screen/section heading | Visible text in element id 'delete-tx-title' on this screen. |
| UI-1041 | Edit Transaction | pages/home_dashboard.html | Screen/section heading | Visible text in element id 'edit-tx-title' on this screen. |
| UI-1042 | Monthly Budget | pages/home_dashboard.html | Screen/section heading | Visible text in element id 'budget-modal-title' on this screen. |
| UI-1043 | My Budget | pages/home_dashboard.html | Screen/section heading | Heading naming the screen or section. |
| UI-1044 | New Category | pages/home_dashboard.html | Screen/section heading | Visible text in element id 'add-category-modal-title' on this screen. |
| UI-1045 | Quick Actions | pages/home_dashboard.html | Screen/section heading | Heading naming the screen or section. |
| UI-1046 | Recent Spending | pages/home_dashboard.html | Screen/section heading | Heading naming the screen or section. |
| UI-1047 | SMS Detection | pages/home_dashboard.html | Screen/section heading | Visible text in element id 'sms-modal-title' on this screen. |
| UI-1048 | Spending by Category | pages/home_dashboard.html | Screen/section heading | Heading naming the screen or section. |
| UI-1049 | Transaction | pages/home_dashboard.html | Screen/section heading | Visible text in element id 'tx-details-title' on this screen. |
| UI-1050 | Trend | pages/home_dashboard.html | Screen/section heading | Heading naming the screen or section. |
| UI-1051 | No itemized breakdown recorded for this spend. | pages/home_dashboard.html | Status/validation/empty-state message | Visible text in element id 'tx-details-items-empty' on this screen. |
| UI-1052 | PERSONAL BUDGET | pages/home_dashboard.html | Status/validation/empty-state message | Visible text in element id 'mode-status-pill-text' on this screen. |
| UI-1053 | Spend saved | pages/home_dashboard.html | Status/validation/empty-state message | Visible text in element id 'toast-text' on this screen. |
| UI-1054 | 0 days left | pages/home_dashboard.html | Subtitle/message | Visible text in element id 'daily-days-left' on this screen. |
| UI-1055 | December 2026 | pages/home_dashboard.html | Subtitle/message | Visible text in element id 'header-month-label' on this screen. |
| UI-1056 | MVR 0.00 | pages/home_dashboard.html | Subtitle/message | Visible text in element id 'daily-average-val' on this screen. Visible text in element id 'daily-recommended-val' on this screen. Visible text in element id 'summary-remaining' on this screen. Visible text in element id 'summary-spent' on this screen. |
| UI-1057 | +MVR 0.00 | pages/home_dashboard.html | Visible UI text | Visible text in element id 'carryover-details-total' on this screen. |
| UI-1058 | 0% of monthly cap used | pages/home_dashboard.html | Visible UI text | Visible text in element id 'budget-progress-label' on this screen. |
| UI-1059 | -0.00 MVR | pages/home_dashboard.html | Visible UI text | Visible text in element id 'tx-details-amount' on this screen. |
| UI-1060 | Add products to auto-sum total | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1061 | Auto-track bank & utility SMS alerts | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1062 | Available across dashboard, budget & receipts | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1063 | CASH | pages/home_dashboard.html | Visible UI text | Visible text in element id 'tx-details-source' on this screen. |
| UI-1064 | Category | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1065 | Color | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1066 | Date · Category | pages/home_dashboard.html | Visible UI text | Visible text in element id 'tx-details-meta' on this screen. |
| UI-1067 | Forecast | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1068 | Icon | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1069 | Items & Units (Optional) | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1070 | Items added to next month's budget | pages/home_dashboard.html | Visible UI text | Visible text in element id 'carryover-modal-subtitle' on this screen. |
| UI-1071 | Latest 8 | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1072 | No pended bills or plans for next month yet. | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1073 | PERSONAL BUDGET | pages/home_dashboard.html | Visible UI text | Visible text in element id 'spend-mode-badge' on this screen. |
| UI-1074 | Purchased Items | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1075 | Remains | pages/home_dashboard.html | Visible UI text | Visible text in element id 'summary-right-label' on this screen. |
| UI-1076 | Spent | pages/home_dashboard.html | Visible UI text | Visible text in element id 'summary-left-label' on this screen. Visible text within <span> on the Home Dashboard screen. |
| UI-1077 | Today | pages/home_dashboard.html | Visible UI text | Visible text in element id 'chart-today-label' on this screen. |
| UI-1078 | Total Added to Next Month | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |
| UI-1079 | Total Paid | pages/home_dashboard.html | Visible UI text | Visible text within <span> on the Home Dashboard screen. |

### Navigation / shared dialogs

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1080 | Close | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Button/action label | Button action or dismissal label. Source line 191. |
| UI-1081 | Possible Repeat Payment | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Dialog/screen title | Title of a dialog or screen. Source line 183. |
| UI-1082 |  Dashboard | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Form field label | Form field label in MyBudgetApp() (source line 159). |
| UI-1083 | Dashboard | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Form field label | Label identifying an input field. Source line 159. |
| UI-1084 | MVR ${Laari.format(alert.amountLaari)} · ${alert.merchant} | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in MyBudgetApp() (source line 186). |
| UI-1085 | Previous payment: ${java.text.DateFormat.getDateTimeInstance().format(java.util.Date(alert.previousTimestamp))} | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in MyBudgetApp() (source line 187). |
| UI-1086 | Reason: ${alert.reason} | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in MyBudgetApp() (source line 188). |
| UI-1087 | ހަރަދު | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in MyBudgetApp() (source line 91). |
| UI-1088 | ހަރަދު | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Navigation/category option | Navigation or category choice. Source line 92. |
| UI-1089 | Bank & Savings | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in (). Source line 66. |
| UI-1090 | Bills & Rent | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in (). Source line 72. |
| UI-1091 | Budget Settings | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in (). Source line 65. |
| UI-1092 | Family Budget | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in (). Source line 67. |
| UI-1093 | Home Dashboard | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in (). Source line 64. |
| UI-1094 | MVR ${Laari.format(alert.amountLaari)} · ${alert.merchant} | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in MyBudgetApp(). Source line 186. |
| UI-1095 | Plan To Do | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in (). Source line 73. |
| UI-1096 | Previous payment: ${java.text.DateFormat.getDateTimeInstance().format(java.util.Date(alert.previousTimestamp))} | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in MyBudgetApp(). Source line 187. |
| UI-1097 | Reason: ${alert.reason} | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in MyBudgetApp(). Source line 188. |
| UI-1098 | Scan Receipt | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in (). Source line 68. |
| UI-1099 | Shopping List | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in (). Source line 69. |
| UI-1100 | ހަރަދު | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Visible native UI text | Compose text in MyBudgetApp(). Source line 101. |

### Plan To Do

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1101 | Plan or task | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 768. |
| UI-1102 | Priority | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 769. |
| UI-1103 | Add plan | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PlansScreen() (source line 781). |
| UI-1104 | No plans added. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PlansScreen() (source line 784). |
| UI-1105 | Normal | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PlansScreen() (source line 764). |
| UI-1106 | Plan to do | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PlansScreen() (source line 767). |
| UI-1107 | Upcoming list | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PlansScreen() (source line 783). |
| UI-1108 | Enter a plan. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 774. |
| UI-1109 | Add plan | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in PlansScreen(). Source line 781. |
| UI-1110 | No plans added. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in PlansScreen(). Source line 784. |
| UI-1111 | Add spend | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. |
| UI-1112 | Close | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. Element id: close-plan-modal-btn. |
| UI-1113 | Filter plans | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. |
| UI-1114 | Home | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. |
| UI-1115 | Include in Next Month Budget | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. Element id: plan-next-month-toggle. |
| UI-1116 | Planned and maintenance summary | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. Element id: card-elevated. |
| UI-1117 | Planned purchases and maintenance list | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. |
| UI-1118 | Prices | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. |
| UI-1119 | Primary navigation | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. |
| UI-1120 | Setting | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. |
| UI-1121 | Shopping | pages/plan_to_do.html | Accessibility label | Accessible name for the associated element. |
| UI-1122 | Add Plan | pages/plan_to_do.html | Button/action label | Visible action label on a button. |
| UI-1123 | All | pages/plan_to_do.html | Button/action label | Visible action label on a button. |
| UI-1124 | Buy Later | pages/plan_to_do.html | Button/action label | Visible action label on a button. |
| UI-1125 | Cancel | pages/plan_to_do.html | Button/action label | Visible action label on a button. |
| UI-1126 | Completed | pages/plan_to_do.html | Button/action label | Visible action label on a button. |
| UI-1127 | Home Repair | pages/plan_to_do.html | Button/action label | Visible action label on a button. |
| UI-1128 | Next Month | pages/plan_to_do.html | Button/action label | Visible action label on a button. |
| UI-1129 | Save Plan | pages/plan_to_do.html | Button/action label | Visible action label on a button. |
| UI-1130 | Add Plan | pages/plan_to_do.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1131 | Edit Plan | pages/plan_to_do.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1132 | Buy Later | pages/plan_to_do.html | Dropdown option | Selectable dropdown option. |
| UI-1133 | Every 3 months | pages/plan_to_do.html | Dropdown option | Selectable dropdown option. |
| UI-1134 | Home Repair | pages/plan_to_do.html | Dropdown option | Selectable dropdown option. |
| UI-1135 | Monthly | pages/plan_to_do.html | Dropdown option | Selectable dropdown option. |
| UI-1136 | One-time | pages/plan_to_do.html | Dropdown option | Selectable dropdown option. |
| UI-1137 | Yearly | pages/plan_to_do.html | Dropdown option | Selectable dropdown option. |
| UI-1138 | ${metaBadges.join('')} MVR ${(Number(plan.price) \|\| 0).toFixed(2)} ${isCompleted ? 'Reopen' : 'Done'} Edit ${plan.inNextMonth ? 'Next Mo' : 'Add Mo'} Remove | pages/plan_to_do.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1139 | ${name} added | pages/plan_to_do.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1140 | ${name} updated | pages/plan_to_do.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1141 | ${plan.name} removed | pages/plan_to_do.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1142 | ${nextItems.length} in next month budget · ${activePlans.length} active${completedCount > 0 ? | pages/plan_to_do.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1143 | ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')} | pages/plan_to_do.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1144 | Add Plan | pages/plan_to_do.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1145 | Due ${plan.dueDate} | pages/plan_to_do.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1146 | Edit Plan | pages/plan_to_do.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1147 | MVR ${totalAll.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })} | pages/plan_to_do.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1148 | MVR ${totalNext.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })} | pages/plan_to_do.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1149 | Due Date | pages/plan_to_do.html | Form label | Label identifying a form field. |
| UI-1150 | Estimated Price (MVR) | pages/plan_to_do.html | Form label | Label identifying a form field. |
| UI-1151 | Plan Name | pages/plan_to_do.html | Form label | Label identifying a form field. |
| UI-1152 | Repeat | pages/plan_to_do.html | Form label | Label identifying a form field. |
| UI-1153 | Type | pages/plan_to_do.html | Form label | Label identifying a form field. |
| UI-1154 | e.g. AC Servicing | pages/plan_to_do.html | Input placeholder | Hint shown inside a form control before input. Element id: plan-name-input. |
| UI-1155 | Home | pages/plan_to_do.html | Navigation/link label | Visible navigation/link label. |
| UI-1156 | Prices | pages/plan_to_do.html | Navigation/link label | Visible navigation/link label. |
| UI-1157 | Setting | pages/plan_to_do.html | Navigation/link label | Visible navigation/link label. |
| UI-1158 | Shopping | pages/plan_to_do.html | Navigation/link label | Visible navigation/link label. |
| UI-1159 | My Budget — Plan to Do | pages/plan_to_do.html | Page title | Browser/document title for this screen. |
| UI-1160 | Add Plan | pages/plan_to_do.html | Screen/section heading | Visible text in element id 'plan-modal-title' on this screen. |
| UI-1161 | Plan to Do | pages/plan_to_do.html | Screen/section heading | Heading naming the screen or section. |
| UI-1162 | Upcoming List | pages/plan_to_do.html | Screen/section heading | Heading naming the screen or section. |
| UI-1163 | No plans in this view. Tap Add Plan to create one. | pages/plan_to_do.html | Status/validation/empty-state message | Visible text in element id 'plan-empty-state' on this screen. |
| UI-1164 | Updated | pages/plan_to_do.html | Status/validation/empty-state message | Visible text in element id 'toast-text' on this screen. |
| UI-1165 | Home maintenance & next-month buys | pages/plan_to_do.html | Subtitle/message | Visible text within <p> on the Plan to Do screen. |
| UI-1166 | MVR 0.00 | pages/plan_to_do.html | Subtitle/message | Visible text in element id 'plan-next-month-val' on this screen. Visible text in element id 'plan-total-val' on this screen. |
| UI-1167 | 0 in next month budget · 0 active | pages/plan_to_do.html | Visible UI text | Visible text in element id 'plan-summary-label' on this screen. |
| UI-1168 | All Plans | pages/plan_to_do.html | Visible UI text | Visible text within <span> on the Plan to Do screen. |
| UI-1169 | Include in next month forecast | pages/plan_to_do.html | Visible UI text | Visible text within <span> on the Plan to Do screen. |
| UI-1170 | Next Month Budget | pages/plan_to_do.html | Visible UI text | Visible text within <span> on the Plan to Do screen. |
| UI-1171 | Tap Next Mo to budget | pages/plan_to_do.html | Visible UI text | Visible text within <span> on the Plan to Do screen. |

### Prices

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1172 | Product | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 617. |
| UI-1173 | Shop | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 618. |
| UI-1174 | Unit | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 619. |
| UI-1175 | ${it.productName} · ${it.shopName} · MVR ${Laari.format(it.priceLaari)} / ${it.unit} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PricesScreen() (source line 638). |
| UI-1176 | No prices recorded yet; this list works offline. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PricesScreen() (source line 636). |
| UI-1177 | Price (MVR) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PricesScreen() (source line 620). |
| UI-1178 | Recent prices | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PricesScreen() (source line 635). |
| UI-1179 | Record a local price | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PricesScreen() (source line 616). |
| UI-1180 | Save price | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in PricesScreen() (source line 633). |
| UI-1181 | Enter product and shop. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 625. |
| UI-1182 | ${it.productName} · ${it.shopName} · MVR ${Laari.format(it.priceLaari)} / ${it.unit} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in PricesScreen(). Source line 638. |
| UI-1183 | No prices recorded yet; this list works offline. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in PricesScreen(). Source line 636. |
| UI-1184 | Save price | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in PricesScreen(). Source line 633. |
| UI-1185 | Add spend | pages/prices.html | Accessibility label | Accessible name for the associated element. |
| UI-1186 | Close | pages/prices.html | Accessibility label | Accessible name for the associated element. Element id: close-price-modal-btn. |
| UI-1187 | Home | pages/prices.html | Accessibility label | Accessible name for the associated element. |
| UI-1188 | Price comparison overview | pages/prices.html | Accessibility label | Accessible name for the associated element. |
| UI-1189 | Prices | pages/prices.html | Accessibility label | Accessible name for the associated element. |
| UI-1190 | Primary navigation | pages/prices.html | Accessibility label | Accessible name for the associated element. |
| UI-1191 | Setting | pages/prices.html | Accessibility label | Accessible name for the associated element. |
| UI-1192 | Shopping | pages/prices.html | Accessibility label | Accessible name for the associated element. |
| UI-1193 | Tracked item prices | pages/prices.html | Accessibility label | Accessible name for the associated element. |
| UI-1194 | Add Price | pages/prices.html | Button/action label | Visible action label on a button. |
| UI-1195 | All | pages/prices.html | Button/action label | Visible action label on a button. |
| UI-1196 | Bakery | pages/prices.html | Button/action label | Visible action label on a button. |
| UI-1197 | Cancel | pages/prices.html | Button/action label | Visible text in element id 'cancel-price-modal-btn' on this screen. |
| UI-1198 | Dairy | pages/prices.html | Button/action label | Visible action label on a button. |
| UI-1199 | Pantry | pages/prices.html | Button/action label | Visible action label on a button. |
| UI-1200 | Save Price | pages/prices.html | Button/action label | Visible text in element id 'save-price-btn' on this screen. |
| UI-1201 | + Add new shop... | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1202 | Add Product Price | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1203 | Incomplete | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1204 | Item | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1205 | Items | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1206 | MVR | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1207 | Need 2+ shops per item | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1208 | Not enough data | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1209 | Please enter a valid product name, shop, unit, and price greater than 0.00 MVR. | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1210 | Save Price | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1211 | Saving... | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1212 | Tracked Staple Index | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1213 | Update Product Price | pages/prices.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1214 | bag | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1215 | Bakery | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1216 | bottle | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1217 | box | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1218 | case | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1219 | Custom unit... | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1220 | Dairy | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1221 | dozen | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1222 | g | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1223 | kg | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1224 | litre (L) | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1225 | ml | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1226 | pack | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1227 | packet | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1228 | Pantry | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1229 | piece | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1230 | tray | pages/prices.html | Dropdown option | Selectable dropdown option. |
| UI-1231 | ${escapeHtml(item.name)} ${escapeHtml(unitLabel)} ${escapeHtml(item.bestShop)} ${escapeHtml(deltaText)} MVR ${(item.priceLaari / 100).toFixed(2)} / ${escapeHtml(pkgLabel)} ${itemNormHtml} ${shopsHtml} ${sortedHist.length > 0 ? | pages/prices.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1232 | ${filtered.length} ${filtered.length === 1 ? 'Item' : 'Items'} | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1233 | ${s.name} (${(s.priceLaari / 100).toFixed(2)} MVR) | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1234 | + Add new shop... | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1235 | Add Product Price | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1236 | Complete Basket (${basket.basketCount}/${basket.totalComparable})${mixedNote} | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1237 | Incomplete | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1238 | Mixed (${basket.mixedCount}) · ${basket.partialLeader} (${basket.partialCount}/${basket.totalComparable}${missingNote}) | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1239 | Please enter a valid product name, shop, unit, and price greater than 0.00 MVR. | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1240 | Save Price | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1241 | Saving... | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1242 | Update Product Price | pages/prices.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1243 | Category | pages/prices.html | Form label | Label identifying a form field. |
| UI-1244 | Custom Unit Name | pages/prices.html | Form label | Label identifying a form field. |
| UI-1245 | Package Size (opt.) | pages/prices.html | Form label | Label identifying a form field. |
| UI-1246 | Product Name | pages/prices.html | Form label | Label identifying a form field. |
| UI-1247 | Search tracked items | pages/prices.html | Form label | Label identifying a form field. |
| UI-1248 | Shop | pages/prices.html | Form label | Label identifying a form field. |
| UI-1249 | Unit | pages/prices.html | Form label | Label identifying a form field. |
| UI-1250 | Unit Price (MVR) | pages/prices.html | Form label | Label identifying a form field. |
| UI-1251 | e.g. 1L, 500g, 30s | pages/prices.html | Input placeholder | Hint shown inside a form control before input. Element id: price-pkg-input. |
| UI-1252 | e.g. jar, tin, bunch | pages/prices.html | Input placeholder | Hint shown inside a form control before input. Element id: price-custom-unit-input. |
| UI-1253 | Product name | pages/prices.html | Input placeholder | Hint shown inside a form control before input. Element id: price-name-input. |
| UI-1254 | Search milk, rice, tuna... | pages/prices.html | Input placeholder | Hint shown inside a form control before input. Element id: price-search-input. |
| UI-1255 | Shop name | pages/prices.html | Input placeholder | Hint shown inside a form control before input. Element id: price-shop-input. |
| UI-1256 | Home | pages/prices.html | Navigation/link label | Visible navigation/link label. |
| UI-1257 | Prices | pages/prices.html | Navigation/link label | Visible navigation/link label. |
| UI-1258 | Setting | pages/prices.html | Navigation/link label | Visible navigation/link label. |
| UI-1259 | Shopping | pages/prices.html | Navigation/link label | Visible navigation/link label. |
| UI-1260 | My Budget — Prices | pages/prices.html | Page title | Browser/document title for this screen. |
| UI-1261 | Add Product Price | pages/prices.html | Screen/section heading | Visible text in element id 'price-modal-title' on this screen. |
| UI-1262 | Price Tracker | pages/prices.html | Screen/section heading | Heading naming the screen or section. |
| UI-1263 | No tracked items match your search. | pages/prices.html | Status/validation/empty-state message | Visible text in element id 'prices-empty-state' on this screen. |
| UI-1264 | Changing unit or package size will archive old shop prices to history and start fresh for this package. Tap Save Price again to confirm. | pages/prices.html | Subtitle/message | Visible text in element id 'price-pkg-confirm-text' on this screen. |
| UI-1265 | 0 Items | pages/prices.html | Visible UI text | Visible text in element id 'price-hero-count' on this screen. |
| UI-1266 | 0.00 MVR | pages/prices.html | Visible UI text | Visible text in element id 'price-hero-total' on this screen. |
| UI-1267 | Best Overall Store | pages/prices.html | Visible UI text | Visible text in element id 'price-hero-kicker' on this screen. |
| UI-1268 | Select Shop to Update | pages/prices.html | Visible UI text | Visible text within <span> on the Prices screen. |
| UI-1269 | Tracked Staple Index | pages/prices.html | Visible UI text | Visible text in element id 'price-hero-index-label' on this screen. |
| UI-1270 | Unit & History Synced | pages/prices.html | Visible UI text | Visible text within <span> on the Prices screen. |

### Report

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1271 | By category | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ReportScreen() (source line 660). |
| UI-1272 | MVR ${Laari.format(amount)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ReportScreen() (source line 665). |
| UI-1273 | No expenses recorded this month. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ReportScreen() (source line 661). |
| UI-1274 | PERSONAL | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ReportScreen() (source line 648). |
| UI-1275 | Spending report · $currentMonth | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ReportScreen() (source line 656). |
| UI-1276 | Total expenses  MVR ${Laari.format(total)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ReportScreen() (source line 657). |
| UI-1277 | Transfers and income are excluded from expense totals. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ReportScreen() (source line 658). |
| UI-1278 | MVR ${Laari.format(amount)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in ReportScreen(). Source line 665. |
| UI-1279 | No expenses recorded this month. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in ReportScreen(). Source line 661. |
| UI-1280 | Total expenses MVR ${Laari.format(total)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in ReportScreen(). Source line 657. |
| UI-1281 | Transfers and income are excluded from expense totals. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in ReportScreen(). Source line 658. |
| UI-1282 | Add spend | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1283 | Bank accounts and transfers breakdown | pages/report.html | Accessibility label | Accessible name for the associated element. Element id: report-accounts-section. |
| UI-1284 | Category breakdown | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1285 | Home | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1286 | Payment sources and top stores | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1287 | Prices | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1288 | Primary navigation | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1289 | Purchased products and units | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1290 | Setting | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1291 | Shopping | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1292 | Spending summary | pages/report.html | Accessibility label | Accessible name for the associated element. |
| UI-1293 | 3 Months | pages/report.html | Button/action label | Visible action label on a button. |
| UI-1294 | Last Month | pages/report.html | Button/action label | Visible action label on a button. |
| UI-1295 | This Month | pages/report.html | Button/action label | Visible action label on a button. |
| UI-1296 | 0.00 MVR | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1297 | Account | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1298 | Bank | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1299 | Family Budget | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1300 | No bank accounts recorded. | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1301 | No store entries yet | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1302 | Personal | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1303 | Personal bank accounts are excluded in Family Mode | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1304 | Private | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1305 | Save a spend, receipt, or shopping list | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1306 | Switch to Personal Mode to view private bank account balances and transfers. | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1307 | Transfers excluded from income & expenses | pages/report.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1308 | ${escapeHtml(entry.name)} ${escapeHtml(unitBadge)} ${(entry.totalLaari / 100).toFixed(2)} MVR | pages/report.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1309 | ${formatMvr(balLaari / 100)} In: +${(accIncomeLaari / 100).toFixed(2)} Out: -${(accExpenseLaari / 100).toFixed(2)} ${accTransferLaari > 0 ? | pages/report.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1310 | ${row.valFormatted} ${row.pctFormatted} | pages/report.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1311 | Archived Accounts Preserved historical period activity Archived In: +${(archIncomeLaari / 100).toFixed(2)} Out: -${(archExpenseLaari / 100).toFixed(2)} ${archTransferLaari > 0 ? | pages/report.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1312 | ${acc.bankName \|\| 'Bank'} · ${acc.name \|\| 'Account'} | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1313 | ${d.categoryRows.length} Categories | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1314 | ${store.visits} ${store.visits === 1 ? 'visit' : 'visits'} | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1315 | ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')} | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1316 | ${totalLineItems} ${totalLineItems === 1 ? 'item' : 'items'} | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1317 | 0.00 MVR | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1318 | No bank accounts recorded. | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1319 | No store entries yet | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1320 | Personal | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1321 | Personal bank accounts are excluded in Family Mode | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1322 | Private | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1323 | Save a spend, receipt, or shopping list | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1324 | Switch to Personal Mode to view private bank account balances and transfers. | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1325 | Transfers excluded from income & expenses | pages/report.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1326 | 0.00 MVR | pages/report.html | List item/status | Visible text in element id 'store-ihsaan-val' on this screen. Visible text in element id 'store-redwave-val' on this screen. Visible text in element id 'store-sto-val' on this screen. |
| UI-1327 | Add expenses to see top stores | pages/report.html | List item/status | Visible text within <span> on the Report screen. |
| UI-1328 | No store entries yet | pages/report.html | List item/status | Visible text within <span> on the Report screen. |
| UI-1329 | Home | pages/report.html | Navigation/link label | Visible navigation/link label. |
| UI-1330 | Prices | pages/report.html | Navigation/link label | Visible navigation/link label. |
| UI-1331 | Setting | pages/report.html | Navigation/link label | Visible navigation/link label. |
| UI-1332 | Shopping | pages/report.html | Navigation/link label | Visible navigation/link label. |
| UI-1333 | My Budget — Report | pages/report.html | Page title | Browser/document title for this screen. |
| UI-1334 | 0.00 MVR | pages/report.html | Screen/section heading | Visible text in element id 'report-total-spent' on this screen. |
| UI-1335 | Bank Accounts & Transfers | pages/report.html | Screen/section heading | Heading naming the screen or section. |
| UI-1336 | By Category | pages/report.html | Screen/section heading | Heading naming the screen or section. |
| UI-1337 | Purchased Units | pages/report.html | Screen/section heading | Heading naming the screen or section. |
| UI-1338 | Spending Report | pages/report.html | Screen/section heading | Heading naming the screen or section. |
| UI-1339 | Tracking Sources | pages/report.html | Screen/section heading | Heading naming the screen or section. |
| UI-1340 | Confirm a Shopping List purchase, Scan Receipt, or Add Spend with item units to see product quantities here. | pages/report.html | Status/validation/empty-state message | Visible text in element id 'report-units-empty' on this screen. |
| UI-1341 | No bank accounts recorded. | pages/report.html | Status/validation/empty-state message | Visible text in element id 'report-accounts-empty' on this screen. |
| UI-1342 | 0 Categories | pages/report.html | Visible UI text | Visible text in element id 'report-cat-count' on this screen. |
| UI-1343 | 0 items | pages/report.html | Visible UI text | Visible text in element id 'report-items-count' on this screen. |
| UI-1344 | 0.00 MVR | pages/report.html | Visible UI text | Visible text in element id 'report-daily-avg' on this screen. Visible text in element id 'report-remaining-val' on this screen. Visible text in element id 'report-total-bank-balance' on this screen. Visible text in element id 'report-transfers-total' on this screen. |
| UI-1345 | Bank SMS | pages/report.html | Visible UI text | Visible text within <span> on the Report screen. |
| UI-1346 | Bank Sync | pages/report.html | Visible UI text | Visible text within <span> on the Report screen. |
| UI-1347 | Cash | pages/report.html | Visible UI text | Visible text within <span> on the Report screen. |
| UI-1348 | Current Month Summary | pages/report.html | Visible UI text | Visible text in element id 'report-period-kicker' on this screen. |
| UI-1349 | Daily Average | pages/report.html | Visible UI text | Visible text within <span> on the Report screen. |
| UI-1350 | Internal Transfers (Period) | pages/report.html | Visible UI text | Visible text within <span> on the Report screen. |
| UI-1351 | Left of 0.00 Budget | pages/report.html | Visible UI text | Visible text in element id 'report-budget-label' on this screen. |
| UI-1352 | Manual | pages/report.html | Visible UI text | Visible text within <span> on the Report screen. |
| UI-1353 | OCR + Shop | pages/report.html | Visible UI text | Visible text within <span> on the Report screen. |
| UI-1354 | Personal | pages/report.html | Visible UI text | Visible text in element id 'report-mode-badge' on this screen. |
| UI-1355 | Scanned / List | pages/report.html | Visible UI text | Visible text within <span> on the Report screen. |
| UI-1356 | Transfers excluded from income & expenses | pages/report.html | Visible UI text | Visible text in element id 'report-accounts-subtitle' on this screen. |

### Scan Receipt

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1357 | Add item | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Button/action label | Button action or dismissal label. Source line 238. |
| UI-1358 | Cancel | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Button/action label | Button action or dismissal label. Source line 339. |
| UI-1359 | Choose image | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Button/action label | Button action or dismissal label. Source line 149. |
| UI-1360 | image/* | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Button/action label | Button action or dismissal label. Source line 149. |
| UI-1361 | Allow receipt camera? | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Dialog/screen title | Title of a dialog or screen. Source line 331. |
| UI-1362 | ${it.shopName ?: "Receipt"} · ${it.totalLaari?.let { value -> "MVR ${Laari.format(value)}" } ?: "No total"} | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Dynamic saved-receipt row | Shows the saved merchant or Receipt fallback and the total or No total fallback. |
| UI-1363 | Date (YYYY-MM-DD, optional) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Label identifying an input field. Source line 213. |
| UI-1364 | Final total (MVR) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Label identifying an input field. Source line 216. |
| UI-1365 | GST / tax (MVR, optional) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Label identifying an input field. Source line 215. |
| UI-1366 | Item description | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Label identifying an input field. Source line 227. |
| UI-1367 | Line total (MVR) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Label identifying an input field. Source line 233. |
| UI-1368 | Merchant | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Label identifying an input field. Source line 212. |
| UI-1369 | Subtotal (MVR, optional) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Label identifying an input field. Source line 214. |
| UI-1370 | Camera capture failed. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 199. |
| UI-1371 | Camera permission was denied. You can still select a receipt image from the gallery. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 142. |
| UI-1372 | Camera returned no image. Try again or choose a gallery image. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 179. |
| UI-1373 | Receipt could not be saved. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 312. |
| UI-1374 | Receipt text could not be recognized. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 115. Result text displayed after an operation or permission response. Source line 189. |
| UI-1375 | Correct each line item amount or remove that item. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Shown when input validation or an operation fails. Source line 277. |
| UI-1376 | Enter a valid final total. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Shown when input validation or an operation fails. Source line 249. |
| UI-1377 | Enter a valid subtotal or leave it blank. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Shown when input validation or an operation fails. Source line 251. |
| UI-1378 | Enter a valid tax amount or leave it blank. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Shown when input validation or an operation fails. Source line 254. |
| UI-1379 | Use YYYY-MM-DD or leave the date blank. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Shown when input validation or an operation fails. Source line 258. |
| UI-1380 | } · ${it.totalLaari?.let { value -> | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 322. |
| UI-1381 | Also record the reviewed total as an expense | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 241. |
| UI-1382 | Camera access is used only when you choose to scan a receipt. Gallery selection does not require storage access. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 332. |
| UI-1383 | Capture and read | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 205. |
| UI-1384 | Continue | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 337. |
| UI-1385 | I reviewed the receipt tax details | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 219. |
| UI-1386 | Line items | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 221. |
| UI-1387 | No receipts saved. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 320. |
| UI-1388 | Reading receipt on this device… | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 207. |
| UI-1389 | Save reviewed receipt | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 316. |
| UI-1390 | Tax needs review | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 323. |
| UI-1391 | Tax reviewed | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 323. |
| UI-1392 | Text recognition runs on-device. Review every field before saving; uncertain tax is never inferred. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 147. |
| UI-1393 | Use camera | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Visible native UI text | Compose text in showOcrFailure(). Source line 156. |
| UI-1394 | Add spend | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. |
| UI-1395 | Close | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. Element id: close-confirm-receipt-btn. |
| UI-1396 | Home | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. |
| UI-1397 | Item name | pages/scan_receipt.html | Accessibility label | Accessible name assigned to a receipt editor control. |
| UI-1398 | Prices | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. |
| UI-1399 | Primary navigation | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. |
| UI-1400 | Receipt capture mode | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. |
| UI-1401 | Receipt scanner viewfinder | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. Element id: card-elevated. |
| UI-1402 | Recent scanned bills | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. |
| UI-1403 | Remove item | pages/scan_receipt.html | Accessibility label | Accessible name assigned to a receipt editor control. |
| UI-1404 | Remove part ${idx + 1} | pages/scan_receipt.html | Accessibility label | Accessible name assigned to a receipt editor control. |
| UI-1405 | Setting | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. |
| UI-1406 | Shopping | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. |
| UI-1407 | Verify and edit scanned bill | pages/scan_receipt.html | Accessibility label | Accessible name for the associated element. Element id: verify-bill-section. |
| UI-1408 | Scanned bill copy | pages/scan_receipt.html | Alternative text | Text alternative for a visual element. Element id: bill-copy-img. |
| UI-1409 | Selected receipt | pages/scan_receipt.html | Alternative text | Text alternative for a visual element. Element id: gallery-preview-img. |
| UI-1410 | Add Item | pages/scan_receipt.html | Button/action label | Visible action label on a button. |
| UI-1411 | Cancel | pages/scan_receipt.html | Button/action label | Visible text in element id 'cancel-confirm-receipt-btn' on this screen. |
| UI-1412 | Clear all | pages/scan_receipt.html | Button/action label | Visible text in element id 'clear-pages-btn' on this screen. |
| UI-1413 | Confirm & Save | pages/scan_receipt.html | Button/action label | Visible text in element id 'execute-confirm-receipt-btn' on this screen. |
| UI-1414 | Gallery | pages/scan_receipt.html | Button/action label | Visible action label on a button. |
| UI-1415 | Hide Copy | pages/scan_receipt.html | Button/action label | Visible text in element id 'toggle-bill-copy-label' on this screen. |
| UI-1416 | Multi-Photo | pages/scan_receipt.html | Button/action label | Visible action label on a button. |
| UI-1417 | Panorama | pages/scan_receipt.html | Button/action label | Visible action label on a button. |
| UI-1418 | Review & Save Receipt | pages/scan_receipt.html | Button/action label | Visible action label on a button. |
| UI-1419 | Scan All Pages | pages/scan_receipt.html | Button/action label | Visible text in element id 'scan-all-pages-label' on this screen. |
| UI-1420 | Scan Bill | pages/scan_receipt.html | Button/action label | Visible text in element id 'capture-btn-label' on this screen. |
| UI-1421 | Single | pages/scan_receipt.html | Button/action label | Visible action label on a button. |
| UI-1422 | % GST | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1423 | + unmatched | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1424 | Add Part | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1425 | Confirm & Save | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1426 | Custom... | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1427 | Enter a valid receipt total greater than 0.00 MVR. | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1428 | Family | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1429 | Finish Pan | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1430 | Hide Copy | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1431 | Item | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1432 | Items | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1433 | Line Total | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1434 | MVR | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1435 | Page | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1436 | Page Ready | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1437 | Page) | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1438 | Pages Ready | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1439 | Pages) | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1440 | Personal | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1441 | px-gutter-sm py-0.5 rounded-full bg-light-mint-container text-light-on-mint-container font-label text-label-sm inline-flex items-center gap-1 | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1442 | Saves | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1443 | Saving... | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1444 | Scan All ( | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1445 | Scan Bill | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1446 | Scanning... | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1447 | Snap top, middle, and bottom parts | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1448 | Start Pan | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1449 | Tap Start Pan and move slowly down the bill | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1450 | Tap to open back camera | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1451 | View Copy | pages/scan_receipt.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1452 | Bills | pages/scan_receipt.html | Dropdown option | Selectable dropdown option. |
| UI-1453 | Food | pages/scan_receipt.html | Dropdown option | Selectable dropdown option. |
| UI-1454 | Health | pages/scan_receipt.html | Dropdown option | Selectable dropdown option. |
| UI-1455 | Transport | pages/scan_receipt.html | Dropdown option | Selectable dropdown option. |
| UI-1456 | Matched list: ${m.name} (${m.qty} ${m.unit}) | pages/scan_receipt.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1457 | ${category} · ${dateVal} | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1458 | ${matchedCount} matched${syncAddUnmatchedChk.checked ? ' + unmatched' : ''} | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1459 | ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')} | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1460 | ${totalNum.toFixed(2)} MVR | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1461 | Add Part | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1462 | Confirm & Save | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1463 | Enter a valid receipt total greater than 0.00 MVR. | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1464 | Finish Pan | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1465 | Hide Copy | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1466 | Line Total | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1467 | Matched list: ${match.name} (${match.qty} ${match.unit}) | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1468 | Page | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1469 | Personal | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1470 | Saved ${shop} (${totalNum.toFixed(2)} MVR) · ${normalizedItems.length} item(s) synced | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1471 | Saves | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1472 | Saving... | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1473 | Scan All ( | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1474 | Scan Bill | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1475 | Scanning... | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1476 | Snap top, middle, and bottom parts | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1477 | Start Pan | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1478 | Tap Start Pan and move slowly down the bill | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1479 | Tap to open back camera | pages/scan_receipt.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1480 | Add unmatched items to Shopping List as purchased | pages/scan_receipt.html | Form label | Label identifying a form field. |
| UI-1481 | Category | pages/scan_receipt.html | Form label | Label identifying a form field. |
| UI-1482 | Date | pages/scan_receipt.html | Form label | Label identifying a form field. |
| UI-1483 | GST % | pages/scan_receipt.html | Form label | Label identifying a form field. |
| UI-1484 | GST Amount (MVR) | pages/scan_receipt.html | Form label | Label identifying a form field. |
| UI-1485 | Mark matched Shopping List items as purchased | pages/scan_receipt.html | Form label | Label identifying a form field. |
| UI-1486 | Shop Name | pages/scan_receipt.html | Form label | Label identifying a form field. |
| UI-1487 | Total Bill (MVR) | pages/scan_receipt.html | Form label | Label identifying a form field. |
| UI-1488 | Shop name | pages/scan_receipt.html | Input placeholder | Hint shown inside a form control before input. Element id: receipt-shop-input. |
| UI-1489 | Home | pages/scan_receipt.html | Navigation/link label | Visible navigation/link label. |
| UI-1490 | Prices | pages/scan_receipt.html | Navigation/link label | Visible navigation/link label. |
| UI-1491 | Setting | pages/scan_receipt.html | Navigation/link label | Visible navigation/link label. |
| UI-1492 | Shopping | pages/scan_receipt.html | Navigation/link label | Visible navigation/link label. |
| UI-1493 | My Budget — Scan Receipt | pages/scan_receipt.html | Page title | Browser/document title for this screen. |
| UI-1494 | Confirm Receipt Spend | pages/scan_receipt.html | Screen/section heading | Visible text in element id 'receipt-confirm-title' on this screen. |
| UI-1495 | Recent Scanned Bills | pages/scan_receipt.html | Screen/section heading | Heading naming the screen or section. |
| UI-1496 | Scan Receipt | pages/scan_receipt.html | Screen/section heading | Heading naming the screen or section. |
| UI-1497 | Verify & Edit Bill | pages/scan_receipt.html | Screen/section heading | Heading naming the screen or section. |
| UI-1498 | A receipt with this same shop, date, and total was already saved. Confirm only if this is a separate purchase. | pages/scan_receipt.html | Subtitle/message | Visible text within <p> on the Scan Receipt screen. |
| UI-1499 | No scanned bills yet. Scan a receipt above to link items. | pages/scan_receipt.html | Subtitle/message | Visible text within <p> on the Scan Receipt screen. |
| UI-1500 | Review items & GST (T, EA) · Tap to confirm or edit | pages/scan_receipt.html | Subtitle/message | Visible text within <p> on the Scan Receipt screen. |
| UI-1501 | 0 frames | pages/scan_receipt.html | Visible UI text | Visible text in element id 'panorama-frame-count' on this screen. |
| UI-1502 | 0 Items | pages/scan_receipt.html | Visible UI text | Visible text in element id 'items-count-badge' on this screen. |
| UI-1503 | 0 Linked | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1504 | 0 Pages Ready | pages/scan_receipt.html | Visible UI text | Visible text in element id 'captured-pages-label' on this screen. |
| UI-1505 | 0.00 MVR | pages/scan_receipt.html | Visible UI text | Visible text in element id 'bill-subtotal-display' on this screen. |
| UI-1506 | Category · Date | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1507 | Editable Bill Items | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1508 | GST Applied | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1509 | GST items save final total to price history | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1510 | Items Subtotal | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1511 | No GST | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1512 | Pan slowly downward | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1513 | Personal | pages/scan_receipt.html | Visible UI text | Visible text in element id 'scan-mode-badge' on this screen. |
| UI-1514 | Scanned Bill Copy | pages/scan_receipt.html | Visible UI text | Visible text in element id 'bill-copy-title' on this screen. |
| UI-1515 | Shop | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1516 | Shopping List Sync | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1517 | Shopping Sync | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |
| UI-1518 | Tap to open back camera | pages/scan_receipt.html | Visible UI text | Visible text in element id 'placeholder-hint-text' on this screen. |
| UI-1519 | Total Transaction | pages/scan_receipt.html | Visible UI text | Visible text within <span> on the Scan Receipt screen. |

### Settings

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1520 | Not now | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Button/action label | Button action or dismissal label. Source line 956. |
| UI-1521 | Enable local SMS alerts? | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Dialog/screen title | Title of a dialog or screen. Source line 943. |
| UI-1522 | Replace local data? | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Dialog/screen title | Title of a dialog or screen. Source line 966. |
| UI-1523 | $minutes min | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 893. |
| UI-1524 | Backup passphrase (12+ characters) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 920. |
| UI-1525 | Bank SMS sender ID | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 869. |
| UI-1526 | Add sender ID | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 882). |
| UI-1527 | Alert window | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 885). |
| UI-1528 | application/octet-stream | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 832). |
| UI-1529 | Approved sender IDs stored: $senderCount | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 883). |
| UI-1530 | Backups include local financial and receipt history. They are encrypted with your passphrase before leaving the app. Keep the passphrase safe; it cannot be recovered. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 916). |
| UI-1531 | Cancel | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 1001). |
| UI-1532 | Continue | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 953). |
| UI-1533 | Create backup | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 929). |
| UI-1534 | Encrypted backup & restore | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 915). |
| UI-1535 | Family cloud synchronization is not configured in this build. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 913). |
| UI-1536 | Manual transaction entry remains available if you decline. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 865). |
| UI-1537 | MY BUDGET uses RECEIVE_SMS only after you turn on this feature. It checks supported transaction messages locally for possible repeats. SMS inbox access is not requested; messages are not uploaded or saved. You can turn this off at any time. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 945). |
| UI-1538 | my-budget-backup.mvb | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 927). |
| UI-1539 | Offline & privacy | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 911). |
| UI-1540 | Optional. Add the bank’s sender ID below. Only messages from configured sender IDs with supported payment wording and MVR amounts are processed locally. The app does not read your SMS inbox, save message bodies or phone numbers, or upload SMS content. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 864). |
| UI-1541 | Personal budgets, accounts, bills, lists, and receipts are stored locally. No account is required for personal use. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 912). |
| UI-1542 | Processing encrypted backup on this device… | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 935). |
| UI-1543 | Replace local data | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 995). |
| UI-1544 | Restore backup | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 933). |
| UI-1545 | Restore replaces all MY BUDGET records on this device with the validated backup. If any row fails validation, the database transaction rolls back. Personal data is not uploaded. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 968). |
| UI-1546 | Smart Duplicate Payment Alert | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 863). |
| UI-1547 | Smart Duplicate Payment Alert is enabled. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 825). |
| UI-1548 | SMS access was not granted. You can still add transactions manually. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 828). |
| UI-1549 | SMS processing is enabled locally, but Android notifications were not allowed. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SettingsScreen() (source line 823). |
| UI-1550 | Add at least one trusted bank sender ID before enabling SMS alerts. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 901. |
| UI-1551 | Backup export failed. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 846. |
| UI-1552 | Backup restore failed; local data was not replaced. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 987. |
| UI-1553 | Backup restored and validated. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 983. |
| UI-1554 | Encrypted backup created. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 842. |
| UI-1555 | Enter a sender ID. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 880. |
| UI-1556 | Sender ID saved as a one-way hash on this device. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 878. |
| UI-1557 | SMS processing is off. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 906. |
| UI-1558 | Add sender ID | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 882. |
| UI-1559 | Alert window | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 885. |
| UI-1560 | Approved sender IDs stored: $senderCount | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 883. |
| UI-1561 | Backups include local financial and receipt history. They are encrypted with your passphrase before leaving the app. Keep the passphrase safe; it cannot be recovered. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 916. |
| UI-1562 | Cancel | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 1001. |
| UI-1563 | Continue | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 953. |
| UI-1564 | Create backup | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 929. |
| UI-1565 | Family cloud synchronization is not configured in this build. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 913. |
| UI-1566 | Manual transaction entry remains available if you decline. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 865. |
| UI-1567 | MY BUDGET uses RECEIVE_SMS only after you turn on this feature. It checks supported transaction messages locally for possible repeats. SMS inbox access is not requested; messages are not uploaded or saved. You can turn this off at any time. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 945. |
| UI-1568 | Optional. Add the bank’s sender ID below. Only messages from configured sender IDs with supported payment wording and MVR amounts are processed locally. The app does not read your SMS inbox, save message bodies or phone numbers, or upload SMS content. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 864. |
| UI-1569 | Personal budgets, accounts, bills, lists, and receipts are stored locally. No account is required for personal use. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 912. |
| UI-1570 | Processing encrypted backup on this device… | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 935. |
| UI-1571 | Replace local data | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 995. |
| UI-1572 | Restore backup | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 933. |
| UI-1573 | Restore replaces all MY BUDGET records on this device with the validated backup. If any row fails validation, the database transaction rolls back. Personal data is not uploaded. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SettingsScreen(). Source line 968. |
| UI-1574 | Add spend | pages/settings.html | Accessibility label | Accessible name for the associated element. |
| UI-1575 | App Lock | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-app-lock. |
| UI-1576 | Bill Reminders | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-bill-reminders. |
| UI-1577 | Bill Reminders Notifications | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-notif-bills. |
| UI-1578 | Biometric Authentication | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-biometric. |
| UI-1579 | Budget Alerts Notifications | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-notif-budget. |
| UI-1580 | Choose JSON backup file | pages/settings.html | Accessibility label | Accessible name assigned to a receipt editor control. |
| UI-1581 | Close details | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: close-info-sheet-btn. |
| UI-1582 | Close QR sharing | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: close-qr-btn. |
| UI-1583 | Custom currency code | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: currency-custom-input. |
| UI-1584 | Custom financial month start day | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: month-start-custom-input. |
| UI-1585 | Edit currency | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: currency-pill-btn. |
| UI-1586 | Exported JSON backup package | pages/settings.html | Accessibility label | Accessible name assigned to a receipt editor control. |
| UI-1587 | Family Budget Updates | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-notif-family. |
| UI-1588 | Family Sharing | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-family-sharing. |
| UI-1589 | Home | pages/settings.html | Accessibility label | Accessible name for the associated element. |
| UI-1590 | Mask Balances in App Switcher | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-mask-balances. |
| UI-1591 | Paste JSON backup package | pages/settings.html | Accessibility label | Accessible name assigned to a receipt editor control. |
| UI-1592 | Payment Notifications | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-payment-notifs. |
| UI-1593 | Payment Reminders Notifications | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-notif-payment. |
| UI-1594 | Prices | pages/settings.html | Accessibility label | Accessible name for the associated element. |
| UI-1595 | Primary navigation | pages/settings.html | Accessibility label | Accessible name for the associated element. |
| UI-1596 | QR code for Household Shared Budget | pages/settings.html | Accessibility label | Accessible name for the associated element. |
| UI-1597 | Select currency | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: currency-edit-select. |
| UI-1598 | Setting | pages/settings.html | Accessibility label | Accessible name for the associated element. |
| UI-1599 | Shopping | pages/settings.html | Accessibility label | Accessible name for the associated element. |
| UI-1600 | Spending Alerts | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-spending-alerts. |
| UI-1601 | Toggle Dark Mode | pages/settings.html | Accessibility label | Accessible name for the associated element. Element id: toggle-dark-mode. |
| UI-1602 | Workspace mode | pages/settings.html | Accessibility label | Accessible name for the associated element. |
| UI-1603 | Back Up | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1604 | Budget History | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1605 | Camera (OCR), SMS alerts, and Notifications | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1606 | Cancel | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1607 | Done | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1608 | Export Data | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1609 | Family | pages/settings.html | Button/action label | Visible text in element id 'mode-family-btn' on this screen. |
| UI-1610 | Guides for OCR scanning, SMS tracking & backups | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1611 | Help & Support | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1612 | How your local financial data is protected | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1613 | Import Data | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1614 | Load a My Budget JSON backup package | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1615 | Manage Bill Categories | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1616 | Manage Permissions | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1617 | MVR | pages/settings.html | Button/action label | Visible text in element id 'currency-pill-btn' on this screen. |
| UI-1618 | Personal | pages/settings.html | Button/action label | Visible text in element id 'mode-personal-btn' on this screen. |
| UI-1619 | Prepare JSON or CSV summary of budgets & spends | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1620 | Privacy Policy | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1621 | QR Code Sharing | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1622 | Reset | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1623 | Reset Budget | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1624 | Restore | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1625 | Restore Now | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1626 | Review past monthly limits and utilization | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1627 | Shares only the selected budget—never private bank accounts or personal info | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1628 | Terms & Conditions | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1629 | Usage terms for personal & family budgets | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1630 | Utilities, Telecom, Rent & reversal ledger policy | pages/settings.html | Button/action label | Visible action label on a button. |
| UI-1631 | (Custom currency) | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1632 | accounts · | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1633 | accounts) | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1634 | Active workspace: Family | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1635 | Active workspace: Personal | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1636 | Backup failed: storage full or unavailable | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1637 | Backup restored ( | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1638 | Confirm Restore | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1639 | copied to clipboard | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1640 | Copy CSV | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1641 | Copy JSON | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1642 | Currency updated | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1643 | Custom... | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1644 | Dark mode enabled | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1645 | Deep Teal Dark theme active | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1646 | Imported & restored ( | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1647 | Last backup: | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1648 | Light mode enabled | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1649 | Local backup saved ( | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1650 | Monthly budget reset. Previous month history and transactions preserved. | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1651 | No local backup yet | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1652 | No valid local backup found yet. Tap Back Up first or use Import Data to restore a JSON backup. | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1653 | Preference updated | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1654 | Preview Backup | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1655 | Restore failed | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1656 | Restoring from | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1657 | savings goals | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1658 | Select & copy from box | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1659 | Soft Pastel Light theme active | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1660 | Storage details unavailable | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1661 | storage keys · | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1662 | Switched to Family mode | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1663 | Switched to Personal mode | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1664 | transactions · | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1665 | Unable to reset budget. Storage may be full or unavailable. | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1666 | Valid backup ( | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1667 | will replace current app data with the saved backup. | pages/settings.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1668 | 1st | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1669 | 25th | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1670 | 28th | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1671 | AED | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1672 | BML Main | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1673 | Cash Wallet | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1674 | Custom... | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1675 | DD MMM YYYY | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1676 | DD/MM/YYYY | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1677 | Dhivehi | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1678 | English | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1679 | EUR | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1680 | GBP | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1681 | INR | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1682 | MIB Savings | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1683 | MVR | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1684 | MYR | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1685 | SGD | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1686 | USD | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1687 | YYYY-MM-DD | pages/settings.html | Dropdown option | Selectable dropdown option. |
| UI-1688 | Backup failed: storage full or unavailable | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1689 | Backup restored ( | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1690 | Currency updated | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1691 | Imported & restored ( | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1692 | Local backup saved ( | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1693 | Monthly budget reset. Previous month history and transactions preserved. | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1694 | Preference updated | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1695 | Restore failed | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1696 | Select & copy from box | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1697 | Switched to Family mode | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1698 | Switched to Personal mode | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1699 | Unable to reset budget. Storage may be full or unavailable. | pages/settings.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1700 | ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')} | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1701 | Active workspace: Family | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1702 | Active workspace: Personal | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1703 | Confirm Restore | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1704 | Copy CSV | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1705 | Copy JSON | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1706 | Custom... | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1707 | Last backup: | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1708 | No local backup yet | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1709 | No valid local backup found yet. Tap Back Up first or use Import Data to restore a JSON backup. | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1710 | Preview Backup | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1711 | Restoring from | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1712 | Storage details unavailable | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1713 | Transactions | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1714 | Valid backup ( | pages/settings.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1715 | Account Preferences | pages/settings.html | Form label | Label identifying a form field. |
| UI-1716 | Date Format | pages/settings.html | Form label | Label identifying a form field. |
| UI-1717 | Language | pages/settings.html | Form label | Label identifying a form field. |
| UI-1718 | Start of Financial Month | pages/settings.html | Form label | Label identifying a form field. |
| UI-1719 | CODE | pages/settings.html | Input placeholder | Hint shown inside a form control before input. Element id: currency-custom-input. |
| UI-1720 | 0 KB | pages/settings.html | List item/status | Visible text in element id 'storage-total-label' on this screen. |
| UI-1721 | Activity from shared household members | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1722 | Alert 3 days before STELCO, MWSC & rent due dates | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1723 | Aligns monthly budget cycle with salary day | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1724 | App display language | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1725 | App Lock | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1726 | App Version | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1727 | Backup Data | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1728 | Bill Reminders | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1729 | Biometric Authentication | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1730 | Budget Alerts | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1731 | Budget Reset | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1732 | Calculating storage... | pages/settings.html | List item/status | Visible text in element id 'storage-breakdown-label' on this screen. |
| UI-1733 | Confirm when a bill payment is logged | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1734 | Currency | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1735 | Dark / Light Mode | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1736 | Default account for manual spends | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1737 | Family Budget Updates | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1738 | Family Sharing | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1739 | Last backup: Today, 09:15 AM | pages/settings.html | List item/status | Visible text in element id 'last-backup-label' on this screen. |
| UI-1740 | Mask balances in app switcher · Local-only processing | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1741 | MVR (Maldivian Rufiyaa) | pages/settings.html | List item/status | Visible text in element id 'currency-subtitle' on this screen. |
| UI-1742 | My Budget · Offline-First Edition | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1743 | On-device app storage | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1744 | Payment Notifications | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1745 | Payment Reminders | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1746 | Personal / Family Mode | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1747 | Planned maintenance and scheduled transfers | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1748 | Privacy Settings | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1749 | Replace current state with saved backup | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1750 | Require PIN when opening My Budget | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1751 | Resetting a monthly budget never deletes transaction history | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1752 | Restore Data | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1753 | Soft Pastel Light theme active | pages/settings.html | List item/status | Visible text in element id 'theme-mode-desc' on this screen. |
| UI-1754 | Spending Alerts | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1755 | Storage Information | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1756 | Sync shared household expenses | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1757 | Threshold and daily pace warnings | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1758 | Unlock with Fingerprint or Face ID | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1759 | Upcoming utility & rent due dates | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1760 | Used in receipts and reports | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1761 | v2.4.0 | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1762 | Warn at 80% of monthly cap and daily pace | pages/settings.html | List item/status | Visible text within <span> on the Settings screen. |
| UI-1763 | Bank Transaction History | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1764 | BML, MIB, and Cash wallet balances | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1765 | Budget Categories | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1766 | Cap, cycle dates, and rollover rules | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1767 | Family Members | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1768 | Food, Transport, Bills, Health soft caps | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1769 | Home | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1770 | Household cap and contribution split | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1771 | Manage Bank Accounts | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1772 | Manage members and spending roles | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1773 | Manage STELCO, MWSC, Dhiraagu, Ooredoo & Rent | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1774 | Monthly Budget Preferences | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1775 | Prices | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1776 | Recurring Bills | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1777 | Savings Goals | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1778 | Setting | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1779 | Shared Budget Settings | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1780 | Shopping | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1781 | Track Emergency Fund and goal targets | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1782 | View SMS-synced & manual bank entries | pages/settings.html | Navigation/link label | Visible navigation/link label. |
| UI-1783 | My Budget — Settings | pages/settings.html | Page title | Browser/document title for this screen. |
| UI-1784 | About | pages/settings.html | Screen/section heading | Visible text in element id 'sec-about-title' on this screen. |
| UI-1785 | Bank & Savings | pages/settings.html | Screen/section heading | Visible text in element id 'sec-bank-title' on this screen. |
| UI-1786 | Bills & Payments | pages/settings.html | Screen/section heading | Visible text in element id 'sec-bills-title' on this screen. |
| UI-1787 | Budget Settings | pages/settings.html | Screen/section heading | Visible text in element id 'sec-budget-title' on this screen. |
| UI-1788 | Data Management | pages/settings.html | Screen/section heading | Visible text in element id 'sec-data-title' on this screen. |
| UI-1789 | Details | pages/settings.html | Screen/section heading | Visible text in element id 'info-sheet-title' on this screen. |
| UI-1790 | Family Budget | pages/settings.html | Screen/section heading | Visible text in element id 'sec-family-title' on this screen. |
| UI-1791 | General | pages/settings.html | Screen/section heading | Visible text in element id 'sec-general-title' on this screen. |
| UI-1792 | Notifications | pages/settings.html | Screen/section heading | Visible text in element id 'sec-notif-title' on this screen. |
| UI-1793 | Privacy & Security | pages/settings.html | Screen/section heading | Visible text in element id 'sec-security-title' on this screen. |
| UI-1794 | Reset Monthly Budget? | pages/settings.html | Screen/section heading | Visible text in element id 'confirm-reset-title' on this screen. |
| UI-1795 | Restore Saved Backup? | pages/settings.html | Screen/section heading | Visible text in element id 'confirm-restore-title' on this screen. |
| UI-1796 | Settings | pages/settings.html | Screen/section heading | Heading naming the screen or section. |
| UI-1797 | Share Selected Budget | pages/settings.html | Screen/section heading | Visible text in element id 'qr-share-title' on this screen. |
| UI-1798 | Active workspace: Personal | pages/settings.html | Status/validation/empty-state message | Visible text in element id 'mode-status-desc' on this screen. |
| UI-1799 | Setting saved | pages/settings.html | Status/validation/empty-state message | Visible text in element id 'settings-toast-text' on this screen. |
| UI-1800 | Important: QR sharing shares only the selected budget—never private bank accounts or personal financial information. | pages/settings.html | Subtitle/message | Visible text within <p> on the Settings screen. |
| UI-1801 | Important: Resetting a monthly budget will NEVER delete your transaction history. | pages/settings.html | Subtitle/message | Visible text within <p> on the Settings screen. |
| UI-1802 | My Budget · Preferences & Controls | pages/settings.html | Subtitle/message | Visible text within <p> on the Settings screen. |
| UI-1803 | Restoring from your saved local backup will replace current app data with the backup snapshot. | pages/settings.html | Subtitle/message | Visible text in element id 'restore-preview-text' on this screen. |
| UI-1804 | This resets your December 2026 monthly cap and category allocations to defaults. | pages/settings.html | Subtitle/message | Visible text within <p> on the Settings screen. |
| UI-1805 | Unmarking a paid bill never deletes its original payment history—a reversal entry is recorded instead. | pages/settings.html | Subtitle/message | Visible text within <p> on the Settings screen. |
| UI-1806 | Confirm Action | pages/settings.html | Visible UI text | Visible text within <span> on the Settings screen. |
| UI-1807 | Confirm Restore | pages/settings.html | Visible UI text | Visible text within <span> on the Settings screen. |
| UI-1808 | Family Budget | pages/settings.html | Visible UI text | Visible text within <span> on the Settings screen. |
| UI-1809 | Household Shared Budget · MVR | pages/settings.html | Visible UI text | Visible text within <span> on the Settings screen. |
| UI-1810 | MVR | pages/settings.html | Visible UI text | Visible text within <span> on the Settings screen. |
| UI-1811 | Settings | pages/settings.html | Visible UI text | Visible text in element id 'info-sheet-eyebrow' on this screen. |

### Settings / Backup & Restore

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1812 | Backup contains a malformed row. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 120. |
| UI-1813 | Backup contains an invalid shopping quantity. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 176. |
| UI-1814 | Backup contains an unsupported field value. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 220. |
| UI-1815 | Backup contains invalid text data. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 131. |
| UI-1816 | Backup data is missing. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 44. |
| UI-1817 | Backup file exceeds the supported size. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 237. |
| UI-1818 | Backup has too many rows in a table. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 117. |
| UI-1819 | Backup is missing $name data. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 149. |
| UI-1820 | Backup is missing numeric $name data. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 146. |
| UI-1821 | Backup is missing required data. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 125. |
| UI-1822 | Backup row columns do not match the database. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 121. |
| UI-1823 | The passphrase is incorrect or the backup file is damaged. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 306. |
| UI-1824 | The selected backup destination could not be opened. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 29. |
| UI-1825 | The selected backup file could not be opened. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 36. |
| UI-1826 | Too many rows in $table to export. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 90. |
| UI-1827 | Unsupported backup encryption version. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 296. |
| UI-1828 | Unsupported backup format. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 40. |
| UI-1829 | Use a backup passphrase with at least 12 characters. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 244. Validation/error text surfaced by Settings during backup or restore. Source line 280. |
| UI-1830 | Use the backup passphrase with at least 12 characters. | app/src/main/java/com/mybudget/app/data/LocalBackupManager.kt | Backup/restore validation message | Validation/error text surfaced by Settings during backup or restore. Source line 291. |

### Shared Android UI

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1831 | Account is unavailable. | app/src/main/java/com/mybudget/app/data/Repositories.kt | Status/success/error message | Result text displayed after an operation or permission response. Source line 74. |
| UI-1832 | ${calendar.get(Calendar.YEAR)}-${(calendar.get(Calendar.MONTH) + 1).toString().padStart(2, '0')} | app/src/main/java/com/mybudget/app/data/Repositories.kt | Visible native UI text | Compose text in monthKey(). Source line 30. |
| UI-1833 | Delete | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Button/action label | Button action or dismissal label. Source line 303. |
| UI-1834 | Edit | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Button/action label | Button action or dismissal label. Source line 302. |
| UI-1835 | ${account.name} · ${account.type} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in AccountBalanceRow() (source line 464). |
| UI-1836 | ${transaction.category} · ${formatDate(transaction.timestamp)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in SpendRow() (source line 288). |
| UI-1837 | bill-${UUID.randomUUID()} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in repositoryForBillPayment() (source line 739). |
| UI-1838 | BILL_PAYMENT | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in repositoryForBillPayment() (source line 748). |
| UI-1839 | Bills | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in () (source line 71). |
| UI-1840 | Food | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in () (source line 71). |
| UI-1841 | Health | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in () (source line 71). |
| UI-1842 | Other | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in () (source line 71). |
| UI-1843 | PERSONAL | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in repositoryForBillPayment() (source line 745). |
| UI-1844 | Shopping | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in () (source line 71). |
| UI-1845 | The operation could not be completed. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in performAction() (source line 117). |
| UI-1846 | Transport | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in () (source line 71). |
| UI-1847 | Bills | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Navigation/category option | Navigation or category choice. Source line 71. |
| UI-1848 | Food | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Navigation/category option | Navigation or category choice. Source line 71. |
| UI-1849 | Health | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Navigation/category option | Navigation or category choice. Source line 71. |
| UI-1850 | Other | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Navigation/category option | Navigation or category choice. Source line 71. |
| UI-1851 | Shopping | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Navigation/category option | Navigation or category choice. Source line 71. |
| UI-1852 | Transport | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Navigation/category option | Navigation or category choice. Source line 71. |
| UI-1853 | Enter a valid MVR amount with up to two decimal places. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 108. |
| UI-1854 | ${account.name} · ${account.type} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in AccountBalanceRow(). Source line 464. |
| UI-1855 | ${transaction.category} · ${formatDate(transaction.timestamp)} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in SpendRow(). Source line 288. |
| UI-1856 | Bank & Savings | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 66). |
| UI-1857 | Bills & Rent | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 72). |
| UI-1858 | Budget Settings | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 65). |
| UI-1859 | Family Budget | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 67). |
| UI-1860 | Home Dashboard | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 64). |
| UI-1861 | Plan To Do | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 73). |
| UI-1862 | Prices | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 70). |
| UI-1863 | Report | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 71). |
| UI-1864 | Scan Receipt | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 68). |
| UI-1865 | Settings | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 74). |
| UI-1866 | Shopping List | app/src/main/java/com/mybudget/app/ui/MyBudgetApp.kt | Native Compose text | UI string literal in () (source line 69). |
| UI-1867 | Add item | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Button/action label | Action or dismissal label in showOcrFailure() (source line 238). |
| UI-1868 | Cancel | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Button/action label | Action or dismissal label in showOcrFailure() (source line 339). |
| UI-1869 | Choose image | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Button/action label | Action or dismissal label in showOcrFailure() (source line 149). |
| UI-1870 | image/* | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Button/action label | Action or dismissal label in showOcrFailure() (source line 149). |
| UI-1871 | Allow receipt camera? | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Dialog/screen title | Dialog or screen title in showOcrFailure() (source line 331). |
| UI-1872 | Date (YYYY-MM-DD, optional) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Form field label in showOcrFailure() (source line 213). |
| UI-1873 | Final total (MVR) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Form field label in showOcrFailure() (source line 216). |
| UI-1874 | GST / tax (MVR, optional) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Form field label in showOcrFailure() (source line 215). |
| UI-1875 | Item description | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Form field label in showOcrFailure() (source line 227). |
| UI-1876 | Line total (MVR) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Form field label in showOcrFailure() (source line 233). |
| UI-1877 | Merchant | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Form field label in showOcrFailure() (source line 212). |
| UI-1878 | Subtotal (MVR, optional) | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Form field label | Form field label in showOcrFailure() (source line 214). |
| UI-1879 | } · ${it.totalLaari?.let { value ->  | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 322). |
| UI-1880 | Also record the reviewed total as an expense | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 241). |
| UI-1881 | Camera access is used only when you choose to scan a receipt. Gallery selection does not require storage access. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 332). |
| UI-1882 | Capture and read | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 205). |
| UI-1883 | Continue | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 337). |
| UI-1884 | I reviewed the receipt tax details | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 219). |
| UI-1885 | Line items | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 221). |
| UI-1886 | No receipts saved. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 320). |
| UI-1887 | PERSONAL | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 294). |
| UI-1888 | Reading receipt on this device… | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 207). |
| UI-1889 | RECEIPT | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 295). |
| UI-1890 | Review and correct | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 211). |
| UI-1891 | Save reviewed receipt | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 316). |
| UI-1892 | Saved receipts | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 319). |
| UI-1893 | Scan a receipt | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 146). |
| UI-1894 | Shopping | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 293). |
| UI-1895 | Tax needs review | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 323). |
| UI-1896 | Tax reviewed | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 323). |
| UI-1897 | Text recognition runs on-device. Review every field before saving; uncertain tax is never inferred. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 147). |
| UI-1898 | Use camera | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in showOcrFailure() (source line 156). |
| UI-1899 | yyyy-MM-dd | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Native Compose text | UI string literal in applyParsedReceipt() (source line 102). |
| UI-1900 | Camera capture failed. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Operation or permission status in showOcrFailure() (source line 199). |
| UI-1901 | Camera permission was denied. You can still select a receipt image from the gallery. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Operation or permission status in showOcrFailure() (source line 142). |
| UI-1902 | Camera returned no image. Try again or choose a gallery image. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Operation or permission status in showOcrFailure() (source line 179). |
| UI-1903 | Receipt could not be saved. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Operation or permission status in showOcrFailure() (source line 312). |
| UI-1904 | Receipt text could not be recognized. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Status/success/error message | Operation or permission status in showOcrFailure() (source line 115). |
| UI-1905 | Correct each line item amount or remove that item. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Input validation message in showOcrFailure() (source line 277). |
| UI-1906 | Enter a valid final total. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Input validation message in showOcrFailure() (source line 249). |
| UI-1907 | Enter a valid subtotal or leave it blank. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Input validation message in showOcrFailure() (source line 251). |
| UI-1908 | Enter a valid tax amount or leave it blank. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Input validation message in showOcrFailure() (source line 254). |
| UI-1909 | Use YYYY-MM-DD or leave the date blank. | app/src/main/java/com/mybudget/app/ui/ReceiptScreen.kt | Validation/error message | Input validation message in showOcrFailure() (source line 258). |

### Shared financial input

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1910 | Amount (MVR) | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in AmountField() (source line 96). |

### Shopping List

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-1911 | Item | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 571. |
| UI-1912 | Quantity | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 572. |
| UI-1913 | Unit | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Form field label | Label identifying an input field. Source line 573. |
| UI-1914 | ${item.quantity} ${item.unit} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ShoppingScreen() (source line 594). |
| UI-1915 | Add item | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ShoppingScreen() (source line 586). |
| UI-1916 | Add to shopping list | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ShoppingScreen() (source line 570). |
| UI-1917 | Other | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ShoppingScreen() (source line 581). |
| UI-1918 | PERSONAL | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ShoppingScreen() (source line 564). |
| UI-1919 | Your list | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ShoppingScreen() (source line 588). |
| UI-1920 | Your list is empty. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Native Compose text | UI string literal in ShoppingScreen() (source line 589). |
| UI-1921 | Enter an item and a positive quantity. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Validation/error message | Shown when input validation or an operation fails. Source line 579. |
| UI-1922 | ${item.quantity} ${item.unit} | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in ShoppingScreen(). Source line 594. |
| UI-1923 | Add item | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in ShoppingScreen(). Source line 586. |
| UI-1924 | Your list is empty. | app/src/main/java/com/mybudget/app/ui/LocalScreens.kt | Visible native UI text | Compose text in ShoppingScreen(). Source line 589. |
| UI-1925 | Add spend | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1926 | Cheapest shop recommendation | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1927 | Close | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. Element id: close-confirm-purchase-btn. |
| UI-1928 | Home | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1929 | Matching products | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. Element id: product-match-dropdown. |
| UI-1930 | Prices | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1931 | Primary navigation | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1932 | Setting | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1933 | Shopping | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1934 | Shopping checklist | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1935 | Shopping list view mode | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1936 | Shopping status filter | pages/shopping_list.html | Accessibility label | Accessible name for the associated element. |
| UI-1937 | (0 Items) | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1938 | Add | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1939 | All | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1940 | Cancel | pages/shopping_list.html | Button/action label | Visible text in element id 'cancel-confirm-purchase-btn' on this screen. |
| UI-1941 | Clear Picked | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1942 | Confirm & Save | pages/shopping_list.html | Button/action label | Visible text in element id 'submit-confirm-purchase-btn' on this screen. |
| UI-1943 | Editable List | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1944 | Final List | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1945 | Log to Spend | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1946 | Pending | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1947 | Purchased | pages/shopping_list.html | Button/action label | Visible action label on a button. |
| UI-1948 | Cheapest Shop for List | pages/shopping_list.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1949 | FAMILY | pages/shopping_list.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1950 | PERSONAL | pages/shopping_list.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1951 | Pick at least 1 pending item to confirm purchase. | pages/shopping_list.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1952 | Selected Shop | pages/shopping_list.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1953 | These shopping items are already recorded as purchased. | pages/shopping_list.html | Conditional/dynamic UI literal | String literal in JavaScript that updates or displays interface text; may be conditional. |
| UI-1954 | bag | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1955 | Bills | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1956 | bottle | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1957 | box | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1958 | case | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1959 | Custom... | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1960 | dozen | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1961 | Food | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1962 | g | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1963 | Health | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1964 | kg | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1965 | litre (L) | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1966 | ml | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1967 | Other | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1968 | pack | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1969 | packet | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1970 | piece | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1971 | Shopping | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1972 | tray | pages/shopping_list.html | Dropdown option | Selectable dropdown option. |
| UI-1973 | Delete item | pages/shopping_list.html | Dynamic accessibility label | Attribute text on a JavaScript-generated UI element; interpolation indicates runtime data. |
| UI-1974 | ${formatLaari(calcLineLaari(draft.actualQty, draft.actualUnitPriceLaari))} Qty (${draft.unit}) Actual Price ${draft.packageSize \|\| draft.unit} | pages/shopping_list.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1975 | ${isChecked ? ' ' : ''} ${formatLaari(lineTotalLaari)} | pages/shopping_list.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1976 | ${isChecked ? ' ' : ''} ${formatLaari(lineTotalLaari)} ${isPurchased ? | pages/shopping_list.html | Dynamic rendered UI template | JavaScript-generated DOM text; interpolation tokens represent runtime values. |
| UI-1977 | Archive ${toClear.length} checked item(s) without logging an expense? They will be saved to shopping history. | pages/shopping_list.html | Dynamic toast/dialog message | JavaScript confirm() message; may contain runtime substitutions. |
| UI-1978 | These shopping items are already recorded as purchased. | pages/shopping_list.html | Dynamic toast/dialog message | JavaScript showToast() message; may contain runtime substitutions. |
| UI-1979 | ${checkedCount} of ${visiblePendingCount} | pages/shopping_list.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1980 | ${formatQty(item.qty)} ${unitLabelText} | pages/shopping_list.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1981 | ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')} | pages/shopping_list.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1982 | (${item.packageSize}) | pages/shopping_list.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1983 | (${pendingAll.length} Items) | pages/shopping_list.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1984 | Archived ${toClear.length} item${toClear.length === 1 ? '' : 's'} to shopping history. | pages/shopping_list.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1985 | Confirmed 1 expense (${formatLaari(totalLaari)} · ${preservedItems.length} ${preservedItems.length === 1 ? 'item' : 'items'}). | pages/shopping_list.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1986 | Pick at least 1 pending item to confirm purchase. | pages/shopping_list.html | Dynamic UI/status message | Text assigned to a visible DOM node; interpolation tokens represent runtime values. |
| UI-1987 | Category | pages/shopping_list.html | Form label | Label identifying a form field. |
| UI-1988 | Custom Unit | pages/shopping_list.html | Form label | Label identifying a form field. |
| UI-1989 | Est. Price | pages/shopping_list.html | Form label | Label identifying a form field. |
| UI-1990 | Package Size (Optional) | pages/shopping_list.html | Form label | Label identifying a form field. |
| UI-1991 | Product name | pages/shopping_list.html | Form label | Label identifying a form field. |
| UI-1992 | Qty | pages/shopping_list.html | Form label | Label identifying a form field. |
| UI-1993 | Shop | pages/shopping_list.html | Form label | Label identifying a form field. |
| UI-1994 | Unit | pages/shopping_list.html | Form label | Label identifying a form field. |
| UI-1995 | e.g. 30 pcs, 24 x 500ml | pages/shopping_list.html | Input placeholder | Hint shown inside a form control before input. Element id: new-item-pkg. |
| UI-1996 | e.g. bundle, tin | pages/shopping_list.html | Input placeholder | Hint shown inside a form control before input. Element id: new-item-custom-unit. |
| UI-1997 | Product (e.g. Eggs, Rice, Fish) | pages/shopping_list.html | Input placeholder | Hint shown inside a form control before input. Element id: new-item-input. |
| UI-1998 | Home | pages/shopping_list.html | Navigation/link label | Visible navigation/link label. |
| UI-1999 | PERSONAL | pages/shopping_list.html | Navigation/link label | Visible text in element id 'shopping-mode-label' on this screen. |
| UI-2000 | Prices | pages/shopping_list.html | Navigation/link label | Visible navigation/link label. |
| UI-2001 | Setting | pages/shopping_list.html | Navigation/link label | Visible navigation/link label. |
| UI-2002 | Shopping | pages/shopping_list.html | Navigation/link label | Visible navigation/link label. |
| UI-2003 | View Home | pages/shopping_list.html | Navigation/link label | Visible navigation/link label. |
| UI-2004 | My Budget — Shopping List | pages/shopping_list.html | Page title | Browser/document title for this screen. |
| UI-2005 | Confirm Purchase | pages/shopping_list.html | Screen/section heading | Visible text in element id 'confirm-purchase-title' on this screen. |
| UI-2006 | Shopping List | pages/shopping_list.html | Screen/section heading | Heading naming the screen or section. |
| UI-2007 | No items in this view. | pages/shopping_list.html | Status/validation/empty-state message | Visible text in element id 'shopping-empty-text' on this screen. |
| UI-2008 | 0 of 0 | pages/shopping_list.html | Visible UI text | Visible text in element id 'checked-progress-val' on this screen. |
| UI-2009 | 0.00 MVR | pages/shopping_list.html | Visible UI text | Visible text in element id 'basket-total-val' on this screen. Visible text in element id 'cp-total-val' on this screen. Visible text in element id 'new-item-est-total' on this screen. |
| UI-2010 | Cheapest Shop for List | pages/shopping_list.html | Visible UI text | Visible text in element id 'active-shop-kicker' on this screen. |
| UI-2011 | Creates 1 expense transaction | pages/shopping_list.html | Visible UI text | Visible text in element id 'confirm-purchase-subtitle' on this screen. |
| UI-2012 | Est. Total | pages/shopping_list.html | Visible UI text | Visible text within <span> on the Shopping List screen. |
| UI-2013 | Estimated Pending | pages/shopping_list.html | Visible UI text | Visible text within <span> on the Shopping List screen. |
| UI-2014 | Items Picked | pages/shopping_list.html | Visible UI text | Visible text within <span> on the Shopping List screen. |
| UI-2015 | Purchase Total | pages/shopping_list.html | Visible UI text | Visible text within <span> on the Shopping List screen. |

### Smart Duplicate Payment Alert

| ID | English text | File | Category | Context |
|---|---|---|---|---|
| UI-2016 | Enter the bank SMS sender ID. | app/src/main/java/com/mybudget/app/feature/duplicate/BankSenderAllowlist.kt | Validation/error message | Shown when input validation or an operation fails. Source line 18. |
| UI-2017 | The merchant and amount match within $windowMinutes minutes. | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicatePaymentDetector.kt | Duplicate-detection reason | Reason accompanying a possible repeat-payment warning. Source line 46. |
| UI-2018 | The merchant and amount match, but the reference numbers differ. | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicatePaymentDetector.kt | Duplicate-detection reason | Reason accompanying a possible repeat-payment warning. Source line 45. |
| UI-2019 | The transaction reference matches. | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicatePaymentDetector.kt | Duplicate-detection reason | Reason accompanying a possible repeat-payment warning. Source line 44. |
| UI-2020 | SAVE TRANSACTION | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicateSmsReceiver.kt | Notification action | Action label on a notification. Source line 196. |
| UI-2021 | VIEW DETAILS | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicateSmsReceiver.kt | Notification action | Action label on a notification. Source line 195. |
| UI-2022 | $content Previous payment: $previousTime Reason: $reason | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicateSmsReceiver.kt | Notification body | Notification body or expanded message. Source line 192. |
| UI-2023 | Review the payment and enter it manually if needed. | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicateSmsReceiver.kt | Notification body | Notification body or expanded message. Source line 216. |
| UI-2024 | Payment alert could not be completed | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicateSmsReceiver.kt | Notification title/channel | Notification title or channel name. Source line 215. |
| UI-2025 | Payment alerts | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicateSmsReceiver.kt | Notification title/channel | Notification title or channel name. Source line 153. Notification title or channel name. Source line 205. |
| UI-2026 | Possible Repeat Payment | app/src/main/java/com/mybudget/app/feature/duplicate/DuplicateSmsReceiver.kt | Notification title/channel | Notification title or channel name. Source line 190. |

## Components not fully statically enumerable

No requested source page or application component was intentionally skipped. User-entered text, local transaction data, OCR output, Android permission UI, and arbitrary exception text depend on runtime values. Build-generated Hilt source is not an independent user-facing text source.