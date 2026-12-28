package com.ers;
import javax.swing.*;
public class Main {
 public static void main(String[] args){SwingUtilities.invokeLater(()->{try{UI.init();DB.init();new Login().setVisible(true);}catch(Exception e){JOptionPane.showMessageDialog(null,"Database startup failed. Check MySQL and DB.java settings.\\n"+e.getMessage(),"Startup error",JOptionPane.ERROR_MESSAGE);}});}
}
