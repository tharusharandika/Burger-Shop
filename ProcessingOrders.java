import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class ProcessingOrders extends JFrame {
	private JLabel lblTitle;
	private JButton btnBack;

	public ProcessingOrders() {
		setSize(500, 500);
		setTitle("Processing Orders");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		
		lblTitle = new JLabel("Processing Orders");
		lblTitle.setFont(new Font("Arial", Font.BOLD, 25));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(200, 50, 50));
		add(lblTitle, BorderLayout.NORTH);
		
		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(Color.WHITE);
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		String[] columnNames = {"Order Id", "Customer ID", "Name", "Order QTY", "Total"};
		DefaultTableModel dtm = new DefaultTableModel(columnNames, 2);
		JTable table = new JTable(dtm);
		table.setEnabled(false);
		JScrollPane scrollPane = new JScrollPane(table);
		mainPanel.add(scrollPane, BorderLayout.CENTER);
		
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
	
	public static void main(String[] args) {
		//new ProcessingOrders().setVisible(true);
	}
}
