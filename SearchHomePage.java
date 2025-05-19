import javax.swing.*;
import java.awt.*;

public class SearchHomePage extends JFrame {
	private JLabel lblTitle;
	private JLabel lblImage;
	private JLabel lblSearchOrdersTitle;

	private JButton btnSearchBestCustomer;
	private JButton btnSearchOrder;
	private JButton btnSearchCustomer;
	private JButton btnExit;

	public SearchHomePage() {
		setSize(800, 600);
		setTitle("Search Orders");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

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

		lblSearchOrdersTitle = new JLabel("Search Orders");
		lblSearchOrdersTitle.setFont(new Font("Arial", Font.BOLD, 25));
		lblSearchOrdersTitle.setForeground(Color.WHITE);
		lblSearchOrdersTitle.setHorizontalAlignment(JLabel.CENTER);
		lblSearchOrdersTitle.setOpaque(true);
		lblSearchOrdersTitle.setBackground(new Color(200, 50, 50));
		rightPanel.add(lblSearchOrdersTitle, BorderLayout.NORTH);

		JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 20, 20));
		buttonPanel.setBackground(Color.GRAY);
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(100, 75, 100, 75));

		btnSearchBestCustomer = new JButton("Search Best Customer");
		btnSearchBestCustomer.setFont(new Font("Arial", Font.BOLD, 20));
		btnSearchBestCustomer.setBackground(new Color(200, 50, 50));
		btnSearchBestCustomer.setForeground(Color.WHITE);
		btnSearchBestCustomer.setFocusPainted(false);
		btnSearchBestCustomer.addActionListener(e -> {
			new SearchBestCustomer().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnSearchBestCustomer);

		btnSearchOrder = new JButton("Search Order Details");
		btnSearchOrder.setFont(new Font("Arial", Font.BOLD, 20));
		btnSearchOrder.setBackground(new Color(200, 50, 50));
		btnSearchOrder.setForeground(Color.WHITE);
		btnSearchOrder.setFocusPainted(false);
		btnSearchOrder.addActionListener(e -> {
			new SearchOrderDetail().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnSearchOrder);

		btnSearchCustomer = new JButton("Search Customer");
		btnSearchCustomer.setFont(new Font("Arial", Font.BOLD, 20));
		btnSearchCustomer.setBackground(new Color(200, 50, 50));
		btnSearchCustomer.setForeground(Color.WHITE);
		btnSearchCustomer.setFocusPainted(false);
		btnSearchCustomer.addActionListener(e -> {
			new SearchCustomer().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnSearchCustomer);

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
		//new SearchHomePage().setVisible(true);
	}
}
