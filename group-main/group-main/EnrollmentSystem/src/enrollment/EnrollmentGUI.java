/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enrollment;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class EnrollmentGUI extends JFrame {
    private JTextField idField, nameField, searchField;
    private JComboBox<Course> courseCombo;
    private JButton enrollBtn, editBtn, deleteBtn, saveBtn, loadBtn, clearBtn, searchBtn;
    private DefaultListModel<String> listModel;
    private JList<String> displayList;
    private java.util.List<Student> students = new ArrayList<>();

    public EnrollmentGUI() {
        setTitle("Enrollment System");
        setSize(820, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8,8));
        getContentPane().setBackground(new Color(200, 225, 255));

        JPanel form = new JPanel(new GridBagLayout());
        form.setPreferredSize(new Dimension(330, 550));
        form.setBackground(new Color(200, 225, 255));
        form.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(150, 200, 255), 2),
                "   Student Information   ",
                0, 0, new Font("Comic Sans MS", Font.BOLD, 18), new Color(70, 120, 180)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        gbc.gridy = 0;
        form.add(createLabel("Student ID:"), gbc);
        gbc.gridy = 1;
        idField = createTextField();
        form.add(idField, gbc);

        gbc.gridy = 2;
        form.add(createLabel("Full Name:"), gbc);
        gbc.gridy = 3;
        nameField = createTextField();
        form.add(nameField, gbc);

        gbc.gridy = 4;
        form.add(createLabel("Course:"), gbc);
        gbc.gridy = 5;
        courseCombo = new JComboBox<>(Course.values());
        courseCombo.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        form.add(courseCombo, gbc);

        gbc.gridy = 6;
        form.add(createLabel("Search (ID or Name):"), gbc);
        gbc.gridy = 7;
        searchField = createTextField();
        form.add(searchField, gbc);

        add(form, BorderLayout.WEST);

        JPanel right = new JPanel(new BorderLayout(10,10));
        right.setBackground(new Color(200, 225, 255));
        add(right, BorderLayout.CENTER);

        JPanel actionsPanel = new JPanel(new GridLayout(2,3,10,10));
        actionsPanel.setBackground(new Color(200, 225, 255));
        actionsPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(150, 200, 255), 2),
                "Actions",
                0, 0, new Font("Comic Sans MS", Font.BOLD, 16), new Color(70, 120, 180)));

        enrollBtn = createButton("Enroll");
        editBtn = createButton("Edit");
        deleteBtn = createButton("Delete");
        saveBtn = createButton("Save to File");
        loadBtn = createButton("Load from File");
        clearBtn = createButton("Clear Fields");

        actionsPanel.add(enrollBtn);
        actionsPanel.add(editBtn);
        actionsPanel.add(deleteBtn);
        actionsPanel.add(saveBtn);
        actionsPanel.add(loadBtn);
        actionsPanel.add(clearBtn);

        right.add(actionsPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        displayList = new JList<>(listModel);
        displayList.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        displayList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane sp = new JScrollPane(displayList);
        sp.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(150, 200, 255), 2),
                "Enrolled Students",
                0, 0, new Font("Comic Sans MS", Font.BOLD, 16), new Color(70, 120, 180)));
        right.add(sp, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setBackground(new Color(200, 225, 255));
        searchBtn = createButton("Search");
        bottom.add(searchBtn);
        right.add(bottom, BorderLayout.SOUTH);

        students = DataManager.load();
        refreshList();

        enrollBtn.addActionListener(e -> enrollStudent());
        saveBtn.addActionListener(e -> saveToFile());
        loadBtn.addActionListener(e -> loadFromFile());
        clearBtn.addActionListener(e -> clearFields());
        deleteBtn.addActionListener(e -> deleteStudent());
        editBtn.addActionListener(e -> editStudent());
        searchBtn.addActionListener(e -> searchStudents());

        displayList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int idx = displayList.getSelectedIndex();
                if (idx >= 0 && idx < students.size()) {
                    Student s = students.get(idx);
                    idField.setText(s.getId());
                    nameField.setText(s.getName());
                    courseCombo.setSelectedItem(parseCourse(s.getCourse()));
                }
            }
        });
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        lbl.setForeground(new Color(70, 120, 180));
        return lbl;
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Comic Sans MS", Font.PLAIN, 14));
        tf.setBorder(BorderFactory.createLineBorder(new Color(150, 200, 255), 2));
        return tf;
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(180, 210, 255));
        btn.setBorder(BorderFactory.createLineBorder(new Color(120, 170, 230), 2));
        btn.setPreferredSize(new Dimension(120, 35));
        return btn;
    }

    private void enrollStudent() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String course = ((Course)courseCombo.getSelectedItem()).toString();
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill ID and Name");
            return;
        }
        for (Student s : students) {
            if (s.getId().equals(id)) {
                JOptionPane.showMessageDialog(this, "ID already exists");
                return;
            }
        }
        students.add(new Student(id, name, course));
        refreshList();
        clearFields();
        JOptionPane.showMessageDialog(this, "Student enrolled");
    }

    private void editStudent() {
        int idx = displayList.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Select a student to edit");
            return;
        }
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String course = ((Course)courseCombo.getSelectedItem()).toString();
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill ID and Name");
            return;
        }
        Student s = students.get(idx);
        s.setId(id);
        s.setName(name);
        s.setCourse(course);
        refreshList();
        JOptionPane.showMessageDialog(this, "Student updated");
    }

    private void deleteStudent() {
        int idx = displayList.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Select a student to delete");
            return;
        }
        students.remove(idx);
        refreshList();
        clearFields();
        JOptionPane.showMessageDialog(this, "Student deleted");
    }

    private void searchStudents() {
        String q = searchField.getText().trim().toLowerCase();
        if (q.isEmpty()) {
            refreshList();
            return;
        }
        listModel.clear();
        for (Student s : students) {
            if (s.getId().toLowerCase().contains(q) || s.getName().toLowerCase().contains(q)) {
                listModel.addElement(s.toString());
            }
        }
    }

    private void saveToFile() {
        DataManager.save(students);
        JOptionPane.showMessageDialog(this, "Saved to file");
    }

    private void loadFromFile() {
        students = DataManager.load();
        refreshList();
        clearFields();
        JOptionPane.showMessageDialog(this, "Loaded from file");
    }

    private void refreshList() {
        listModel.clear();
        for (Student s : students) listModel.addElement(s.toString());
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        courseCombo.setSelectedIndex(0);
        searchField.setText("");
    }

    private Course parseCourse(String label) {
        for (Course c : Course.values()) {
            if (c.toString().equals(label)) return c;
        }
        return Course.OTHERS;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EnrollmentGUI().setVisible(true));
    }
}

