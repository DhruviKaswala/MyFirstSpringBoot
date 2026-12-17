package com.dhruvi.myfirst.course;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends CrudRepository<Course, String> {

    public List<Course> findByTopic_TopicId(String topicId);
    
}
