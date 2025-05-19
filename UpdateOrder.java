import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UpdateOrder extends JFrame{
	private JLabel lblTitle;
	private JComboBox<String> cmbOrderStatus;
	private JTextField txtOrderId, txtCustomerId, txtName, txtQty, txtTotal;
	private JLabel lblWarning;
	private JButton btnUpdate, btnBack;
	private String[] orderDetails;

	public UpdateOrder() {
		setSize(500, 500);
		setTitle("Update Order");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		lblTitle = new JLabel("Update Order");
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

		JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		statusPanel.setBackground(Color.WHITE);
		JLabel lblOrderStatus = new JLabel("Order Status:");
		lblOrderStatus.setPreferredSize(new Dimension(100, 25));
		cmbOrderStatus = new JComboBox<>(new String[]{"Pending...", "Preparing...", "Delivered", "Cancelled"});
		cmbOrderStatus.setEnabled(true);
		statusPanel.add(lblOrderStatus);
		statusPanel.add(cmbOrderStatus);

		lblWarning = new JLabel("");
		lblWarning.setForeground(Color.RED);
		lblWarning.setAlignmentX(Component.CENTER_ALIGNMENT);

		JPanel orderIdPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		orderIdPanel.setBackground(Color.WHITE);
		JLabel lblOrderId = new JLabel("Order Id:");
		lblOrderId.setPreferredSize(new Dimension(100, 25));
		txtOrderId = new JTextField(10);
		txtOrderId.addActionListener(e -> searchOrder());
		orderIdPanel.add(lblOrderId);
		orderIdPanel.add(txtOrderId);

		JPanel customerIdPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		customerIdPanel.setBackground(Color.WHITE);
		JLabel lblCustomerId = new JLabel("Customer Id:");
		lblCustomerId.setPreferredSize(new Dimension(100, 25));
		txtCustomerId = new JTextField(10);
		txtCustomerId.setEnabled(false);
		customerIdPanel.add(lblCustomerId);
		customerIdPanel.add(txtCustomerId);

		JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		namePanel.setBackground(Color.WHITE);
		JLabel lblName = new JLabel("Name:");
		lblName.setPreferredSize(new Dimension(100, 25));
		txtName = new JTextField(10);
		txtName.setEnabled(false);
		namePanel.add(lblName);
		namePanel.add(txtName);

		JPanel qtyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		qtyPanel.setBackground(Color.WHITE);
		JLabel lblQty = new JLabel("Order QTY:");
		lblQty.setPreferredSize(new Dimension(100, 25));
		txtQty = new JTextField(10);
		txtQty.setEnabled(false);
		qtyPanel.add(lblQty);
		qtyPanel.add(txtQty);

		JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		totalPanel.setBackground(Color.WHITE);
		JLabel lblTotal = new JLabel("Total:");
		lblTotal.setPreferredSize(new Dimension(100, 25));
		txtTotal = new JTextField(10);
		txtTotal.setEnabled(false);
		txtTotal.setForeground(Color.RED);
		totalPanel.add(lblTotal);
		totalPanel.add(txtTotal);

		formPanel.add(statusPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(lblWarning);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(orderIdPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(customerIdPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(namePanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(qtyPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(totalPanel);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.setBackground(Color.WHITE);

		btnUpdate = new JButton("Update Order");
		btnUpdate.setBackground(new Color(0, 128, 0));
		btnUpdate.setForeground(Color.WHITE);
		btnUpdate.setFocusPainted(false);
		btnUpdate.addActionListener(e -> updateOrder());
		buttonPanel.add(btnUpdate);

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

	private void searchOrder() {
		
	}

	private void updateOrder() {
		
	}


	private void clearFields() {
		cmbOrderStatus.setSelectedIndex(0);
		txtOrderId.setText("");
		txtCustomerId.setText("");
		txtName.setText("");
		txtQty.setText("");
		txtTotal.setText("");
		lblWarning.setText("");
		btnUpdate.setEnabled(true);
	}

	public static void main(String[] args) {
		//new UpdateOrder().setVisible(true);
	}
}
