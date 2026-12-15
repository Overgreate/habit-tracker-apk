# Habit Tracker — Projet Natif Android (APK + Widget d'écran d'accueil)

Ce dossier contient le **projet Android complet** prêt à compiler en fichier `.apk` installable directement sur votre téléphone Android, **sans ouvrir de navigateur ni aucun site web**.

## Ce qui est inclus dans ce projet
1. **Application Android autonome (`MainActivity.kt`)** :
   - Icône d'application native (`ic_launcher` + icône adaptative Android).
   - Lancement instantané en plein écran, 100 % hors ligne (`file:///android_asset/www/index.html`).
   - Vibrations haptiques natives, gestion du bouton Retour Android, synchronisation automatique de la barre d'état (Mode Sombre / Clair) et rappels quotidiens natifs (`AlarmManager` + notifications).
2. **Véritable Widget d'écran d'accueil Android (`HabitWidgetProvider.kt`)** :
   - Affiche votre progression du jour (`X / Y habitudes`), la barre de progression, votre série (`🔥 Xj`) et la prochaine habitude à accomplir.
   - Appuyer sur le widget ou le bouton **Ouvrir** lance directement l'application.
   - Se met à jour en temps réel dès que vous cochez une habitude dans l'application.

---

## Comment générer le fichier `.apk` (2 méthodes)

### Méthode 1 : Compilation automatique en ligne (Sans installer Android Studio — 2 minutes)
1. Créez un compte gratuit sur **github.com** et créez un nouveau dépôt (ex: `habit-tracker-apk`).
2. Importez tous les fichiers de ce dossier dans le dépôt (le fichier `.github/workflows/build-apk.yml` est déjà inclus).
3. Allez dans l'onglet **Actions** de votre dépôt GitHub, cliquez sur **Compiler APK Android**, puis téléchargez l'archive **`HabitTracker-APK`** contenant `app-debug.apk`.
4. Transférez `app-debug.apk` sur votre Android et installez-le !

### Méthode 2 : Avec Android Studio sur PC Windows
1. Ouvrez **Android Studio** et cliquez sur **Open**.
2. Sélectionnez ce dossier `HabitTrackerAndroid`.
3. Patientez pendant la synchronisation Gradle, puis cliquez dans le menu en haut sur :
   **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
4. Récupérez le fichier généré dans `app/build/outputs/apk/debug/app-debug.apk`.

---

## Comment ajouter le Widget sur l'écran d'accueil Android
1. Une fois l'APK installé sur votre téléphone, maintenez votre doigt appuyé sur une zone vide de votre **écran d'accueil**.
2. Touchez **Widgets** dans le menu qui apparaît.
3. Recherchez **Habit Tracker - Progrès du jour** et faites-le glisser sur votre écran d'accueil.
