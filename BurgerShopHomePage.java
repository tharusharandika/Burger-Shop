import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BurgerShopHomePage extends JFrame{
	private JLabel lblTitle;
	private JLabel lblImage;
	
	private JButton btnPlaceOrder;
	private JButton btnSearchOrder;
	private JButton btnViewOrder;
	private JButton btnUpdateOrderDetails;
	private JButton btnExit;
	
	public BurgerShopHomePage(){
		setSize(800,600);
		setTitle("Burger Shop");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());
		
		JPanel leftPanel=new JPanel();
		leftPanel.setLayout(new BorderLayout());
		leftPanel.setBackground(Color.WHITE);
		leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		lblTitle=new JLabel("Welcome to Burgers");
		lblTitle.setFont(new Font("Arial",Font.BOLD,30));
		lblTitle.setForeground(Color.ORANGE);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		leftPanel.add(lblTitle, BorderLayout.NORTH);
		
		lblImage=new JLabel();
		ImageIcon burgerImage=new ImageIcon("D:\\iCET\\Object Orientat Programming\\BurgerShop\\Burger.png");
		lblImage.setIcon(burgerImage);
		lblImage.setHorizontalAlignment(JLabel.CENTER);
		leftPanel.add(lblImage,BorderLayout.CENTER);
		
		JPanel buttonPanel=new JPanel(new GridLayout(5,1,20,20));
		buttonPanel.setBackground(Color.GRAY);
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(100,75,100,75));
		
		btnPlaceOrder=new JButton("Place Order");
		btnPlaceOrder.setFont(new Font("Arial",1,20));
		btnPlaceOrder.setBackground(new Color(200,50,50));
		btnPlaceOrder.setForeground(Color.WHITE);
		btnPlaceOrder.setFocusPainted(false);
		btnPlaceOrder.addActionListener(e -> {
			new PlaceOrder().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnPlaceOrder);
		
		btnSearchOrder=new JButton("Search");
		btnSearchOrder.setFont(new Font("Arial",1,20));
		btnSearchOrder.setBackground(new Color(200,50,50));
		btnSearchOrder.setForeground(Color.WHITE);
		btnSearchOrder.setFocusPainted(false);
		btnSearchOrder.addActionListener(e -> {
			new SearchHomePage().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnSearchOrder);
		
		btnViewOrder=new JButton("View Order");
		btnViewOrder.setFont(new Font("Arial",1,20));
		btnViewOrder.setBackground(new Color(200,50,50));
		btnViewOrder.setForeground(Color.WHITE);
		btnViewOrder.setFocusPainted(false);
		btnViewOrder.addActionListener(e -> {
			new ViewOrdersHomePage().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnViewOrder);
		
		btnUpdateOrderDetails=new JButton("Update Order Details");
		btnUpdateOrderDetails.setFont(new Font("Arial",1,20));
		btnUpdateOrderDetails.setBackground(new Color(200,50,50));
		btnUpdateOrderDetails.setForeground(Color.WHITE);
		btnUpdateOrderDetails.setFocusPainted(false);
		btnUpdateOrderDetails.addActionListener(e -> {
			new UpdateOrder().setVisible(true);
			dispose();
		});
		buttonPanel.add(btnUpdateOrderDetails);
		
		JPanel exitPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
		exitPanel.setBackground(Color.GRAY);
		
		btnExit=new JButton("Exit");
		btnExit.setFont(new Font("Arial",1,20));
		btnExit.setBackground(new Color(200,50,50));
		btnExit.setForeground(Color.WHITE);
		btnExit.addActionListener(e -> System.exit(0));
		btnExit.setFocusPainted(false);
		exitPanel.add(btnExit);
		
		buttonPanel.add(exitPanel);
		add(leftPanel,BorderLayout.CENTER);
		add(buttonPanel,BorderLayout.EAST);
	}
	public static void main(String args[]){
		new BurgerShopHomePage().setVisible(true);
	}
}
