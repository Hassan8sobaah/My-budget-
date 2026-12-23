---
name: "My Budget — Soft Pastel Premium"
description: "A serene, frosted-glass pastel design system for personal finance in Maldivian Rufiyaa (MVR), pairing airy mint, sky-blue, pink, and lavender surfaces with crisp financial legibility."
---

## Overview

**Soft Pastel Premium** is designed for a single person managing everyday finances in the Maldives. The interface feels calm, lightweight, luxurious, and effortless—combining translucent white frosted-glass cards over a gentle mint-to-sky-to-blush atmospheric gradient with clear, tabular Maldivian Rufiyaa (`MVR`) figures.

- **Style:** Minimalist frosted-glassmorphism over soft pastel gradients, inspired by modern Material 3 surfaces.
- **Personality:** Peaceful, trustworthy, personal, and unhurried.
- **Polarity:** Light-first by default, with a soft dark teal-blue (`#14222B` to `#1A2640`) dark theme that avoids pure black.

## Colors

The palette pairs high-legibility slate-navy ink (`#2E3B4E`) with soft, purposeful pastel containers: **Mint** (`#DDF3E8` / `#2F7D5B`) for healthy budget & primary actions, **Sky Blue** (`#DCEBFA` / `#34699A`) for forecasts, daily guidance & search, **Pink** (`#FFE4EC` / `#B0476A`) for spending entry, **Lavender** (`#EDE4FF`) for shopping lists, and **Warm Peach** (`#FFEFE3` / `#B4531F`) for budget threshold warnings.

- **Cards & Glass:** Light-mode cards use translucent white (`surface` at ~72–78% opacity) with subtle blue-grey shadows and a soft backdrop blur.
- **Semantic Restraint:** Progress bars use mint (`#9ED8BA` on `#EEF9F3`), shifting to soft orange/peach only at >=80% budget usage or overspending.

```yaml
colors:
  light:
    gradient-start: "#EEF1F4"
    gradient-mid: "#ECEFF2"
    gradient-end: "#E8ECF0"
    background: "#ECEFF2"
    on-background: "#233042"
    surface: "#FFFFFF"
    on-surface: "#233042"
    on-surface-variant: "#4B5869"
    divider: "#E0E5EC"
    primary: "#246B4D"
    on-primary: "#FFFFFF"
    mint-container: "#D6EFE3"
    on-mint-container: "#216347"
    sky-container: "#D4E6F8"
    on-sky-container: "#2A5C8A"
    pink-container: "#FBDCE6"
    on-pink-container: "#9E3A5C"
    lavender-container: "#E6DCFA"
    on-lavender-container: "#493275"
    progress-fill: "#8CCCAE"
    progress-track: "#DFECE6"
    warning-container: "#FCE8DA"
    on-warning-container: "#A34717"
    error: "#B31919"
    on-error: "#FFFFFF"
    outline: "#657487"
    outline-variant: "#BCC9D8"
  dark:
    background: "#14222B"
    on-background: "#E8F1F7"
    gradient-end: "#1A2640"
    surface: "#1B2A35"
    on-surface: "#E8F1F7"
    on-surface-variant: "#96AABA"
    divider: "#283A47"
    primary: "#8FD6B4"
    on-primary: "#003824"
    mint-container: "#1E3F35"
    on-mint-container: "#8FD6B4"
    sky-container: "#1E364D"
    on-sky-container: "#9CC9F5"
    pink-container: "#442634"
    on-pink-container: "#F7B2C7"
    lavender-container: "#322A4A"
    on-lavender-container: "#D3C2FF"
    progress-fill: "#8FD6B4"
    progress-track: "#233742"
    warning-container: "#452A1D"
    on-warning-container: "#FFB68A"
    error: "#FFB4AB"
    on-error: "#690005"
    outline: "#96AABA"
    outline-variant: "#283A47"
```

## Typography

A modern rounded hierarchy combining **Plus Jakarta Sans** for crisp, approachable headings and large `MVR` figures, **Rubik** for friendly, high-legibility body copy and labels, and **Source Code Pro** for approval codes and receipt metadata. All financial amounts use `tabular-nums` with two decimal places and thousands separators (e.g., `1,000.00 MVR`).

```yaml
typography:
  display-lg:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 36px
    fontWeight: 700
    lineHeight: 42px
    letterSpacing: -0.5px
  display-lg-mobile:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 28px
    fontWeight: 700
    lineHeight: 34px
    letterSpacing: -0.4px
  headline-lg:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 24px
    fontWeight: 700
    lineHeight: 30px
    letterSpacing: -0.3px
  headline-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 20px
    fontWeight: 700
    lineHeight: 26px
    letterSpacing: -0.2px
  title-lg:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 18px
    fontWeight: 600
    lineHeight: 24px
    letterSpacing: -0.1px
  title-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 15px
    fontWeight: 600
    lineHeight: 20px
    letterSpacing: 0px
  body-md:
    fontFamily: "Rubik"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0px
  body-sm:
    fontFamily: "Rubik"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 16px
    letterSpacing: 0.1px
  label-lg:
    fontFamily: "Rubik"
    fontSize: 14px
    fontWeight: 500
    lineHeight: 18px
    letterSpacing: 0.1px
  label-sm:
    fontFamily: "Rubik"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 14px
    letterSpacing: 0.3px
  mono-sm:
    fontFamily: "Source Code Pro"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 14px
    letterSpacing: 0.2px
```

## Layout & Spacing

Mobile-first single-column fluid layout (`390px` base viewport) built on a `4px` / `8px` spacing rhythm. Generous `16px` horizontal page margins and `16px–20px` gaps between frosted cards keep financial data airy and scannable. Bottom content reserves `112px` of safe-area clearance so the Floating Glass Island navigation bar never obscures transactions or actions.

```yaml
spacing:
  gutter-xs: 4px
  gutter-sm: 8px
  gutter-md: 12px
  gutter-lg: 16px
  gutter-xl: 20px
  section: 24px
  page-margin: 16px
  nav-clearance: 112px
```

## Elevation & Depth

Depth is achieved through **translucent frosted glass** (`surface` at ~72% opacity with `backdrop-blur`) over the three-stop pastel background gradient, paired with ultra-soft blue-grey ambient shadows (`rgba(46, 59, 78, 0.06)`) and subtle `1px` white/divider rim highlights. The Floating Glass Island navigation bar sits elevated above the bottom safe area with a stronger soft shadow and a raised circular `Scan` action button.

## Shapes

Generous, pillowy corners define the Soft Pastel Premium tactile feel: `24px`–`28px` (`xl` / `2xl`) on summary and list cards, `18px`–`20px` (`md` / `lg`) on pastel action tiles and buttons, and `9999px` (`full`) on the Floating Glass Island capsule, budget chip, and progress bars.

```yaml
rounded:
  sm: 8px
  DEFAULT: 16px
  md: 18px
  lg: 20px
  xl: 24px
  2xl: 28px
  full: 9999px
```

## Motion & Micro-interaction

Motion follows **Cinematic Ease-Out**: new screens and sheets enter briskly and decelerate smoothly into place. Button presses use a subtle scale-down (`120ms`), navigation icon selection scales gently (`200ms`), indicator pills glide (`280ms`), and screen transitions settle in `300ms`. All motion honors `prefers-reduced-motion`.

```yaml
motion:
  button-press:
    duration: 120ms
    delay: 0ms
    timingFunction: ease-out
  icon-select:
    duration: 200ms
    delay: 0ms
    timingFunction: cubic-bezier(0.22, 1, 0.36, 1)
  nav-indicator:
    duration: 280ms
    delay: 0ms
    timingFunction: cubic-bezier(0.22, 1, 0.36, 1)
  screen-enter:
    duration: 300ms
    delay: 0ms
    timingFunction: cubic-bezier(0.22, 1, 0.36, 1)
```

## Voice & Content Strategy

- **Tone:** Calm, clear, and encouraging—never judgmental about spending, and never cluttered with financial jargon.
- **Formatting:** All monetary amounts display two decimal places with thousands separators (`1,000.00 MVR` or `MVR 200.00`). Negative spending amounts in transaction lists carry a leading minus (`-58.00 MVR`).
- **Action Labels:** Concise verb-noun or clear feature labels (`Add Spend`, `Scan Bill`, `Paid SMS`, `Price Search`, `Shopping List`, `Save Spend`).
- **Accuracy First:** Never invent prices or obscure overspending; when remaining budget is negative, show the negative amount clearly.

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Badge** → `@components/badge.html` — `badge-numeric`, `badge-dot`
- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Chip** → `@components/chip.html` — `chip-action`, `chip-input`, `chip-with-icon`
- **List** → `@components/list.html` — `list-single`, `list-two-line`, `list-leading-icon`, `list-trailing-action`, `list-interactive`, `list-interactive-2`
