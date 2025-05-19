import javax.swing.*;
import java.awt.*;

public class ViewOrdersHomePage extends JFrame {
	private JLabel lblTitle;
	private JLabel lblImage;
	private JLabel lblViewOrdersTitle;

	private JButton btnDeliveredOrders;
	private JButton btnProcessingOrders;
	private JButton btnCanceledOrders;
	private JButton btnExit;

	public ViewOrdersHomePage() {
		setSize(800, 600);
		setTitle("View Orders");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		// Left Panel for Welcome and Image
		JPanel leftPanel = new JPanel();
		leftPanel.setLayout(new BorderLayout());
		leftPanel.setBackground(Color.WHITE);
		leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		lblTitle = new JLabel("Welcome to Burgers");
		lblTitle.setFont(new Font("Arial", Font.BOLD, 30));
		lblTitle.setForeground(Color.ORANGE);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		leftPanel.add(lblTitle, BorderLayout.NORTH);

		lblImage = new JLabel();
		ImageIcon burgerImage=new ImageIcon("D:\\iCET\\Object Orientat Programming\\BurgerShop\\Burger.png");
		lblImage.setIcon(burgerImage);
		lblImage.setHorizontalAlignment(JLabel.CENTER);
		leftPanel.add(lblImage, BorderLayout.CENTER);

		JPanel rightPanel = new JPanel();
		rightPanel.setLayout(new BorderLayout());
		rightPanel.setBackground(Color.GRAY);
		rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		lblViewOrdersTitle = new JLabel("View Orders");
		lblViewOrdersTitle.setFont(new Font("Arial", Font.BOLD, 25));
		lblViewOrdersTitle.setForeground(Color.WHITE);
		lblViewOrdersTitle.setHorizontalAlignment(JLabel.CENTER);
		lblViewOrdersTitle.setOpaque(true);
		lblViewOrdersTitle.setBackground(new Color(200, 50, 50));
		rightPanel.add(lblViewOrdersTitle, BorderLayout.NORTH);

		JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 20, 20));
		buttonPanel.setBackground(Color.GRAY);
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(100, 75, 100, 75));

		btnDeliveredOrders = new JButton("Delivered Orders");
		btnDeliveredOrders.setFont(new Font("Arial", Font.BOLD, 20));
		btnDeliveredOrders.setBackground(new Color(200, 50, 50));
		btnDeliveredOrders.setForeground(Color.WHITE);
		btnDeliveredOrders.setFocusPainted(false);
		btnDeliveredOrders.addActionListener(e -> {
			new DeliveredOrders().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnDeliveredOrders);

		btnProcessingOrders = new JButton("Processing Orders");
		btnProcessingOrders.setFont(new Font("Arial", Font.BOLD, 20));
		btnProcessingOrders.setBackground(new Color(200, 50, 50));
		btnProcessingOrders.setForeground(Color.WHITE);
		btnProcessingOrders.setFocusPainted(false);
		btnProcessingOrders.addActionListener(e -> {
			new ProcessingOrders().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnProcessingOrders);

		btnCanceledOrders = new JButton("Canceled Orders");
		btnCanceledOrders.setFont(new Font("Arial", Font.BOLD, 20));
		btnCanceledOrders.setBackground(new Color(200, 50, 50));
		btnCanceledOrders.setForeground(Color.WHITE);
		btnCanceledOrders.setFocusPainted(false);
		btnCanceledOrders.addActionListener(e -> {
			new CanceledOrders().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnCanceledOrders);

		btnExit = new JButton("Exit");
		btnExit.setFont(new Font("Arial", Font.BOLD, 20));
		btnExit.setBackground(new Color(200, 50, 50));
		btnExit.setForeground(Color.WHITE);
		btnExit.setFocusPainted(false);
		btnExit.addActionListener(e -> {
			new BurgerShopHomePage().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnExit);

		rightPanel.add(buttonPanel, BorderLayout.CENTER);

		add(leftPanel, BorderLayout.CENTER);
		add(rightPanel, BorderLayout.EAST);
	}

	public static void main(String[] args) {
		//new ViewOrdersHomePage().setVisible(true);
	}
}
