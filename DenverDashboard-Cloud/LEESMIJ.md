# Denver Woningdashboard

Een kleine Android-app voor het bestaande dashboard op `http://PI-IP:8088/tablet`.
De app vraagt bij de eerste start om het adres. Android 4.4 en hoger worden ondersteund door de gebruikte API's.
De app vraagt Android om de status- en navigatiebalk te verbergen en het scherm aan te houden.
Via de terugtoets kun je het dashboardadres wijzigen of de app afsluiten.

## APK bouwen

Open deze map als project in Android Studio. Installeer Android SDK Platform 35 en de bijbehorende build-tools.
Het project gebruikt Android Gradle Plugin 8.7.3, Gradle 8.9 en JDK 17.
Selecteer deze versies in de Gradle-instellingen als Android Studio erom vraagt.
Er is geen Gradle-wrapper meegeleverd. Gebruik een lokale Gradle 8.9-installatie in Android Studio.
Kies **Build → Build APK(s)**. De debug-APK staat daarna in
`app/build/outputs/apk/debug/app-debug.apk`.

Open de gebouwde APK op de tablet om de app te installeren. Android kan om toestemming vragen voor installatie via de gebruikte bestandsapp.
Start Woningdashboard en vul het volledige adres in, bijvoorbeeld `http://192.168.1.50:8088/tablet`.

De broncode is gecontroleerd op structuur. De APK is hier niet gebouwd of op een echte Denver getest.
