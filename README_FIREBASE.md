Firebase setup (required for sync/analytics):

1) In Firebase Console, create a project and add an Android app with package name: com.lawpocket
2) Download google-services.json and place it at: app/google-services.json
3) Enable Cloud Firestore (in Native/Datastore mode) and create a collection "articles" with fields:
   - section (string)
   - title (string)
   - body (string)
   - category (string)
   - bookmarked (boolean)
4) Rebuild the project. Firestore is optional for offline use; the app functions fully on Room DB. Sync hooks will be added next.
