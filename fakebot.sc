__config() -> {
    'scope' -> 'global'
};

__on_start() -> (
    // Tworzy drużynę i ustawia jej ciemnozielony kolor przy starcie skryptu
    run('team add carpet_bots');
    run('team modify carpet_bots color dark_green');
);

__on_player_connects(player) -> (
    // Sprawdza, czy dołączający gracz to fake player z Carpet Moda
    if(player ~ 'player_type' == 'fake',
        run('team join carpet_bots ' + player ~ 'name')
    )
);
