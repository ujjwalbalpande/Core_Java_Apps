package com.ujjwal.Exception_handlingDay2_16April;

import java.util.*;
import java.sql.*;
public class ADVdem {
public static void main(String[] args) throws Exception
{
       Scanner s = new Scanner(System.in);
       try(s;){
try {
Class.forName("oracle.jdbc.driver.OracleDriver");
   Connection con = DriverManager.getConnection
("jdbc:oracle:thin:@localhost:1521:xe","system","tiger");
   Statement stm = con.createStatement();
   try(con;){
while(true) {
System.out.println("-----Choice-----");
System.out.println("\t1.AddProduct"
+ "\n\t2.ViewAllProducts"
+ "\n\t3.ViewProductByCode"
+ "\n\t4.Exit");
System.out.println("Enter the Choice:");
switch(Integer.parseInt(s.nextLine())) {
case 1:
System.out.println("=====ProductDetails=====");
System.out.println("Enter the Prod-Code:");
String code = s.nextLine();
System.out.println("Enter the Prod-Name:");
String name = s.nextLine();
System.out.println("Enter the Prod-Price:");
float price = Float.parseFloat(s.nextLine());
System.out.println("Enter the Prod-Qty:");
int qty = Integer.parseInt(s.nextLine());
int k = stm.executeUpdate("insert into Product61 values('"+code+"','"+name+"',"+price+","+qty+")");
if(k>0) {
System.out.println("Product Added Successfully...");
}
break;
case 2:

System.out.println("*****ProductDetails*****");
ResultSet rs = stm.executeQuery("select * from Product61");
while(rs.next()) {
System.out.println(rs.getString(1)+"\t"
+rs.getString(2)+"\t"
+rs.getFloat(3)+"\t"
+rs.getInt(4));
}
break;
case 3:
System.out.println("Enter the ProdCode to retrieve details:");
String pC = s.nextLine();
ResultSet rs2 = stm.executeQuery
("select * from Product61 where code='"+pC+"'");
if(rs2.next()) {
System.out.println(rs2.getString(1)+"\t"+rs2.getString(2)+"\t"+rs2.getFloat(3)+"\t"+rs2.getInt(4));
}else {
}
   break;
case 4:
System.out.println("Invalid ProdCode....");
System.out.println("Operations Stopped...");
System.exit(0);
default:
System.out.println("Invalid Choice...");
}//end of switch
}//end of loop
   }//end of try with resource for Connection Object
}catch(Exception e) {e.printStackTrace();}
       }//end of try with resource for Scanner Object
}
}