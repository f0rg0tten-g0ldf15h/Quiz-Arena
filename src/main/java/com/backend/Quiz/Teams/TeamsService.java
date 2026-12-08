package com.backend.Quiz.Teams;

import com.backend.Quiz.Teams.dto.TeamsResponse;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class TeamsService {
    private final TeamsRepository teamsRepository;

    public TeamsService(TeamsRepository teamsRepository){
        this.teamsRepository = teamsRepository;
    }

    public TeamsResponse getTeams(){
        List<Teams> teams = teamsRepository.findAll();
        TeamsResponse response = new TeamsResponse();

        Map<String, Double> teames =  new LinkedHashMap<>();
        for (int i = 0; i < teams.size(); i++){
            Teams team = teams.get(i);
            teames.put(team.getName(), team.getPoints());
        }
        response.setTeams(teames);
        return response;
    }

    public Teams saveTeams(Teams teams){
        return teamsRepository.save(teams);
    }

    public Teams updatePoints(Long id, Double points) {
        Teams team = teamsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        team.setPoints(points);

        return teamsRepository.save(team);
    }

    public void deleteTeam(Long id) {
        Teams team = teamsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        teamsRepository.delete(team);
    }


}
