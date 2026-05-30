package repository;

import dto.Group;

import java.util.HashMap;
import java.util.Map;

public class InMemoryGroupRepository implements GroupRepository {

    private final Map<String,Group> groupDB = new HashMap<>();

    @Override
    public boolean save(Group group) {
        if(groupDB.containsKey(group.getGroupId())) return false;
        groupDB.put(group.getGroupId(),group);
        return true;
    }

    @Override
    public void remove(Group group) {
        groupDB.remove(group.getGroupId());
    }

    @Override
    public Group findById(String id) {
        return groupDB.getOrDefault(id,null);
    }
}
