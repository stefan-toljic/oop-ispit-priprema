</> Markdown

# Validacija unosa

```mermaid
flowchart TD
	A([Pocetak]) --> B[/Unos podataka/]
	B --> C[Parsiranje]
	C -->|Uspjesno| D{Validan podatak}
	C -->|Izuzetak| E[Obrada greske]
	D -->|Ne| E
	E --> B
	D -->|Da| F[Obrada podataka]
	F --> G[/Ispis rezultata/]
	G --> H([Kraj])
```

# Algoritam izrade zadataka

```mermaid
flowchart TD
	A([Pocetak]) --> B[Samostalni rad]
	B --> C[Testiranje koda]
	C --> D[Analiza gresaka]
	D --> E[Mapiranje toka]
	E --> F[Rad iz praznog fajla]
	F --> G{Zadatak savladan?}
	G -->|Ne| B
	G -->|Da| H[Ucenje novih stvari]
	H --> I([Sledeci zadatak])
```

Savladan zadatak podrazumijeva:
*	zadovoljavajuću brzinu
*	ispravno rješenje
*	razumijevanje
*	samostalnost