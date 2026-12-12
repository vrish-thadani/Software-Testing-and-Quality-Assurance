# TuneRequest — Defect Report

**Project:** TuneRequest (Pure Dart Web Application)  
**Test Environment:** macOS, Google Chrome 158 (Headless), `http://localhost:8086`  

---

## Defect Summary

| Defect ID | Summary | Severity | Priority | Module | Status |
| :--- | :--- | :---: | :---: | :--- | :---: |
| **DEF-001** | 1-second playback timer re-renders `#main-content`, clearing active screen state | Critical | High | Playback / Router | Open |
| **DEF-002** | Duplicate song request by same user is silently ignored without feedback | Minor | Medium | Live Queue | Open |
| **DEF-003** | Live Queue is shared globally across all stages instead of per-event | Major | High | Live Events / Queue | Open |
| **DEF-004** | Cancelling initial `window.prompt` forces hardcoded default username `'Vrish'` | Minor | Low | Onboarding | Open |
| **DEF-005** | Library unlike button triggers redundant double DOM render | Minor | Low | My Library | Open |

---

## Detailed Defect Descriptions

### DEF-001: 1-second playback timer re-renders `#main-content`, clearing active screen state
- **Affected Files:** `lib/app/state.dart` (lines 45–57), `lib/main.dart` (lines 113–117)
- **Steps to Reproduce:**
  1. Launch TuneRequest and accept the username prompt.
  2. Navigate to **Search** (`#nav-search`) and type a query into `#search-input` while music is playing (default).
  3. Wait 1–2 seconds for `playbackTimer` to tick.
- **Expected Result:** Only the bottom audio player (`PlayerWidget`) should update its progress bar; `#main-content` should remain untouched.
- **Actual Result:** `AppState._startPlaybackTimer()` calls `notifyListeners()` every 1 second, triggering `renderCurrentScreen()` in `lib/main.dart`, which clears `#main-content` (`content.innerHTML = ''`) and resets `#search-input`.

### DEF-002: Duplicate song request by same user is silently ignored without feedback
- **Affected File:** `lib/app/state.dart` (lines 213–234)
- **Steps to Reproduce:**
  1. Open **Live Queue** (`#nav-queue`).
  2. Request a song from `#request-select` and click `#request-btn`.
  3. Select the same song again as the same user and click `#request-btn`.
- **Expected Result:** Show a notification/toast indicating the user has already requested the track.
- **Actual Result:** The action is silently ignored (`if (!existingReq.requesters.contains(name))`) with no UI message.

### DEF-003: Live Queue is shared globally across all stages instead of per-event
- **Affected Files:** `lib/app/state.dart` (lines 110–148), `lib/screens/events.dart` (lines 44–47)
- **Steps to Reproduce:**
  1. Request a song in **Live Queue** for the default event (**Mood Indigo**).
  2. Go to **Live Events** (`#nav-events`) and join a different event.
- **Expected Result:** Each event stage should have its own queue.
- **Actual Result:** All events read/write the single `tune_queue_data` key in `localStorage`.

### DEF-004: Cancelling initial `window.prompt` forces hardcoded default username `'Vrish'`
- **Affected File:** `lib/main.dart` (lines 18–23)
- **Steps to Reproduce:** Clear `localStorage`, open TuneRequest, and click **Cancel** on the `window.prompt`.
- **Expected Result:** Prompt validation or assign an anonymous Guest identifier.
- **Actual Result:** Hardcoded `'Vrish'` is assigned and saved to `localStorage`.

### DEF-005: Library unlike button triggers redundant double DOM render
- **Affected File:** `lib/screens/library.dart` (lines 59–62)
- **Steps to Reproduce:** Open **My Library** (`#nav-library`) and click `.remove-like-btn`.
- **Expected Result:** Single clean DOM update.
- **Actual Result:** `toggleLikeSong(song)` calls `notifyListeners()` (re-rendering the screen), followed by `renderLikedSongs()` on the detached DOM container.
