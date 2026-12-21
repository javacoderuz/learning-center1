package uz.pdp.course;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class CourseService {
    private final List<Course> courses = new CopyOnWriteArrayList<>();
    private final AtomicInteger idGen = new AtomicInteger(0);
    private final Path uploadDir = Paths.get("uploads/courses");

    private void add(String name, String level, Double price, Integer months) {
        courses.add(new Course(idGen.incrementAndGet(), name, level, price, months, null));
    }

    public CourseService() {
        add("Java Backend",         "INTERMEDIATE", 1200000.0, 8);
        add("Python Foundation",    "BEGINNER",     900000.0,  4);
        add("Frontend React",       "INTERMEDIATE", 1100000.0, 6);
        add("Spring Boot Advanced", "ADVANCED",     1500000.0, 3);
    }

    public List<Course> findAll(String search, Double maxPrice) {
        return courses.stream()
                .filter(c -> search == null || search.isBlank()
                        || c.getName().toLowerCase().contains(search.trim().toLowerCase()))
                .filter(c -> maxPrice == null || c.getPrice() <= maxPrice)
                .toList();
    }

    public Course findById(Integer id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Kurs topilmadi: " + id));
    }

    public void save(Course course, MultipartFile file) throws IOException {
        if (file != null && !file.isEmpty()) {
            Files.createDirectories(uploadDir);
            String original = Optional.ofNullable(file.getOriginalFilename()).orElse("");
            String ext = original.contains(".")
                    ? original.substring(original.lastIndexOf('.')) : "";
            String fileName = UUID.randomUUID() + ext;
            Files.copy(file.getInputStream(), uploadDir.resolve(fileName));
            course.setImage(fileName);
        }
        course.setId(idGen.incrementAndGet());
        courses.add(course);
    }

    public void delete(Integer id) {
        courses.removeIf(c -> c.getId().equals(id));
    }

    public Path getImagePath(String fileName) {
        return uploadDir.resolve(fileName).normalize();
    }
}
