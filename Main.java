import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
  
  JFrame window;
  Container con;
  JPanel actionPanel;
  JPanel messagePanel;
  JPanel statsPanel;
  JPanel mainActionPanel;
  JLabel strengthLabel;
  JLabel intelligenceLabel;
  JLabel moneyLabel;
  int strengthValue = 0;
  int intelligenceValue = 0;
  int moneyValue = 0;

  JTextArea textArea;
  JScrollPane scrollPanel;
  JButton button;
  JButton button2;
  JButton button3;
  JButton button4;
  JButton button5;
  JButton button6;
  JButton button7;
  JButton button8;
  JButton button9;
  

  public static void main(String[] args) {
    new Main();
  }

  public Main() {
    window = new JFrame();
    window.setSize(800, 600); // width, height
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    window.setLayout(null);
    window.setResizable(false);
    con = window.getContentPane();
    con.setBackground(java.awt.Color.BLACK);

    statsPanel = new JPanel();
    statsPanel.setBounds(210, 0, 400, 100); // x, y, width, height
    statsPanel.setBackground(java.awt.Color.BLACK);
    statsPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE));
    statsPanel.setLayout(new GridLayout(1,4));
    con.add(statsPanel);

    strengthLabel = new JLabel("Strength: " + strengthValue);
    strengthLabel.setForeground(java.awt.Color.WHITE);
    intelligenceLabel = new JLabel("Intelligence: " + intelligenceValue);
    intelligenceLabel.setForeground(java.awt.Color.WHITE);
    moneyLabel = new JLabel("Money: $" + moneyValue);
    moneyLabel.setForeground(java.awt.Color.WHITE);

    // --- Main Action Panel (Middle) ---
    mainActionPanel = new JPanel();
    mainActionPanel.setBounds(210, 150, 400, 200); // x, y, width, height
    mainActionPanel.setBackground(java.awt.Color.BLACK);
    mainActionPanel.setLayout(new GridLayout(3,1,10,10));
    con.add(mainActionPanel);

    // --- Action Panel (Left Side - inside Scroll) ---
    actionPanel = new JPanel();
    // Use BoxLayout (Y_AXIS) to stack buttons vertically
    actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS));
    actionPanel.setBackground(java.awt.Color.BLACK);
    // REMOVED: actionPanel.setBounds(...) -> Let the ScrollPane handle the size

    // --- Scroll Pane ---
    scrollPanel = new JScrollPane(actionPanel);
    scrollPanel.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
    scrollPanel.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    scrollPanel.getVerticalScrollBar().setUnitIncrement(10); // Smooth scrolling
    // Size and position of the scroll pane
    scrollPanel.setBounds(0, 100, 210, 100); // x, y, width, height
    // Removes the border around the scroll pane for a cleaner look
    scrollPanel.setBorder(null); 
    con.add(scrollPanel);

    // --- Message Panel (Below) ---
    messagePanel = new JPanel();
    messagePanel.setBounds(100, 400, 600, 100); // x, y, width, height
    messagePanel.setBackground(java.awt.Color.BLACK);
    messagePanel.setBorder(BorderFactory.createLineBorder(Color.WHITE));
    con.add(messagePanel);

    button = new JButton("Be Born");
    button.setBounds(0, 0, 200, 100); // x, y, width, height
    button.setBackground(Color.black);
    button.setForeground(Color.white);
    button.addActionListener(new BornEventListener());
    configureButton(button);
    actionPanel.add(button);

    button2 = new JButton("Grow up");
    button2.setBounds(0, 0, 200, 100); // x, y, width, height
    button2.setBackground(Color.black);
    button2.setForeground(Color.white);
    configureButton(button2);
    button2.addActionListener(new GrowUpEventListener());
    

    button3 = new JButton("Go school");
    button3.setBounds(0, 0, 200, 100); // x, y, width, height
    button3.setBackground(Color.black);
    button3.setForeground(Color.white);
    configureButton(button3);
    button3.addActionListener(new SchoolEventListener());
    

    button4 = new JButton("Get a job");
    button4.setBounds(0, 0, 200, 100); // x, y, width, height
    button4.setBackground(Color.black);
    button4.setForeground(Color.white);
    configureButton(button4);
    button4.addActionListener(new GetJobEventListener());

    button5 = new JButton("Work");
    button5.setBounds(0, 0, 200, 200); // x, y, width, height
    button5.setBackground(Color.black); 
    button5.setForeground(Color.white);
    configureButton(button5);
    button5.addActionListener(new WorkEventListener());

    button6 = new JButton("Get Gym Membership ($50)");
    button6.setBounds(0, 0, 200, 200); // x, y, width, height
    button6.setBackground(Color.black);
    button6.setForeground(Color.white);
    configureButton(button6);
    button6.addActionListener(new GetGymMembershipEventListener());

    button7 = new JButton("Go to Gym");
    button7.setBounds(0, 0, 200, 200); // x, y, width, height
    button7.setBackground(Color.black);
    button7.setForeground(Color.white);
    configureButton(button7);
    button7.addActionListener(new GoToGymEventListener());

    button8 = new JButton("Get Library membership ($30)");
    button8.setBounds(0, 0, 200, 200); // x, y, width, height
    button8.setBackground(Color.black);
    button8.setForeground(Color.white);
    configureButton(button8);
    button8.addActionListener(new GetLibraryMembershipEventListener());

    button9 = new JButton("Go to Library");
    button9.setBounds(0, 0, 200, 200); // x, y, width, height
    button9.setBackground(Color.black);
    button9.setForeground(Color.white);
    configureButton(button9);
    button9.addActionListener(new GoToLibraryEventListener());


    window.setVisible(true);
  }

  // --- NEW HELPER METHOD ---
  // Call this on every button to make them look the same
  private void configureButton(JButton btn) {
      // Set a Maximum size to prevent stretching
      // Set a Preferred size to ensure they are tall enough
      Dimension btnSize = new Dimension(190, 50); 
      btn.setMaximumSize(btnSize);
      btn.setPreferredSize(btnSize);
      btn.setMinimumSize(btnSize);
      
      btn.setBackground(Color.black);
      btn.setForeground(Color.white);
      btn.setFocusPainted(false); // Removes the little highlight box on text
      
      // Center the button in the column
      btn.setAlignmentX(Component.CENTER_ALIGNMENT);
  }
    
    
  public void BornEvent() {
      textArea = new JTextArea("You have been born!");
      textArea.setForeground(java.awt.Color.WHITE);
      textArea.setBackground(null);
      textArea.setFont(new Font("Times New Roman", Font.PLAIN, 26));
      textArea.setBounds(100, 400, 600, 100); // x, y, width, height
      messagePanel.add(textArea, BorderLayout.CENTER);

      actionPanel.add(button2);

      statsPanel.add(strengthLabel);
      statsPanel.add(intelligenceLabel);  
      statsPanel.add(moneyLabel);

      actionPanel.remove(button);
      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }

  public void GrowUpEvent() {
      textArea.setText(null);
      textArea.setText("You have grown up!");

      messagePanel.add(textArea, BorderLayout.CENTER);

      actionPanel.add(button3);

      actionPanel.remove(button2);
      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }
    
  public void SchoolEvent() {
      textArea.setText(null);
      textArea.setText("You have gone to school and graduated!");

      messagePanel.add(textArea, BorderLayout.CENTER);
      intelligenceValue += 10;
      intelligenceLabel.setText("Intelligence: " + intelligenceValue);

      actionPanel.add(button4);
      actionPanel.add(button6);
      actionPanel.add(button8);

      actionPanel.remove(button3);
      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }
  
  public void GetJobEvent() {
      textArea.setText(null);
      textArea.setText("You got a job!");

      messagePanel.add(textArea, BorderLayout.CENTER);

      mainActionPanel.add(button5);

      actionPanel.remove(button4);
      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }
  
  public void WorkEvent() {
      textArea.setText(null);
      textArea.setText("You worked and earned money!");
      
      messagePanel.add(textArea, BorderLayout.CENTER);
      moneyValue += 20;
      moneyLabel.setText("Money: $" + moneyValue);

      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }

  public void GetGymMembershipEvent() {
      messagePanel.add(textArea, BorderLayout.CENTER);
      if (moneyValue < 50) {
          textArea.setText(null);
          textArea.setText("You don't have enough money to get a gym membership!");
      }
      else {
          textArea.setText(null);
          textArea.setText("You got a gym membership!");
          moneyValue -= 50;
          moneyLabel.setText("Money: $" + moneyValue);
          mainActionPanel.add(button7);
          actionPanel.remove(button6);
      }
      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }

    public void GoToGymEvent() {
      textArea.setText(null);
      textArea.setText("You went to the gym and worked out!");
      
      messagePanel.add(textArea, BorderLayout.CENTER);
      strengthValue += 10;
      strengthLabel.setText("Strength: " + strengthValue);

      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }

    public void GetLibraryMembershipEvent() {
      messagePanel.add(textArea, BorderLayout.CENTER);
      if (moneyValue < 30) {
          textArea.setText(null);
          textArea.setText("You don't have enough money to get a library membership!");
      }
      else {
          textArea.setText(null);
          textArea.setText("You got a library membership!");
          moneyValue -= 30;
          moneyLabel.setText("Money: $" + moneyValue);
          mainActionPanel.add(button9);
          actionPanel.remove(button8);
      }
      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }

    public void GoToLibraryEvent() {
      textArea.setText(null);
      textArea.setText("You went to the library and studied!");
      
      messagePanel.add(textArea, BorderLayout.CENTER);
      intelligenceValue += 10;
      intelligenceLabel.setText("Intelligence: " + intelligenceValue);

      actionPanel.revalidate();
      actionPanel.repaint();
      scrollPanel.revalidate();
      scrollPanel.repaint();
      messagePanel.revalidate();
      messagePanel.repaint();
    }

  


    public class BornEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        BornEvent();
      }
    }
    public class GrowUpEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        GrowUpEvent();
      }
    }
    public class SchoolEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        SchoolEvent();
      }
    }
    public class GetJobEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        GetJobEvent();
      }
    }
    public class WorkEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        WorkEvent();
      }
    }
    public class GetGymMembershipEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        GetGymMembershipEvent();
      }
    }

    public class GoToGymEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        GoToGymEvent();
      }
    }

    public class GetLibraryMembershipEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        GetLibraryMembershipEvent();
      }
    }
    public class GoToLibraryEventListener implements ActionListener {
      @Override
      public void actionPerformed(ActionEvent event) {
        GoToLibraryEvent();
      }
    }
}