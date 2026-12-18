package uz.pdp.group;

import org.springframework.stereotype.Service;
import uz.pdp.group.exception.GroupIsFullException;
import uz.pdp.group.exception.GroupNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Service
public class GroupService {

    private final List<Group> groups = new ArrayList<>();
    private int nextId = 1;

    public GroupService() {
        save(new Group(null, "G64", "java", 20, 12, null));
        save(new Group(null, "G65", "python", 15, 15, null));
        save(new Group(null, "G66", "c++", 21, 10, null));
    }

    public List<Group> findAll() {
        return groups;
    }

    public Group findById(Integer id) {
        return groups.stream()
                .filter(g -> g.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new GroupNotFoundException("Guruh topilmadi: " + id));
    }

    public void save(Group group) {
        group.setId(nextId++);
        groups.add(group);
    }

    public void delete(Integer id) {
        groups.remove(findById(id));
    }

    public void join(Integer id) {
        Group group = findById(id);
        if (group.getStudentCount() >= group.getCapacity()) {
            throw new GroupIsFullException("Guruh to'lgan: " + group.getName());
        }
        group.setStudentCount(group.getStudentCount() + 1);
    }
}