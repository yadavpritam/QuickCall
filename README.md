# Basic Calling App (QuickCall)

## Overview

This project is a basic calling app UI built using Kotlin and Jetpack Compose.
It demonstrates call flow handling, state management, and screen transitions without real telephony integration.

---

## Implementation Approach

* **State Management**

  * Used a single state model (`CallData`) to manage all call-related data.
  * Implemented call states: Idle → Calling → Ringing → Active → Ended.
  * Managed state updates using `ViewModel` and `StateFlow`.

* **UI Architecture**

  * Built using Jetpack Compose.
  * Each screen is modular:

    * DialPad Screen
    * Incoming Call Screen
    * Outgoing Call Screen
    * Active Call Screen
  * Used a central handler (`CallScreenHandler`) to switch UI based on state.

* **Call Flow Handling**

  * Dial action triggers “Calling” state.
  * Incoming calls are simulated using a trigger.
  * Accept → moves to Active state with timer.
  * End call resets state to Idle.
  * Mute and Speaker are handled as UI state toggles.

* **Navigation**

  * Navigation is state-driven instead of using Navigation components.
  * UI automatically updates based on current call state.

* **Utilities**

  * Permission handling for call and contacts.
  * Contact name mapping from phone number.
  * Helper for initiating calls using system dialer.

---

## Features Implemented

* Dial Pad with number input and delete
* Outgoing Call Screen with call status
* Incoming Call Screen (simulated)
* Active Call Screen with timer
* Mute and Speaker toggle (UI only)
* End call from any state
* Contact name fetching (bonus)

---

## Notes

* Real calling is not implemented; system dialer is used via intent.
* Focus is on UI, state management, and clean architecture.

---

## Tech Stack

* Kotlin
* Jetpack Compose
* MVVM Architecture
* StateFlow & Coroutines

---

## Summary

The app focuses on clean code structure, modular UI, and proper state handling to simulate a real calling experience while keeping the implementation simple and maintainable.
