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

_get_objectives() -> (
    map(scoreboard(), 'objective', objective)
);

_show_current() -> (
    current = scoreboard_display('sidebar');
    if(current == null,
        print(format('y Brak wybranego scoreboarda')),
        print(format('g Aktualny scoreboard: ', 'y ' + current))
    )
);

_set_scoreboard(objective) -> (
    all_objectives = scoreboard();

    if(!all_objectives~objective,
        print(format('r Scoreboard ', 'y ' + objective, 'r  nie istnieje!'));
        print(format('w Dostępne scoreboard: ', 'y ' + join(', ', all_objectives)));
        return()
    );

    scoreboard_display('sidebar', objective);
    print(format('g Zmieniono scoreboard na: ', 'y ' + objective))
);
