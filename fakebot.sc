__config() -> {
    'scope' -> 'global'
};

__on_start() -> (
    run('team add carpet_bots');
    run('team modify carpet_bots color dark_green');
    run('fakebot by marcin zaladowany');
);


__on_player_connects(player) -> (
    if(player ~ 'player_type' == 'fake',
        run('team join carpet_bots ' + player ~ 'name')
        run('say BOT>' + player ~ 'name')
    )
    else(
        run('team leave carpet_bots' + player ~ 'name')
    )
);
