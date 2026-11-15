package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

public class IssueRegistry {
    private Map<IssueId, ProjectTask> registry = new HashMap<>(16);

    public IssueRegistry() {}

    public void addOrReplace(IssueId id, ProjectTask task) {

        registry.put(id, task);
    }

    public ProjectTask getTask(IssueId id) {

        return registry.get(id);
    }

    public ProjectTask removeTask(IssueId id) {

        return registry.remove(id);
    }

    public boolean containsTask(IssueId id) {

        return registry.containsKey(id);
    }

    public int sizeTask() {

        return registry.size();
    }
}
