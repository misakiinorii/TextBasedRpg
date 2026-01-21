import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


class Player {
    private int strength = 0;
    private int intelligence = 0;
    private int money = 0;

    public int getStrength() { 
      return strength; 
    }
    public int getIntelligence() { 
      return intelligence; 
    }
    public int getMoney() { 
      return money; 
    }

    public void addStrength(int amount) { 
      this.strength += amount; 
    }
    public void addIntelligence(int amount) { 
      this.intelligence += amount; 
    }
    public void addMoney(int amount) { 
      this.money += amount; 
    }
    
    public boolean spendMoney(int amount) {
        if (this.money >= amount) {
            this.money -= amount;
            return true;
        }
        return false;
    }

    public boolean sufficientMoney(int required) {
        return this.money >= required;
    }

    public boolean sufficientStrength(int required) {
        return this.strength >= required;
    }
    public boolean sufficientIntelligence(int required) {
        return this.intelligence >= required;
    }
}

// --- THE VIEW/CONTROLLER: Handles UI and user input ---
public class Main {
    // Game State
    private Player player = new Player();

    // UI Components
    JFrame window;
    Container con;
    JPanel actionPanel, messagePanel, statsPanel, mainActionPanel;
    JLabel strengthLabel, intelligenceLabel, moneyLabel;
    JTextArea textArea;
    JScrollPane scrollPanel;
    
    // Buttons
    JButton btnBorn, btnGrow, btnSchool, btnGetJob, btnWork;
    JButton btnBuyGym, btnGym, btnBuyLibrary, btnLibrary, btnDate, btnBuyEngagementRing;

    public static void main(String[] args) {
        new Main();
    }

    public Main() {
        createUI();
        initializeButtons();
        window.setVisible(true);
    }

    private void createUI() {
        window = new JFrame("Life Simulator");
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);
        window.setResizable(false);
        con = window.getContentPane();
        con.setBackground(Color.BLACK);

        // Stats Panel
        statsPanel = new JPanel();
        statsPanel.setBounds(210, 0, 400, 100);
        statsPanel.setBackground(Color.BLACK);
        statsPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        statsPanel.setLayout(new GridLayout(1, 3));

        strengthLabel = new JLabel("Strength: 0", SwingConstants.CENTER);
        intelligenceLabel = new JLabel("Intelligence: 0", SwingConstants.CENTER);
        moneyLabel = new JLabel("Money: $0", SwingConstants.CENTER);
        
        Color white = Color.WHITE;
        strengthLabel.setForeground(white);
        intelligenceLabel.setForeground(white);
        moneyLabel.setForeground(white);

        // Panels
        mainActionPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        mainActionPanel.setBounds(250, 150, 400, 200);
        mainActionPanel.setBackground(Color.BLACK);
        con.add(mainActionPanel);

        actionPanel = new JPanel();
        actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS));
        actionPanel.setBackground(Color.BLACK);

        scrollPanel = new JScrollPane(actionPanel);
        scrollPanel.setBounds(0, 100, 240, 300);
        scrollPanel.setBorder(null);
        scrollPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        con.add(scrollPanel);

        messagePanel = new JPanel(new BorderLayout());
        messagePanel.setBounds(100, 420, 600, 100);
        messagePanel.setBackground(Color.BLACK);
        messagePanel.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        con.add(messagePanel);

        textArea = new JTextArea();
        textArea.setForeground(Color.WHITE);
        textArea.setBackground(Color.BLACK);
        textArea.setFont(new Font("Times New Roman", Font.PLAIN, 22));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);
        messagePanel.add(textArea);
    }

    private void initializeButtons() {
        btnBorn = createButton("Be Born", e -> bornEvent());
        btnGrow = createButton("Grow up", e -> growUpEvent());
        btnSchool = createButton("Go school", e -> schoolEvent());
        btnGetJob = createButton("Get a job", e -> getJobEvent());
        btnWork = createButton("Work", e -> workEvent());
        btnBuyGym = createButton("Get Gym Membership ($50)", e -> getGymMembershipEvent());
        btnGym = createButton("Go to Gym", e -> goToGymEvent());
        btnBuyLibrary = createButton("Get Library membership ($30)", e -> getLibraryMembershipEvent());
        btnLibrary = createButton("Go to Library", e -> goToLibraryEvent());
        btnDate = createButton("Go on a Date", e -> dateEvent());
        btnBuyEngagementRing = createButton("Buy Engagement Ring ($500)", e -> buyEngagementRingEvent());

        actionPanel.add(btnBorn);
    }

    private JButton createButton(String text, ActionListener listener) {
        JButton btn = new JButton(text);
        Dimension size = new Dimension(220, 50);
        btn.setMaximumSize(size);
        btn.setPreferredSize(size);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.addActionListener(listener);
        return btn;
    }

    // --- Events ---

    private void updateStatsDisplay() {
        strengthLabel.setText("Strength: " + player.getStrength());
        intelligenceLabel.setText("Intelligence: " + player.getIntelligence());
        moneyLabel.setText("Money: $" + player.getMoney());
    }

    private void bornEvent() {
        textArea.setText("You have been born!");
        statsPanel.add(strengthLabel);
        statsPanel.add(intelligenceLabel);
        statsPanel.add(moneyLabel);
        con.add(statsPanel);
        
        actionPanel.remove(btnBorn);
        actionPanel.add(btnGrow);
        refreshUI();
    }

    private void growUpEvent() {
        textArea.setText("You have grown up!");
        actionPanel.remove(btnGrow);
        actionPanel.add(btnSchool);
        refreshUI();
    }

    private void schoolEvent() {
        player.addIntelligence(10);
        textArea.setText("You graduated! Intelligence +10");
        actionPanel.remove(btnSchool);
        actionPanel.add(btnGetJob);
        actionPanel.add(btnBuyGym);
        actionPanel.add(btnBuyLibrary);
        actionPanel.add(btnDate);
        updateStatsDisplay();
        refreshUI();
    }

    private void getJobEvent() {
        textArea.setText("You got a job! You can now work in the main area.");
        mainActionPanel.add(btnWork);
        actionPanel.remove(btnGetJob);
        refreshUI();
    }

    private void workEvent() {
        player.addMoney(20);
        textArea.setText("You worked hard and earned $20.");
        updateStatsDisplay();
    }

    private void getGymMembershipEvent() {
        if (player.spendMoney(50)) {
            textArea.setText("Membership purchased! Go to the gym in the main area.");
            mainActionPanel.add(btnGym);
            actionPanel.remove(btnBuyGym);
        } else {
            textArea.setText("Not enough money for the gym!");
        }
        updateStatsDisplay();
        refreshUI();
    }

    private void goToGymEvent() {
        player.addStrength(10);
        textArea.setText("You lifted weights! Strength +10");
        updateStatsDisplay();
    }

    private void getLibraryMembershipEvent() {
        if (player.spendMoney(30)) {
            textArea.setText("Library access granted!");
            mainActionPanel.add(btnLibrary);
            actionPanel.remove(btnBuyLibrary);
        } else {
            textArea.setText("Not enough money for the library!");
        }
        updateStatsDisplay();
        refreshUI();
    }

    private void goToLibraryEvent() {
        player.addIntelligence(10);
        textArea.setText("You read some books! Intelligence +10");
        updateStatsDisplay();
    }

    private void dateEvent() {
        if (player.sufficientMoney(200) && player.sufficientStrength(100) && player.sufficientIntelligence(100)) {
            textArea.setText("Woman: Wow! You seem like a great guy!");
            player.spendMoney(50);
            player.addStrength(5);
            player.addIntelligence(5);
            actionPanel.remove(btnDate);
            actionPanel.add(btnBuyEngagementRing);
        } else if (!player.sufficientMoney(200)) {
            textArea.setText("Woman: Sorry, I don't date broke guys! (You need at least $200)");
        } else if (!player.sufficientStrength(100)) {
            textArea.setText("Woman: Sorry, I only like buff guys! (You need at least 100 strength)");
        } else if (!player.sufficientIntelligence(100)) {
            textArea.setText("Woman: Sorry, I only date smart guys! (You need at least 100 intelligence).");
        }
        updateStatsDisplay();
    }

    private void buyEngagementRingEvent() {
        if (player.spendMoney(500)) {
            textArea.setText("You bought an engagement ring! She says YES! You win!");
            actionPanel.remove(btnBuyEngagementRing);
        } else {
            textArea.setText("Not enough money for the engagement ring!");
        }
        updateStatsDisplay();
        refreshUI();
    }

    private void refreshUI() {
        actionPanel.revalidate();
        actionPanel.repaint();
        mainActionPanel.revalidate();
        mainActionPanel.repaint();
        statsPanel.revalidate();
        statsPanel.repaint();
    }
}
