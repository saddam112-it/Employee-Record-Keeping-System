package com.ers;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import javax.swing.*;import java.awt.Component;
import java.io.*;
import java.nio.file.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class ExcelExporter {
 static final DateTimeFormatter F=DateTimeFormatter.ofPattern("dd-MM-yyyy");
 static void export(Component parent,List<Employee> employees,String title){
  if(employees==null||employees.isEmpty()){UI.msg(parent,"There are no employee records to export.");return;}
  JFileChooser chooser=new JFileChooser();chooser.setDialogTitle("Save employee details as Excel");chooser.setSelectedFile(new File(title.replaceAll("[^A-Za-z0-9_-]","_")+".xlsx"));
  if(chooser.showSaveDialog(parent)!=JFileChooser.APPROVE_OPTION)return;
  File file=chooser.getSelectedFile();if(!file.getName().toLowerCase(Locale.ROOT).endsWith(".xlsx"))file=new File(file.getParentFile(),file.getName()+".xlsx");
  try(Workbook wb=new XSSFWorkbook();OutputStream out=Files.newOutputStream(file.toPath())){
   Sheet sh=wb.createSheet("Employee Details");String[] headers={"Employee ID","Full Name","Father's Name","Mother's Name","Gender","Contact","Address","Email","Date of Birth","Department","Designation","Monthly Salary (NPR)","Joining Date","Leaving Date","Status","Photo Path"};
   CellStyle head=wb.createCellStyle();Font font=wb.createFont();font.setBold(true);font.setColor(IndexedColors.WHITE.getIndex());head.setFont(font);head.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());head.setFillPattern(FillPatternType.SOLID_FOREGROUND);
   Row hr=sh.createRow(0);for(int i=0;i<headers.length;i++){Cell c=hr.createCell(i);c.setCellValue(headers[i]);c.setCellStyle(head);}
   int row=1;for(Employee e:employees){Row r=sh.createRow(row++);String[] values={e.code(),e.name(),e.father(),e.mother(),e.gender(),e.phone(),e.address(),e.email().isBlank()?"-":e.email(),e.dob().format(F),e.department(),e.designation(),e.salary().toPlainString(),e.joining().format(F),e.leaving()==null?"-":e.leaving().format(F),e.leaving()==null?"ACTIVE":"FORMER",e.photoPath()==null?"":e.photoPath()};for(int i=0;i<values.length;i++)r.createCell(i).setCellValue(values[i]);}
   sh.createFreezePane(0,1);sh.setAutoFilter(new org.apache.poi.ss.util.CellRangeAddress(0,Math.max(0,row-1),0,headers.length-1));for(int i=0;i<headers.length;i++)sh.setColumnWidth(i,Math.min(9000,Math.max(3500,headers[i].length()*330)));
   wb.write(out);UI.msg(parent,"Excel file exported successfully:\n"+file.getAbsolutePath());
  }catch(Exception ex){UI.err(parent,new Exception("Could not export Excel file: "+ex.getMessage(),ex));}
 }
}
