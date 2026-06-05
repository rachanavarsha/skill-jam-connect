package com.skilljamconnect.controller;

import com.skilljamconnect.model.MatchRequest;
import com.skilljamconnect.model.User;
import com.skilljamconnect.service.MatchingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/match")
public class MatchController {

    private final MatchingService matchingService;

    public MatchController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    /**
     * Returns top mentor suggestions for the authenticated learner
     * based on skill overlap, availability, and domain.
     */
    @GetMapping("/suggestions")
    public ResponseEntity<List<User>> getSuggestions(
            @RequestParam String learnerId,
            @RequestParam(defaultValue = "5") int limit) {
        List<User> mentors = matchingService.findTopMentors(learnerId, limit);
        return ResponseEntity.ok(mentors);
    }

    @PostMapping("/request")
    public ResponseEntity<String> requestMatch(@RequestBody MatchRequest matchRequest) {
        matchingService.createMatchRequest(matchRequest);
        return ResponseEntity.ok("Match request sent successfully");
    }

    @GetMapping("/status/{requestId}")
    public ResponseEntity<MatchRequest> getMatchStatus(@PathVariable Long requestId) {
        return ResponseEntity.ok(matchingService.getMatchRequest(requestId));
    }
}
