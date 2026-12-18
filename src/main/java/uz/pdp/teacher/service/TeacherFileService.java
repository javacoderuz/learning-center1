package uz.pdp.teacher.service;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.teacher.exception.FileTooLargeException;
import uz.pdp.teacher.exception.InvalidFileTypeException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class TeacherFileService {

    private final Path uploadDir = Path.of(System.getProperty("user.home"), "learning-center-uploads", "teacher");

    public TeacherFileService() throws IOException {
        Files.createDirectories(uploadDir);
    }

    public void checkPhoto(MultipartFile file) {
        if (isEmpty(file)) {
            return;
        }
        String type = file.getContentType();
        if (type == null || !type.startsWith("image/")) {
            throw new InvalidFileTypeException("teacher.error.image");
        }
    }

    public void checkCv(MultipartFile cvFile) {
        if (isEmpty(cvFile)) {
            return;
        }
        if (!"application/pdf".equals(cvFile.getContentType())) {
            throw new InvalidFileTypeException("teacher.error.pdf");
        }
        if (cvFile.getSize() > 2 * 1024 * 1024) {
            throw new FileTooLargeException("teacher.error.size");
        }
    }

    public String save(MultipartFile file) throws IOException {
        if (isEmpty(file)) {
            return null;
        }
        String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());
        String name = UUID.randomUUID() + (extension == null ? "" : "." + extension);
        file.transferTo(uploadDir.resolve(name));
        return name;
    }

    public Resource load(String name) {
        Path path = uploadDir.resolve(name).normalize();
        if (!path.startsWith(uploadDir)) {
            throw new InvalidFileTypeException("teacher.error.name");
        }
        return new FileSystemResource(path);
    }

    private boolean isEmpty(MultipartFile file) {
        return file == null || file.isEmpty();
    }
}
