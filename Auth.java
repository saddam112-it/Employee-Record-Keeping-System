package com.ers;
import java.sql.*;
public class Auth {
 static boolean login(String u,char[] pw)throws SQLException {
  try(Connection c=DB.get();PreparedStatement p=c.prepareStatement("SELECT password_hash FROM admins WHERE username=?")) {
   p.setString(1,u);try(ResultSet r=p.executeQuery()){return r.next()&&Passwords.verify(pw,r.getString(1));}
  }
 }
}
