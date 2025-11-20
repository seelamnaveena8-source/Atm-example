import java.util.*;
public class ATMExample{
public static void main(String[] ars){
int balance=200000,withdraw,deposit,pin=0;
Scanner sc=new Scanner(System.in);

while(true)
{
System.out.println("Automated Teller Machine");
System.out.println("choose 1 for Withdraw");
System.out.println("choose 2 for Deposit");
System.out.println("choose 3 for Check Balance");
System.out.println("choose 4 for enter a pin");

System.out.println("choose 5 for Exit");
System.out.println("choose the operation you want to perform");
int choice=sc.nextInt();
switch(choice){
case 1:
System.out.print("enter money to be withdrawn");
withdraw=sc.nextInt();
if(balance>=withdraw)
{
balance=balance-withdraw;
System.out.println("please collect your money");
}
else
{
System.out.println("insufficient balance");
}
System.out.print("");
break;

case 2:
System.out.print("enter money to be deposited");
deposit=sc.nextInt();
balance=balance+deposit;
System.out.println("your money has been succefuly deposited");
System.out.print("");
break;


case 3:
System.out.println("balance:"+balance);
System.out.print("");
break;
case 4:
System.out.println("please enter a pin");
pin=sc.nextInt();
if(pin>1000 && pin<=9999){
System.out.println("proper pin");
}
else{
System.out.println("invalid pin");
}
System.out.print("");
break;
case 5:
System.exit(0);
}
}
}
}







