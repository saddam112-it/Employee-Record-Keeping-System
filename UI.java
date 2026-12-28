package com.ers;
import javax.swing.*;import javax.swing.border.*;import javax.swing.plaf.basic.BasicButtonUI;import java.awt.*;
public class UI {
 static final Color NAVY=new Color(24,39,66), BLUE=new Color(48,105,190), BG=new Color(244,247,251), GREEN=new Color(35,145,110);
 static void init(){try{UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());}catch(Exception ignored){}}
 static JLabel title(String s){JLabel l=new JLabel(s);l.setFont(new Font("SansSerif",Font.BOLD,23));l.setForeground(NAVY);return l;}
 static JLabel label(String s){JLabel l=new JLabel(s);l.setFont(new Font("SansSerif",Font.BOLD,12));l.setForeground(new Color(65,77,95));return l;}
 static JTextField field(){JTextField f=new JTextField(20);f.setFont(new Font("SansSerif",0,14));f.setBorder(new CompoundBorder(new LineBorder(new Color(210,218,230)),new EmptyBorder(8,9,8,9)));return f;}
 static JButton btn(String s,Color c){JButton b=new JButton(s);b.setUI(new BasicButtonUI());b.setOpaque(true);b.setContentAreaFilled(true);b.setBackground(c);b.setForeground(Color.WHITE);b.setFont(new Font("SansSerif",1,13));b.setFocusPainted(false);b.setBorderPainted(false);b.setBorder(new EmptyBorder(10,14,10,14));b.setCursor(new Cursor(Cursor.HAND_CURSOR));return b;}
 static void msg(Component c,String s){JOptionPane.showMessageDialog(c,s,"Employee Records",JOptionPane.INFORMATION_MESSAGE);}
 static void err(Component c,Exception e){JOptionPane.showMessageDialog(c,e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);}
}
