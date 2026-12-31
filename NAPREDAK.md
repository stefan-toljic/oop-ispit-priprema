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

## 28.12.2026.

1. **Povezao sam model, test i Swing formu za 36:58.** Provjerio sam sva tri dugmeta i dobio 20/20 PASS. Vrijeme se odnosi na verziju prije uvodjenja nasljedjivanja.
2. **Podijelio sam sedam atributa na 4 + 3.** Konstruktor klase `Seminar` poziva `super(...)`. Test i GUI prilagodio sam novom redosljedu argumenata.
3. **Uveo sam apstrakciju i polimorfizam.** Uvjezbao sam `abstract`, `@Override`, upcasting i downcasting. Razlikujem tip reference od stvarnog tipa objekta.
4. **Popunio sam niz od tri dogadjaja.** Pretraga za `Java` pronasla je prvi i treci seminar i preskocila `JavaScript`. Pri pisanju metode `pretrazi()` uocio sam zasto niz treba alocirati prije resetovanja brojaca. Slijedi provjera povratnog niza.
5. **Dodao sam zajednicki koeficijent, `toString()` i obracun po predavacu.** Testirao sam prvog, posljednjeg i srednje predavace, nepoznato ime, razmake, velicinu slova i prazan unos.

### Ukupan napredak

Procjena je **oko dvije trecine zahtjeva prikazanih na fotografijama ispita**. Sljedeci koraci su apstraktna osnovna klasa i izvedena klasa, pretraga kroz niz objekata, zajednicki `static` koeficijent, obracun po autoru i `toString()`. Nakon toga slijede rad sa fajlovima i kompletna simulacija od **80 minuta**. Bodove mogu procijeniti nakon simulacije.

```text
28.12.          █████████████░░░░░░░  66%
```

**+12 procentnih poena od 27.12. | +24 od 22.12.**

Najveci pomak napravio sam kada sam podijelio model na apstraktnu klasu `Dogadjaj` i izvedenu klasu `Seminar`. Sada mogu da obradjujem seminare kroz niz referenci baznog tipa i pozivam metode koje implementira izvedena klasa.

### Pokrivenost gradiva

| Oblast | 27.12. | 28.12. | Pomak u procentnim poenima |
|---|---:|---:|---:|
| Osnove Jave | 100% | 100% | 0 |
| Kontrola toka | 95% | 95% | 0 |
| Klase i objekti | 85% | 90% | +5 |
| Nizovi | 10% | 40% | +30 |
| Stringovi i liste | 45% | 50% | +5 |
| Nasljedjivanje | 15% | 60% | +45 |
| Apstrakcija i interfejsi | 15% | 50% | +35 |
| Izuzeci, validacija i osnovno testiranje | 90% | 90% | 0 |
| Rad sa fajlovima | 0% | 0% | 0 |
| GUI | 85% | 85% | 0 |
| **Ukupno** | **54%** | **66%** | **+12** |

Procenti su okvirne procjene uvjezbanosti. Svaka od deset oblasti ima jednaku tezinu. Za procjenu ispitnih bodova potrebna je kompletna simulacija pod vremenskim ogranicenjem.

### Rezultati testiranja

| Cjelina | 27.12. | 28.12. |
|---|---:|---:|
| Konstruktor | 7/7 | 7/7 |
| Pretraga rijeci i formatiranje | 6/6 | 6/6 |
| Izuzeci konstruktora | 7/7 | 7/7 |
| Zajednicki koeficijent | - | 5/5 |
| `toString()` | - | 1/1 |
| Obracun po predavacu | - | 7/7 |
| **Ukupno** | **20/20** | **33/33** |

**Pouka za ispit.** Jednom je svih 20 provjera proslo jer je test instancirao staru klasu. Prije pokretanja provjeravam naziv klase u svakom `new`, redosljed argumenata i podudaranje oznaka u `String.format()` sa argumentima.

### Sljedeci koraci

- [ ] Testirati `pretrazi()` sa dva pogotka, bez pogodaka, sa praznim nizom, sa `null` elementom i sa nevalidnim argumentima. Provjeriti duzinu i redosljed rezultata.
- [ ] Uraditi iz praznog projekta varijantu sa osam instancnih atributa, nasljedjivanjem, testovima i GUI-em. Mjeriti vrijeme do posljednje provjere.
- [ ] Uvjezbati `ArrayList` i citanje i pisanje fajlova.
- [ ] Uraditi kompletnu simulaciju od 80 minuta i evidentirati vrijeme po cjelinama.

## 29.12.2026.

**Ispit 20.01.2027. | 80 minuta | Potrebno 62,5/70 | Cilj pripreme 70/70**

U drugom pokusaju zavrsio sam poznati zadatak sa sedam atributa za **55:15** i dobio **41/41 PASS**. Do tog rezultata stigao sam **10:03 brze** nego u prvom pokusaju. Oba vremena zabiljezio sam prije posljednjih ispravki.

### Ukupan napredak

```text
29.12.          ██████████████░░░░░░  70%
```

### Pokrivenost gradiva

| Oblast | 28.12. | 29.12. | Pomak u procentnim poenima |
|---|---:|---:|---:|
| Osnove Jave | 100% | 100% | 0 |
| Kontrola toka | 95% | 95% | 0 |
| Klase i objekti | 90% | 90% | 0 |
| Nizovi | 40% | **65%** | +25 |
| Stringovi i liste | 50% | **65%** | +15 |
| Nasljedjivanje | 60% | 60% | 0 |
| Apstrakcija i interfejsi | 50% | 50% | 0 |
| Izuzeci, validacija i osnovno testiranje | 90% | 90% | 0 |
| Rad sa fajlovima | 0% | 0% | 0 |
| GUI | 85% | 85% | 0 |
| **Ukupno** | **66%** | **70%** | **+4** |

Ukupna procjena je prosjek deset jednako ponderisanih oblasti. Pomak sam pripisao nizovima i listama na osnovu implementacije i testiranja pretrage. Procjenu ispitnih bodova ostavljam za simulaciju sa nepoznatim zadatkom.

### Sta sam uvjezbao

- **Samostalna izrada od nule.** U paketu `d29_12_2026` ponovo sam povezao apstraktnu klasu, izvedenu klasu, testove i Swing formu. Prvi prolazak bio je bez stoperice.
- **Pretraga niza objekata.** Implementirao sam prebrojavanje i popunjavanje u dva prolaska. U testovima sam preko `==` provjerio da rezultat sadrzi iste objekte u istom redosljedu.
- **ArrayList.** U mjerenim pokusajima sam jednim prolaskom kroz ulazni niz dodavao pogotke u listu i pomocu `toArray()` vracao niz tacne duzine.
- **Preopterecenje metoda.** U Eclipse-u sam provjerio da promjena samo povratnog tipa nije dovoljna za overloading.

### Testna svita

| Cjelina | Uspjesne provjere u drugom pokusaju |
|---|---:|
| Konstruktor | 7/7 |
| Izuzeci konstruktora | 7/7 |
| Kljucne rijeci, formatiranje i `toString()` | 7/7 |
| Staticki koeficijent | 5/5 |
| Obracun po predavacu | 7/7 |
| Pretraga niza | 8/8 |
| **Ukupno** | **41/41** |

Osam novih provjera pokriva broj pogodaka, identitet i redosljed dva rezultata, izostanak pogodaka, prazan niz i tri nevalidna argumenta. Ulaz sadrzi i `null` element. Pretraga za `" java "` mora pronaci `Java` i preskociti `JavaScript`.

### Sljedeci cilj

- [ ] Rijesiti nepoznat zadatak sa osam instancnih atributa (4 + 4) i jednim statickim atributom.
- [ ] Ciljati 70 minuta, uz ogranicenje od 80 minuta. Ukljuciti citanje, provjeru GUI-a i sve ispravke.
- [ ] Zabiljeziti prolazno vrijeme nakon svake klase i zavrsno vrijeme nakon posljednje provjere.
- [ ] Uvjezbati citanje i pisanje fajlova.

## 30.12.2026.

**Ispit 20.01.2027. | 80 minuta | Potrebno 62,5/70 | Cilj pripreme 70/70**

Prvi put sam radio sa stampane postavke bez detaljne liste koraka. Izlozbu sam zavrsio za **68:16,89**. Na prvom pokusaju ostalo mi je **11:43,11** za pregled. Sva tri danasnja mjerenja sa osam atributa zavrsio sam za manje od 70 minuta.

### Ukupan napredak

```text
30.12.          ██████████████░░░░░░  72%
```

Procijenjena pokrivenost porasla je za **2 procentna poena** od [29.12.](OOP-Napredak-29-12-2026.md) i za **30 procentnih poena** od 22.12. Koristim prosjek deset jednako ponderisanih oblasti. Procjene su okvirne i ne predvidjaju broj bodova na ispitu.

### Pokrivenost gradiva

| Oblast | 29.12. | 30.12. | Pomak u procentnim poenima |
|---|---:|---:|---:|
| Osnove Jave | 100% | 100% | 0 |
| Kontrola toka | 95% | 95% | 0 |
| Klase i objekti | 90% | 90% | 0 |
| Nizovi | 65% | 65% | 0 |
| Stringovi i liste | 65% | **75%** | +10 |
| Nasljedjivanje | 60% | 60% | 0 |
| Apstrakcija i interfejsi | 50% | 50% | 0 |
| Izuzeci, validacija i osnovno testiranje | 90% | **95%** | +5 |
| Rad sa fajlovima | 0% | 0% | 0 |
| GUI | 85% | **90%** | +5 |
| **Ukupno** | **70%** | **72%** | **+2** |

### Rezultati prije naknadnih ispravki

| Zadatak | Vrijeme | Rezerva do 80 min | Proslo / napisano |
|---|---:|---:|---:|
| [Projekcija](Java-Simulacija-3-Projekcija.pdf) | 62:22,86 | 17:37,14 | 43/43 |
| [Izlozba, prvi pokusaj](REVIEW-Izlozba-30-12-2026.pdf) | 68:16,89 | 11:43,11 | 41/41 |
| [Izlozba, ponavljanje](REVIEW-Izlozba-Pokusaj-2-30-12-2026.pdf) | 65:15,57 | 14:44,43 | 42/42 |

Za procjenu samostalnog rada na [stampanoj postavci](Java-Simulacija-4-Izlozba.pdf) racunam samo prvi pokusaj. Nezvanicna procjena je **36-39/40** za prikazana tri zadatka. Ponavljanje je bilo **3:01,32 brze** na vec poznatom zadatku.

### Sta sam uvjezbao

- **Stringovi i regex.** Pratio sam kako `split(",", -1)` cuva praznog autora na kraju, kako `trim()` uklanja okolne razmake i kako `split("\\s+")` grupise razmake. Za provjeru rijeci koristio sam `[a-zA-Z]+`. Taj obrazac prihvata samo engleska slova.
- **Validacija.** Provjerio sam svakog autora prije dodjele atributu. Razdvojio sam provjeru broja rijeci od provjere karaktera.
- **Swing.** Prema slici sam podesio sirinu dugmadi, naslov dijaloga i vracanje na Stil 2. Na ponavljanju je GUI pregledan kroz kod.
- **Primjena poznatih pravila.** Prilagodio sam obracun koeficijenta razlicitim pravilima za glumce i autore. U oba zadatka sam povezao apstraktnu klasu, izvedenu klasu, testove i GUI.

### Sta jos treba popraviti

1. Prije kucanja podvuci tacne nazive iz postavke. Provjeriti da li granice za godinu imaju smisla za zadatak.
2. Za svaki negativan test unijeti samo jednu gresku. Koristiti `"Ana Anic, Marko"` i `"Ana Anic, Marko Markovic123"` bez zavrsnog zareza. Inace i prazan autor moze izazvati ocekivani izuzetak.
3. Na kraju testa vratiti staticki koeficijent na 1.0 i provjeriti ga. Na ponavljanju sam napisao 42 od 43 planirane provjere.
4. Na novoj postavci ostaviti 10 minuta za pregled. U vrijeme ukljuciti posljednje pokretanje testova i rucnu provjeru forme.

**Sljedeci korak:** nova stampana postavka bez pomoci. Cilj je zavrsiti izradu do 70. minuta i predati provjereno rjesenje do 80. minuta. Prva potpuno neobradjena oblast ostaje rad sa fajlovima.

## 31.12.2026.

**Ispit 20.01.2027. | 20 dana do ispita | Simulacije od 80 minuta | Cilj za A 62,5/70**

Zavrsio sam **tri od cetiri planirane simulacije** sa osam atributa, punom test klasom i Swing formom. Sve tri sam zavrsio unutar 80 minuta. Na Zborniku sam u odnosu na Sajam dobio **6:10 vise za pregled**.

### Prvi pokusaji

| Zadatak i REVIEW | Vrijeme | Rezerva | Proslo / napisano | Procjena |
|---|---:|---:|---:|---:|
| [Simpozijum](REVIEW-Simpozijum-31-12-2026.pdf) | ~64:00 | ~16:00 | 41/43 | 36-38/40 |
| [Sajam](REVIEW-Sajam-31-12-2026.pdf) | 78:37 | 01:23 | 44/45 | 35-37/40 |
| [Zbornik](REVIEW-Zbornik-31-12-2026.pdf) | 72:27 | 07:33 | 45/45 | 35-37/40 |
| **Prosjek / zbir testova** | **~71:41** | **~08:19** | **130/133** | **35,3-37,3/40** |

Na tri simulacije sam potrosio oko 3 h 35 min, bez uvodne vjezbe i kasnijih ispravki. Samo je na Simpozijumu ostalo planiranih 10 minuta za pregled. Procjene su nezvanicne i odnose se na zadatke od 40 poena. Trajanje integralnog ispita od 70 poena jos nije potvrdjeno.

### Sta je danas uspjelo

- **Samostalna validacija autora.** Svih 18 provjera je proslo, ukljucujuci tabulator, visestruke razmake, prazne autore i ocuvanje prethodne vrijednosti.
- **Pretraga po dva kriterijuma.** Na Sajmu sam trazio bar jednu od dvije tehnologije. Na Zborniku sam zahtijevao i oblast i godinu. Ukljucio sam tekst sa dobrom oblasti i pogresnom godinom.
- **Swing.** Na Sajmu i Zborniku programski su provjerena oba stila, poruke o greskama, ponistavanje i izlaz. Oba GUI-a su dobila procjenu 15/15. GUI Simpozijuma pregledan je kroz kod.

### Sta su otkrile naknadne provjere

| Zadatak | Glavni propust prvog pokusaja | Posljednja provjera |
|---|---|---|
| Simpozijum | Setter nije provjeravao pojedinacne autore. | 44/44. Ostalo je potvrditi naziv metode obracuna i donju granicu koeficijenta. |
| Sajam | Drugu polovinu koeficijenta dijelio sam ukupnim brojem inovatora. Test je ponovio istu gresku. | 45/45. Korisno je dodati provjeru eksponata koji koristi obje tehnologije. |
| Zbornik | Jedini autor, nepoznato ime, jednake strane, naknadna promjena raspona i zavrsni zarez. | 45/45 i sve dodatne granicne provjere prosle. |

Ovi rezultati ne mijenjaju ocjene prvih pokusaja. Na Zborniku je svih 45 testova proslo vec prvi put, ali dodatne provjere su otkrile propuste.

### Pokrivenost gradiva

[Izvjestaj od 30.12.](OOP-Napredak-30-12-2026.md) koristio je 10 oblasti i davao 72%. Poslije pregleda materijala prosirili smo mapu na 12 oblasti. Za poredjenje oba dana koristim tu prosirenu mapu.

| Oblast | 30.12. | 31.12. |
|---|---:|---:|
| Osnove Jave | 100% | 100% |
| Kontrola toka | 95% | 95% |
| Klase i objekti | 95% | 95% |
| Nizovi | 65% | **70%** |
| Stringovi i StringBuilder | 65% | **70%** |
| ArrayList i kolekcije | 40% | 40% |
| Nasljedjivanje | 65% | 65% |
| Apstrakcija i interfejsi | 50% | 50% |
| Izuzeci i validacija | 90% | 90% |
| GUI | 70% | **75%** |
| Rad sa fajlovima | 0% | 0% |
| Datum i vrijeme | 0% | 0% |
| **Prosjek** | **61,25%** | **62,50%** |

Okvirni pomak od **1,25 procentnih poena** pripisujem pretrazi nizova po dva kriterijuma, radu sa stringovima i provjerenom ponasanju Swing formi. Za spremnost za ispit vise mi znace vrijeme i propusti prvog pokusaja.

### Plan za 01.01.2027.

[Festival - simulacija 6, PDF za stampu](Java-Simulacija-6-Festival.pdf). Zadrzavam punu test klasu i isti obim zadatka. Fajlove ostavljam za poslije ove cjeline.

Cilj je imati funkcionalno rjesenje do 70. minuta i zavrsiti pregled do 80. minuta.

1. Na papiru izracunati ocekivani rezultat za svaku razlicitu granu obracuna.
2. Provjeriti granice i slucaj kada lista ima jednog clana, a trazeno ime ne postoji.
3. U svakom negativnom testu ostaviti samo jedan nevalidan argument.
4. Uporediti nazive sa postavkom, pregledati konzolu i isprobati oba stila i sva dugmad.