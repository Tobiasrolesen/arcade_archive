Klassernes formål:

- ArcadeGame
ArcadeGame har til formål at være systemets kerne. Det er her vi har vores modeller, med intern domæneregler (fx moms på varer).

· IArcadeGameRepository
IArcadeGameRepository er vores Interface som sikre rigige metoder i vores database lag. Det er vigtigt så vi ikke glemmer essentially metoder

· ArcadeGameService
ArcadeGameService har til formål at være systemets validering og kobler mellem vores controller (USER lag) og vores db (EXTERNAL INTERFACES)

· JdbcArcadeGameRepository
JDBCArcadeGameRepository har til formål at være systemets DB forbindelse. Det er her vi laver forespørgerelser til databasen.

· ArcadeGameController
ArcadeGameController har til formål at være vores kommunikator fra vores UI. Der kaldes metoder i controlleren som behandler handlinger i UI. ALTID løs kobling