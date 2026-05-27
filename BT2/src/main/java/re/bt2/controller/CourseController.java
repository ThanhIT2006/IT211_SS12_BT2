package re.bt2.controller;

import re.bt2.entity.Course;
import re.bt2.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private static final Logger logger =
            LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        logger.info("Request đến method getAllCourses - endpoint GET /api/courses");

        try {
            return ResponseEntity.ok(courseService.getAllCourses());
        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại getAllCourses: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi hệ thống");
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        logger.info("Request đến method getCourseById - endpoint GET /api/courses/{}", id);

        try {
            Optional<Course> course = courseService.getCourseById(id);

            if (course.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Course not found");
            }

            return ResponseEntity.ok(course.get());

        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại getCourseById: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi hệ thống");
        }
    }

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody Course course) {
        logger.info("Request đến method createCourse - endpoint POST /api/courses");

        try {
            if (course.getCourseName() == null || course.getCourseName().isBlank()
                    || course.getInstructor() == null || course.getInstructor().isBlank()
                    || course.getDurationHours() == null || course.getDurationHours() <= 0
                    || course.getFee() == null || course.getFee() <= 0) {
                return ResponseEntity.badRequest().body("Invalid course data");
            }

            Course createdCourse = courseService.createCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCourse);

        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại createCourse: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi hệ thống");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course
    ) {
        logger.info("Request đến method updateCourse - endpoint PUT /api/courses/{}", id);

        try {
            Optional<Course> updatedCourse = courseService.updateCourse(id, course);

            if (updatedCourse.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Course not found");
            }

            return ResponseEntity.ok(updatedCourse.get());

        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại updateCourse: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi hệ thống");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        logger.info("Request đến method deleteCourse - endpoint DELETE /api/courses/{}", id);

        try {
            boolean deleted = courseService.deleteCourse(id);

            if (!deleted) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Course not found");
            }

            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {
            logger.error("Lỗi RuntimeException tại deleteCourse: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi hệ thống");
        }
    }
}