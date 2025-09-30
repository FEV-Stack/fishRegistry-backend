# Hvordan sette opp og kjøre applikasjonen
Backend (Spring Boot + H2)

Sørg for at du har Java 24+ og Maven installert(feks Maven 3 bundled).

# Kjør følgende i terminalen:

mvn clean install
mvn spring-boot:run


Backend starter på http://localhost:8080.

# H2-databasen er tilgjengelig via konsollen på http://localhost:8080/h2-console.
Bruk følgende innstillinger:

JDBC URL: jdbc:h2:mem:fiskeregister

Brukernavn: sa

Passord: (blankt felt)

H2 DB er tilgjengelig på  http://localhost:8080/h2-console

# Kodestruktur og begrunnelse
Backend

model/ – inneholder Fish.java, JPA-entity som representerer fisk.

repository/ – FishRepository.java, håndterer databasen (CRUD).

service/ – FishService.java, logikken for oppretting, oppdatering og sletting.

controller/ – FishController.java, REST-API-et som frontend snakker med.

dto/ og mapper/ – DTO-er og mappere som sørger for ryddig dataflyt mellom API og database.

exception/ – fanger opp feil og returnerer forståelige svar til klienten.

Strukturen følger et klassisk lagdelt oppsett (model–service–controller). Det gjør koden ryddig, testbar og lett å utvide.


# Testing
Backend

JUnit for enhetstester.

Mockito for å mocke repository-laget og teste service-laget isolert.


Oppsummering

Applikasjonen er bygget i Spring Boot og React, med H2 som enkel database for lokal kjøring. Backend følger en lagdelt arkitektur, mens frontend er komponentbasert. Testing er gjort både på backend (JUnit/Mockito) og frontend (Jest/RTL) for å sikre at både logikk og brukerflyt fungerer som forventet.