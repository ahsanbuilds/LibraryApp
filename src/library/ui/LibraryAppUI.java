package library.ui;

import library.model.Book;
import library.service.LibraryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LibraryAppUI extends JFrame {

    private LibraryService libraryService = new LibraryService();
    private DefaultTableModel tableModel;

    private JTextField titleField, authorField, bookIdField;
    private JLabel statusLabel;

    public LibraryAppUI() {
        setTitle("Simple Library Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(buildTopPanel(),    BorderLayout.NORTH);
        add(buildCenterPanel(), BorderLayout.CENTER);
        add(buildStatusBar(),   BorderLayout.SOUTH);

        setVisible(true);
    }

    // Add Book Panel
    private JPanel buildTopPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Add New Book"));
        panel.setBackground(new Color(230, 240, 255));

        titleField  = new JTextField();
        authorField = new JTextField();

        panel.add(labeledField("Book Title:",  titleField));
        panel.add(labeledField("Author Name:", authorField));

        JButton addBtn = new JButton("Add Book");
        addBtn.setBackground(new Color(0, 102, 204));
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(e -> handleAddBook());  // Event Handling

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        panel.add(btnPanel);
        return panel;
    }

    // Issue / Return Panel + Table
    private JPanel buildCenterPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
        panel.add(buildIssueReturnPanel());
        panel.add(buildBooksTablePanel());
        return panel;
    }

    private JPanel buildIssueReturnPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 1, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Issue / Return Book"));
        panel.setBackground(new Color(240, 255, 240));

        bookIdField = new JTextField();

        panel.add(new JLabel("Book ID:"));
        panel.add(bookIdField);

        JButton issueBtn  = new JButton("Issue Book");
        JButton returnBtn = new JButton("Return Book");

        issueBtn.setBackground(new Color(0, 153, 51));
        issueBtn.setForeground(Color.WHITE);
        returnBtn.setBackground(new Color(204, 0, 0));
        returnBtn.setForeground(Color.WHITE);

        issueBtn.addActionListener(e  -> handleIssueBook());   // Event Handling
        returnBtn.addActionListener(e -> handleReturnBook());  // Event Handling

        panel.add(issueBtn);
        panel.add(returnBtn);
        return panel;
    }

    private JPanel buildBooksTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("All Books"));

        String[] columns = {"Book ID", "Title", "Author", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshTable());  // Event Handling
        panel.add(refreshBtn, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildStatusBar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusLabel = new JLabel("Welcome to Library Management System");
        statusLabel.setForeground(new Color(0, 100, 0));
        panel.add(statusLabel);
        return panel;
    }

    // Event Handlers
    private void handleAddBook() {
        try {
            String title  = titleField.getText();
            String author = authorField.getText();
            Book book = libraryService.addBook(title, author);
            setStatus("Book added: " + book.getBookId(), true);
            titleField.setText("");
            authorField.setText("");
            refreshTable();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());  // Exception Handling
        }
    }

    private void handleIssueBook() {
        try {
            String bookId = bookIdField.getText().trim();
            libraryService.issueBook(bookId);
            setStatus("Book issued: " + bookId, true);
            refreshTable();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());  // Exception Handling
        }
    }

    private void handleReturnBook() {
        try {
            String bookId = bookIdField.getText().trim();
            libraryService.returnBook(bookId);
            setStatus("Book returned: " + bookId, true);
            refreshTable();
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());  // Exception Handling
        }
    }

    // Helper Methods (Refactored)
    private JPanel labeledField(String label, JTextField field) {
        JPanel p = new JPanel(new BorderLayout(5, 5));
        p.add(new JLabel(label), BorderLayout.WEST);
        p.add(field, BorderLayout.CENTER);
        p.setOpaque(false);
        return p;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Book b : libraryService.getAllBooks().values()) {
            tableModel.addRow(new Object[]{
                b.getBookId(), b.getTitle(), b.getAuthor(),
                b.isAvailable() ? "Available" : "Issued"
            });
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
        setStatus("ERROR: " + message, false);
    }

    private void setStatus(String message, boolean success) {
        statusLabel.setText(message);
        statusLabel.setForeground(success ? new Color(0, 128, 0) : Color.RED);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LibraryAppUI::new);
    }
}
