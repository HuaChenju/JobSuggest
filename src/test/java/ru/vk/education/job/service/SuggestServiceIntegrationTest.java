package ru.vk.education.job.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.repository.JobRepository;
import ru.vk.education.job.repository.UserRepository;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class SuggestServiceIntegrationTest {

    @MockitoBean
    UserRepository userRepository;
    @MockitoBean
    JobRepository jobRepository;

    @Autowired
    MatchService matchService;


    @Test
    void shouldReturnAllJobs() {
        HashSet<String> tagsMore = new HashSet<>();
        tagsMore.add("tags1");
        tagsMore.add("tags2");
        Job jobMoreRelative = new Job("title1", 1, tagsMore, "company");
        HashSet<String> tagsLess = new HashSet<>();
        tagsLess.add("tags2");
        tagsLess.add("tags3");
        Job jobLessRelative =  new Job("titlle2", 1, tagsLess, "company");
        String name = "Alice";
        HashSet<String> skills = new HashSet<>();
        skills.add("tags1");
        skills.add("tags2");
        User userAlice = new User(name, skills, 1);

        when(jobRepository.getAllJobs()).thenReturn(List.of(jobMoreRelative, jobLessRelative));
        when(userRepository.getUserByName(name)).thenReturn(userAlice);

        List<Job> expected = List.of(jobMoreRelative, jobLessRelative);
        assertEquals(expected, matchService.getMatchForUser(name));
    }

    @Test
    void shouldReturnOnlyMatchedJobs() {
        HashSet<String> tagsMore = new HashSet<>();
        tagsMore.add("tags1");
        tagsMore.add("tags2");
        Job jobMoreRelative = new Job("title1", 1, tagsMore, "company");
        HashSet<String> tagsLess = new HashSet<>();
        tagsLess.add("tags4");
        tagsLess.add("tags3");
        Job jobLessRelative =  new Job("titlle2", 1, tagsLess, "company");
        String name = "Alice";
        HashSet<String> skills = new HashSet<>();
        skills.add("tags1");
        skills.add("tags2");
        User userAlice = new User(name, skills, 1);

        when(jobRepository.getAllJobs()).thenReturn(List.of(jobMoreRelative, jobLessRelative));
        when(userRepository.getUserByName(name)).thenReturn(userAlice);

        List<Job> expected = List.of(jobMoreRelative);
        assertEquals(expected, matchService.getMatchForUser(name));
    }

    @Test
    void shouldReturnEmptyListWhenNoMatches() {
        HashSet<String> tagsMore = new HashSet<>();
        tagsMore.add("tags1");
        tagsMore.add("tags2");
        Job jobMoreRelative = new Job("title1", 1, tagsMore, "company");
        HashSet<String> tagsLess = new HashSet<>();
        tagsLess.add("tags4");
        tagsLess.add("tags3");
        Job jobLessRelative =  new Job("titlle2", 1, tagsLess, "company");
        String name = "Alice";
        HashSet<String> skills = new HashSet<>();
        skills.add("tags0");
        skills.add("tags5");
        User userAlice = new User(name, skills, 1);

        when(jobRepository.getAllJobs()).thenReturn(List.of(jobMoreRelative, jobLessRelative));
        when(userRepository.getUserByName(name)).thenReturn(userAlice);

        assertTrue(matchService.getMatchForUser(name).isEmpty());
    }

    @Test
    void shouldReturnSortedJobs() {
        HashSet<String> tagsMore = new HashSet<>();
        tagsMore.add("tags1");
        tagsMore.add("tags2");
        tagsMore.add("tags3");
        Job jobMoreRelative = new Job("title1", 1, tagsMore, "company");
        HashSet<String> tagsLess = new HashSet<>();
        tagsLess.add("tags2");
        tagsLess.add("tags3");
        Job jobLessRelative =  new Job("titlle2", 1, tagsLess, "company");
        HashSet<String> tagsLessLess = new HashSet<>();
        tagsLessLess.add("tags2");
        Job jobLessLessRelative =  new Job("titlle2", 1, tagsLessLess, "company");
        String name = "Alice";
        HashSet<String> skills = new HashSet<>();
        skills.add("tags1");
        skills.add("tags2");
        skills.add("tags3");
        User userAlice = new User(name, skills, 1);

        when(jobRepository.getAllJobs()).thenReturn(List.of(jobLessRelative, jobLessLessRelative, jobMoreRelative));
        when(userRepository.getUserByName(name)).thenReturn(userAlice);

        List<Job> expected = List.of(jobMoreRelative, jobLessRelative, jobLessLessRelative);
        assertEquals(expected, matchService.getMatchForUser(name));
    }
}