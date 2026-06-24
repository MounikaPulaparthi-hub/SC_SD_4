import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileWriter;

public class ProductCatalogManager extends JFrame {

    private JTextField nameField, priceField, ratingField, searchField;
    private DefaultTableModel model;
    private JLabel statsLabel;

    public ProductCatalogManager() {

        setTitle("E-Commerce Product Catalog Manager");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color navy = new Color(10, 25, 60);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(navy);

        JLabel title = new JLabel("E-Commerce Product Catalog Manager", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.YELLOW);
        title.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        main.add(title, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridLayout(5,2,10,10));
        inputPanel.setBackground(navy);

        nameField = new JTextField();
        priceField = new JTextField();
        ratingField = new JTextField();
        searchField = new JTextField();

        inputPanel.add(createLabel("Product Name"));
        inputPanel.add(nameField);

        inputPanel.add(createLabel("Price"));
        inputPanel.add(priceField);

        inputPanel.add(createLabel("Rating (1-5)"));
        inputPanel.add(ratingField);

        inputPanel.add(createLabel("Search Product"));
        inputPanel.add(searchField);

        JButton addBtn = new JButton("Add Product");
        JButton searchBtn = new JButton("Search");
        JButton deleteBtn = new JButton("Delete Selected");
        JButton exportBtn = new JButton("Export CSV");

        inputPanel.add(addBtn);
        inputPanel.add(searchBtn);

        main.add(inputPanel, BorderLayout.WEST);

        model = new DefaultTableModel(
                new String[]{"Product Name", "Price", "Rating"}, 0);

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.BOLD, 15));

        JScrollPane scrollPane = new JScrollPane(table);
        main.add(scrollPane, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(navy);

        bottom.add(deleteBtn);
        bottom.add(exportBtn);

        statsLabel = new JLabel("Products: 0");
        statsLabel.setForeground(Color.YELLOW);

        bottom.add(statsLabel);

        main.add(bottom, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText());
                double rating = Double.parseDouble(ratingField.getText());

                model.addRow(new Object[]{name, price, rating});

                updateStats();

                nameField.setText("");
                priceField.setText("");
                ratingField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Enter valid product details.");
            }
        });

        searchBtn.addActionListener(e -> {

            String keyword = searchField.getText().trim().toLowerCase();

            for (int i = 0; i < table.getRowCount(); i++) {

                String product =
                        model.getValueAt(i,0).toString().toLowerCase();

                if(product.contains(keyword)) {
                    table.setRowSelectionInterval(i,i);
                    return;
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Product not found.");
        });

        deleteBtn.addActionListener(e -> {

            int row = table.getSelectedRow();

            if(row >= 0) {
                model.removeRow(row);
                updateStats();
            }
        });

        exportBtn.addActionListener(e -> exportCSV());

        add(main);
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 16));

        return label;
    }

    private void updateStats() {

        statsLabel.setText("Products: " + model.getRowCount());
    }

    private void exportCSV() {

        try {

            FileWriter writer = new FileWriter("products.csv");

            writer.write("Product Name,Price,Rating\n");

            for(int i=0;i<model.getRowCount();i++) {

                writer.write(
                        model.getValueAt(i,0)+","+
                        model.getValueAt(i,1)+","+
                        model.getValueAt(i,2)+"\n");
            }

            writer.close();

            JOptionPane.showMessageDialog(this,
                    "CSV Exported Successfully!");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Error exporting CSV.");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ProductCatalogManager().setVisible(true);
        });
    }
}
