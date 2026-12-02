__config() -> {
    'scope' -> 'global'
};

__on_player_message(p, message) -> (
    if(lower(message) == '!c',
        run('transfer ip_here_look 25565 ' + (p ~ 'name'));
        return('cancel');
    );
);
