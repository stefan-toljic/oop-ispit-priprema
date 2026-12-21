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