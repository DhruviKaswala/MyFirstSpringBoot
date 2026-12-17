package com.dhruvi.myfirst.course;

import com.dhruvi.myfirst.topic.Topic;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Course {
    
    @Id
    private String courseId;
    private String courseName;
    private String description;
    @ManyToOne
    private Topic topic;

    public Course(){
        
    }
   
    public Course(String courseId, String courseName, String description, String topicId) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.topic = new Topic(topicId, "", "");
    }

     public String getCourseId() {
        return courseId;
    }
    public void setCourseId(String topicId) {
        this.courseId = topicId;
    }
    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String topicName) {
        this.courseName = topicName;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Topic getTopic() {
        return topic;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    

}
