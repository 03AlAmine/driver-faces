# driver-faces

Keeps a small on-device gallery of drivers: enrol someone once, then ask who is this for any photo.

## Decisions

**Everything runs on the device.** A driver proves it is really them at the start of a shift, before they can take trips. A phone at the driver app should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `FaceGallery.get(context)` gives the SQLite-backed gallery. `enroll` runs the SDK's quality and duplicate checks, and `identify` does a 1:N search with liveness gating on. A hit has to clear the match limit, otherwise it is reported as no match.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.82 for matching and 0.60 for liveness are where I started.

**Drivers will try to let a friend take the shift. Liveness matters more here than the match threshold.**

## Setup

Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24. Run it on a real arm64 phone. The emulator camera is not good enough for liveness. Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## Credit and related

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

This app only does the face. For a full ID verification flow, take a look at https://github.com/faceonlive/idv-agent.
