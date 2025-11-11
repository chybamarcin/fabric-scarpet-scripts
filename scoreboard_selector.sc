// Scoreboard Selector - Pozwala graczom bez OP zmieniać wyświetlany scoreboard
// Użycie: /sb <nazwa_scoreboard>

__config() -> {
    'commands' -> {
        'sb <objective>' -> '_set_scoreboard',
        'sb' -> '_show_current'
    },
    'arguments' -> {
        'objective' -> {
            'type' -> 'term',
            'suggester' -> _(args) -> _get_objectives()
        }
    },
    'scope' -> 'player'
};

// Pobiera listę wszystkich scoreboardów
_get_objectives() -> (
    map(scoreboard(), 'objective', objective)
);

// Wyświetla aktualnie wybrany scoreboard
_show_current() -> (
    current = scoreboard_display('sidebar');
    if(current == null,
        print(format('y Brak wybranego scoreboarda')),
        print(format('g Aktualny scoreboard: ', 'y ' + current))
    )
);

// Ustawia scoreboard dla gracza
_set_scoreboard(objective) -> (
    // Sprawdź czy scoreboard istnieje
    all_objectives = scoreboard();

    if(!all_objectives~objective,
        print(format('r Scoreboard ', 'y ' + objective, 'r  nie istnieje!'));
        print(format('w Dostępne scoreboard: ', 'y ' + join(', ', all_objectives)));
        return()
    );

    // Ustaw scoreboard na sidebar
    scoreboard_display('sidebar', objective);
    print(format('g Zmieniono scoreboard na: ', 'y ' + objective))
);
