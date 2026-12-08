package com.backend.Quiz.Teams;

import com.backend.Quiz.Teams.dto.TeamsResponse;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/teams")
public class TeamsController {
    private final TeamsService teamsService;
    public TeamsController(TeamsService teamsService){this.teamsService = teamsService;}

    @GetMapping
    @Operation(
            summary = "Get Teams",
            description = "Returns Teams with their corresponding points"
    )
    public TeamsResponse getTeams(){
        return teamsService.getTeams();
    }

    @PostMapping("/save")
    @Operation(
            summary = "Saves teams",
            description = "Saves the given team and points as a new team"
    )
    public Teams saveTeam(@RequestBody Teams teams){
        return teamsService.saveTeams(teams);
    }

    @PutMapping("/{id}/points")
    @Operation(
            summary = "Update team points",
            description = "Updates the given team's points. needs the team id"
    )
    public Teams updatePoints(
            @PathVariable Long id,
            @RequestBody Map<String, Double> request) {

        return teamsService.updatePoints(id, request.get("points"));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Deletes teams",
            description = "Deletes the given team and points. needs the team id"
    )
    public ResponseEntity<Void> deleteTeam(@PathVariable Long id) {
        teamsService.deleteTeam(id);
        return ResponseEntity.noContent().build();
    }
}
