# Teksto skaičiuoklė

MIPT praktikos darbas Nr. 2. Android programėlė suskaičiuoja įvesto teksto sakinius, žodžius, rašybos ženklus ir skaičius.

Ekrane rodomas pavadinimas yra **Teksto skaičiuoklė**. Projekto modulis vadinasi `CounterV202610191030`, paketas yra `com.example.counterv202610191030`, versija `1.0`.

## Pagrindinės funkcijos

- Skaičiuoja keturias metrikas ir parodo jas vienu metu.
- Tikrina, ar laukas nėra tuščias. Tuščias arba tik iš tarpų sudarytas tekstas neskaičiuojamas, o lauke parodomas pranešimas „Įveskite tekstą. Tuščias laukas neskaičiuojamas.“
- Generuoja testinius sakinius. Mygtukas paeiliui įrašo vieną iš keturių sakinių. Skaičiavimas prasideda tik paspaudus „Skaičiuoti“.
- Kaupia skaičiavimų istoriją veikiančiame seanse. Eilutės formatas: `„tekstas“ => sakiniai, žodžiai, rašybos ženklai, skaičiai`.
- Istoriją ir paskutinį rezultatą išlaiko pasukus ekraną. Į failą ar duomenų bazę istorija nerašoma.
- Sąsajos tekstai laikomi `strings.xml`, todėl juos galima lokalizuoti. Numatytoji kalba yra lietuvių.
- Skaičiavimas yra klasėje `TextAnalyzer`, atskirtoje nuo ekrano.

## Naudojimas

1. Atidarykite programėlę **Teksto skaičiuoklė**.
2. Įrašykite tekstą arba paspauskite **Generuoti testinį sakinį**.
3. Paspauskite **Skaičiuoti**.
4. Keturi skaičiai atsiranda kortelėje, o ta pati eilutė prisideda prie istorijos.
5. Jei tekstas ilgesnis už ekraną arba atidaryta klaviatūra, turinį galima paslinkti. Antraštė lieka vietoje.

Generuojami sakiniai, iš eilės:

1. `Labas rytas`
2. `Rugsėjo 1 prasidėjo karas. Liūdna`
3. `Kiek yra 12 obuolių ir 3 kriaušių? Puiku!`
4. `Šiandien graži diena`

Po ketvirto sakinio sąrašas prasideda iš naujo.

## Skaičiavimo taisyklės

Skaičiai istorijoje ir rezultatų kortelėje išdėstyti taip: sakiniai, žodžiai, rašybos ženklai, skaičiai.

| Metrika | Taisyklė |
|---|---|
| Sakiniai | Tekstas skaidomas pagal `.`, `!` ir `?`. Kiekviena netuščia dalis yra sakinys. Jei šių ženklų nėra, visas netuščias tekstas yra vienas sakinys. Keli ženklai iš eilės, pavyzdžiui `!!!`, sudaro vieną ribą. |
| Žodžiai | Tekstas skaidomas pagal tarpus, tabuliaciją ir eilučių lūžius. Žodis yra dalis, kurioje yra bent viena raidė. Grynas skaičius, pavyzdžiui `1`, žodžiu nelaikomas. Skyryba, prilipusi prie žodžio, atskiro žodžio nesukuria. |
| Rašybos ženklai | Skaičiuojami visi simboliai: raidės, tarpai, skyryba ir skaitmenys. Vienas Unikodo simbolis skaičiuojamas vieną kartą, taip pat ir jaustukas. |
| Skaičiai | Skaičius yra vientisa skaitmenų seka. `2026` yra vienas skaičius, `1 ir 2` yra du. |

Istorijos kabutės `„ “` yra tik rodymas. Jos į rašybos ženklų skaičių neįeina. Eilutės lūžis istorijoje rodomas tarpu, bet metrikos skaičiuojamos pagal pradinį tekstą.

## Pavyzdžiai

Rezultatai gauti paleidus projekto klasę `TextAnalyzer` su nurodytu tekstu, be išorinių kabučių.

| Tekstas | Sakiniai | Žodžiai | Rašybos ženklai | Skaičiai |
|---|---:|---:|---:|---:|
| Labas rytas | 1 | 2 | 11 | 0 |
| Rugsėjo 1 prasidėjo karas. Liūdna | 2 | 4 | 33 | 1 |
| Kiek yra 12 obuolių ir 3 kriaušių? Puiku! | 2 | 6 | 41 | 2 |
| Šiandien graži diena | 1 | 3 | 20 | 0 |

`Labas rytas` yra 5 raidės, tarpas ir 5 raidės, iš viso 11 simbolių. Žodžiai yra `Labas` ir `rytas`.

`Rugsėjo 1 prasidėjo karas. Liūdna` turi du sakinius, nes juos skiria taškas. Žodžiai yra `Rugsėjo`, `prasidėjo`, `karas` ir `Liūdna`. Skaitmuo `1` yra skaičius, ne žodis. Simbolių yra 33: `Rugsėjo` (7), tarpas, `1`, tarpas, `prasidėjo` (9), tarpas, `karas` (5), taškas, tarpas, `Liūdna` (6).

Trečiame sakinyje žodžiai yra `Kiek`, `yra`, `obuolių`, `ir`, `kriaušių` ir `Puiku`. Skaičiai yra `12` ir `3`.

Istorijoje pirmoji eilutė atrodo taip:

```text
„Labas rytas“ => 1, 2, 11, 0
```

## Technologijos

- Java 11
- Android SDK: `minSdk` 24, `targetSdk` 37, `compileSdk` 37
- Android Gradle Plugin 9.4.1
- Gradle 9.6.0
- AndroidX AppCompat 1.8.0
- Material Components 1.14.0, Material 3 tema
- Sąsaja aprašyta XML failuose. Ekranas sudarytas iš `ScrollView`, `TextInputLayout` ir Material kortelių
- JUnit 4.13.2 vienetiniams testams

Programėlės kodas parašytas Java kalba. Atskiro Kotlin kodo projekte nėra.

## Projekto struktūra

```text
WordCounter/
├── app/
│   ├── src/main/java/com/example/counterv202610191030/
│   │   ├── MainActivity.java      Ekranas, istorija ir tuščio lauko tikrinimas
│   │   └── TextAnalyzer.java      Keturių metrikų skaičiavimas
│   ├── src/main/res/
│   │   ├── layout/activity_main.xml
│   │   ├── layout/item_history.xml
│   │   └── values/strings.xml     Lietuviški sąsajos tekstai ir testiniai sakiniai
│   ├── src/test/java/.../TextAnalyzerTest.java
│   └── src/androidTest/java/.../ExampleInstrumentedTest.java
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

## Paleidimas per Android Studio

1. Android Studio pasirinkite **File → Open**.
2. Atidarykite projekto šaknį, kurioje yra `settings.gradle.kts`. Šiame kompiuteryje tai `C:\Users\DDDD\AndroidStudioProjects\WordCounter`.
3. Palaukite, kol baigsis Gradle sinchronizacija.
4. Pasirinkite emuliatorių arba prijungtą telefoną.
5. Paspauskite **Run**.

Įrenginio programų sąraše programėlė vadinasi **Teksto skaičiuoklė**.

## Automatiniai testai

Vienetiniai testai yra klasėje `TextAnalyzerTest`. Jie vykdomi kompiuteryje, be emuliatoriaus, ir tikrina visas keturias metrikas: oficialius pavyzdžius, tuščią tekstą, tarpus, eilučių lūžius, lietuviškas raides, jaustuką, dešimtainius skaičius ir istorijos vienos eilutės formatą.

Windows komanda projekto šaknyje:

```bat
gradlew.bat testDebugUnitTest
```

Paskutinis šios komandos paleidimas baigėsi sėkmingai: **27 testai, 0 klaidų, 0 praleistų**.

`ExampleInstrumentedTest` yra atskiras testas įrenginiui. Jis patikrina, ar programos paketas yra `com.example.counterv202610191030`. Į nurodytą 27 testų rezultatą jis neįeina.

## Code Review patobulinimai

Peržiūros metu pataisyti du dalykai.

1. **Slenkamas ekranas.** Turinys po antrašte įdėtas į `ScrollView`. Anksčiau aukštis buvo fiksuotas, todėl atidarius klaviatūrą istorija ir apatiniai mygtukai galėjo netilpti į langą. Dabar lauką, mygtukus, rezultatus ir istoriją galima paslinkti.
2. **Istorijos eilutės ilgis.** Kiekvienas eilutės lūžio ženklas istorijoje keičiamas vienu tarpu. Anksčiau `\r\n` virsdavo vienu tarpu, todėl rodomas tekstas būdavo trumpesnis už suskaičiuotą simbolių skaičių. Dabar `Labas`, po jo `\r\n`, po jo `rytas` istorijoje rodoma kaip `Labas  rytas`, o rašybos ženklų lieka 12.

Skaičiavimo taisyklės per šiuos pataisymus nepasikeitė.

## Žinomi apribojimai

- Sakinio pabaiga yra tik `.`, `!` ir `?`. Santrumpos skaidomos, todėl `t. y. taip` yra trys sakiniai, o `2026 m. sukanka 12 metų.` yra du sakiniai, trys žodžiai, 24 simboliai ir du skaičiai.
- `1.5` yra du sakiniai ir du skaičiai, nes taškas kartu yra ir sakinio riba. `1,5` yra vienas sakinys ir du skaičiai.
- `15min` yra vienas žodis ir vienas skaičius.
- `labas-rytas` yra vienas žodis, nes jame nėra tarpo.
- Nelaužomas tarpas `\u00A0` žodžių neatskiria. Jis įskaičiuojamas į simbolius.
- Tik iš skyrybos sudarytas tekstas, pavyzdžiui `.` arba `!!!`, turi nulį sakinių. Tarpų juosta iki skaičiavimo nepraleidžiama, nes programa ją laiko tuščiu lauku.
- Uždarius programėlę iš naujausių programų sąrašo istorija neišlieka. Ji nėra saugoma diske.
