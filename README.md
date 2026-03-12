# car-xml-server

`car-xml-server` yra demonstracinis Java serverio projektas, skirtas mokymosi tikslams. Jo paskirtis yra saugoti XML failus, pateikti jų sąrašą klientui ir perduoti pasirinktą XML įrašą per tinklą naudojant TCP ryšį.

Šis projektas nėra orientuotas į pilną gamybinę sistemą. Jis parengtas kaip akademinis demonstracinis darbas, skirtas parodyti XML perdavimą, darbą su tinklo jungtimis ir paprasto kliento-serverio modelio realizavimą Java aplinkoje.

## Projekto paskirtis

Pagrindinis projekto tikslas yra pademonstruoti:
- XML failų saugojimą serverio pusėje
- XML failų sąrašo pateikimą klientui
- konkretaus XML failo perdavimą klientui
- atnaujinto XML failo priėmimą iš kliento
- tinklinę komunikaciją tarp dviejų Java programų

Serveris šioje sistemoje atlieka XML perdavimo sluoksnio vaidmenį.

## Akademinis kontekstas

Projektas skirtas parodyti bazinius paskirstytų sistemų ir duomenų mainų principus. Serverio realizacijoje naudojamas `java.net.Socket` ir `java.net.ServerSocket`, todėl praktiškai atskleidžiama:
- kaip sukuriamas serverio klausymasis nurodytame prievade
- kaip priimami kliento prisijungimai
- kaip perduodamos tekstinės komandos ir XML baitų srautas
- kaip organizuojamas paprastas taikomojo lygmens protokolas

Šis sprendimas leidžia aiškiai susieti teorinius XML, tinklo ryšio ir duomenų mainų principus su praktiniu įgyvendinimu.

## Tinklo realizacija

Serverio komunikacija pagrįsta Java standartinės bibliotekos klasėmis:
- `java.net.ServerSocket`
- `java.net.Socket`

`ServerSocket` naudojamas serverio paleidimui ir klientų prisijungimų laukimui, o `Socket` naudojamas konkretaus kliento užklausos apdorojimui bei duomenų apsikeitimui.

Tokiu būdu serveris gali:
- priimti kliento komandą
- identifikuoti, kokia operacija prašoma
- grąžinti XML įrašų sąrašą
- perduoti konkretų XML failą
- priimti iš kliento atsiųstą XML turinį

## Naudojamos komandos

Serveris klauso `5000` prievado ir palaiko šias komandas:
- `GET_XML`
- `GET_XML <name>`
- `SEND_XML <name>`

## Komandų paaiškinimas

- `GET_XML` grąžina visų serveryje esančių XML įrašų sąrašą
- `GET_XML <name>` grąžina konkretų XML failą pagal jo pavadinimą
- `SEND_XML <name>` priima iš kliento XML duomenis ir išsaugo juos serveryje

## Projekto vieta bendroje sistemoje

Šis serveris yra viena bendros demonstracinės sistemos dalis. Visa sistema leidžia parodyti:
- XML saugojimą ir perdavimą serverio pusėje
- XML gavimą kliento pusėje
- JAXB konvertaciją iš XML į POJO
- POJO redagavimą vartotojo sąsajoje
- XML validavimą pagal XSD
- POJO įrašymą į H2 kliento pusėje
- atnaujinto XML išsiuntimą atgal serveriui

## Naudojamos technologijos

- Java 21
- Maven
- `java.net.ServerSocket`
- `java.net.Socket`
- TCP ryšys

## Reikalavimai

Norint paleisti projektą reikia:
- Java JDK 21
- nustatyto `JAVA_HOME`
- Maven arba `mvnw`

## Paleidimas

Serverį paleiskite iš katalogo `car-xml-server`:

```powershell
./mvnw exec:java -Dexec.mainClass="lt.viko.eif.kskrebe.server.ServerMain"
```

Arba:

```powershell
./mvnw javafx:run
```

Jei `JAVA_HOME` nenustatytas:

```powershell
$env:JAVA_HOME='C:\Program Files\Java\jdk-21'
./mvnw javafx:run
```

## XML failų vieta

Serveris darbui naudoja katalogą:

```text
xml/
```

Šiame kataloge saugomi demonstraciniai įrašai, pvz.:
- `BMW.xml`
- `AUDI.xml`
- `SKODA.xml`

## Demonstraciniai duomenys

Numatyti keli pavyzdiniai automobiliai, kad klientas galėtų:
- gauti XML failų sąrašą
- pasirinkti konkretų įrašą
- parsisiųsti XML failą
- jį koreguoti kliento programoje
- išsiųsti atnaujintą XML atgal serveriui

## Pastabos

- Projektas skirtas mokymosi tikslams
- Tai demonstracinis XML perdavimo serveris
- Pagrindinis dėmesys skiriamas XML duomenų mainams ir tinklo komunikacijai
- Serveris nenaudoja H2, nes duomenų bazės dalis įgyvendinta kliento pusėje
- Atnaujinto XML įrašo pilnas priėmimas ir naudojimas bendrame demonstraciniame scenarijuje dar nėra laikomas galutinai užbaigtu funkcionalumu
- Esminė projekto dalis yra XML failų sąrašo pateikimas ir XML nuskaitymo perdavimo demonstravimas

## Autorystė

Projektas parengtas mokymosi ir demonstraciniams tikslams, siekiant parodyti XML duomenų perdavimą, darbą su `Socket` ryšiu ir bendrą XML technologijų taikymą Java programose.
