package repository;

import dto.Group;

public interface GroupRepository {
    boolean save(Group group);
    void remove(Group group);
    Group findById(String id);
}
