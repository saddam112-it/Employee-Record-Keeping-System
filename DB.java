package com.ers;
import java.sql.*;
public class DB {
 static final String URL="jdbc:mysql://localhost:3306/employee_records?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
 static final String USER="root";
 // Set ERS_DB_PASSWORD in Windows, or enter your local password here.
 static final String PASSWORD=System.getenv().getOrDefault("ERS_DB_PASSWORD", "saddu@@786__");
 static Connection get() throws SQLException {
  if(PASSWORD.equals("YOUR_MYSQL_PASSWORD")) throw new SQLException("Set your MySQL password in DB.java (PASSWORD) before running the application.");
  return DriverManager.getConnection(URL,USER,PASSWORD);
 }
 static void init() throws SQLException {
  try(Connection c=get(); Statement s=c.createStatement()) {
   s.executeUpdate("CREATE TABLE IF NOT EXISTS admins(admin_id INT AUTO_INCREMENT PRIMARY KEY,username VARCHAR(50) NOT NULL UNIQUE,password_hash VARCHAR(255) NOT NULL)");
   boolean hasEmployees=false, hasCode=false;
   DatabaseMetaData md=c.getMetaData();
   try(ResultSet t=md.getTables(c.getCatalog(),null,"employees",new String[]{"TABLE"})){hasEmployees=t.next();}
   if(hasEmployees) try(ResultSet cols=md.getColumns(c.getCatalog(),null,"employees","employee_code")){hasCode=cols.next();}
   if(hasEmployees && !hasCode) {
    boolean legacyExists=false;
    try(ResultSet t=md.getTables(c.getCatalog(),null,"employees_legacy",new String[]{"TABLE"})){legacyExists=t.next();}
    if(!legacyExists) s.executeUpdate("RENAME TABLE employees TO employees_legacy");
    else throw new SQLException("Old employees table exists and employees_legacy already exists. Back up and rename the old table manually.");
   }
   s.executeUpdate("CREATE TABLE IF NOT EXISTS department_sequences(department_key VARCHAR(100) PRIMARY KEY,prefix VARCHAR(12) NOT NULL,next_number BIGINT NOT NULL)");
   s.executeUpdate("CREATE TABLE IF NOT EXISTS employees(employee_id BIGINT AUTO_INCREMENT PRIMARY KEY,employee_code VARCHAR(30) NOT NULL UNIQUE,full_name VARCHAR(120) NOT NULL,father_name VARCHAR(120) NOT NULL DEFAULT '',mother_name VARCHAR(120) NOT NULL DEFAULT '',gender VARCHAR(20) NOT NULL,address VARCHAR(255) NOT NULL,contact_no VARCHAR(30) NOT NULL,email VARCHAR(150) NOT NULL DEFAULT '',date_of_birth DATE NOT NULL,department VARCHAR(100) NOT NULL,designation VARCHAR(100) NOT NULL,salary DECIMAL(12,2) NOT NULL,joining_date DATE NOT NULL,photo_path VARCHAR(500) NULL,record_status VARCHAR(12) NOT NULL DEFAULT 'ACTIVE',deleted_at DATETIME NULL,created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,INDEX idx_employee_status(record_status),INDEX idx_employee_name(full_name),INDEX idx_employee_department(department))");
   addColumnIfMissing(c,"employees","photo_path","VARCHAR(500) NULL");
   s.executeUpdate("CREATE TABLE IF NOT EXISTS employment_periods(period_id BIGINT AUTO_INCREMENT PRIMARY KEY,employee_id BIGINT NOT NULL,joining_date DATE NOT NULL,leaving_date DATE NOT NULL,FOREIGN KEY(employee_id) REFERENCES employees(employee_id),INDEX idx_period_employee(employee_id))");
   s.executeUpdate("INSERT INTO employment_periods(employee_id,joining_date,leaving_date) SELECT e.employee_id,e.joining_date,DATE(e.deleted_at) FROM employees e WHERE e.record_status='DELETED' AND e.deleted_at IS NOT NULL AND NOT EXISTS(SELECT 1 FROM employment_periods h WHERE h.employee_id=e.employee_id)");
   try(ResultSet r=s.executeQuery("SELECT COUNT(*) FROM admins")){r.next(); if(r.getInt(1)==0) try(PreparedStatement p=c.prepareStatement("INSERT INTO admins(username,password_hash) VALUES('admin',?)")){p.setString(1,Passwords.hash("admin123".toCharArray()));p.executeUpdate();}}
  }
 }
 static void addColumnIfMissing(Connection c,String table,String column,String definition)throws SQLException{
  boolean found=false;try(ResultSet r=c.getMetaData().getColumns(c.getCatalog(),null,table,column)){found=r.next();}
  if(!found)try(Statement s=c.createStatement()){s.executeUpdate("ALTER TABLE "+table+" ADD COLUMN "+column+" "+definition);}
 }
}
