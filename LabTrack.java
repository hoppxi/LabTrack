import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

public class LabTrack {

  private final TaskManager taskManager = new TaskManager();
  private final DefaultListModel<Task> listModel = new DefaultListModel<>();
  private final JList<Task> taskList = new JList<>(listModel);
  private final JTextField taskInput = new JTextField(25);

  private void showWindow() {
    JFrame window = new JFrame("LabTrack");
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    window.setSize(520, 400);
    window.setLocationRelativeTo(null);

    JLabel heading = new JLabel("Tasks");
    heading.setFont(new Font("Inter", Font.BOLD, 22));

    JButton addButton = new JButton("Add Task");
    JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
    inputRow.add(taskInput);
    inputRow.add(addButton);

    taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    taskList.setFont(new Font("Inter", Font.PLAIN, 16));
    taskList.setFixedCellHeight(32);

    JButton doneButton = new JButton("complete");
    JButton removeButton = new JButton("remove");
    JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    actionRow.add(doneButton);
    actionRow.add(removeButton);

    addButton.addActionListener(event -> addTask());
    taskInput.addActionListener(event -> addTask());
    doneButton.addActionListener(event -> toggleSelectedTask());
    removeButton.addActionListener(event -> removeSelectedTask());
    taskList.addMouseListener(
      new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent event) {
          if (event.getClickCount() == 2) toggleSelectedTask();
        }
      }
    );

    JPanel top = new JPanel(new BorderLayout(8, 8));
    top.add(heading, BorderLayout.NORTH);
    top.add(inputRow, BorderLayout.CENTER);
    top.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 8, 16));

    actionRow.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 12, 8));
    window.add(top, BorderLayout.NORTH);
    window.add(new JScrollPane(taskList), BorderLayout.CENTER);
    window.add(actionRow, BorderLayout.SOUTH);
    window.setVisible(true);
  }

  private void addTask() {
    String name = taskInput.getText().trim();
    if (name.isEmpty()) {
      JOptionPane.showMessageDialog(null, "Enter a task first.");
      return;
    }
    taskManager.addTask(name);
    refreshTaskList();
    taskInput.setText("");
    taskInput.requestFocusInWindow();
  }

  private void toggleSelectedTask() {
    int index = taskList.getSelectedIndex();
    if (index < 0) return;
    taskManager.toggleTask(index);
    refreshTaskList();
    taskList.setSelectedIndex(index);
  }

  private void removeSelectedTask() {
    int index = taskList.getSelectedIndex();
    if (index < 0) return;
    taskManager.removeTask(index);
    refreshTaskList();
  }

  private void refreshTaskList() {
    listModel.clear();
    for (Task task : taskManager.getTasks()) {
      listModel.addElement(task);
    }
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new LabTrack().showWindow());
  }
}
