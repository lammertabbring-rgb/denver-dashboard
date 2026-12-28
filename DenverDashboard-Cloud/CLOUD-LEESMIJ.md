# Denver APK bouwen via GitHub

Je computer hoeft alleen een browser te hebben. GitHub Actions bouwt de APK in de cloud.
Je hebt een GitHub-account nodig. Beschikbare Actions-minuten en opslag hangen af van je abonnement.

1. Pak dit ZIP-bestand uit.
2. Maak op github.com een nieuw **private** repository, bijvoorbeeld `denver-dashboard`.
   Vink het aanmaken van een README aan zodat de hoofdmap meteen beschikbaar is.
3. Kies **Add file → Upload files**. Sleep de inhoud van de map
   `DenverDashboard-Cloud` naar het uploadvenster. Zorg dat ook de map `.github`
   en de map `app` meegaan. `settings.gradle` moet direct in de hoofdmap staan.
4. Kies **Commit changes**. De workflow **Bouw Denver APK** start na de commit.
5. Open **Actions** en klik op de nieuwste run. Wacht tot deze groen is.
6. Download onder **Artifacts** het bestand **Denver-Woningdashboard-APK**.
   Pak dat ZIP-bestand uit om `app-debug.apk` te krijgen.
7. Kopieer de APK naar de Denver via USB of microSD. Open het bestand op de tablet
   en volg de installatiebevestiging van Android.
8. Start **Woningdashboard**. Vul bijvoorbeeld `http://192.168.1.50:8088/tablet`
   in met het werkelijke IP-adres van de Raspberry Pi.

Via de terugtoets van de app kun je het adres wijzigen of afsluiten.
Als de workflow niet start, controleer of `.github/workflows/build-apk.yml`
in de hoofdmap staat en of Actions voor het repository is ingeschakeld.
De workflow is voorbereid, maar nog niet op GitHub uitgevoerd.
