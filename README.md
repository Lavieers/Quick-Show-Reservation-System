
# Quick Show Reservation System

## Opis projektu
Quick Show Reservation System to aplikacja umożliwiająca użytkownikom zarządzanie rezerwacjami miejsc w teatrze. Użytkownicy mogą tworzyć konta, logować się, przeglądać dostępne spektakle, wybierać miejsca oraz dokonywać rezerwacji. System oferuje intuicyjny interfejs oraz wiele przydatnych funkcji.

## Funkcjonalności
- Rejestracja i logowanie użytkowników.
- Przegląd repertuaru teatru.
- Wybór miejsc w teatrze.
- Tworzenie i zarządzanie rezerwacjami.
- Usuwanie rezerwacji.
- Intuicyjny interfejs użytkownika (FXML, CSS).

## Wymagania
- **Java** 21 lub nowsza.
- **Maven** do budowania projektu.
- Opcjonalnie: IntelliJ IDEA jako środowisko developerskie.

## Struktura projektu

Główne katalogi

- **src/main/java/pl/kul/quick_show_reservation_system – Kod źródłowy aplikacji**
  - `HelloApplication.java` - klasa główna uruchamiająca aplikację.
  - **controller** - kontrolery obsługujące logikę interfejsu użytkownika (np. logowanie, rejestracja).
  - **model** - klasy modelowe dla danych (np. użytkownicy, rezerwacje).
  - **service** - logika biznesowa projektu (np. obsługa rezerwacji).
  - **utils** - narzędzia pomocnicze (np. zarządzanie scenami).
  - **repertuar** – pakiet odpowiedzialny za zarządzanie repertuarem wydarzeń (np. wyświetlanie listy spektakli).

- **src/main/resources**-Zasoby aplikacji.
  - **images** - pliki graficzne (np. logo aplikacji).
  - **pl.kul.quick_show_reservation_system.view** - widoki FXML i plik stylów CSS.

---

## Przykłady działania aplikacji
Poniżej przedstawiono kilka ekranów aplikacji:

### Ekran startowy
![ekran_startowy](docs/assets/ekran_startowy.png)

Nowi użytkownicy mogą utworzyć konto korzystając z opcji „Zarejestruj się”, natomiast powracający użytkownicy mogą się zalogować, podając swoją nazwę użytkownika i hasło.

### Okno Rejestracji
![okno_rejestracji](docs/assets/okno_rejestracji.png)

### Potwierzenie Rejestracji
![okno_potwierdzenie_rezerwacji](docs/assets/okno_potwierdzenie_rejestracji.png)

### Okno logowania
![okno_logowania](docs/assets/okno_logowania.png)

### Ekran Główny
![ekran_glowny](docs/assets/ekran_glowny.png)

Okno główne z wyborem funkcji.

### Repertuar
![okno_repertuar](docs/assets/okno_repertuar.png)

Okno ukazujące spektakle.

### Rezerwacja miejsca
![okno_rezerwacji](docs/assets/okno_rezerwacji.png)

Okno z widokiem sali teatralnej i możliwością zarezerwowania miejsca.Po kliknięciu na wybrane miejsce mamy możliwość rezerwacji.

### Potwierzenie Rezerwacji Miejsca
![okno_potwierdzenie_rezerwacji](docs/assets/okno_potwierdzenie_rezerwacji.png)

Po wybraniu miejsca ukazuje się okno z potwierzeniem.

### Status Rezerwacji
![okno_status_rezerwacji](docs/assets/okno_status_rezerwacji.png)

Okno ukazujące aktywne rezerwacje. Użytkownik ma możliwość usunięcia rezerwacji.

### Potwierzenie usunięcia rezerwacji
![okno_potwierdzenie_usuniecia_rezerwacji](docs/assets/okno_potwierdzenie_usuniecia_rezerwacji.png)

### Informacje o teatrze
![okno_info_o_teatrze](docs/assets/okno_info_o_teatrze.png)

Okienko z ogólnymi informacjami o teatrze.

## Autorzy
Autorami projektu są Kinga Łopata, Amelia Kucharz, Piotr Kula. ✌
