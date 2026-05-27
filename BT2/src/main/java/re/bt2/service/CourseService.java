package re.bt2.service;

import re.bt2.entity.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Course> getAllCourses() {
        return courses;
    }

    public Optional<Course> getCourseById(Long id) {
        Optional<Course> course = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (course.isEmpty()) {
            logger.warn("Không tìm thấy Course với id = {}", id);
        }

        return course;
    }

    public Course createCourse(Course course) {
        course.setId(idGenerator.getAndIncrement());
        courses.add(course);

        logger.info("Tạo mới khóa học thành công: {}", course);

        return course;
    }

    public Optional<Course> updateCourse(Long id, Course newCourse) {
        Optional<Course> optionalCourse = getCourseById(id);

        if (optionalCourse.isEmpty()) {
            return Optional.empty();
        }

        Course oldCourse = optionalCourse.get();
        oldCourse.setCourseName(newCourse.getCourseName());
        oldCourse.setInstructor(newCourse.getInstructor());
        oldCourse.setDurationHours(newCourse.getDurationHours());
        oldCourse.setFee(newCourse.getFee());

        logger.info("Cập nhật khóa học thành công: {}", oldCourse);

        return Optional.of(oldCourse);
    }

    public boolean deleteCourse(Long id) {
        boolean removed = courses.removeIf(course -> course.getId().equals(id));

        if (!removed) {
            logger.warn("Không tìm thấy Course để xóa với id = {}", id);
        }

        return removed;
    }
}