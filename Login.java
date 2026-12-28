package com.ers;
import javax.swing.*;import javax.swing.border.EmptyBorder;import java.awt.*;import java.util.Arrays;
public class Login extends JFrame {
 JTextField user=UI.field();JPasswordField pass=new JPasswordField(20);
 Login(){super("Employee Records | Admin Login");setSize(850,540);setMinimumSize(new Dimension(760,500));setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
  JPanel root=new JPanel(new GridLayout(1,2));root.setBackground(UI.BG);
  JPanel brand=new JPanel();brand.setBackground(UI.NAVY);brand.setBorder(new EmptyBorder(55,42,45,42));brand.setLayout(new BoxLayout(brand,BoxLayout.Y_AXIS));
  JLabel mark=new JLabel("ERS  /  PEOPLE FIRST");mark.setForeground(new Color(155,195,255));mark.setFont(new Font("SansSerif",1,15));brand.add(mark);brand.add(Box.createVerticalGlue());
  JLabel title=new JLabel("<html>Employee<br>Management<br>System</html>");title.setForeground(Color.WHITE);title.setFont(new Font("SansSerif",1,34));brand.add(title);brand.add(Box.createVerticalStrut(18));
  JLabel sub=new JLabel("<html>One place to manage your workforce,<br>records and organization insights.</html>");sub.setForeground(new Color(205,216,232));sub.setFont(new Font("SansSerif",0,15));brand.add(sub);brand.add(Box.createVerticalGlue());
  JLabel foot=new JLabel("SECURE ADMINISTRATOR PORTAL");foot.setForeground(new Color(155,175,202));foot.setFont(new Font("SansSerif",1,10));brand.add(foot);
  JPanel right=new JPanel(new GridBagLayout());right.setBackground(new Color(246,248,252));JPanel card=new JPanel();card.setBackground(Color.WHITE);card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(228,233,241)),new EmptyBorder(38,38,38,38)));card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS));
  JLabel welcome=UI.title("Welcome back");welcome.setAlignmentX(Component.LEFT_ALIGNMENT);card.add(welcome);JLabel desc=new JLabel("Log in to continue to your admin dashboard");desc.setForeground(new Color(112,123,140));desc.setAlignmentX(Component.LEFT_ALIGNMENT);card.add(Box.createVerticalStrut(8));card.add(desc);card.add(Box.createVerticalStrut(30));
  card.add(UI.label("ADMIN USERNAME"));card.add(Box.createVerticalStrut(7));user.setMaximumSize(new Dimension(340,42));card.add(user);card.add(Box.createVerticalStrut(18));card.add(UI.label("PASSWORD"));card.add(Box.createVerticalStrut(7));
  JPanel pw=new JPanel(new BorderLayout(6,0));pw.setOpaque(false);pass.setFont(new Font("SansSerif",0,14));pass.setBorder(user.getBorder());JButton eye=new JButton("Show");eye.setFocusPainted(false);eye.addActionListener(e->{boolean show=pass.getEchoChar()!=0;pass.setEchoChar(show?(char)0:'•');eye.setText(show?"Hide":"Show");});pw.add(pass,BorderLayout.CENTER);pw.add(eye,BorderLayout.EAST);pw.setMaximumSize(new Dimension(340,42));card.add(pw);card.add(Box.createVerticalStrut(26));
  JButton b=UI.btn("LOGIN",UI.BLUE);b.setAlignmentX(Component.LEFT_ALIGNMENT);b.setMaximumSize(new Dimension(340,46));b.addActionListener(e->go());pass.addActionListener(e->go());card.add(b);card.add(Box.createVerticalStrut(18));JLabel note=new JLabel("Authorized personnel only");note.setForeground(new Color(145,153,166));note.setFont(new Font("SansSerif",0,11));note.setAlignmentX(Component.CENTER_ALIGNMENT);card.add(note);
  right.add(card);root.add(brand);root.add(right);add(root);
 }
 void go(){char[] p=pass.getPassword();try{if(Auth.login(user.getText().trim(),p)){dispose();new Dashboard(user.getText().trim()).setVisible(true);}else UI.msg(this,"Incorrect username or password.");}catch(Exception e){UI.err(this,e);}finally{Arrays.fill(p,(char)0);pass.setText("");}}
}
