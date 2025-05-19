import javax.swing.*;
import java.awt.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.*;

public class PlaceOrder extends JFrame{
	private JLabel lblTitle;
	private JLabel lblStatusValue;
	private JLabel lblTotalValue;
	
	private JButton btnPlaceOrder;
	private JButton btnBack;
	private JButton btnCancel;
	
	private JLabel lblOrderId;
	private JLabel lblCustomerId;
	private JLabel lblCustomerName;
	private JLabel lblBurgerQty;
	private JLabel lblOrderStatus;
	private JLabel lblTotal;
	
	private JTextField txtOrderId;
	private JTextField txtCustomerId;
	private JTextField txtCustomerName;
	private JTextField txtBurgerQty;
	
	private int orderIdCounter=1;
	private int customerIdCounter=1;
	private final int BURGER_PRICE=500;
	
	public PlaceOrder(){
		setSize(500,500);
		setTitle("Place Order");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		
		lblTitle=new JLabel("Place Order");
		lblTitle.setFont(new Font("Arial",Font.BOLD,25));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		lblTitle.setOpaque(true);
		lblTitle.setBackground(new Color(200,50,50));
		add(lblTitle, BorderLayout.NORTH);
		
		JPanel mainPanel=new JPanel(new BorderLayout());
		mainPanel.setBackground(Color.WHITE);
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		JPanel formPanel=new JPanel();
		formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
		formPanel.setBackground(Color.WHITE);
		
		JPanel orderIdPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		orderIdPanel.setBackground(Color.WHITE);
		lblOrderId=new JLabel("Order Id:");
		lblOrderId.setPreferredSize(new Dimension(100,25));
		txtOrderId=new JTextField(generateOrderId(),10);
		txtOrderId.setEditable(false);
		orderIdPanel.add(lblOrderId);
		orderIdPanel.add(txtOrderId);
		
		JPanel customerIdPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		customerIdPanel.setBackground(Color.WHITE);
		lblCustomerId=new JLabel("Customer Id:");
		lblCustomerId.setPreferredSize(new Dimension(100,25));
		txtCustomerId=new JTextField(generateCustomerId(),10);
		txtCustomerId.setEditable(false);
		customerIdPanel.add(lblCustomerId);
		customerIdPanel.add(txtCustomerId);
		
		JPanel customerNamePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		customerNamePanel.setBackground(Color.WHITE);
		lblCustomerName=new JLabel("Customer Name:");
		lblCustomerName.setPreferredSize(new Dimension(100,25));
		txtCustomerName=new JTextField(10);
		customerNamePanel.add(lblCustomerName);
		customerNamePanel.add(txtCustomerName);
		
		JPanel burgerQtyPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		burgerQtyPanel.setBackground(Color.WHITE);
		lblBurgerQty=new JLabel("Burger Qty:");
		lblBurgerQty.setPreferredSize(new Dimension(100, 25));
		txtBurgerQty=new JTextField(10);
		txtBurgerQty.getDocument().addDocumentListener(new DocumentListener() {
			public void insertUpdate(DocumentEvent e){updateNetTotal();}
			public void removeUpdate(DocumentEvent e){updateNetTotal();}
			public void changedUpdate(DocumentEvent e){updateNetTotal();}
		});
		burgerQtyPanel.add(lblBurgerQty);
		burgerQtyPanel.add(txtBurgerQty);
		
		JPanel orderStatusPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		orderStatusPanel.setBackground(Color.WHITE);
		lblOrderStatus=new JLabel("Order Status:");
		lblOrderStatus.setPreferredSize(new Dimension(100, 25));
		lblStatusValue=new JLabel("Pending...");
		lblStatusValue.setForeground(Color.BLUE);
		orderStatusPanel.add(lblOrderStatus);
		orderStatusPanel.add(lblStatusValue);
		
		JPanel totalPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		totalPanel.setBackground(Color.WHITE);
		lblTotal=new JLabel("NET Total:");
		lblTotal.setPreferredSize(new Dimension(100,25));
		lblTotalValue=new JLabel("0.00");
		lblTotalValue.setForeground(Color.RED);
		totalPanel.add(lblTotal);
		totalPanel.add(lblTotalValue);
		
		formPanel.add(orderIdPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(customerIdPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(customerNamePanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(burgerQtyPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(orderStatusPanel);
		formPanel.add(Box.createVerticalStrut(10));
		formPanel.add(totalPanel);
		
		JSeparator separator=new JSeparator(SwingConstants.VERTICAL);
		separator.setPreferredSize(new Dimension(1, 200));
		mainPanel.add(separator, BorderLayout.CENTER);
		
		JPanel buttonPanel=new JPanel();
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
		buttonPanel.setBackground(Color.WHITE);
		
		btnPlaceOrder=new JButton("Place Order");
		btnPlaceOrder.setBackground(new Color(0, 128, 0));
		btnPlaceOrder.setForeground(Color.WHITE);
		btnPlaceOrder.setFocusPainted(false);
		btnPlaceOrder.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnPlaceOrder.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e){
				calculateAndDisplayNetTotalOnPlaceOrder();
			}
		});
		buttonPanel.add(btnPlaceOrder);
		buttonPanel.add(Box.createVerticalStrut(10));

		btnBack=new JButton("Back to home page");
		btnBack.setBackground(new Color(200, 50, 50));
		btnBack.setForeground(Color.WHITE);
		btnBack.setFocusPainted(false);
		btnBack.addActionListener(e -> {
			new BurgerShopHomePage().setVisible(true);
			dispose();
		});
		btnBack.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(btnBack);
		buttonPanel.add(Box.createVerticalStrut(10));
		
		btnCancel = new JButton("Cancel");
		btnCancel.setBackground(new Color(200, 50, 50));
		btnCancel.setForeground(Color.WHITE);
		btnCancel.setFocusPainted(false);
		btnCancel.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(btnCancel);
		
		mainPanel.add(formPanel, BorderLayout.WEST);
		mainPanel.add(buttonPanel, BorderLayout.EAST);
		
		add(mainPanel,BorderLayout.CENTER);
		
		updateNetTotal();
	}
		
	private String generateOrderId(){
		return String.format("O%03d", orderIdCounter++);
	}

	private String generateCustomerId(){
		return String.format("C%03d", customerIdCounter++);
	}
	private boolean isValidInteger(String input) {
		if (input == null || input.trim().isEmpty()) return false;
		return input.trim().matches("\\d+");
	}
	private void updateNetTotal(){
		int qty=0;
		String qtyText=txtBurgerQty.getText().trim();
		if(isValidInteger(qtyText)){
			qty=Integer.parseInt(qtyText);
		}
		if(qty<=0)qty=1;
		double netTotal=qty*BURGER_PRICE;
		lblTotalValue.setText(String.format("%.2f",netTotal));
	}
	private void calculateAndDisplayNetTotalOnPlaceOrder(){
		int qty=0;
		String qtyText=txtBurgerQty.getText().trim();
		if(isValidInteger(qtyText)){
			qty=Integer.parseInt(qtyText);
		}
		if(qty<=0)qty=1;
		double netTotal=qty*BURGER_PRICE;
		lblTotalValue.setText(String.format("%.2f", netTotal));
		JOptionPane.showMessageDialog(this,"Order placed successfully! NET Total: "+String.format("%.2f",netTotal));
	}
	public static void main(String args[]){
		//new PlaceOrder().setVisible(true);
	}
}
