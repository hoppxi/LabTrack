public class Task {

  private final String name;
  private boolean complete;

  public Task(String name) {
    if (name == null || name.trim().isEmpty()) {
      throw new IllegalArgumentException("Task cannot be empty.");
    }
    this.name = name.trim();
    this.complete = false;
  }

  public String getName() {
    return name;
  }

  public boolean isComplete() {
    return complete;
  }

  public void toggleComplete() {
    complete = !complete;
  }

  @Override
  public String toString() {
    return (complete ? "[x] " : "[ ] ") + name;
  }
}
