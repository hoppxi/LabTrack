import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskManager {

  private final List<Task> tasks = new ArrayList<>();

  public void addTask(String name) {
    tasks.add(new Task(name));
  }

  public List<Task> getTasks() {
    return Collections.unmodifiableList(tasks);
  }

  public void toggleTask(int index) {
    if (isValidIndex(index)) {
      tasks.get(index).toggleComplete();
    }
  }

  public void removeTask(int index) {
    if (isValidIndex(index)) {
      tasks.remove(index);
    }
  }

  private boolean isValidIndex(int index) {
    return index >= 0 && index < tasks.size();
  }
}
