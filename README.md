# wallet-user-faces — enrol and identify for users

Keeps a small on-device gallery of users: enrol someone once, then ask who is this for any photo.

Early and small. The flow works end to end in the sample, but expect rough edges.

## Run it

- **SDK:** `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- **Build:** Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- **Device:** Use a physical device; liveness needs a real camera.
- **Try it:** Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## Before you use this for real

- [ ] Get consent and write down how long you keep each user's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] A login that fails twice in a row should fall back to the PIN. People will uninstall rather than fight a camera.

## Credits

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

Part of a bigger verification flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent).
