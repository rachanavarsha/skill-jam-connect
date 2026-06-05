package com.skilljamconnect.service;

import com.skilljamconnect.model.MatchRequest;
import com.skilljamconnect.model.User;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Mentor-learner matching algorithm.
 * Scores mentors by skill overlap with learner goals, availability, and domain.
 */
public class MatchingService {

    public List<User> findTopMentors(String learnerId, int limit) {
        // Retrieve learner and all available mentors (repository calls omitted)
        User learner = getUserById(learnerId);
        List<User> mentors = getAvailableMentors();

        return mentors.stream()
                .filter(User::isAvailable)
                .sorted((a, b) -> Double.compare(
                        matchScore(b, learner),
                        matchScore(a, learner)
                ))
                .limit(limit)
                .collect(Collectors.toList());
    }

    private double matchScore(User mentor, User learner) {
        double skillOverlap = jaccardSimilarity(
                Set.copyOf(mentor.getSkills()),
                Set.copyOf(learner.getLearningGoals())
        );
        double domainBonus = mentor.getDomain() != null &&
                mentor.getDomain().equalsIgnoreCase(learner.getDomain()) ? 0.3 : 0.0;
        return skillOverlap + domainBonus;
    }

    private double jaccardSimilarity(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) return 0.0;
        long intersection = a.stream().filter(b::contains).count();
        long union = a.size() + b.size() - intersection;
        return (double) intersection / union;
    }

    public void createMatchRequest(MatchRequest matchRequest) {
        // Persist match request and notify mentor via SQS
        throw new UnsupportedOperationException("Wire up repository + SQS publisher");
    }

    public MatchRequest getMatchRequest(Long requestId) {
        throw new UnsupportedOperationException("Wire up repository");
    }

    private User getUserById(String id) {
        throw new UnsupportedOperationException("Wire up repository");
    }

    private List<User> getAvailableMentors() {
        throw new UnsupportedOperationException("Wire up repository");
    }
}
