package gui;

import javax.swing.*;
import java.awt.*;
import model.Inventory;

public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private Inventory inventory;
    
    public MainFrame() {
        inventory = new Inventory();
        initializeGUI();
    }
    
    private void initializeGUI() {
        // Set up the main window - UPDATED NAME
        setTitle("JMCM School Supplies - Inventory Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null); // Center the window
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create and add tabs
        tabbedPane.addTab("Dashboard", createDashboardPanel());
        tabbedPane.addTab("Products", createProductsPanel());
        tabbedPane.addTab("Inventory", createInventoryPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Create menu bar
        createMenuBar();
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("JMCM Dashboard - Coming Soon!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createProductsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("JMCM - Add/Edit Product"));
        
        // Form components
        JLabel nameLabel = new JLabel("Product Name:");
        JTextField nameField = new JTextField();
        
        JLabel categoryLabel = new JLabel("Category:");
        JComboBox<String> categoryCombo = new JComboBox<>(new String[]{
            "Pens & Pencils", "Notebooks", "Art Supplies", "Paper", "Folders & Binders", "Other"
        });
        
        JLabel quantityLabel = new JLabel("Quantity:");
        JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(0, 0, 1000, 1));
        
        JLabel priceLabel = new JLabel("Price ($):");
        JSpinner priceSpinner = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 1000.0, 0.5));
        
        // Add components to form
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(categoryLabel);
        formPanel.add(categoryCombo);
        formPanel.add(quantityLabel);
        formPanel.add(quantitySpinner);
        formPanel.add(priceLabel);
        formPanel.add(priceSpinner);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Product");
        JButton clearButton = new JButton("Clear");
        
        // Add button action
        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String category = (String) categoryCombo.getSelectedItem();
            int quantity = (int) quantitySpinner.getValue();
            double price = (double) priceSpinner.getValue();
            
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter product name!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            inventory.addProduct(name, category, quantity, price);
            JOptionPane.showMessageDialog(this, "Product added to JMCM inventory!", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            // Clear form
            nameField.setText("");
            quantitySpinner.setValue(0);
            priceSpinner.setValue(0.0);
        });
        
        clearButton.addActionListener(e -> {
            nameField.setText("");
            categoryCombo.setSelectedIndex(0);
            quantitySpinner.setValue(0);
            priceSpinner.setValue(0.0);
        });
        
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        
        // Add form and buttons to panel
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Create sample data for display
        String[] columnNames = {"ID", "Name", "Category", "Quantity", "Price", "Total Value"};
        Object[][] data = {
            {1, "Blue Pen", "Pens & Pencils", 50, 1.99, 99.50},
            {2, "A4 Notebook", "Notebooks", 30, 4.99, 149.70},
            {3, "Eraser", "Pens & Pencils", 100, 0.50, 50.00}
        };
        
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Summary panel - UPDATED NAME
        JPanel summaryPanel = new JPanel(new FlowLayout());
        summaryPanel.add(new JLabel("JMCM - Total Products: 3 | Total Inventory Value: $299.20"));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(summaryPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void showAboutDialog() {
        // UPDATED NAME
        JOptionPane.showMessageDialog(this,
            "JMCM School Supplies Inventory Management System\nVersion 1.0\n\nA desktop application for managing school supplies inventory.",
            "About JMCM",
            JOptionPane.INFORMATION_MESSAGE);
    }
}