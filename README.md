# Private Link — prototype Android 0.2.0

Ce dépôt contient un prototype d'interface Android et un workflow GitHub Actions pour compiler un APK de test.

**Important :** cette version ne réalise pas encore d'appels audio ou vidéo. Le partage QR et la connexion entre téléphones ne sont pas encore implémentés. L'APK généré est un APK de débogage, destiné aux essais.

## Compilation
Le workflow `.github/workflows/build-apk.yml` compile l'application à chaque envoi sur `main` et peut aussi être lancé manuellement depuis l'onglet Actions.
