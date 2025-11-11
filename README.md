# fabric-scarpet-scripts

Kolekcja skryptów Scarpet dla Fabric Minecraft.

## Skrypty

### Scoreboard Selector (`scoreboard_selector.sc`)

Pozwala graczom bez uprawnień OP zmieniać wyświetlany scoreboard z autouzupełnianiem nazw.

**Instalacja:**
1. Umieść plik `scoreboard_selector.sc` w folderze `scripts` w swoim świecie Minecraft
2. Załaduj skrypt komendą: `/script load scoreboard_selector`
3. (Opcjonalnie) Dodaj do autostartowania: `/script load scoreboard_selector global`

**Użycie:**
- `/sb` - Wyświetla aktualnie wybrany scoreboard
- `/sb <nazwa>` - Zmienia scoreboard na wybrany
  - Wpisz `/sb ` i naciśnij **TAB** aby zobaczyć dostępne scoreboard

**Przykład:**
```
/sb d[TAB] → /sb deathCount
/sb deathCount
```

**Funkcje:**
- ✅ Autouzupełnianie nazw scoreboardów (TAB)
- ✅ Działa dla graczy bez OP
- ✅ Walidacja czy scoreboard istnieje
- ✅ Lista dostępnych scoreboardów przy błędzie