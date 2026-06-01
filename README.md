# Lab 23 — JNI, Protection Anti-Debug native

Ce projet illustre l'utilisation du **JNI (Java Native Interface)** pour exécuter du code C++ natif depuis Android, avec des mécanismes de protection **anti-debug** et **anti-instrumentation**.

---

## Fonctionnalités

- Détection de débogage via `ptrace`
- Détection d'outils d'instrumentation (Frida, Xposed, GDB) via `/proc/self/maps`
- Calcul de factorielle en C++ natif
- Message renvoyé depuis le code C++ via JNI

---

## Structure

- **`MainActivity.java`** — interface principale, appelle les fonctions natives
- **`native-lib.cpp`** — code C++ avec les 3 fonctions JNI exportées
- **`CMakeLists.txt`** — configuration de compilation C++

---

## Fonctions natives

```java
boolean isDebugDetected()  // détecte ptrace + librairies suspectes
String  helloFromJNI()     // retourne un message depuis C++
int     factorial(int n)   // calcule n! en natif
```

---

## Aperçu

> Les captures ci-dessous montrent le tableau de bord de sécurité et les résultats du diagnostic.
