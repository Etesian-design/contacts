# Etesian Contacts

A contacts app for Android in a look inspired by the Nokia N9. It is the Contacts app of the
[Etesian](https://github.com/Etesian-design) ROM, and it also installs on any phone with Android 13 or later, beside
the contacts app the phone came with. Both show the same contacts: they are the phone's own.

It is the Contacts app of [LineageOS](https://github.com/LineageOS/android_packages_apps_Contacts) (the Android Open
Source Project's) with Etesian's changes on top. This repository holds those changes as patches, and the build that
fetches upstream, applies them and makes the app. It holds no copy of upstream.

## Features

- All your contacts in one list, with search and a fast scroll by letter
- Contact pages with calls, messages, email, maps and other apps' actions
- Adding, editing, joining and deleting contacts, with photos, groups (labels) and favourites
- Contacts of every account on the phone, or only the accounts you choose
- Import from vCard files and SIM cards, export and sharing as vCard
- Home screen shortcuts to a contact, a call or a message
- A home screen widget with your favourites

## Using it on a phone that is not Etesian

- Download the latest `EtesianContacts-<version>.apk` from
  [Releases](https://github.com/Etesian-design/contacts/releases) and open it. Each release lists the APK's SHA-256.
- Open the app and allow contacts, and on a phone with a SIM card phone calls: it needs both to start.
- When another app opens a contact or asks you to pick one, Android asks which contacts app to use.
- The buttons and the menu are in the app's own pages. On Etesian they are on the system's toolbar at the bottom of the
  screen.
- Before you save a new contact, the editor shows the account it goes to. You can change it there. The account that
  new contacts start in is the phone's setting: the app shows it only where the phone has a page for it.
- The numbers of your carrier's services are not listed. The phone's own contacts app has them.

## Building

You need a JDK (21), the Android SDK and git.

```
tools/fetch.sh                      # upstream at the commits of upstream.lock, patched, into work/
./gradlew :app:assembleDebug        # app/build/outputs/apk/debug/
```

Etesian's shared UI libraries come from GitHub Packages, which wants a token even for public packages: set
`GITHUB_PACKAGES_TOKEN` (a classic token with `read:packages`). Or put a checkout of
[android-ui](https://github.com/Etesian-design/android-ui) beside this one (`../etesian-android-ui`, or
`-PuiDir=<folder>`) and its sources are built instead.

## What is where

| | |
|---|---|
| `upstream.lock` | Each upstream source and the commit it is taken at |
| `patches/<source>/` | The changes to that source, applied in file-name order. `0xxx` are Etesian's, the same as in the ROM. `1xxx-standalone-*` are needed only to build the app outside the ROM |
| `tools/fetch.sh` | Fetches the sources into `work/` and applies the patches. `--check` only says whether every patch applies |
| `tools/regen.sh` | Writes one patch again from the files in `work/` |
| `app/`, `phonecommon/`, `android-common/`, `vcard/` | The build of each part. The sources are in `work/` |

## Changing the app

Run `tools/fetch.sh`, change the files in `work/<source>`, and save the change as a patch:
`tools/regen.sh <source> <number>-<name>.patch` writes that patch as the difference between the patches before it and
`work/<source>` without the patches after it. A new file name makes a new patch. `tools/fetch.sh` puts `work/` back to
upstream plus the patches each time it runs: a change that is not in a patch is lost.

The unit tests are in `app/src/test`: `./gradlew :app:testDebugUnitTest`.

To move to a newer upstream, change the commit in `upstream.lock` and run `tools/fetch.sh`. It stops at the first
patch that no longer applies.

## Commits

[Conventional Commits](https://www.conventionalcommits.org), checked by a git hook after `npm install` and by CI.
`feat` and `fix` commits make a release.

## Licence

AGPL-3.0-only with additional terms for the build and scripts; the patches are under the licence of the code they
change (Apache-2.0). See `LICENSE`, `ADDITIONAL-TERMS.md`, `NOTICE` and `TRADEMARKS.md`.
