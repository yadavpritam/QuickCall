# QuickCall

## Overview

QuickCall is a custom Android dialer-style application built using Kotlin and Jetpack Compose.
It provides a modern UI for dialing, incoming, outgoing, and active call states, while actual calls are handled by the system dialer.

---

## Approach

* **State-driven UI**
  The UI is controlled using a single source of truth (`CallData`) managed inside `CallViewModel`.

* **Separation of Concerns**

  * `ViewModel` handles state and UI logic
  * `UI (Compose)` renders based on state
  * `Utils` handle permissions and dialer interactions

* **Reactive Flow**

  * Uses `StateFlow` for real-time UI updates
  * UI automatically reacts to state changes

* **Reusable Components**

  * Modular UI structure (DialPad, Incoming, Outgoing, Active)
  * Reusable components like buttons

* **System Interaction**

  * Uses `Intent.ACTION_CALL` to initiate calls
  * Requires runtime permissions (CALL_PHONE, READ_CONTACTS, etc.)
  * Does not fully replace the system dialer

---

## Features

* Custom Dial Pad UI
* Incoming / Outgoing / Active Call Screens
* Call Timer UI
* Mute and Speaker UI Controls
* Contact Name Fetching
* Fake Call Simulation for testing

---

## Tech Stack

* Kotlin
* Jetpack Compose
* StateFlow and Coroutines

---

## Structure

```
ui/           → Compose UI screens  
viewmodel/    → State management  
utils/        → Permissions and dial handling  
model/        → Data classes  
```

---

## Summary

QuickCall focuses on building a clean and modular dialer UI with proper state management.
It simulates and represents call states visually, while actual calling functionality is handled by the system dialer.
