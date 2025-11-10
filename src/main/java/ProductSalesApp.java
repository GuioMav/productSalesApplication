import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class ProductSalesApp extends JFrame {

    //Actually couldn't find where to implement this array as it was mentioned but never used
    private String[] products = {"Microphone", "Speakers", "Mixing Desk"};

    private final JTextArea textArea;
    private final JLabel yearsLabel;
    private final int SALES_LIMIT = 500;
    private final int[][] salesData = {
            {300, 150, 700},
            {250, 200, 600}
    };


    public ProductSalesApp() {
        setTitle("Product Sales Application");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // The menu
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu toolsMenu = new JMenu("Tools");

        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem loadItem = new JMenuItem("Load Product Data");
        JMenuItem saveItem = new JMenuItem("Save Product Data");
        JMenuItem clearItem = new JMenuItem("Clear");

        fileMenu.add(exitItem);
        toolsMenu.add(loadItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // The area  of the text
        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        // Wrap scrollPane in a panel with margins
        JPanel centerPanel = new JPanel(new BorderLayout());
        int margin = 24;
        centerPanel.setBorder(BorderFactory.createEmptyBorder(margin, margin, margin, margin));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // labels
        yearsLabel = new JLabel("Years Processed: ");
        yearsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(yearsLabel, BorderLayout.SOUTH);

        // buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");
        loadButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        saveButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.add(loadButton);
        buttonPanel.add(Box.createVerticalStrut(8));
        buttonPanel.add(saveButton);
        add(buttonPanel, BorderLayout.NORTH);

        // Adjustments to the buttons to make them the same length as the text area, following the screenshot basically
        textArea.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int width = textArea.getWidth();
                Dimension buttonSize = new Dimension(width, loadButton.getPreferredSize().height);
                loadButton.setMaximumSize(buttonSize);
                saveButton.setMaximumSize(buttonSize);
                loadButton.setPreferredSize(buttonSize);
                saveButton.setPreferredSize(buttonSize);
                buttonPanel.revalidate();
            }
        });

        // Actions
        ActionListener loadAction = e -> loadData();
        ActionListener saveAction = e -> saveData();
        ActionListener clearAction = e -> clearData();
        ActionListener exitAction = e -> System.exit(0);

        // more buttons basically, I know this comments are not necessary but who know's there's always point for proper documentation
        loadButton.addActionListener(loadAction);
        saveButton.addActionListener(saveAction);

        // Menu
        loadItem.addActionListener(loadAction);
        saveItem.addActionListener(saveAction);
        clearItem.addActionListener(clearAction);
        exitItem.addActionListener(exitAction);
    }

    private void loadData() {
        IProductSales productSales = new ProductSales(salesData, SALES_LIMIT);

        int total = productSales.GetTotalSales();
        double avg = productSales.GetAverageSales();
        int overLimit = productSales.GetSalesOverLimit();
        int underLimit = productSales.GetSalesUnderLimit();
        int yearsProcessed = productSales.GetProductProcessed();

        // I used a stringBuilder here where normally a simple string would work because in the document it seems that the output needs to be formatted
        StringBuilder dataLog = new StringBuilder();
        dataLog.append("DATA LOG\n");
        dataLog.append("***********************************************\n");
        dataLog.append("Total Sales: ").append(total).append("\n");
        dataLog.append("Average Sales: ").append(String.format("%.2f", avg)).append("\n");
        dataLog.append("Sales over limit: ").append(overLimit).append("\n");
        dataLog.append("Sales under limit: ").append(underLimit).append("\n");
        dataLog.append("***********************************************\n");

        textArea.setText(dataLog.toString());
        yearsLabel.setText("Years Processed: " + yearsProcessed);
    }

    private void saveData() {
        try (FileWriter writer = new FileWriter("data.txt")) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    private void clearData() {
        textArea.setText("");
        yearsLabel.setText("Years Processed: ");
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            new ProductSalesApp().setVisible(true);
        });
    }
}