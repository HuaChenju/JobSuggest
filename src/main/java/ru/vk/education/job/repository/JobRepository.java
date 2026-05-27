package ru.vk.education.job.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ru.vk.education.job.domain.Job;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@Repository
public class JobRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JobRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Job addJobToRepo(String title, double exp, HashSet<String> tags, String company) {
        Job job = new Job(title, exp, tags, company);
        save(job);
        return job;
    }

    public void save(Job job) {
        String sql = "INSERT INTO jobs (title, exp, tags, company) VALUES (?, ?, ?, ?) ON CONFLICT (title) DO NOTHING";
        jdbcTemplate.update(sql, job.getTitle(), job.getExp(), String.join(",", job.getTags()), job.getCompany());
    }

    public Job getJobByTitle(String title) {
        String sql = "SELECT * FROM jobs WHERE title = ?";
        return jdbcTemplate.queryForObject(sql, new JobMapper(), title);
    }

    public List<Job> getAllJobs() {
        String sql = "SELECT * FROM jobs";
        return jdbcTemplate.query(sql, new JobMapper());
    }

    private static class JobMapper implements RowMapper<Job> {
        @Override
        public Job mapRow(ResultSet rs, int rowNum) throws SQLException {
            String title = rs.getString("title");
            double exp = rs.getDouble("exp");

            String tags = rs.getString("tags");
            String company = rs.getString("company");
            HashSet<String> tag = new HashSet<>(Arrays.asList(tags.split(",")));
            return new Job(title, exp, tag, company);
        }
    }

    public void deleteAll() {
        String sql = "DELETE FROM jobs";
        jdbcTemplate.update(sql);
    }

}
