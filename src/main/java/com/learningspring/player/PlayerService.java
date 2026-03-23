package com.learningspring.player;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class PlayerService {
    
    private final PlayerRepository playerRepository;

    @Autowired
    public PlayerService(PlayerRepository playerRespository){
        this.playerRepository = playerRespository;
    }

    public List<Player> getPlayers(){
        return playerRepository.findAll();
    }

    public List<Player> getPlayersFromTeam(String teamName){
        return playerRepository.findAll().stream()
            .filter(player -> teamName.equals(player.getTeam()))
            .collect(Collectors.toList());
    }

    public List<Player> getPlayersByName(String searchText){
        return playerRepository.findAll().stream()
            .filter(player -> player.getName().toLowerCase().contains(searchText.toLowerCase()))
            .collect(Collectors.toList());
    }

    public List<Player> getPlayerByPosition(String position){
        return playerRepository.findAll().stream()
        .filter(player -> player.getPos().toLowerCase().contains(position.toLowerCase()))
        .collect(Collectors.toList());
    }


    public List<Player> getPlayersByNation(String searchText){
        return playerRepository.findAll().stream()
        .filter(player -> player.getNation().toLowerCase().contains(searchText.toLowerCase()))
        .collect(Collectors.toList());
    }

    public List<Player> getPlayersByTeamAndPosition(String team, String position){
        return playerRepository.findAll().stream()
            .filter(player -> team.equals(player.getTeam()) && position.equals(player.getPos()))
            .collect(Collectors.toList());
    }


    
}
