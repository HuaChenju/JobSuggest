package ru.vk.education.job.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.EmptyResultDataAccessException;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.domain.User;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class SuggestServiceTest {

    @Mock
    private UserService userService;
    @Mock
    private JobService jobService;
    @Mock
    SkillBasedMatching skillBasedMatching;

    @InjectMocks
    MatchService matchService;

    private Job createJob(String title) {
        return new Job(title, 1, new HashSet<>(), "company");
    }

    private User createUser(String name) {
        return new User(name, new HashSet<>(), 1);
    }

    @Test
    void suggestTest () {
        Job jobMoreRelative = createJob("title1");
        Job jobLessRelative = createJob("title2");
        String name = "Alice";
        User userAlice = createUser(name);

        when(jobService.getListJobs()).thenReturn(List.of(jobMoreRelative, jobLessRelative));
        when(userService.getUser(name)).thenReturn(userAlice);
        when(skillBasedMatching.match(userAlice, jobMoreRelative)).thenReturn(10.0);
        when(skillBasedMatching.match(userAlice, jobLessRelative)).thenReturn(6.0);

        List<Job> expectedListJob = List.of(jobMoreRelative, jobLessRelative);

        assertEquals(expectedListJob, matchService.getMatchForUser(name));
        verify(userService).getUser(name);
        verify(jobService).getListJobs();
    }


    @Test
    void singleVacancyTest () {
        Job jobMoreRelative = createJob("title1");
        String name = "Alice";
        User userAlice = createUser(name);

        when(jobService.getListJobs()).thenReturn(List.of(jobMoreRelative));
        when(userService.getUser(name)).thenReturn(userAlice);
        when(skillBasedMatching.match(userAlice, jobMoreRelative)).thenReturn(10.0);

        List<Job> expectedListJob = List.of(jobMoreRelative);

        assertEquals(expectedListJob, matchService.getMatchForUser(name));
        verify(userService).getUser(name);
        verify(jobService).getListJobs();
    }

    @Test
    void userNotFoundTest() {
        when(userService.getUser("Masha")).thenThrow(new EmptyResultDataAccessException(1));

        assertThrows(EmptyResultDataAccessException.class, () -> {
            matchService.getMatchForUser("Masha");
        });
    }

    @Test
    void emptyVacanciesTest () {
        String name = "Alice";
        User userAlice = createUser(name);

        when(jobService.getListJobs()).thenReturn(List.of());
        when(userService.getUser(name)).thenReturn(userAlice);

        assertTrue(matchService.getMatchForUser(name).isEmpty());

    }
}