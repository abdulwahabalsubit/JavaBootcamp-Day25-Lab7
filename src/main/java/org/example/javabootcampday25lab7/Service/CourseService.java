package org.example.javabootcampday25lab7.Service;

import lombok.RequiredArgsConstructor;
import org.example.javabootcampday25lab7.Model.Course;
import org.example.javabootcampday25lab7.Model.Institute;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Service
@RequiredArgsConstructor
public class CourseService {
    private final InstituteService instituteService;
    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public boolean addCourse(Course course) {

        for (Institute institute : instituteService.getInstitutes()) {
            if (institute.getId().equalsIgnoreCase(course.getInstituteId())) {
                courses.add(course);
                return true;
            }
        }
        return false;
    }

    public String updateCourse(String id, Course course) {
        boolean instituteExists = false;
        for (Institute institute : instituteService.getInstitutes()) {
            if (institute.getId().equalsIgnoreCase(course.getInstituteId())) {
                instituteExists = true;
                break;
            }
        }
        if (!instituteExists) {
            return "institute_not_found";
        }

        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equalsIgnoreCase(id)) {
                course.setId(id);
                courses.set(i, course);
                return "updated";
            }
        }
        return "course_not_found";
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
    public ArrayList<Course> getCoursesByInstituteId(String instituteId) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (course.getInstituteId().equalsIgnoreCase(instituteId)) {
                result.add(course);
            }
        }
        return result;
    }
}
