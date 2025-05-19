import javax.swing.*;
import java.awt.*;

public class SearchOrderDetail extends JFrame {
	private JLabel lblTitle;
	private JLabel lblCustomerIdValue;
	private JLabel lblCustomerNameValue;
	private JLabel lblQtyValue;
	private JLabel lblTotalValue;
	private JLabel lblOrderStatusValue;

	private JLabel lblOrderId;
	private JTextField txtOrderId;
	private JButton btnBack;

	public SearchOrderDetail() {
		setSize(500, 500);
		setTitle("Search Order Detail");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		lblTitle = new JLabel("Search Order Details");
		lblTitle.setFont(new Font("Arial", Font.BOLD, 25));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(200, 50, 50));
		add(lblTitle, BorderLayout.NORTH);

		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(Color.WHITE);
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JPanel formPanel = new JPanel();
		formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
		formPanel.setBackground(Color.WHITE);

		JPanel orderIdPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		orderIdPanel.setBackground(Color.WHITE);
		lblOrderId = new JLabel("Enter OrderID:");
		lblOrderId.setPreferredSize(new Dimension(100, 25));
		txtOrderId = new JTextField(10);
		orderIdPanel.add(lblOrderId);
		orderIdPanel.add(txtOrderId);

		JPanel customerIdPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		customerIdPanel.setBackground(Color.WHITE);
		JLabel lblCustomerId = new JLabel("Customer ID:");
		lblCustomerId.setPreferredSize(new Dimension(100, 25));
		lblCustomerIdValue = new JLabel("");
		customerIdPanel.add(lblCustomerId);
		customerIdPanel.add(lblCustomerIdValue);

		JPanel customerNamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		customerNamePanel.setBackground(Color.WHITE);
		JLabel lblCustomerName = new JLabel("Name:");
		lblCustomerName.setPreferredSize(new Dimension(100, 25));
		lblCustomerNameValue = new JLabel("");
		customerNamePanel.add(lblCustomerName);
		customerNamePanel.add(lblCustomerNameValue);

		JPanel qtyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		qtyPanel.setBackground(Color.WHITE);
		JLabel lblQty = new JLabel("QTY:");
		lblQty.setPreferredSize(new Dimension(100, 25));
		lblQtyValue = new JLabel("");
		qtyPanel.add(lblQty);
		qtyPanel.add(lblQtyValue);

		JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		totalPanel.setBackground(Color.WHITE);
		JLabel lblTotal = new JLabel("Total:");
		lblTotal.setPreferredSize(new Dimension(100, 25));
		lblTotalValue = new JLabel("");
		lblTotalValue.setForeground(Color.RED);
		totalPanel.add(lblTotal);
		totalPanel.add(lblTotalValue);

		JPanel orderStatusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		orderStatusPanel.setBackground(Color.WHITE);
		JLabel lblOrderStatus = new JLabel("Order Status:");
		lblOrderStatus.setPreferredSize(new Dimension(100, 25));
		lblOrderStatusValue = new JLabel("");
		lblOrderStatusValue.setForeground(Color.BLUE);
		orderStatusPanel.add(lblOrderStatus);
		orderStatusPanel.add(lblOrderStatusValue);

		formPanel.add(orderIdPanel);
		formPanel.add(Box.createVerticalStrut(20));
		formPanel.add(customerIdPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(customerNamePanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(qtyPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(totalPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(orderStatusPanel);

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

		mainPanel.add(formPanel, BorderLayout.CENTER);
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		add(mainPanel, BorderLayout.CENTER);
	}

	public static void main(String[] args) {
		//new SearchOrderDetail().setVisible(true);
	}
}
