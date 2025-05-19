import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SearchCustomer extends JFrame {
	private JLabel lblTitle, lblSubTitle;
	private JLabel lblCustomerId;
	private JTextField txtCustomerId;
	private JTable table;
	private DefaultTableModel tableModel;
	private JButton btnBack;

	public SearchCustomer() {
		setSize(500, 500);
		setTitle("Search Customer");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		lblTitle = new JLabel("Search Customer");
		lblTitle.setFont(new Font("Arial", Font.BOLD, 25));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(200, 50, 50));
		add(lblTitle, BorderLayout.NORTH);

		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(Color.WHITE);
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		inputPanel.setBackground(Color.WHITE);
		lblCustomerId = new JLabel("Enter Customer Id:");
		lblCustomerId.setPreferredSize(new Dimension(120, 25));
		txtCustomerId = new JTextField(10);
		txtCustomerId.addActionListener(e -> searchCustomer());
		inputPanel.add(lblCustomerId);
		inputPanel.add(txtCustomerId);

		JPanel centerPanel = new JPanel();
		centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
		centerPanel.setBackground(Color.WHITE);

		JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		namePanel.setBackground(Color.WHITE);
		JLabel lblName = new JLabel("Name:");
		lblName.setPreferredSize(new Dimension(120, 25));
		JLabel lblNameValue = new JLabel("");
		namePanel.add(lblName);
		namePanel.add(lblNameValue);
		centerPanel.add(namePanel);
		centerPanel.add(Box.createVerticalStrut(10)); // Spacing

		lblSubTitle = new JLabel("Order Details");
		lblSubTitle.setFont(new Font("Arial", Font.BOLD, 20));
		lblSubTitle.setForeground(Color.WHITE);
		lblSubTitle.setHorizontalAlignment(JLabel.CENTER);
		lblSubTitle.setOpaque(true);
		lblSubTitle.setBackground(new Color(200, 50, 50));
		lblSubTitle.setPreferredSize(new Dimension(120, 25));
		centerPanel.add(lblSubTitle);
		centerPanel.add(Box.createVerticalStrut(10)); // Spacing

		String[] columnNames = {"Order Id", "Order QTY", "Total"};
		tableModel = new DefaultTableModel(columnNames, 0);
		table = new JTable(tableModel);
		table.setEnabled(false);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		centerPanel.add(scrollPane);

		mainPanel.add(inputPanel, BorderLayout.NORTH);
		mainPanel.add(centerPanel, BorderLayout.CENTER);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.setBackground(Color.WHITE);

		btnBack = new JButton("Back");
		btnBack.setBackground(new Color(200, 50, 50));
		btnBack.setForeground(Color.WHITE);
		btnBack.setFocusPainted(false);
		btnBack.addActionListener(e -> {
			new BurgerShopHomePage().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnBack);

		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		add(mainPanel, BorderLayout.CENTER);
	}

	private void searchCustomer() {
		
	}

	private void clearFields() {
		txtCustomerId.setText("");
	}

	public static void main(String[] args) {
		//new SearchCustomer().setVisible(true);
	}
}
