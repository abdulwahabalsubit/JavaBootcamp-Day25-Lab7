package org.example.javabootcampday25lab7.Service;

import org.example.javabootcampday25lab7.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Service
public class CourseService {
    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public boolean updateCourse(String id, Course course) {
        for (Course updateCourse : courses) {
            if (updateCourse.getId().equalsIgnoreCase(id)) {
                updateCourse.setName(course.getName());
                updateCourse.setAge(course.getAge());
                updateCourse.setQualification(course.getQualification());
                updateCourse.setDescription(course.getDescription());
                updateCourse.setGender(course.getGender());
                updateCourse.setDuration(course.getDuration());
                updateCourse.setCapacity(course.getCapacity());
                updateCourse.setFloor(course.getFloor());
                updateCourse.setTransfer(course.isTransfer());
                updateCourse.setCourseDate(course.getCourseDate());
                return true;
            }
        }
        return false;
    }

    public boolean deleteCourse(String id) {
        for (Course deleteCourse : courses) {
            if (deleteCourse.getId().equalsIgnoreCase(id)) {
                courses.remove(deleteCourse);
                return true;
            }
        }
        return false;
    }

}
