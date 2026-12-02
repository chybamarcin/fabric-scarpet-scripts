__config() -> {
    'scope' -> 'global'
};

__on_player_message(p, message) -> (
    if(lower(message) == '!c',
        run('transfer 77.45.24.26 25565 ' + (p ~ 'name'));
        return('cancel');
    );
);
