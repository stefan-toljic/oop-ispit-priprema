# OOP - Priprema za ispit

## 21.12.2026

### Napredak

| Oblast | Pokrivenost |
|---|---:|
| Osnove Jave | 100% |
| Kontrola toka | 90% |
| Klase i objekti | 30% |
| Izuzeci i validacija | 60% |
| GUI | 40% |
| Ostale oblasti | 0% |

### Ukupna pokrivenost - 30%

```text
██████░░░░░░░░░░░░░░ 30%
```

### Rezultati dana

- ✅ Validacija unosa
- ✅ GUI kalkulator
- ✅ Konvertor temperature
- 🟡 Samostalnost
- 🔴 Brzina programiranja

### Sledeci koraci

- Samostalni GUI zadatak
- Klase i objekti

## 22.12.2026.

### Pokrivenost gradiva

| Oblast | Pokrivenost |
|---|---:|
| Osnove Jave | 100% |
| Kontrola toka | 95% |
| Klase i objekti | 40% |
| Nizovi | 0% |
| Stringovi i liste | 15% |
| Nasljeđivanje | 15% |
| Apstrakcija i interfejsi | 15% |
| Izuzeci i validacija | 75% |
| Rad sa fajlovima | 0% |
| GUI | 65% |

### Ukupan napredak

```text
████████░░░░░░░░░░░░ 42%
```

### Rezultati dana

| Zadatak | Prvi pokušaj |
|---|---:|
| Kalkulator popusta | 65% |
| Evidencija studenata | 90% |
| Potrošnja goriva | 100% |

### Sljedeći koraci

- Klase i objekti
- Enkapsulacija
- Povezivanje GUI-a sa OOP logikom

## 23-26.12.2026.

**Period:** 23–26.12.2026. (do jutra 26.12.)  

### Ukupan napredak

```text
26.12. ujutro   ██████████░░░░░░░░░░  ≈48%
```

Najveći napredak ostvario sam u pisanju modela i kratkih test svita. Za model sa pet atributa i test klasu trebalo mi je oko **21–22 minuta**. Završne dopune i pokretanje testova još treba uključiti u mjerenje.

### Šta sam uradio

| Datum | Rad | Rezultat |
|---|---|---|
| **23.12.** | Kalkulator goriva i model `Student` | Izdvojio sam validaciju u GUI-u i prešao na `getSource()`. U modelu sam dodao privatne atribute, validaciju kroz settere i metode za ocjenu i prolaznost. |
| **24.12.** | Testiranje klase `Student` | Uvježbao sam AAA, pozitivne testove, očekivane izuzetke i očuvanje stanja. Punu svitu od 78 provjera sveo sam na **18 ispitnih provjera**. |
| **25.12.** | `Proizvod` i `ProizvodTest` | Napisao sam model i svih **13 traženih provjera**, uključujući nultu količinu, dostupnost i odbijanje neispravnih unosa. |
| **26.12.** | `Vozilo` i `VoziloTest` | Prvi pokušaj trajao je **oko 21 min**. Nakon dopuna konzola je potvrdila **18/18 `PASS`**. |
| **26.12.** | `Ulaznica` i `UlaznicaTest` | Za **21:22** napisao sam model i svih **18 provjera**. Preostalo je provjeriti uklanjanje razmaka u testu šifre, doraditi redosljed računanja popusta i pokrenuti završnu verziju. |

### Pokrivenost gradiva

| Oblast | 22.12. | 26.12. ujutro | Promjena |
|---|---:|---:|---:|
| Osnove Jave | 100% | 100% | — |
| Kontrola toka | 95% | 95% | — |
| Klase i objekti | 40% | **75%** | **+35 p. b.** |
| Nizovi | 0% | 0% | — |
| Stringovi i liste | 15% | **25%** | **+10 p. b.** |
| Nasljeđivanje | 15% | 15% | — |
| Apstrakcija i interfejsi | 15% | 15% | — |
| Izuzeci, validacija i osnovno testiranje | 75% | **85%** | **+10 p. b.** |
| Rad sa fajlovima | 0% | 0% | — |
| GUI | 65% | 65% | — |
| **Ukupno** | **≈42%** | **≈48%** | **+5,5 p. b.** |

*Pokrivenost je okvirna procjena. Ukupna vrijednost je prosjek deset oblasti. Promjene su izražene u procentnim bodovima i računaju se prije zaokruživanja.*

## 27.12.2026.

**Stanje nakon zavrsenog zadatka `Seminar1`**  
**Ispit 20.01.2027. | 80 minuta | Potrebno 62,5/70 | Cilj pripreme 70/70**

### Ukupan napredak

```text
27.12.          ███████████░░░░░░░░░  oko 54%
```

Najveca promjena je sto sada mogu samostalno povezati model, test klasu i funkcionalan Swing GUI. Pokrivenost je okvirna procjena, izracunata kao prosjek istih deset oblasti iz prethodnih izvjestaja.

### Pokrivenost gradiva

| Oblast | 22.12. | 26.12. ujutro | Sada | Sta sam uvjezbao |
|---|---:|---:|---:|---|
| Osnove Jave | 100% | 100% | 100% | Tipovi, operatori, konverzije i rad s unosom. |
| Kontrola toka | 95% | 95% | 95% | Uslovi, petlje, `switch`, `break` i ponovni unos. |
| Klase i objekti | 40% | 75% | **85%** | Enkapsulacija, konstruktori, getteri i setteri, validacija i metode modela. |
| Nizovi | 0% | 0% | **10%** | Niz rijeci dobijen sa `split()` i niz Swing polja za resetovanje. Pretraga niza objekata predstoji. |
| Stringovi i liste | 15% | 25% | **45%** | Uklanjanje razmaka, zamjena znakova, razdvajanje po zarezu, pretraga cijelog pojma i dva formata ispisa. |
| Nasljedjivanje | 15% | 15% | 15% | Koristio sam `extends JFrame`. Hijerarhiju vlastitih modela tek treba uvjezbati. |
| Apstrakcija i interfejsi | 15% | 15% | 15% | Koristio sam `ActionListener` i `Runnable`. Apstraktne metode u modelu tek predstoje. |
| Izuzeci, validacija i osnovno testiranje | 75% | 85% | **90%** | Parsiranje, validacija u modelu, `try/catch`, ocekivani izuzeci i kratke `PASS/FAIL` provjere. |
| Rad sa fajlovima | 0% | 0% | 0% | Citanje i pisanje podataka iz Java aplikacije tek predstoje. |
| GUI | 65% | 65% | **85%** | Paneli, rasporedi, `ButtonGroup`, listeneri, dijalozi, resetovanje i zatvaranje forme. Model i prikaz su povezani. |
| **Ukupno** | **oko 42%** | **oko 48%** | **oko 54%** | |

### Rezultati vjezbi

| Vjezba | Rezultat |
|---|---|
| Swing osnove | Kalkulator, konvertor temperature, kalkulator popusta, evidencija studenata i kalkulator potrosnje goriva. |
| `Student` i `Proizvod` | Uvjezbao sam AAA, ispravne i neispravne unose, granicne vrijednosti i kratku test svitu. |
| `Vozilo`, `Ulaznica` i `Rezervacija` | Modeli sa pet atributa, formatiranje teksta i testiranje metoda. `Vozilo` i `Rezervacija` imaju po **18/18 PASS**. |
| `Radionica3` | Sest atributa, pretraga i dva formata. Prva verzija za **19:33**, nakon dopuna **18/18 PASS**. |
| `Seminar` | Sedam atributa sa pretragom i formatiranjem. Prva verzija za **21:26**, nakon dopune **20/20 PASS**. |
| **`Seminar1` + `Seminar1Test` + `Seminar1View`** | **35:13 do prve verzije bez gledanja i pomoci**. Nakon ispravki **20/20 PASS** i potvrdena rucna provjera oba stila, gresaka pri unosu, ponistavanja i izlaza. Ukupno vrijeme je procijenjeno na **40-45 min**. |

### Koliko sam blizu ispitnom zadatku

Procjena je **oko dvije trecine zahtjeva prikazanih na fotografijama ispita**. Sljedeci koraci su apstraktna osnovna klasa i izvedena klasa, pretraga kroz niz objekata, zajednicki `static` koeficijent, obracun po autoru i `toString()`. Nakon toga slijede rad sa fajlovima i kompletna simulacija od **80 minuta**. Bodove mogu procijeniti nakon simulacije.
