package org.example.seision12_baitap02.service;

import org.example.seision12_baitap02.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private static final Logger log = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private long idCounter = 1;

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public Optional<Course> getCourseById(Long id) {
        Optional<Course> course = courses.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (course.isEmpty()) {
            log.warn("Không tìm thấy khóa học với ID: {}", id);
        }
        return course;
    }

    public Course createCourse(Course course) {
        course.setId(idCounter++);
        courses.add(course);
        log.info("Tạo mới khóa học thành công: ID = {}, Tên = {}", course.getId(), course.getCourseName());
        return course;
    }

    public Optional<Course> updateCourse(Long id, Course courseDetails) {
        Optional<Course> existingCourse = getCourseById(id); // Sẽ tự log WARN nếu không thấy

        return existingCourse.map(course -> {
            course.setCourseName(courseDetails.getCourseName());
            course.setInstructor(courseDetails.getInstructor());
            course.setDurationHours(courseDetails.getDurationHours());
            course.setFee(courseDetails.getFee());
            log.info("Cập nhật khóa học thành công: ID = {}", id);
            return course;
        });
    }

    public boolean deleteCourse(Long id) {
        boolean removed = courses.removeIf(c -> c.getId().equals(id));
        if (!removed) {
            log.warn("Thất bại khi xóa. Không tìm thấy khóa học với ID: {}", id);
        } else {
            log.info("Xóa thành công khóa học với ID: {}", id);
        }
        return removed;
    }
}