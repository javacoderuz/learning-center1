/*package uz.pdp.group;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/groups")
public class GroupController {

    @GetMapping
    public String list() {
        return "group/list";
    }

    private final GroupService groupService;
    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @GetMapping
    public String get(Model model) {
        model.addAttribute("groups", groupService.groups);
        return "groups";
    }

    @GetMapping("/delete/{id}")
    public String delete(Model model, @PathVariable("id") Integer id) {
        model.addAttribute("group", groupService.delete(id));
        return "delete";
    }

}*/
package uz.pdp.group;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Controller
@RequestMapping("/groups")
public class GroupController {

    private final GroupService groupService;
    private final String fileLocation =
            System.getProperty("user.home") + "/learning-center-uploads/group";
    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @GetMapping
    public String list(Model model,
                       @CookieValue(value = "lastGroup", required = false) String lastGroup) {
        model.addAttribute("groups", groupService.findAll());
        model.addAttribute("lastGroup", lastGroup);
        return "group/list";
    }

    @GetMapping("/{id}")
    public ModelAndView view(@PathVariable("id") Integer id, HttpServletResponse response) {
        Group group = groupService.findById(id);

        Cookie cookie = new Cookie("lastGroup", group.getName());
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60 * 24);
        response.addCookie(cookie);

        return new ModelAndView("group/view", "group", group);
    }

    @GetMapping("/{id}/join")
    public String join(@PathVariable("id") Integer id) {
        groupService.join(id);
        return "redirect:/groups/" + id;
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        groupService.delete(id);
        return "redirect:/groups";
    }
    //file upload
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("group", new Group());
        return "group/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Group group,
                      @RequestParam("file") MultipartFile file) throws IOException {
        if (!file.isEmpty()) {
            String newName = UUID.randomUUID() + "."
                    + StringUtils.getFilenameExtension(file.getOriginalFilename());
            Path folder = Path.of(fileLocation);
            Files.createDirectories(folder);
            Files.copy(file.getInputStream(), folder.resolve(newName),
                    StandardCopyOption.REPLACE_EXISTING);
            group.setImage(newName);
        }
        groupService.save(group);
        return "redirect:/groups";
    }

    @GetMapping("/image/{name:.+}")
    public ResponseEntity<Resource> image(@PathVariable("name") String name) {
        FileSystemResource resource = new FileSystemResource(Path.of(fileLocation).resolve(name));
        return ResponseEntity.ok(resource);
    }
}
