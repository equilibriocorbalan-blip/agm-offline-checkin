# AGM voting check: offline queue and sync

## The problem

Checks that a member voting in person at a meeting is on the roll, once. Rolls change between meetings. Rebuild the gallery from the current roll each time instead of carrying the old one.

## What this does

Works with no signal at the registration table and syncs decision results to your server whenever a connection appears.

Each decision goes into a small SQLite outbox. A WorkManager `CoroutineWorker` posts pending rows to your endpoint when the network is available, backs off on failure, and deletes rows only after a 2xx. Only the result and ids are sent, never an image.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## Try it

1. Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
2. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
3. Sync Gradle in Android Studio (JDK 17).
4. Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
5. Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## FAQ

**How do I stop someone voting twice?**
Keep a used flag keyed by the record id in your own store. The SDK identifies people, it does not know about votes.

**What if the same row is posted twice?**
It can happen. Every row has a stable id, so de-duplicate on the server.

## More from FaceOnLive

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for. More on-device and server SDKs are at https://solutions.faceonlive.si.
